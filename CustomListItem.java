package com.example.labsubmission;

public class CustomListItem {
    private final String title;
    private final String subtitle;
    private final String badge;
    private final int iconResId;

    public CustomListItem(String title, String subtitle, String badge, int iconResId) {
        this.title = title;
        this.subtitle = subtitle;
        this.badge = badge;
        this.iconResId = iconResId;
    }

    public String getTitle() {
        return title;
    }

    public String getSubtitle() {
        return subtitle;
    }

    public String getBadge() {
        return badge;
    }

    public int getIconResId() {
        return iconResId;
    }
}
