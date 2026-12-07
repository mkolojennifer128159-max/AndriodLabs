package com.example.labsubmission;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.List;

public class CustomListAdapter extends BaseAdapter {
    private final Context context;
    private final List<CustomListItem> items;

    public CustomListAdapter(Context context, List<CustomListItem> items) {
        this.context = context;
        this.items = items;
    }

    @Override
    public int getCount() {
        return items.size();
    }

    @Override
    public Object getItem(int position) {
        return items.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder holder;
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.list_item_custom, parent, false);
            holder = new ViewHolder();
            holder.icon = convertView.findViewById(R.id.itemIcon);
            holder.title = convertView.findViewById(R.id.itemTitle);
            holder.subtitle = convertView.findViewById(R.id.itemSubtitle);
            holder.badge = convertView.findViewById(R.id.itemBadge);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        CustomListItem item = items.get(position);
        holder.icon.setImageResource(item.getIconResId());
        holder.title.setText(item.getTitle());
        holder.subtitle.setText(item.getSubtitle());
        holder.badge.setText(item.getBadge());

        return convertView;
    }

    private static class ViewHolder {
        ImageView icon;
        TextView title;
        TextView subtitle;
        TextView badge;
    }
}
