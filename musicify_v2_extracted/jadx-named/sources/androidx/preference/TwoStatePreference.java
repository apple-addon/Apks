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

    /* JADX INFO: renamed from: p0 */
    public boolean f33484p0;

    /* JADX INFO: renamed from: q0 */
    public String f33485q0;

    /* JADX INFO: renamed from: r0 */
    public String f33486r0;

    /* JADX INFO: renamed from: s0 */
    public boolean f33487s0;

    /* JADX INFO: renamed from: t0 */
    public boolean f33488t0;

    public TwoStatePreference(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: A */
    public final Parcelable mo13227A() {
        super.mo13227A();
        AbsSavedState absSavedState = AbsSavedState.EMPTY_STATE;
        if (this.f33414T) {
            return absSavedState;
        }
        C9368a c9368a = new C9368a();
        c9368a.f33489a = this.f33484p0;
        return c9368a;
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: B */
    public final void mo13228B(Object obj) {
        if (obj == null) {
            obj = Boolean.FALSE;
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        if (m13240G()) {
            zBooleanValue = this.f33423b.m9855c().getBoolean(this.f33447x, zBooleanValue);
        }
        m13259H(zBooleanValue);
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: F */
    public final boolean mo13229F() {
        boolean z10;
        if (this.f33488t0) {
            z10 = this.f33484p0;
        } else {
            z10 = !this.f33484p0;
        }
        return z10 || super.mo13229F();
    }

    /* JADX INFO: renamed from: H */
    public final void m13259H(boolean z10) {
        boolean z11 = this.f33484p0 != z10;
        if (z11 || !this.f33487s0) {
            this.f33484p0 = z10;
            this.f33487s0 = true;
            if (m13240G()) {
                boolean z12 = !z10;
                if (m13240G()) {
                    z12 = this.f33423b.m9855c().getBoolean(this.f33447x, z12);
                }
                if (z10 != z12) {
                    SharedPreferences.Editor editorM9854b = this.f33423b.m9854b();
                    editorM9854b.putBoolean(this.f33447x, z10);
                    if (!this.f33423b.f25092e) {
                        editorM9854b.apply();
                    }
                }
            }
            if (z11) {
                mo13246s(mo13229F());
                mo13226r();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0030  */
    /* JADX WARN: Code duplicated, block: B:20:0x003a  */
    /* JADX WARN: Code duplicated, block: B:23:0x0041  */
    /* JADX WARN: Code duplicated, block: B:26:0x0049  */
    /* JADX WARN: Code duplicated, block: B:28:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: I */
    public final void m13260I(View view) {
        boolean z10;
        int i10;
        CharSequence charSequenceMo13236p;
        if (view instanceof TextView) {
            TextView textView = (TextView) view;
            if (!this.f33484p0 || TextUtils.isEmpty(this.f33485q0)) {
                if (this.f33484p0 || TextUtils.isEmpty(this.f33486r0)) {
                    z10 = true;
                } else {
                    textView.setText(this.f33486r0);
                }
                if (z10) {
                    charSequenceMo13236p = mo13236p();
                    if (!TextUtils.isEmpty(charSequenceMo13236p)) {
                        textView.setText(charSequenceMo13236p);
                        z10 = false;
                    }
                }
                i10 = z10 ? 8 : 0;
                if (i10 != textView.getVisibility()) {
                    textView.setVisibility(i10);
                }
            }
            textView.setText(this.f33485q0);
            z10 = false;
            if (z10) {
                charSequenceMo13236p = mo13236p();
                if (!TextUtils.isEmpty(charSequenceMo13236p)) {
                    textView.setText(charSequenceMo13236p);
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
    /* JADX INFO: renamed from: w */
    public final void mo13224w() {
        boolean z10 = !this.f33484p0;
        if (m13241a(Boolean.valueOf(z10))) {
            m13259H(z10);
        }
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: y */
    public final Object mo13231y(TypedArray typedArray, int i10) {
        return Boolean.valueOf(typedArray.getBoolean(i10, false));
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: z */
    public final void mo13232z(Parcelable parcelable) {
        if (!parcelable.getClass().equals(C9368a.class)) {
            super.mo13232z(parcelable);
            return;
        }
        C9368a c9368a = (C9368a) parcelable;
        super.mo13232z(c9368a.getSuperState());
        m13259H(c9368a.f33489a);
    }

    /* JADX INFO: renamed from: androidx.preference.TwoStatePreference$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class C9368a extends Preference.C9357b {
        public static final Parcelable.Creator<C9368a> CREATOR = new a();

        /* JADX INFO: renamed from: a */
        public boolean f33489a;

        /* JADX INFO: renamed from: androidx.preference.TwoStatePreference$a$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a implements Parcelable.Creator<C9368a> {
            @Override // android.os.Parcelable.Creator
            public final C9368a createFromParcel(Parcel parcel) {
                return new C9368a(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final C9368a[] newArray(int i10) {
                return new C9368a[i10];
            }
        }

        public C9368a(Parcel parcel) {
            super(parcel);
            this.f33489a = parcel.readInt() == 1;
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f33489a ? 1 : 0);
        }

        public C9368a() {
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
