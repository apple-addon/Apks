package p202Ja;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import androidx.appcompat.widget.AppCompatRadioButton;
import com.apple.android.music.R;
import com.apple.android.music.common.views.CustomTextView;
import p220K7.C3242a;

/* JADX INFO: renamed from: Ja.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2856b extends ArrayAdapter<C3242a> {

    /* JADX INFO: renamed from: Ja.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a */
        public CustomTextView f9410a;

        /* JADX INFO: renamed from: b */
        public CustomTextView f9411b;

        /* JADX INFO: renamed from: c */
        public CustomTextView f9412c;

        /* JADX INFO: renamed from: d */
        public AppCompatRadioButton f9413d;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final View getView(int i10, View view, ViewGroup viewGroup) {
        a aVar;
        C3242a item = getItem(i10);
        if (view == null) {
            view = LayoutInflater.from(getContext()).inflate(R.layout.item_preference_checked, (ViewGroup) null);
            aVar = new a();
            aVar.f9410a = (CustomTextView) view.findViewById(R.id.title);
            aVar.f9411b = (CustomTextView) view.findViewById(R.id.description);
            aVar.f9412c = (CustomTextView) view.findViewById(R.id.preference_secondary_text);
            AppCompatRadioButton appCompatRadioButton = (AppCompatRadioButton) view.findViewById(R.id.checked_view);
            aVar.f9413d = appCompatRadioButton;
            appCompatRadioButton.setOnCheckedChangeListener(null);
            aVar.f9413d.setClickable(false);
            view.setTag(aVar);
        } else {
            aVar = (a) view.getTag();
        }
        aVar.f9410a.setText(item.f10817a);
        String str = item.f10818b;
        if (str == null || str.isEmpty()) {
            aVar.f9411b.setVisibility(8);
        } else {
            aVar.f9411b.setVisibility(0);
            aVar.f9411b.setText(item.f10818b);
            if (item.f10825i != 0) {
                aVar.f9411b.setTextColor(getContext().getColor(item.f10825i));
            } else {
                aVar.f9411b.setTextColor(getContext().getColor(R.color.secondary_label_color));
            }
        }
        aVar.f9412c.setText(item.f10821e);
        if (item.f10823g) {
            aVar.f9413d.setChecked(true);
            return view;
        }
        aVar.f9413d.setChecked(false);
        return view;
    }
}
