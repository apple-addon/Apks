package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.widget.Checkable;
import android.widget.CompoundButton;
import androidx.appcompat.widget.SwitchCompat;
import com.apple.android.music.R;
import p462W4.C7415h;
import p462W4.C7416i;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class SwitchPreferenceCompat extends TwoStatePreference {

    /* JADX INFO: renamed from: u0 */
    public final C9367a f33480u0;

    /* JADX INFO: renamed from: v0 */
    public final String f33481v0;

    /* JADX INFO: renamed from: w0 */
    public final String f33482w0;

    /* JADX INFO: renamed from: androidx.preference.SwitchPreferenceCompat$a */
    /* JADX INFO: compiled from: MusicApp */
    public class C9367a implements CompoundButton.OnCheckedChangeListener {
        public C9367a() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
            Boolean boolValueOf = Boolean.valueOf(z10);
            SwitchPreferenceCompat switchPreferenceCompat = SwitchPreferenceCompat.this;
            if (switchPreferenceCompat.m13241a(boolValueOf)) {
                switchPreferenceCompat.m13259H(z10);
            } else {
                compoundButton.setChecked(!z10);
            }
        }
    }

    public SwitchPreferenceCompat(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.switchPreferenceCompatStyle, 0);
        this.f33480u0 = new C9367a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C7416i.f25119m, R.attr.switchPreferenceCompatStyle, 0);
        String string = typedArrayObtainStyledAttributes.getString(7);
        this.f33485q0 = string == null ? typedArrayObtainStyledAttributes.getString(0) : string;
        if (this.f33484p0) {
            mo13226r();
        }
        String string2 = typedArrayObtainStyledAttributes.getString(6);
        this.f33486r0 = string2 == null ? typedArrayObtainStyledAttributes.getString(1) : string2;
        if (!this.f33484p0) {
            mo13226r();
        }
        String string3 = typedArrayObtainStyledAttributes.getString(9);
        this.f33481v0 = string3 == null ? typedArrayObtainStyledAttributes.getString(3) : string3;
        mo13226r();
        String string4 = typedArrayObtainStyledAttributes.getString(8);
        this.f33482w0 = string4 == null ? typedArrayObtainStyledAttributes.getString(4) : string4;
        mo13226r();
        this.f33488t0 = typedArrayObtainStyledAttributes.getBoolean(5, typedArrayObtainStyledAttributes.getBoolean(2, false));
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: C */
    public final void mo13222C(View view) {
        super.mo13222C(view);
        if (((AccessibilityManager) this.f33421a.getSystemService("accessibility")).isEnabled()) {
            m13258J(view.findViewById(R.id.switchWidget));
            m13260I(view.findViewById(android.R.id.summary));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: J */
    public final void m13258J(View view) {
        boolean z10 = view instanceof SwitchCompat;
        if (z10) {
            ((SwitchCompat) view).setOnCheckedChangeListener(null);
        }
        if (view instanceof Checkable) {
            ((Checkable) view).setChecked(this.f33484p0);
        }
        if (z10) {
            SwitchCompat switchCompat = (SwitchCompat) view;
            switchCompat.setTextOn(this.f33481v0);
            switchCompat.setTextOff(this.f33482w0);
            switchCompat.setOnCheckedChangeListener(this.f33480u0);
        }
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: v */
    public final void mo9847v(C7415h c7415h) {
        super.mo9847v(c7415h);
        m13258J(c7415h.m9857s(R.id.switchWidget));
        m13260I(c7415h.m9857s(android.R.id.summary));
    }
}
