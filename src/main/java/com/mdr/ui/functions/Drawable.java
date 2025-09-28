package com.mdr.ui.functions;

public interface Drawable extends Comparable<Drawable> {

    void draw(java.awt.Graphics g);

    int getZIndex();

    @Override
    default int compareTo(Drawable other) {
        return Integer.compare(this.getZIndex(), other.getZIndex());
    }
}
