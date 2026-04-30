class FizzBuzz {
    public List<String> fizzBuzz(int n) {
        ArrayList<String> result = new ArrayList<String>();

        for(int index = 1; index <= n; index++) {
            if (index % 15 == 0)
                result.add("FizzBuzz");
            else if (index % 3 == 0)
                result.add("Fizz");
            else if (index % 5 == 0)
                result.add("Buzz");
            else
                result.add(index + "");
        }

        return result;
    }
}