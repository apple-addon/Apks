package androidx.preference;

import W4.h;
import W4.i;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.widget.Checkable;
import android.widget.CompoundButton;
import androidx.appcompat.widget.SwitchCompat;
import com.apple.android.music.R;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class SwitchPreferenceCompat extends TwoStatePreference {

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public final a f32979u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public final String f32980v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public final String f32981w0;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements CompoundButton.OnCheckedChangeListener {
        public a() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
            Boolean boolValueOf = Boolean.valueOf(z10);
            SwitchPreferenceCompat switchPreferenceCompat = SwitchPreferenceCompat.this;
            if (switchPreferenceCompat.a(boolValueOf)) {
                switchPreferenceCompat.H(z10);
            } else {
                compoundButton.setChecked(!z10);
            }
        }
    }

    public SwitchPreferenceCompat(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.switchPreferenceCompatStyle, 0);
        this.f32979u0 = new a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, i.f24789m, R.attr.switchPreferenceCompatStyle, 0);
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
        this.f32980v0 = string3 == null ? typedArrayObtainStyledAttributes.getString(3) : string3;
        r();
        String string4 = typedArrayObtainStyledAttributes.getString(8);
        this.f32981w0 = string4 == null ? typedArrayObtainStyledAttributes.getString(4) : string4;
        r();
        this.f32987t0 = typedArrayObtainStyledAttributes.getBoolean(5, typedArrayObtainStyledAttributes.getBoolean(2, false));
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.preference.Preference
    public final void C(View view) {
        super.C(view);
        if (((AccessibilityManager) this.f32921a.getSystemService("accessibility")).isEnabled()) {
            J(view.findViewById(R.id.switchWidget));
            I(view.findViewById(android.R.id.summary));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void J(View view) {
        boolean z10 = view instanceof SwitchCompat;
        if (z10) {
            ((SwitchCompat) view).setOnCheckedChangeListener(null);
        }
        if (view instanceof Checkable) {
            ((Checkable) view).setChecked(this.f32983p0);
        }
        if (z10) {
            SwitchCompat switchCompat = (SwitchCompat) view;
            switchCompat.setTextOn(this.f32980v0);
            switchCompat.setTextOff(this.f32981w0);
            switchCompat.setOnCheckedChangeListener(this.f32979u0);
        }
    }

    @Override // androidx.preference.Preference
    public final void v(h hVar) {
        super.v(hVar);
        J(hVar.s(R.id.switchWidget));
        I(hVar.s(android.R.id.summary));
    }
}
