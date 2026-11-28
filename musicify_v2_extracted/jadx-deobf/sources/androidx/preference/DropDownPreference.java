package androidx.preference;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import com.apple.android.music.R;
import p462W4.C7415h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class DropDownPreference extends ListPreference {

    /* JADX INFO: renamed from: A0 */
    public final ArrayAdapter f33392A0;

    /* JADX INFO: renamed from: B0 */
    public Spinner f33393B0;

    /* JADX INFO: renamed from: C0 */
    public final C9350a f33394C0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DropDownPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.dropdownPreferenceStyle, 0);
        this.f33394C0 = new C9350a();
        ArrayAdapter arrayAdapter = new ArrayAdapter(context, android.R.layout.simple_spinner_dropdown_item);
        this.f33392A0 = arrayAdapter;
        arrayAdapter.clear();
        CharSequence[] charSequenceArr = this.f33399v0;
        if (charSequenceArr != null) {
            for (CharSequence charSequence : charSequenceArr) {
                arrayAdapter.add(charSequence.toString());
            }
        }
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: r */
    public final void mo13226r() {
        super.mo13226r();
        ArrayAdapter arrayAdapter = this.f33392A0;
        if (arrayAdapter != null) {
            arrayAdapter.notifyDataSetChanged();
        }
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: v */
    public final void mo9847v(C7415h c7415h) {
        int length;
        CharSequence[] charSequenceArr;
        Spinner spinner = (Spinner) c7415h.f33718a.findViewById(R.id.spinner);
        this.f33393B0 = spinner;
        spinner.setAdapter((SpinnerAdapter) this.f33392A0);
        this.f33393B0.setOnItemSelectedListener(this.f33394C0);
        Spinner spinner2 = this.f33393B0;
        String str = this.f33401x0;
        if (str == null || (charSequenceArr = this.f33400w0) == null) {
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
        super.mo9847v(c7415h);
    }

    @Override // androidx.preference.DialogPreference, androidx.preference.Preference
    /* JADX INFO: renamed from: w */
    public final void mo13224w() {
        this.f33393B0.performClick();
    }

    /* JADX INFO: renamed from: androidx.preference.DropDownPreference$a */
    /* JADX INFO: compiled from: MusicApp */
    public class C9350a implements AdapterView.OnItemSelectedListener {
        public C9350a() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public final void onItemSelected(AdapterView<?> adapterView, View view, int i10, long j10) {
            if (i10 >= 0) {
                DropDownPreference dropDownPreference = DropDownPreference.this;
                String string = dropDownPreference.f33400w0[i10].toString();
                if (string.equals(dropDownPreference.f33401x0) || !dropDownPreference.m13241a(string)) {
                    return;
                }
                dropDownPreference.m13235I(string);
            }
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public final void onNothingSelected(AdapterView<?> adapterView) {
        }
    }
}
