package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.widget.Checkable;
import android.widget.CompoundButton;
import android.widget.Switch;
import com.apple.android.music.R;
import p462W4.C7415h;
import p462W4.C7416i;
import p758m2.C20567i;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class SwitchPreference extends TwoStatePreference {

    /* JADX INFO: renamed from: u0 */
    public final C9366a f33476u0;

    /* JADX INFO: renamed from: v0 */
    public final String f33477v0;

    /* JADX INFO: renamed from: w0 */
    public final String f33478w0;

    /* JADX INFO: renamed from: androidx.preference.SwitchPreference$a */
    /* JADX INFO: compiled from: MusicApp */
    public class C9366a implements CompoundButton.OnCheckedChangeListener {
        public C9366a() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
            Boolean boolValueOf = Boolean.valueOf(z10);
            SwitchPreference switchPreference = SwitchPreference.this;
            if (switchPreference.m13241a(boolValueOf)) {
                switchPreference.m13259H(z10);
            } else {
                compoundButton.setChecked(!z10);
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SwitchPreference(Context context, AttributeSet attributeSet) {
        int iM27117a = C20567i.m27117a(context, R.attr.switchPreferenceStyle, android.R.attr.switchPreferenceStyle);
        super(context, attributeSet, iM27117a, 0);
        this.f33476u0 = new C9366a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C7416i.f25118l, iM27117a, 0);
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
        this.f33477v0 = string3 == null ? typedArrayObtainStyledAttributes.getString(3) : string3;
        mo13226r();
        String string4 = typedArrayObtainStyledAttributes.getString(8);
        this.f33478w0 = string4 == null ? typedArrayObtainStyledAttributes.getString(4) : string4;
        mo13226r();
        this.f33488t0 = typedArrayObtainStyledAttributes.getBoolean(5, typedArrayObtainStyledAttributes.getBoolean(2, false));
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: C */
    public final void mo13222C(View view) {
        super.mo13222C(view);
        if (((AccessibilityManager) this.f33421a.getSystemService("accessibility")).isEnabled()) {
            m13257J(view.findViewById(android.R.id.switch_widget));
            m13260I(view.findViewById(android.R.id.summary));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: J */
    public final void m13257J(View view) {
        boolean z10 = view instanceof Switch;
        if (z10) {
            ((Switch) view).setOnCheckedChangeListener(null);
        }
        if (view instanceof Checkable) {
            ((Checkable) view).setChecked(this.f33484p0);
        }
        if (z10) {
            Switch r10 = (Switch) view;
            r10.setTextOn(this.f33477v0);
            r10.setTextOff(this.f33478w0);
            r10.setOnCheckedChangeListener(this.f33476u0);
        }
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: v */
    public final void mo9847v(C7415h c7415h) {
        super.mo9847v(c7415h);
        m13257J(c7415h.m9857s(android.R.id.switch_widget));
        m13260I(c7415h.m9857s(android.R.id.summary));
    }
}
