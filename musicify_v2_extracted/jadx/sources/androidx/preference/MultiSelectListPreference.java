package androidx.preference;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.AbsSavedState;
import com.apple.android.music.R;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import p253m2.i;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class MultiSelectListPreference extends DialogPreference {

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public final CharSequence[] f32906v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public final CharSequence[] f32907w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public final HashSet f32908x0;

    /* JADX WARN: Illegal instructions before constructor call */
    public MultiSelectListPreference(Context context, AttributeSet attributeSet) {
        int iA = i.a(context, R.attr.dialogPreferenceStyle, android.R.attr.dialogPreferenceStyle);
        super(context, attributeSet, iA, 0);
        this.f32908x0 = new HashSet();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, W4.i.f24783f, iA, 0);
        CharSequence[] textArray = typedArrayObtainStyledAttributes.getTextArray(2);
        this.f32906v0 = textArray == null ? typedArrayObtainStyledAttributes.getTextArray(0) : textArray;
        CharSequence[] textArray2 = typedArrayObtainStyledAttributes.getTextArray(3);
        this.f32907w0 = textArray2 == null ? typedArrayObtainStyledAttributes.getTextArray(1) : textArray2;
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
        aVar.f32909a = this.f32908x0;
        return aVar;
    }

    @Override // androidx.preference.Preference
    public final void B(Object obj) {
        Set<String> stringSet = (Set) obj;
        if (G()) {
            stringSet = this.f32923b.c().getStringSet(this.f32946x, stringSet);
        }
        H(stringSet);
    }

    public final void H(Set<String> set) {
        HashSet hashSet = this.f32908x0;
        hashSet.clear();
        hashSet.addAll(set);
        if (G()) {
            if (!set.equals(G() ? this.f32923b.c().getStringSet(this.f32946x, null) : null)) {
                SharedPreferences.Editor editorB = this.f32923b.b();
                editorB.putStringSet(this.f32946x, set);
                if (!this.f32923b.f24764e) {
                    editorB.apply();
                }
            }
        }
        r();
    }

    @Override // androidx.preference.Preference
    public final Object y(TypedArray typedArray, int i10) {
        CharSequence[] textArray = typedArray.getTextArray(i10);
        HashSet hashSet = new HashSet();
        for (CharSequence charSequence : textArray) {
            hashSet.add(charSequence.toString());
        }
        return hashSet;
    }

    @Override // androidx.preference.Preference
    public final void z(Parcelable parcelable) {
        if (!parcelable.getClass().equals(a.class)) {
            super.z(parcelable);
            return;
        }
        a aVar = (a) parcelable;
        super.z(aVar.getSuperState());
        H(aVar.f32909a);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends Preference.b {
        public static final Parcelable.Creator<a> CREATOR = new C0391a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public HashSet f32909a;

        /* JADX INFO: renamed from: androidx.preference.MultiSelectListPreference$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public class C0391a implements Parcelable.Creator<a> {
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
            int i10 = parcel.readInt();
            this.f32909a = new HashSet();
            String[] strArr = new String[i10];
            parcel.readStringArray(strArr);
            Collections.addAll(this.f32909a, strArr);
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f32909a.size());
            HashSet hashSet = this.f32909a;
            parcel.writeStringArray((String[]) hashSet.toArray(new String[hashSet.size()]));
        }

        public a() {
            super(AbsSavedState.EMPTY_STATE);
        }
    }
}
