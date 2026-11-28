package androidx.preference;

import W4.h;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import com.apple.android.music.R;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class DropDownPreference extends ListPreference {

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public final ArrayAdapter f32892A0;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    public Spinner f32893B0;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    public final a f32894C0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DropDownPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.dropdownPreferenceStyle, 0);
        this.f32894C0 = new a();
        ArrayAdapter arrayAdapter = new ArrayAdapter(context, android.R.layout.simple_spinner_dropdown_item);
        this.f32892A0 = arrayAdapter;
        arrayAdapter.clear();
        CharSequence[] charSequenceArr = this.f32899v0;
        if (charSequenceArr != null) {
            for (CharSequence charSequence : charSequenceArr) {
                arrayAdapter.add(charSequence.toString());
            }
        }
    }

    @Override // androidx.preference.Preference
    public final void r() {
        super.r();
        ArrayAdapter arrayAdapter = this.f32892A0;
        if (arrayAdapter != null) {
            arrayAdapter.notifyDataSetChanged();
        }
    }

    @Override // androidx.preference.Preference
    public final void v(h hVar) {
        int length;
        CharSequence[] charSequenceArr;
        Spinner spinner = (Spinner) hVar.f33215a.findViewById(R.id.spinner);
        this.f32893B0 = spinner;
        spinner.setAdapter((SpinnerAdapter) this.f32892A0);
        this.f32893B0.setOnItemSelectedListener(this.f32894C0);
        Spinner spinner2 = this.f32893B0;
        String str = this.f32901x0;
        if (str == null || (charSequenceArr = this.f32900w0) == null) {
            length = -1;
        } else {
            length = charSequenceArr.length - 1;
            while (length >= 0) {
                if (!TextUtils.equals(charSequenceArr[length].toString(), str)) {
                    length--;
                }
            }
            length = -1;
        }
        spinner2.setSelection(length);
        super.v(hVar);
    }

    @Override // androidx.preference.DialogPreference, androidx.preference.Preference
    public final void w() {
        this.f32893B0.performClick();
    }

    /* JADX INFO: compiled from: MusicApp */
    public class a implements AdapterView.OnItemSelectedListener {
        public a() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public final void onItemSelected(AdapterView<?> adapterView, View view, int i10, long j10) {
            if (i10 >= 0) {
                DropDownPreference dropDownPreference = DropDownPreference.this;
                String string = dropDownPreference.f32900w0[i10].toString();
                if (string.equals(dropDownPreference.f32901x0) || !dropDownPreference.a(string)) {
                    return;
                }
                dropDownPreference.I(string);
            }
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public final void onNothingSelected(AdapterView<?> adapterView) {
        }
    }
}
