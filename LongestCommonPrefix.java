class LongestCommonPrefix {
    public String longestCommonPrefix(String[] strs) {
        String result = "";
        for (int index = 0; index <= strs[0].length(); index++) {
            String sub = strs[0].substring(0, index);
             for (int letters = 0; letters < strs.length; letters++) {
                if (!strs[letters].startsWith(sub))
                    return result;
            }

            result = sub;
        }

        return result;
    }
}