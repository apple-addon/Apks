package androidx.preference;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.AbsSavedState;
import android.view.View;
import android.widget.TextView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class TwoStatePreference extends Preference {

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public boolean f32983p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public String f32984q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public String f32985r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public boolean f32986s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public boolean f32987t0;

    public TwoStatePreference(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
    }

    @Override // androidx.preference.Preference
    public final Parcelable A() {
        super.A();
        AbsSavedState absSavedState = AbsSavedState.EMPTY_STATE;
        if (this.f32914T) {
            return absSavedState;
        }
        a aVar = new a();
        aVar.f32988a = this.f32983p0;
        return aVar;
    }

    @Override // androidx.preference.Preference
    public final void B(Object obj) {
        if (obj == null) {
            obj = Boolean.FALSE;
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        if (G()) {
            zBooleanValue = this.f32923b.c().getBoolean(this.f32946x, zBooleanValue);
        }
        H(zBooleanValue);
    }

    @Override // androidx.preference.Preference
    public final boolean F() {
        boolean z10;
        if (this.f32987t0) {
            z10 = this.f32983p0;
        } else {
            z10 = !this.f32983p0;
        }
        return z10 || super.F();
    }

    public final void H(boolean z10) {
        boolean z11 = this.f32983p0 != z10;
        if (z11 || !this.f32986s0) {
            this.f32983p0 = z10;
            this.f32986s0 = true;
            if (G()) {
                boolean z12 = !z10;
                if (G()) {
                    z12 = this.f32923b.c().getBoolean(this.f32946x, z12);
                }
                if (z10 != z12) {
                    SharedPreferences.Editor editorB = this.f32923b.b();
                    editorB.putBoolean(this.f32946x, z10);
                    if (!this.f32923b.f24764e) {
                        editorB.apply();
                    }
                }
            }
            if (z11) {
                s(F());
                r();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0030  */
    /* JADX WARN: Code duplicated, block: B:20:0x003a  */
    /* JADX WARN: Code duplicated, block: B:23:0x0041  */
    /* JADX WARN: Code duplicated, block: B:26:0x0049  */
    /* JADX WARN: Code duplicated, block: B:28:? A[RETURN, SYNTHETIC] */
    public final void I(View view) {
        boolean z10;
        int i10;
        CharSequence charSequenceP;
        if (view instanceof TextView) {
            TextView textView = (TextView) view;
            if (!this.f32983p0 || TextUtils.isEmpty(this.f32984q0)) {
                if (this.f32983p0 || TextUtils.isEmpty(this.f32985r0)) {
                    z10 = true;
                } else {
                    textView.setText(this.f32985r0);
                }
                if (z10) {
                    charSequenceP = p();
                    if (!TextUtils.isEmpty(charSequenceP)) {
                        textView.setText(charSequenceP);
                        z10 = false;
                    }
                }
                i10 = z10 ? 8 : 0;
                if (i10 != textView.getVisibility()) {
                    textView.setVisibility(i10);
                }
            }
            textView.setText(this.f32984q0);
            z10 = false;
            if (z10) {
                charSequenceP = p();
                if (!TextUtils.isEmpty(charSequenceP)) {
                    textView.setText(charSequenceP);
                    z10 = false;
                }
            }
            if (z10) {
            }
            if (i10 != textView.getVisibility()) {
                textView.setVisibility(i10);
            }
        }
    }

    @Override // androidx.preference.Preference
    public final void w() {
        boolean z10 = !this.f32983p0;
        if (a(Boolean.valueOf(z10))) {
            H(z10);
        }
    }

    @Override // androidx.preference.Preference
    public final Object y(TypedArray typedArray, int i10) {
        return Boolean.valueOf(typedArray.getBoolean(i10, false));
    }

    @Override // androidx.preference.Preference
    public final void z(Parcelable parcelable) {
        if (!parcelable.getClass().equals(a.class)) {
            super.z(parcelable);
            return;
        }
        a aVar = (a) parcelable;
        super.z(aVar.getSuperState());
        H(aVar.f32988a);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends Preference.b {
        public static final Parcelable.Creator<a> CREATOR = new C0393a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f32988a;

        /* JADX INFO: renamed from: androidx.preference.TwoStatePreference$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public class C0393a implements Parcelable.Creator<a> {
            @Override // android.os.Parcelable.Creator
            public final a createFromParcel(Parcel parcel) {
                return new a(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final a[] newArray(int i10) {
                return new a[i10];
            }
        }

        public a(Parcel parcel) {
            super(parcel);
            this.f32988a = parcel.readInt() == 1;
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f32988a ? 1 : 0);
        }

        public a() {
            super(AbsSavedState.EMPTY_STATE);
        }
    }

    public TwoStatePreference(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0);
    }

    public TwoStatePreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TwoStatePreference(Context context) {
        this(context, null);
    }
}
