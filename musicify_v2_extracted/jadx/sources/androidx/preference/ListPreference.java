package androidx.preference;

import W4.i;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.AbsSavedState;
import com.apple.android.music.R;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class ListPreference extends DialogPreference {

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public final CharSequence[] f32899v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public final CharSequence[] f32900w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public String f32901x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public final String f32902y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public boolean f32903z0;

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements Preference.f<ListPreference> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static b f32905a;

        @Override // androidx.preference.Preference.f
        public final CharSequence a(Preference preference) {
            CharSequence[] charSequenceArr;
            CharSequence[] charSequenceArr2;
            ListPreference listPreference = (ListPreference) preference;
            int iH = listPreference.H(listPreference.f32901x0);
            if (TextUtils.isEmpty((iH < 0 || (charSequenceArr2 = listPreference.f32899v0) == null) ? null : charSequenceArr2[iH])) {
                return listPreference.f32921a.getString(R.string.not_set);
            }
            int iH2 = listPreference.H(listPreference.f32901x0);
            if (iH2 < 0 || (charSequenceArr = listPreference.f32899v0) == null) {
                return null;
            }
            return charSequenceArr[iH2];
        }
    }

    public ListPreference(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, i.f24782e, i10, i11);
        CharSequence[] textArray = typedArrayObtainStyledAttributes.getTextArray(2);
        this.f32899v0 = textArray == null ? typedArrayObtainStyledAttributes.getTextArray(0) : textArray;
        CharSequence[] textArray2 = typedArrayObtainStyledAttributes.getTextArray(3);
        this.f32900w0 = textArray2 == null ? typedArrayObtainStyledAttributes.getTextArray(1) : textArray2;
        if (typedArrayObtainStyledAttributes.getBoolean(4, typedArrayObtainStyledAttributes.getBoolean(4, false))) {
            if (b.f32905a == null) {
                b.f32905a = new b();
            }
            this.f32944n0 = b.f32905a;
            r();
        }
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, i.f24784g, i10, i11);
        String string = typedArrayObtainStyledAttributes2.getString(33);
        this.f32902y0 = string == null ? typedArrayObtainStyledAttributes2.getString(7) : string;
        typedArrayObtainStyledAttributes2.recycle();
    }

    @Override // androidx.preference.Preference
    public final Parcelable A() {
        super.A();
        AbsSavedState absSavedState = AbsSavedState.EMPTY_STATE;
        if (this.f32914T) {
            return absSavedState;
        }
        a aVar = new a();
        aVar.f32904a = this.f32901x0;
        return aVar;
    }

    @Override // androidx.preference.Preference
    public final void B(Object obj) {
        I(o((String) obj));
    }

    public final int H(String str) {
        CharSequence[] charSequenceArr;
        if (str == null || (charSequenceArr = this.f32900w0) == null) {
            return -1;
        }
        for (int length = charSequenceArr.length - 1; length >= 0; length--) {
            if (TextUtils.equals(charSequenceArr[length].toString(), str)) {
                return length;
            }
        }
        return -1;
    }

    public void I(String str) {
        boolean zEquals = TextUtils.equals(this.f32901x0, str);
        if (zEquals && this.f32903z0) {
            return;
        }
        this.f32901x0 = str;
        this.f32903z0 = true;
        D(str);
        if (zEquals) {
            return;
        }
        r();
    }

    @Override // androidx.preference.Preference
    public final CharSequence p() {
        CharSequence[] charSequenceArr;
        Preference.f fVar = this.f32944n0;
        if (fVar != null) {
            return fVar.a(this);
        }
        int iH = H(this.f32901x0);
        CharSequence charSequence = (iH < 0 || (charSequenceArr = this.f32899v0) == null) ? null : charSequenceArr[iH];
        CharSequence charSequenceP = super.p();
        String str = this.f32902y0;
        if (str != null) {
            if (charSequence == null) {
                charSequence = "";
            }
            String str2 = String.format(str, charSequence);
            if (!TextUtils.equals(str2, charSequenceP)) {
                return str2;
            }
        }
        return charSequenceP;
    }

    @Override // androidx.preference.Preference
    public final Object y(TypedArray typedArray, int i10) {
        return typedArray.getString(i10);
    }

    @Override // androidx.preference.Preference
    public final void z(Parcelable parcelable) {
        if (!parcelable.getClass().equals(a.class)) {
            super.z(parcelable);
            return;
        }
        a aVar = (a) parcelable;
        super.z(aVar.getSuperState());
        I(aVar.f32904a);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends Preference.b {
        public static final Parcelable.Creator<a> CREATOR = new C0390a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f32904a;

        /* JADX INFO: renamed from: androidx.preference.ListPreference$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public class C0390a implements Parcelable.Creator<a> {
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
            this.f32904a = parcel.readString();
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeString(this.f32904a);
        }

        public a() {
            super(AbsSavedState.EMPTY_STATE);
        }
    }

    public ListPreference(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0);
    }

    public ListPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, p253m2.i.a(context, R.attr.dialogPreferenceStyle, android.R.attr.dialogPreferenceStyle));
    }

    public ListPreference(Context context) {
        this(context, null);
    }
}
