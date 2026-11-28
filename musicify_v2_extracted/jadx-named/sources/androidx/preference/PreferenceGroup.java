package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.AbsSavedState;
import com.google.android.exoplayer2.util.Log;
import java.util.ArrayList;
import p108F.C1202b0;
import p462W4.C7416i;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class PreferenceGroup extends Preference {

    /* JADX INFO: renamed from: p0 */
    public final C1202b0<String, Long> f33451p0;

    /* JADX INFO: renamed from: q0 */
    public final ArrayList f33452q0;

    /* JADX INFO: renamed from: r0 */
    public boolean f33453r0;

    /* JADX INFO: renamed from: s0 */
    public int f33454s0;

    /* JADX INFO: renamed from: t0 */
    public boolean f33455t0;

    /* JADX INFO: renamed from: u0 */
    public int f33456u0;

    public PreferenceGroup(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10, 0);
        this.f33451p0 = new C1202b0<>();
        new Handler(Looper.getMainLooper());
        this.f33453r0 = true;
        this.f33454s0 = 0;
        this.f33455t0 = false;
        this.f33456u0 = Log.LOG_LEVEL_OFF;
        this.f33452q0 = new ArrayList();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C7416i.f25115i, i10, 0);
        this.f33453r0 = typedArrayObtainStyledAttributes.getBoolean(2, typedArrayObtainStyledAttributes.getBoolean(2, true));
        if (typedArrayObtainStyledAttributes.hasValue(1)) {
            int i11 = typedArrayObtainStyledAttributes.getInt(1, typedArrayObtainStyledAttributes.getInt(1, Log.LOG_LEVEL_OFF));
            if (i11 != Integer.MAX_VALUE) {
                TextUtils.isEmpty(this.f33447x);
            }
            this.f33456u0 = i11;
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: A */
    public final Parcelable mo13227A() {
        super.mo13227A();
        AbsSavedState absSavedState = AbsSavedState.EMPTY_STATE;
        return new C9362a(this.f33456u0);
    }

    /* JADX INFO: renamed from: H */
    public final Preference m13252H(String str) {
        Preference preferenceM13252H;
        if (str == null) {
            throw new IllegalArgumentException("Key cannot be null");
        }
        if (TextUtils.equals(this.f33447x, str)) {
            return this;
        }
        int size = this.f33452q0.size();
        for (int i10 = 0; i10 < size; i10++) {
            Preference preferenceM13253I = m13253I(i10);
            if (TextUtils.equals(preferenceM13253I.f33447x, str)) {
                return preferenceM13253I;
            }
            if ((preferenceM13253I instanceof PreferenceGroup) && (preferenceM13252H = ((PreferenceGroup) preferenceM13253I).m13252H(str)) != null) {
                return preferenceM13252H;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: I */
    public final Preference m13253I(int i10) {
        return (Preference) this.f33452q0.get(i10);
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: e */
    public final void mo13242e(Bundle bundle) {
        super.mo13242e(bundle);
        int size = this.f33452q0.size();
        for (int i10 = 0; i10 < size; i10++) {
            m13253I(i10).mo13242e(bundle);
        }
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: g */
    public final void mo13243g(Bundle bundle) {
        super.mo13243g(bundle);
        int size = this.f33452q0.size();
        for (int i10 = 0; i10 < size; i10++) {
            m13253I(i10).mo13243g(bundle);
        }
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: s */
    public final void mo13246s(boolean z10) {
        super.mo13246s(z10);
        int size = this.f33452q0.size();
        for (int i10 = 0; i10 < size; i10++) {
            Preference preferenceM13253I = m13253I(i10);
            if (preferenceM13253I.f33418X == z10) {
                preferenceM13253I.f33418X = !z10;
                preferenceM13253I.mo13246s(preferenceM13253I.mo13229F());
                preferenceM13253I.mo13226r();
            }
        }
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: t */
    public final void mo13247t() {
        super.mo13247t();
        this.f33455t0 = true;
        int size = this.f33452q0.size();
        for (int i10 = 0; i10 < size; i10++) {
            m13253I(i10).mo13247t();
        }
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: x */
    public final void mo13249x() {
        super.mo13249x();
        this.f33455t0 = false;
        int size = this.f33452q0.size();
        for (int i10 = 0; i10 < size; i10++) {
            m13253I(i10).mo13249x();
        }
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: z */
    public final void mo13232z(Parcelable parcelable) {
        if (!parcelable.getClass().equals(C9362a.class)) {
            super.mo13232z(parcelable);
            return;
        }
        C9362a c9362a = (C9362a) parcelable;
        this.f33456u0 = c9362a.f33457a;
        super.mo13232z(c9362a.getSuperState());
    }

    /* JADX INFO: renamed from: androidx.preference.PreferenceGroup$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class C9362a extends Preference.C9357b {
        public static final Parcelable.Creator<C9362a> CREATOR = new a();

        /* JADX INFO: renamed from: a */
        public final int f33457a;

        /* JADX INFO: renamed from: androidx.preference.PreferenceGroup$a$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a implements Parcelable.Creator<C9362a> {
            @Override // android.os.Parcelable.Creator
            public final C9362a createFromParcel(Parcel parcel) {
                return new C9362a(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final C9362a[] newArray(int i10) {
                return new C9362a[i10];
            }
        }

        public C9362a(Parcel parcel) {
            super(parcel);
            this.f33457a = parcel.readInt();
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f33457a);
        }

        public C9362a(int i10) {
            super(AbsSavedState.EMPTY_STATE);
            this.f33457a = i10;
        }
    }

    public PreferenceGroup(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
