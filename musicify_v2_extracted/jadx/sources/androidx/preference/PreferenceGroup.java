package androidx.preference;

import F.b0;
import W4.i;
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

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class PreferenceGroup extends Preference {

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public final b0<String, Long> f32950p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public final ArrayList f32951q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public boolean f32952r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public int f32953s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public boolean f32954t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public int f32955u0;

    public PreferenceGroup(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10, 0);
        this.f32950p0 = new b0<>();
        new Handler(Looper.getMainLooper());
        this.f32952r0 = true;
        this.f32953s0 = 0;
        this.f32954t0 = false;
        this.f32955u0 = Log.LOG_LEVEL_OFF;
        this.f32951q0 = new ArrayList();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, i.f24786i, i10, 0);
        this.f32952r0 = typedArrayObtainStyledAttributes.getBoolean(2, typedArrayObtainStyledAttributes.getBoolean(2, true));
        if (typedArrayObtainStyledAttributes.hasValue(1)) {
            int i11 = typedArrayObtainStyledAttributes.getInt(1, typedArrayObtainStyledAttributes.getInt(1, Log.LOG_LEVEL_OFF));
            if (i11 != Integer.MAX_VALUE) {
                TextUtils.isEmpty(this.f32946x);
            }
            this.f32955u0 = i11;
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.preference.Preference
    public final Parcelable A() {
        super.A();
        AbsSavedState absSavedState = AbsSavedState.EMPTY_STATE;
        return new a(this.f32955u0);
    }

    public final Preference H(String str) {
        Preference preferenceH;
        if (str == null) {
            throw new IllegalArgumentException("Key cannot be null");
        }
        if (TextUtils.equals(this.f32946x, str)) {
            return this;
        }
        int size = this.f32951q0.size();
        for (int i10 = 0; i10 < size; i10++) {
            Preference preferenceI = I(i10);
            if (TextUtils.equals(preferenceI.f32946x, str)) {
                return preferenceI;
            }
            if ((preferenceI instanceof PreferenceGroup) && (preferenceH = ((PreferenceGroup) preferenceI).H(str)) != null) {
                return preferenceH;
            }
        }
        return null;
    }

    public final Preference I(int i10) {
        return (Preference) this.f32951q0.get(i10);
    }

    @Override // androidx.preference.Preference
    public final void e(Bundle bundle) {
        super.e(bundle);
        int size = this.f32951q0.size();
        for (int i10 = 0; i10 < size; i10++) {
            I(i10).e(bundle);
        }
    }

    @Override // androidx.preference.Preference
    public final void g(Bundle bundle) {
        super.g(bundle);
        int size = this.f32951q0.size();
        for (int i10 = 0; i10 < size; i10++) {
            I(i10).g(bundle);
        }
    }

    @Override // androidx.preference.Preference
    public final void s(boolean z10) {
        super.s(z10);
        int size = this.f32951q0.size();
        for (int i10 = 0; i10 < size; i10++) {
            Preference preferenceI = I(i10);
            if (preferenceI.f32918X == z10) {
                preferenceI.f32918X = !z10;
                preferenceI.s(preferenceI.F());
                preferenceI.r();
            }
        }
    }

    @Override // androidx.preference.Preference
    public final void t() {
        super.t();
        this.f32954t0 = true;
        int size = this.f32951q0.size();
        for (int i10 = 0; i10 < size; i10++) {
            I(i10).t();
        }
    }

    @Override // androidx.preference.Preference
    public final void x() {
        super.x();
        this.f32954t0 = false;
        int size = this.f32951q0.size();
        for (int i10 = 0; i10 < size; i10++) {
            I(i10).x();
        }
    }

    @Override // androidx.preference.Preference
    public final void z(Parcelable parcelable) {
        if (!parcelable.getClass().equals(a.class)) {
            super.z(parcelable);
            return;
        }
        a aVar = (a) parcelable;
        this.f32955u0 = aVar.f32956a;
        super.z(aVar.getSuperState());
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends Preference.b {
        public static final Parcelable.Creator<a> CREATOR = new C0392a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f32956a;

        /* JADX INFO: renamed from: androidx.preference.PreferenceGroup$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public class C0392a implements Parcelable.Creator<a> {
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
            this.f32956a = parcel.readInt();
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f32956a);
        }

        public a(int i10) {
            super(AbsSavedState.EMPTY_STATE);
            this.f32956a = i10;
        }
    }

    public PreferenceGroup(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
