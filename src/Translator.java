import java.util.*;
import java.io.*;

import edu.stanford.nlp.util.logging.Redwood;
import edu.stanford.nlp.ling.*;
import edu.stanford.nlp.pipeline.*;
import edu.stanford.nlp.tagger.maxent.MaxentTagger;
import static edu.stanford.nlp.process.Morphology.lemmaStatic;

public class Translator {

    File dictionaryTXT = new File("dictionary.txt");
    static HashMap<String, String> dictionary;
    private static Redwood.RedwoodChannels log = Redwood.channels(Translator.class);
    static MaxentTagger tagger;
    private Scanner scan = new Scanner(System.in);

    public Translator (HashMap<String, String> initDict) {
        dictionary = initDict;
        tagger = new MaxentTagger("/Users/lbbrandy/Documents/stanford-postagger-full-2020-11-17/models/english-left3words-distsim.tagger");
        System.out.println(lemmatizeString("The striped bats are hanging on their feet for best"));
    }

    public void addWord () throws IOException {
        String command = "-";
        while (!command.equals("")) {
            if (command.equals("new")) {
                System.out.print("  English: ");
                String eng = scan.nextLine();
                System.out.print("  Lykhim: ");
                String lyk = scan.nextLine();
                System.out.print("  Add? ");
                if (scan.nextLine().toLowerCase().equals("y")) {
                    // Add word to dictionary
                    FileWriter fw = new FileWriter(dictionaryTXT, true);   // open file in append mode by passing true
                    PrintWriter pw = new PrintWriter(fw);    // use PrintWriter to write a line using println
                    pw.println(eng + ":" + lyk);
                    pw.flush();
                }
            }
            System.out.print("Action? ");
            command = scan.nextLine();
        }
    }

    // Convert to Lykhim grammar structure
    public static String formatString(String str) {
        String result = "";
        String taggedStr = tagger.tagString(str);
        ArrayList<String> parts = new ArrayList<String>();
        boolean inConcatenation = false;
        int currentIndex = 0;
        String ending = "";

        // Go through ArrayList of classified words
        for (String word : taggedStr.split(" ")) {
            // Check for adjective or adverb to start concantenation
            if (!inConcatenation && (word.split("_")[1].equals("RB") || word.split("_")[1].equals("JJ") || word.split("_")[1].equals("DT"))) {
                inConcatenation = true;
                parts.add("");
                if (word.split("_")[1].equals("DT")) {
                    // Allocate space for articles at the end
                    ending = "/" + wordEngToLyk(word.split("_")[0]);
                }
            // Check for any type of noun or verb to end concatentation
            } else if (inConcatenation && (("" + word.split("_")[1].charAt(0) + word.split("_")[1].charAt(1)).equals("NN") || ("" + word.split("_")[1].charAt(0)).equals("V"))) {
                // Reverse English format to convert to Lykhim
                parts.set(currentIndex, parts.get(currentIndex) + word.split("_")[0]);
                inConcatenation = false;
                String temp = parts.get(currentIndex);
                String newConcatenation = "";
                for (int i = temp.split("/").length-1; i >= 0; i--) {
                    newConcatenation += temp.split("/")[i];
                    if (i != 0) {
                        newConcatenation += "/";
                    }
                }
                newConcatenation += ending;
                ending = "";
                parts.set(currentIndex, newConcatenation);
                currentIndex++;
                continue;
            }
            if (!inConcatenation) {
               parts.add(word.split("_")[0]);
               currentIndex++;
            } else {
                // Add conjoining character to continue concatenation
                if (!word.split("_")[1].equals("DT")) {
                    parts.set(currentIndex, parts.get(currentIndex) + word.split("_")[0] + "/");
                }
            }
        }

        // Put ArrayList back into string
        for (int i = 0; i < parts.size(); i++) {
            result += parts.get(i);
            if (i < parts.size()-1) {
                result += " ";
            }
        }

        return result;
    }

    // Convert to Lykhim words/spelling
    public static String translateString(String str) {
        // Keep uppercase I's uppercase for pronoun 'I'
        String newStr = "";
        for (int i = 0; i < str.length(); i++) {
            if (!(str.charAt(i) + "I").equals("II")) {
                newStr += Character.toLowerCase(str.charAt(i));
            } else {
                newStr += str.charAt(i);
            }
        }
        newStr = formatString(newStr);
        String[] words = newStr.split(" ");
        String result = "";

        // Incorporate words in dictionary
        for (int i = 0; i < words.length; i++) {
            String currentConcatenation = "";
            for (int j = 0; j < words[i].split("/").length; j++) {
                String[] concatArr = words[i].split("/");
                if (j != 0) {
                    currentConcatenation += "/";
                }
                currentConcatenation += wordEngToLyk(concatArr[j]);
            }
            result += currentConcatenation + " ";
        }
        return result;
    }

    public static String wordEngToLyk (String word) {
        if (dictionary.containsKey(word)) {
            return dictionary.get(word);
        } else {
            return word;
        }
    }

    public static boolean isDeterminerInLyk (String word) {
        if (dictionary.containsValue(word)) {
            for (String key : dictionary.keySet()) {
                if (dictionary.get(key).equals(word)) {
                    return ("" + tagger.tagString(key).split("_")[1].charAt(0) + tagger.tagString(key).split("_")[1].charAt(1)).equals("DT");
                }
            }
        }
        return false;
    }

    public static String classificationOf (String word) {
        return tagger.tagString(word).split("_")[1];
    }

    public static String lemmatize (String word) {
        return lemmaStatic(word, classificationOf(word));
    }

    public static String lemmatizeString (String str) {
        String result = "";
        for (String word : str.split(" ")) {
            result += lemmatize(word) + " ";
        }
        return result;
    }
}
