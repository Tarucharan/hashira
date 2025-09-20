import java.util.*;
import java.math.BigInteger;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        StringBuilder inputBuffer = new StringBuilder();

        // KEEP THIS PROMPT EXACTLY AS IN ORIGINAL
        System.out.println("Paste JSON input (type END in a new line when done):");
        while (scanner.hasNextLine()) {
            String currentLine = scanner.nextLine();
            if (currentLine.trim().equalsIgnoreCase("END")) break;
            inputBuffer.append(currentLine).append("\n");
        }

        String rawJson = inputBuffer.toString();

        try {
            // extract n
            String[] nSplit = rawJson.split("\"n\":");
            if (nSplit.length < 2) throw new IllegalArgumentException("Missing \"n\" in input");
            String nString = nSplit[1].split(",")[0].trim();
            int nValue = Integer.parseInt(nString);

            // extract k
            String[] kSplit = rawJson.split("\"k\":");
            if (kSplit.length < 2) throw new IllegalArgumentException("Missing \"k\" in input");
            String kString = kSplit[1].split("}")[0].trim();
            int kValue = Integer.parseInt(kString);

            ArrayList<BigInteger> rootValues = new ArrayList<>();
            String[] objects = rawJson.split("\\{");
            for (String obj : objects) {
                if (obj.contains("\"base\"") && obj.contains("\"value\"")) {
                    String baseText = obj.split("\"base\":")[1].split(",")[0].replace("\"", "").trim();
                    String valueText = obj.split("\"value\":")[1].split("}")[0].replace("\"", "").trim();

                    int baseInt = Integer.parseInt(baseText);
                    BigInteger valueInt = new BigInteger(valueText, baseInt);
                    rootValues.add(valueInt);
                }
            }

            if (rootValues.isEmpty()) {
                throw new IllegalStateException("No roots parsed from input");
            }

            BigInteger firstRoot = rootValues.get(0);

            // KEEP THIS OUTPUT BEHAVIOR EXACTLY AS ORIGINAL
            System.out.println(firstRoot);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            scanner.close();
        }
    }
}

out put for test cae 1:
Paste JSON input (type END in a new line when done):
{ "keys": { "n": 4, "k": 3 }, "1": { "base": "10", "value": "4" }, "2": { "base": "2", "value": "111" }, "3": { "base": "10", "value": "12" }, "6": { "base": "4", "value": "213" } }
END
4

out put for test case 2:
Paste JSON input (type END in a new line when done):
{
"keys": {
    "n": 10,
    "k": 7
  },
  "1": {
    "base": "6",
    "value": "13444211440455345511"
  },
  "2": {
    "base": "15",
    "value": "aed7015a346d635"
  },
  "3": {
    "base": "15",
    "value": "6aeeb69631c227c"
  },
  "4": {
    "base": "16",
    "value": "e1b5e05623d881f"
  },
  "5": {
    "base": "8",
    "value": "316034514573652620673"
  },
  "6": {
    "base": "3",
    "value": "2122212201122002221120200210011020220200"
  },
  "7": {
    "base": "3",
    "value": "20120221122211000100210021102001201112121"
  },
  "8": {
    "base": "6",
    "value": "20220554335330240002224253"
  },
  "9": {
    "base": "12",
    "value": "45153788322a1255483"
  },
  "10": {
    "base": "7",
    "value": "1101613130313526312514143"
  }
}



END
995085094601491

=== Code Execution Successful ===
