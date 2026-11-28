package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.AbsSavedState;
import com.apple.android.music.R;
import p462W4.C7416i;
import p758m2.C20567i;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class ListPreference extends DialogPreference {

    /* JADX INFO: renamed from: v0 */
    public final CharSequence[] f33399v0;

    /* JADX INFO: renamed from: w0 */
    public final CharSequence[] f33400w0;

    /* JADX INFO: renamed from: x0 */
    public String f33401x0;

    /* JADX INFO: renamed from: y0 */
    public final String f33402y0;

    /* JADX INFO: renamed from: z0 */
    public boolean f33403z0;

    /* JADX INFO: renamed from: androidx.preference.ListPreference$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C9354b implements Preference.InterfaceC9361f<ListPreference> {

        /* JADX INFO: renamed from: a */
        public static C9354b f33405a;

        @Override // androidx.preference.Preference.InterfaceC9361f
        /* JADX INFO: renamed from: a */
        public final CharSequence mo13233a(Preference preference) {
            CharSequence[] charSequenceArr;
            CharSequence[] charSequenceArr2;
            ListPreference listPreference = (ListPreference) preference;
            int iM13234H = listPreference.m13234H(listPreference.f33401x0);
            if (TextUtils.isEmpty((iM13234H < 0 || (charSequenceArr2 = listPreference.f33399v0) == null) ? null : charSequenceArr2[iM13234H])) {
                return listPreference.f33421a.getString(R.string.not_set);
            }
            int iM13234H2 = listPreference.m13234H(listPreference.f33401x0);
            if (iM13234H2 < 0 || (charSequenceArr = listPreference.f33399v0) == null) {
                return null;
            }
            return charSequenceArr[iM13234H2];
        }
    }

    public ListPreference(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C7416i.f25111e, i10, i11);
        CharSequence[] textArray = typedArrayObtainStyledAttributes.getTextArray(2);
        this.f33399v0 = textArray == null ? typedArrayObtainStyledAttributes.getTextArray(0) : textArray;
        CharSequence[] textArray2 = typedArrayObtainStyledAttributes.getTextArray(3);
        this.f33400w0 = textArray2 == null ? typedArrayObtainStyledAttributes.getTextArray(1) : textArray2;
        if (typedArrayObtainStyledAttributes.getBoolean(4, typedArrayObtainStyledAttributes.getBoolean(4, false))) {
            if (C9354b.f33405a == null) {
                C9354b.f33405a = new C9354b();
            }
            this.f33445n0 = C9354b.f33405a;
            mo13226r();
        }
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, C7416i.f25113g, i10, i11);
        String string = typedArrayObtainStyledAttributes2.getString(33);
        this.f33402y0 = string == null ? typedArrayObtainStyledAttributes2.getString(7) : string;
        typedArrayObtainStyledAttributes2.recycle();
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: A */
    public final Parcelable mo13227A() {
        super.mo13227A();
        AbsSavedState absSavedState = AbsSavedState.EMPTY_STATE;
        if (this.f33414T) {
            return absSavedState;
        }
        C9353a c9353a = new C9353a();
        c9353a.f33404a = this.f33401x0;
        return c9353a;
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: B */
    public final void mo13228B(Object obj) {
        m13235I(m13244o((String) obj));
    }

    /* JADX INFO: renamed from: H */
    public final int m13234H(String str) {
        CharSequence[] charSequenceArr;
        if (str == null || (charSequenceArr = this.f33400w0) == null) {
            return -1;
        }
        for (int length = charSequenceArr.length - 1; length >= 0; length--) {
            if (TextUtils.equals(charSequenceArr[length].toString(), str)) {
                return length;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: I */
    public void m13235I(String str) {
        boolean zEquals = TextUtils.equals(this.f33401x0, str);
        if (zEquals && this.f33403z0) {
            return;
        }
        this.f33401x0 = str;
        this.f33403z0 = true;
        m13239D(str);
        if (zEquals) {
            return;
        }
        mo13226r();
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: p */
    public final CharSequence mo13236p() {
        CharSequence[] charSequenceArr;
        Preference.InterfaceC9361f interfaceC9361f = this.f33445n0;
        if (interfaceC9361f != null) {
            return interfaceC9361f.mo13233a(this);
        }
        int iM13234H = m13234H(this.f33401x0);
        CharSequence charSequence = (iM13234H < 0 || (charSequenceArr = this.f33399v0) == null) ? null : charSequenceArr[iM13234H];
        CharSequence charSequenceMo13236p = super.mo13236p();
        String str = this.f33402y0;
        if (str != null) {
            if (charSequence == null) {
                charSequence = "";
            }
            String str2 = String.format(str, charSequence);
            if (!TextUtils.equals(str2, charSequenceMo13236p)) {
                return str2;
            }
        }
        return charSequenceMo13236p;
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: y */
    public final Object mo13231y(TypedArray typedArray, int i10) {
        return typedArray.getString(i10);
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: z */
    public final void mo13232z(Parcelable parcelable) {
        if (!parcelable.getClass().equals(C9353a.class)) {
            super.mo13232z(parcelable);
            return;
        }
        C9353a c9353a = (C9353a) parcelable;
        super.mo13232z(c9353a.getSuperState());
        m13235I(c9353a.f33404a);
    }

    /* JADX INFO: renamed from: androidx.preference.ListPreference$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class C9353a extends Preference.C9357b {
        public static final Parcelable.Creator<C9353a> CREATOR = new a();

        /* JADX INFO: renamed from: a */
        public String f33404a;

        /* JADX INFO: renamed from: androidx.preference.ListPreference$a$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a implements Parcelable.Creator<C9353a> {
            @Override // android.os.Parcelable.Creator
            public final C9353a createFromParcel(Parcel parcel) {
                return new C9353a(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final C9353a[] newArray(int i10) {
                return new C9353a[i10];
            }
        }

        public C9353a(Parcel parcel) {
            super(parcel);
            this.f33404a = parcel.readString();
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeString(this.f33404a);
        }

        public C9353a() {
            super(AbsSavedState.EMPTY_STATE);
        }
    }

    public ListPreference(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0);
    }

    public ListPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C20567i.m27117a(context, R.attr.dialogPreferenceStyle, android.R.attr.dialogPreferenceStyle));
    }

    public ListPreference(Context context) {
        this(context, null);
    }
}
