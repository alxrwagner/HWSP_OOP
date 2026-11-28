package org.skypro.skyshop.service;

import org.skypro.skyshop.description.Article;

import java.util.Comparator;

public class ArticleComparator implements Comparator<Article> {
    @Override
    public int compare(Article o1, Article o2) {

        int lengthCompare = Integer.compare(o2.getTitle().length(), o1.getTitle().length());

        if (lengthCompare != 0) {
            return lengthCompare;
        }

        return o1.getTitle().compareToIgnoreCase(o2.getTitle());
    }
}
