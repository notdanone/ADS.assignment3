public class AnagramChecker {

    public boolean checkIfAnagram(String firstWord, String secondWord) {

        if (firstWord.length() != secondWord.length()) {
            return false;
        }

        char[] firstArray = firstWord.toCharArray();
        char[] secondArray = secondWord.toCharArray();

        ManualSorter.sortCharacterArray(firstArray);
        ManualSorter.sortCharacterArray(secondArray);

        for (int index = 0; index < firstArray.length; index++) {
            if (firstArray[index] != secondArray[index]) {
                return false;
            }
        }

        return true;
    }
}