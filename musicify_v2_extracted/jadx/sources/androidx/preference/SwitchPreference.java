package androidx.preference;

import W4.h;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.widget.Checkable;
import android.widget.CompoundButton;
import android.widget.Switch;
import com.apple.android.music.R;
import p253m2.i;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class SwitchPreference extends TwoStatePreference {

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public final a f32975u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public final String f32976v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public final String f32977w0;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements CompoundButton.OnCheckedChangeListener {
        public a() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
            Boolean boolValueOf = Boolean.valueOf(z10);
            SwitchPreference switchPreference = SwitchPreference.this;
            if (switchPreference.a(boolValueOf)) {
                switchPreference.H(z10);
            } else {
                compoundButton.setChecked(!z10);
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SwitchPreference(Context context, AttributeSet attributeSet) {
        int iA = i.a(context, R.attr.switchPreferenceStyle, android.R.attr.switchPreferenceStyle);
        super(context, attributeSet, iA, 0);
        this.f32975u0 = new a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, W4.i.l, iA, 0);
        String string = typedArrayObtainStyledAttributes.getString(7);
        this.f32984q0 = string == null ? typedArrayObtainStyledAttributes.getString(0) : string;
        if (this.f32983p0) {
            r();
        }
        String string2 = typedArrayObtainStyledAttributes.getString(6);
        this.f32985r0 = string2 == null ? typedArrayObtainStyledAttributes.getString(1) : string2;
        if (!this.f32983p0) {
            r();
        }
        String string3 = typedArrayObtainStyledAttributes.getString(9);
        this.f32976v0 = string3 == null ? typedArrayObtainStyledAttributes.getString(3) : string3;
        r();
        String string4 = typedArrayObtainStyledAttributes.getString(8);
        this.f32977w0 = string4 == null ? typedArrayObtainStyledAttributes.getString(4) : string4;
        r();
        this.f32987t0 = typedArrayObtainStyledAttributes.getBoolean(5, typedArrayObtainStyledAttributes.getBoolean(2, false));
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.preference.Preference
    public final void C(View view) {
        super.C(view);
        if (((AccessibilityManager) this.f32921a.getSystemService("accessibility")).isEnabled()) {
            J(view.findViewById(android.R.id.switch_widget));
            I(view.findViewById(android.R.id.summary));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void J(View view) {
        boolean z10 = view instanceof Switch;
        if (z10) {
            ((Switch) view).setOnCheckedChangeListener(null);
        }
        if (view instanceof Checkable) {
            ((Checkable) view).setChecked(this.f32983p0);
        }
        if (z10) {
            Switch r10 = (Switch) view;
            r10.setTextOn(this.f32976v0);
            r10.setTextOff(this.f32977w0);
            r10.setOnCheckedChangeListener(this.f32975u0);
        }
    }

    @Override // androidx.preference.Preference
    public final void v(h hVar) {
        super.v(hVar);
        J(hVar.s(android.R.id.switch_widget));
        I(hVar.s(android.R.id.summary));
    }
}
