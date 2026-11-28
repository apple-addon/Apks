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
public class EditTextPreference extends DialogPreference {

    /* JADX INFO: renamed from: v0 */
    public String f33396v0;

    /* JADX INFO: renamed from: androidx.preference.EditTextPreference$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C9352b implements Preference.InterfaceC9361f<EditTextPreference> {

        /* JADX INFO: renamed from: a */
        public static C9352b f33398a;

        @Override // androidx.preference.Preference.InterfaceC9361f
        /* JADX INFO: renamed from: a */
        public final CharSequence mo13233a(Preference preference) {
            EditTextPreference editTextPreference = (EditTextPreference) preference;
            return TextUtils.isEmpty(editTextPreference.f33396v0) ? editTextPreference.f33421a.getString(R.string.not_set) : editTextPreference.f33396v0;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public EditTextPreference(Context context, AttributeSet attributeSet) {
        int iM27117a = C20567i.m27117a(context, R.attr.editTextPreferenceStyle, android.R.attr.editTextPreferenceStyle);
        super(context, attributeSet, iM27117a, 0);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C7416i.f25110d, iM27117a, 0);
        if (typedArrayObtainStyledAttributes.getBoolean(0, typedArrayObtainStyledAttributes.getBoolean(0, false))) {
            if (C9352b.f33398a == null) {
                C9352b.f33398a = new C9352b();
            }
            this.f33445n0 = C9352b.f33398a;
            mo13226r();
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: A */
    public final Parcelable mo13227A() {
        super.mo13227A();
        AbsSavedState absSavedState = AbsSavedState.EMPTY_STATE;
        if (this.f33414T) {
            return absSavedState;
        }
        C9351a c9351a = new C9351a();
        c9351a.f33397a = this.f33396v0;
        return c9351a;
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: B */
    public final void mo13228B(Object obj) {
        m13230H(m13244o((String) obj));
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: F */
    public final boolean mo13229F() {
        return TextUtils.isEmpty(this.f33396v0) || super.mo13229F();
    }

    /* JADX INFO: renamed from: H */
    public final void m13230H(String str) {
        boolean zMo13229F = mo13229F();
        this.f33396v0 = str;
        m13239D(str);
        boolean zMo13229F2 = mo13229F();
        if (zMo13229F2 != zMo13229F) {
            mo13246s(zMo13229F2);
        }
        mo13226r();
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: y */
    public final Object mo13231y(TypedArray typedArray, int i10) {
        return typedArray.getString(i10);
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: z */
    public final void mo13232z(Parcelable parcelable) {
        if (!parcelable.getClass().equals(C9351a.class)) {
            super.mo13232z(parcelable);
            return;
        }
        C9351a c9351a = (C9351a) parcelable;
        super.mo13232z(c9351a.getSuperState());
        m13230H(c9351a.f33397a);
    }

    /* JADX INFO: renamed from: androidx.preference.EditTextPreference$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class C9351a extends Preference.C9357b {
        public static final Parcelable.Creator<C9351a> CREATOR = new a();

        /* JADX INFO: renamed from: a */
        public String f33397a;

        /* JADX INFO: renamed from: androidx.preference.EditTextPreference$a$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a implements Parcelable.Creator<C9351a> {
            @Override // android.os.Parcelable.Creator
            public final C9351a createFromParcel(Parcel parcel) {
                return new C9351a(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final C9351a[] newArray(int i10) {
                return new C9351a[i10];
            }
        }

        public C9351a(Parcel parcel) {
            super(parcel);
            this.f33397a = parcel.readString();
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeString(this.f33397a);
        }

        public C9351a() {
            super(AbsSavedState.EMPTY_STATE);
        }
    }
}
