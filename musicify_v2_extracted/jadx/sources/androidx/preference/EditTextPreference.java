package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.AbsSavedState;
import com.apple.android.music.R;
import p253m2.i;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class EditTextPreference extends DialogPreference {

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public String f32896v0;

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements Preference.f<EditTextPreference> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static b f32898a;

        @Override // androidx.preference.Preference.f
        public final CharSequence a(Preference preference) {
            EditTextPreference editTextPreference = (EditTextPreference) preference;
            return TextUtils.isEmpty(editTextPreference.f32896v0) ? editTextPreference.f32921a.getString(R.string.not_set) : editTextPreference.f32896v0;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public EditTextPreference(Context context, AttributeSet attributeSet) {
        int iA = i.a(context, R.attr.editTextPreferenceStyle, android.R.attr.editTextPreferenceStyle);
        super(context, attributeSet, iA, 0);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, W4.i.f24781d, iA, 0);
        if (typedArrayObtainStyledAttributes.getBoolean(0, typedArrayObtainStyledAttributes.getBoolean(0, false))) {
            if (b.f32898a == null) {
                b.f32898a = new b();
            }
            this.f32944n0 = b.f32898a;
            r();
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.preference.Preference
    public final Parcelable A() {
        super.A();
        AbsSavedState absSavedState = AbsSavedState.EMPTY_STATE;
        if (this.f32914T) {
            return absSavedState;
        }
        a aVar = new a();
        aVar.f32897a = this.f32896v0;
        return aVar;
    }

    @Override // androidx.preference.Preference
    public final void B(Object obj) {
        H(o((String) obj));
    }

    @Override // androidx.preference.Preference
    public final boolean F() {
        return TextUtils.isEmpty(this.f32896v0) || super.F();
    }

    public final void H(String str) {
        boolean zF = F();
        this.f32896v0 = str;
        D(str);
        boolean zF2 = F();
        if (zF2 != zF) {
            s(zF2);
        }
        r();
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
        H(aVar.f32897a);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends Preference.b {
        public static final Parcelable.Creator<a> CREATOR = new C0389a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f32897a;

        /* JADX INFO: renamed from: androidx.preference.EditTextPreference$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public class C0389a implements Parcelable.Creator<a> {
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
            this.f32897a = parcel.readString();
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeString(this.f32897a);
        }

        public a() {
            super(AbsSavedState.EMPTY_STATE);
        }
    }
}
