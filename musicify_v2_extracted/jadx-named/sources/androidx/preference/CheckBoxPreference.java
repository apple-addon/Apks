package androidx.preference;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.widget.Checkable;
import android.widget.CompoundButton;
import p462W4.C7415h;
import p462W4.C7416i;
import p758m2.C20567i;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class CheckBoxPreference extends TwoStatePreference {

    /* JADX INFO: renamed from: u0 */
    public final C9348a f33384u0;

    /* JADX INFO: renamed from: androidx.preference.CheckBoxPreference$a */
    /* JADX INFO: compiled from: MusicApp */
    public class C9348a implements CompoundButton.OnCheckedChangeListener {
        public C9348a() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
            Boolean boolValueOf = Boolean.valueOf(z10);
            CheckBoxPreference checkBoxPreference = CheckBoxPreference.this;
            if (checkBoxPreference.m13241a(boolValueOf)) {
                checkBoxPreference.m13259H(z10);
            } else {
                compoundButton.setChecked(!z10);
            }
        }
    }

    public CheckBoxPreference(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0);
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: C */
    public final void mo13222C(View view) {
        super.mo13222C(view);
        if (((AccessibilityManager) this.f33421a.getSystemService("accessibility")).isEnabled()) {
            m13223J(view.findViewById(R.id.checkbox));
            m13260I(view.findViewById(R.id.summary));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: J */
    public final void m13223J(View view) {
        boolean z10 = view instanceof CompoundButton;
        if (z10) {
            ((CompoundButton) view).setOnCheckedChangeListener(null);
        }
        if (view instanceof Checkable) {
            ((Checkable) view).setChecked(this.f33484p0);
        }
        if (z10) {
            ((CompoundButton) view).setOnCheckedChangeListener(this.f33384u0);
        }
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: v */
    public void mo9847v(C7415h c7415h) {
        super.mo9847v(c7415h);
        m13223J(c7415h.m9857s(R.id.checkbox));
        m13260I(c7415h.m9857s(R.id.summary));
    }

    public CheckBoxPreference(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.f33384u0 = new C9348a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C7416i.f25108b, i10, i11);
        String string = typedArrayObtainStyledAttributes.getString(5);
        this.f33485q0 = string == null ? typedArrayObtainStyledAttributes.getString(0) : string;
        if (this.f33484p0) {
            mo13226r();
        }
        String string2 = typedArrayObtainStyledAttributes.getString(4);
        this.f33486r0 = string2 == null ? typedArrayObtainStyledAttributes.getString(1) : string2;
        if (!this.f33484p0) {
            mo13226r();
        }
        this.f33488t0 = typedArrayObtainStyledAttributes.getBoolean(3, typedArrayObtainStyledAttributes.getBoolean(2, false));
        typedArrayObtainStyledAttributes.recycle();
    }

    public CheckBoxPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C20567i.m27117a(context, com.apple.android.music.R.attr.checkBoxPreferenceStyle, R.attr.checkBoxPreferenceStyle));
    }

    public CheckBoxPreference(Context context) {
        this(context, null);
    }
}
