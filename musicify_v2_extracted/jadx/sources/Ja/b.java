package Ja;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import androidx.appcompat.widget.AppCompatRadioButton;
import com.apple.android.music.R;
import com.apple.android.music.common.views.CustomTextView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class b extends ArrayAdapter<K7.a> {

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public CustomTextView f9298a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public CustomTextView f9299b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public CustomTextView f9300c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public AppCompatRadioButton f9301d;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final View getView(int i10, View view, ViewGroup viewGroup) {
        a aVar;
        K7.a item = getItem(i10);
        if (view == null) {
            view = LayoutInflater.from(getContext()).inflate(R.layout.item_preference_checked, (ViewGroup) null);
            aVar = new a();
            aVar.f9298a = (CustomTextView) view.findViewById(R.id.title);
            aVar.f9299b = (CustomTextView) view.findViewById(R.id.description);
            aVar.f9300c = (CustomTextView) view.findViewById(R.id.preference_secondary_text);
            AppCompatRadioButton appCompatRadioButton = (AppCompatRadioButton) view.findViewById(R.id.checked_view);
            aVar.f9301d = appCompatRadioButton;
            appCompatRadioButton.setOnCheckedChangeListener(null);
            aVar.f9301d.setClickable(false);
            view.setTag(aVar);
        } else {
            aVar = (a) view.getTag();
        }
        aVar.f9298a.setText(item.f10695a);
        String str = item.f10696b;
        if (str == null || str.isEmpty()) {
            aVar.f9299b.setVisibility(8);
        } else {
            aVar.f9299b.setVisibility(0);
            aVar.f9299b.setText(item.f10696b);
            if (item.f10703i != 0) {
                aVar.f9299b.setTextColor(getContext().getColor(item.f10703i));
            } else {
                aVar.f9299b.setTextColor(getContext().getColor(R.color.secondary_label_color));
            }
        }
        aVar.f9300c.setText(item.f10699e);
        if (item.f10701g) {
            aVar.f9301d.setChecked(true);
            return view;
        }
        aVar.f9301d.setChecked(false);
        return view;
    }
}
