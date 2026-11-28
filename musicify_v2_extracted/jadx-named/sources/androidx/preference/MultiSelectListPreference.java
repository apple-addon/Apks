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
import p462W4.C7416i;
import p758m2.C20567i;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class MultiSelectListPreference extends DialogPreference {

    /* JADX INFO: renamed from: v0 */
    public final CharSequence[] f33406v0;

    /* JADX INFO: renamed from: w0 */
    public final CharSequence[] f33407w0;

    /* JADX INFO: renamed from: x0 */
    public final HashSet f33408x0;

    /* JADX WARN: Illegal instructions before constructor call */
    public MultiSelectListPreference(Context context, AttributeSet attributeSet) {
        int iM27117a = C20567i.m27117a(context, R.attr.dialogPreferenceStyle, android.R.attr.dialogPreferenceStyle);
        super(context, attributeSet, iM27117a, 0);
        this.f33408x0 = new HashSet();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C7416i.f25112f, iM27117a, 0);
        CharSequence[] textArray = typedArrayObtainStyledAttributes.getTextArray(2);
        this.f33406v0 = textArray == null ? typedArrayObtainStyledAttributes.getTextArray(0) : textArray;
        CharSequence[] textArray2 = typedArrayObtainStyledAttributes.getTextArray(3);
        this.f33407w0 = textArray2 == null ? typedArrayObtainStyledAttributes.getTextArray(1) : textArray2;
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
        C9355a c9355a = new C9355a();
        c9355a.f33409a = this.f33408x0;
        return c9355a;
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: B */
    public final void mo13228B(Object obj) {
        Set<String> stringSet = (Set) obj;
        if (m13240G()) {
            stringSet = this.f33423b.m9855c().getStringSet(this.f33447x, stringSet);
        }
        m13237H(stringSet);
    }

    /* JADX INFO: renamed from: H */
    public final void m13237H(Set<String> set) {
        HashSet hashSet = this.f33408x0;
        hashSet.clear();
        hashSet.addAll(set);
        if (m13240G()) {
            if (!set.equals(m13240G() ? this.f33423b.m9855c().getStringSet(this.f33447x, null) : null)) {
                SharedPreferences.Editor editorM9854b = this.f33423b.m9854b();
                editorM9854b.putStringSet(this.f33447x, set);
                if (!this.f33423b.f25092e) {
                    editorM9854b.apply();
                }
            }
        }
        mo13226r();
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: y */
    public final Object mo13231y(TypedArray typedArray, int i10) {
        CharSequence[] textArray = typedArray.getTextArray(i10);
        HashSet hashSet = new HashSet();
        for (CharSequence charSequence : textArray) {
            hashSet.add(charSequence.toString());
        }
        return hashSet;
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: z */
    public final void mo13232z(Parcelable parcelable) {
        if (!parcelable.getClass().equals(C9355a.class)) {
            super.mo13232z(parcelable);
            return;
        }
        C9355a c9355a = (C9355a) parcelable;
        super.mo13232z(c9355a.getSuperState());
        m13237H(c9355a.f33409a);
    }

    /* JADX INFO: renamed from: androidx.preference.MultiSelectListPreference$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class C9355a extends Preference.C9357b {
        public static final Parcelable.Creator<C9355a> CREATOR = new a();

        /* JADX INFO: renamed from: a */
        public HashSet f33409a;

        /* JADX INFO: renamed from: androidx.preference.MultiSelectListPreference$a$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a implements Parcelable.Creator<C9355a> {
            @Override // android.os.Parcelable.Creator
            public final C9355a createFromParcel(Parcel parcel) {
                return new C9355a(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final C9355a[] newArray(int i10) {
                return new C9355a[i10];
            }
        }

        public C9355a(Parcel parcel) {
            super(parcel);
            int i10 = parcel.readInt();
            this.f33409a = new HashSet();
            String[] strArr = new String[i10];
            parcel.readStringArray(strArr);
            Collections.addAll(this.f33409a, strArr);
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f33409a.size());
            HashSet hashSet = this.f33409a;
            parcel.writeStringArray((String[]) hashSet.toArray(new String[hashSet.size()]));
        }

        public C9355a() {
            super(AbsSavedState.EMPTY_STATE);
        }
    }
}
