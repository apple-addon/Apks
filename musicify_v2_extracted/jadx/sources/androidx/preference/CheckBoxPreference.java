package androidx.preference;

import W4.h;
import W4.i;
import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.widget.Checkable;
import android.widget.CompoundButton;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class CheckBoxPreference extends TwoStatePreference {

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public final a f32884u0;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements CompoundButton.OnCheckedChangeListener {
        public a() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
            Boolean boolValueOf = Boolean.valueOf(z10);
            CheckBoxPreference checkBoxPreference = CheckBoxPreference.this;
            if (checkBoxPreference.a(boolValueOf)) {
                checkBoxPreference.H(z10);
            } else {
                compoundButton.setChecked(!z10);
            }
        }
    }

    public CheckBoxPreference(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0);
    }

    @Override // androidx.preference.Preference
    public final void C(View view) {
        super.C(view);
        if (((AccessibilityManager) this.f32921a.getSystemService("accessibility")).isEnabled()) {
            J(view.findViewById(R.id.checkbox));
            I(view.findViewById(R.id.summary));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void J(View view) {
        boolean z10 = view instanceof CompoundButton;
        if (z10) {
            ((CompoundButton) view).setOnCheckedChangeListener(null);
        }
        if (view instanceof Checkable) {
            ((Checkable) view).setChecked(this.f32983p0);
        }
        if (z10) {
            ((CompoundButton) view).setOnCheckedChangeListener(this.f32884u0);
        }
    }

    @Override // androidx.preference.Preference
    public void v(h hVar) {
        super.v(hVar);
        J(hVar.s(R.id.checkbox));
        I(hVar.s(R.id.summary));
    }

    public CheckBoxPreference(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.f32884u0 = new a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, i.f24779b, i10, i11);
        String string = typedArrayObtainStyledAttributes.getString(5);
        this.f32984q0 = string == null ? typedArrayObtainStyledAttributes.getString(0) : string;
        if (this.f32983p0) {
            r();
        }
        String string2 = typedArrayObtainStyledAttributes.getString(4);
        this.f32985r0 = string2 == null ? typedArrayObtainStyledAttributes.getString(1) : string2;
        if (!this.f32983p0) {
            r();
        }
        this.f32987t0 = typedArrayObtainStyledAttributes.getBoolean(3, typedArrayObtainStyledAttributes.getBoolean(2, false));
        typedArrayObtainStyledAttributes.recycle();
    }

    public CheckBoxPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, p253m2.i.a(context, com.apple.android.music.R.attr.checkBoxPreferenceStyle, R.attr.checkBoxPreferenceStyle));
    }

    public CheckBoxPreference(Context context) {
        this(context, null);
    }
}
