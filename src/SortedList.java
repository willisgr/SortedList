import java.util.ArrayList;

public class SortedList {
    private ArrayList<String> strings = new ArrayList<>();

    public void insertString(String s) {
        if (strings.isEmpty()) {
            strings.add(s);
        } else {
            int index = searchList(s);
            strings.add(index, s);
        }
    }

    public String getString(int index) {
        return strings.get(index);
    }
    public int getSize() {
        return strings.size();
    }

    // returns the location of a string or where it location would be.
    public int searchList(String s) {
        int left = 0;
        int right = strings.size() - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (s.compareTo(strings.get(mid)) == 0) {
                return mid;
            }

            if (s.compareTo(strings.get(mid)) > 0) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return left;
    }
}
