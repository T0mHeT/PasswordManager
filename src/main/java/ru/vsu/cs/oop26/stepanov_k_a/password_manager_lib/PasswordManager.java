package ru.vsu.cs.oop26.stepanov_k_a.password_manager_lib;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public class PasswordManager implements Iterable<PasswordCard> {
    private final List<PasswordCard> cards;

    public PasswordManager() {
        this.cards = new ArrayList<>();
    }

    public boolean addCard(PasswordCard card) {
        if (card == null) {
            return false;
        }
        for (PasswordCard existing : cards) {
            if (existing.getId().equals(card.getId())) {
                return false;
            }
        }
        cards.add(card);
        return true;
    }

    public boolean removeCard(PasswordCard card) {
        if (card == null) {
            return false;
        }
        return cards.remove(card);
    }

    public PasswordCard searchId(String id) {
        if (id == null) {
            return null;
        }
        for (PasswordCard card : cards) {
            if (id.equals(card.getId())) {
                return card;
            }
        }
        return null;
    }

    public List<PasswordCard> searchSiteName(String siteName) {
        List<PasswordCard> found = new ArrayList<>();
        if (siteName == null) {
            return found;
        }
        for (PasswordCard card : cards) {
            if (siteName.equalsIgnoreCase(card.getSiteName())) {
                found.add(card);
            }
        }
        return found;
    }

    public List<PasswordCard> getAllCards() {
        return Collections.unmodifiableList(cards);
    }

    public int getCardCount() {
        return cards.size();
    }

    @Override
    public Iterator<PasswordCard> iterator() {
        return Collections.unmodifiableList(cards).iterator();
    }
}