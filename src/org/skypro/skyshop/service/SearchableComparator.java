package org.skypro.skyshop.service;
import java.util.Comparator;

public class SearchableComparator implements Comparator<Searchable> {
    @Override
    public int compare(Searchable o1, Searchable o2) {

        int lengthCompare = Integer.compare(o2.getTitle().length(), o1.getTitle().length());

        if (lengthCompare != 0) {
            return lengthCompare;
        }

        return o1.getTitle().compareTo(o2.getTitle());
    }

}
