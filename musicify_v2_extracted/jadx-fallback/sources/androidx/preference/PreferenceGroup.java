package androidx.preference;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class PreferenceGroup extends androidx.preference.Preference {

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public final F.b0<java.lang.String, java.lang.Long> f32950p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public final java.util.ArrayList f32951q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public boolean f32952r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public int f32953s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public boolean f32954t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public int f32955u0;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends androidx.preference.Preference.b {
        public static final android.os.Parcelable.Creator<androidx.preference.PreferenceGroup.a> CREATOR = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f32956a;

        /* JADX INFO: renamed from: androidx.preference.PreferenceGroup$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public class C0392a implements android.os.Parcelable.Creator<androidx.preference.PreferenceGroup.a> {
            @Override // android.os.Parcelable.Creator
            public final androidx.preference.PreferenceGroup.a createFromParcel(android.os.Parcel r1) {
                    r0 = this;
                    androidx.preference.PreferenceGroup$a r0 = new androidx.preference.PreferenceGroup$a
                    r0.<init>(r1)
                    return r0
            }

            @Override // android.os.Parcelable.Creator
            public final androidx.preference.PreferenceGroup.a[] newArray(int r1) {
                    r0 = this;
                    androidx.preference.PreferenceGroup$a[] r0 = new androidx.preference.PreferenceGroup.a[r1]
                    return r0
            }
        }

        static {
                androidx.preference.PreferenceGroup$a$a r0 = new androidx.preference.PreferenceGroup$a$a
                r0.<init>()
                androidx.preference.PreferenceGroup.a.CREATOR = r0
                return
        }

        public a(int r2) {
                r1 = this;
                android.view.AbsSavedState r0 = android.view.AbsSavedState.EMPTY_STATE
                r1.<init>(r0)
                r1.f32956a = r2
                return
        }

        public a(android.os.Parcel r1) {
                r0 = this;
                r0.<init>(r1)
                int r1 = r1.readInt()
                r0.f32956a = r1
                return
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(android.os.Parcel r1, int r2) {
                r0 = this;
                super.writeToParcel(r1, r2)
                int r0 = r0.f32956a
                r1.writeInt(r0)
                return
        }
    }

    public PreferenceGroup(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r3, r0)
            return
    }

    public PreferenceGroup(android.content.Context r5, android.util.AttributeSet r6, int r7) {
            r4 = this;
            r0 = 0
            r4.<init>(r5, r6, r7, r0)
            F.b0 r1 = new F.b0
            r1.<init>()
            r4.f32950p0 = r1
            android.os.Handler r1 = new android.os.Handler
            android.os.Looper r2 = android.os.Looper.getMainLooper()
            r1.<init>(r2)
            r1 = 1
            r4.f32952r0 = r1
            r4.f32953s0 = r0
            r4.f32954t0 = r0
            r2 = 2147483647(0x7fffffff, float:NaN)
            r4.f32955u0 = r2
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r4.f32951q0 = r3
            int[] r3 = W4.i.f24786i
            android.content.res.TypedArray r5 = r5.obtainStyledAttributes(r6, r3, r7, r0)
            r6 = 2
            boolean r7 = r5.getBoolean(r6, r1)
            boolean r6 = r5.getBoolean(r6, r7)
            r4.f32952r0 = r6
            boolean r6 = r5.hasValue(r1)
            if (r6 == 0) goto L4f
            int r6 = r5.getInt(r1, r2)
            int r6 = r5.getInt(r1, r6)
            if (r6 == r2) goto L4d
            java.lang.String r7 = r4.f32946x
            android.text.TextUtils.isEmpty(r7)
        L4d:
            r4.f32955u0 = r6
        L4f:
            r5.recycle()
            return
    }

    @Override // androidx.preference.Preference
    public final android.os.Parcelable A() {
            r1 = this;
            super.A()
            android.view.AbsSavedState r0 = android.view.AbsSavedState.EMPTY_STATE
            androidx.preference.PreferenceGroup$a r0 = new androidx.preference.PreferenceGroup$a
            int r1 = r1.f32955u0
            r0.<init>(r1)
            return r0
    }

    public final androidx.preference.Preference H(java.lang.String r5) {
            r4 = this;
            if (r5 == 0) goto L33
            java.lang.String r0 = r4.f32946x
            boolean r0 = android.text.TextUtils.equals(r0, r5)
            if (r0 == 0) goto Lb
            return r4
        Lb:
            java.util.ArrayList r0 = r4.f32951q0
            int r0 = r0.size()
            r1 = 0
        L12:
            if (r1 >= r0) goto L31
            androidx.preference.Preference r2 = r4.I(r1)
            java.lang.String r3 = r2.f32946x
            boolean r3 = android.text.TextUtils.equals(r3, r5)
            if (r3 == 0) goto L21
            return r2
        L21:
            boolean r3 = r2 instanceof androidx.preference.PreferenceGroup
            if (r3 == 0) goto L2e
            androidx.preference.PreferenceGroup r2 = (androidx.preference.PreferenceGroup) r2
            androidx.preference.Preference r2 = r2.H(r5)
            if (r2 == 0) goto L2e
            return r2
        L2e:
            int r1 = r1 + 1
            goto L12
        L31:
            r4 = 0
            return r4
        L33:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r5 = "Key cannot be null"
            r4.<init>(r5)
            throw r4
    }

    public final androidx.preference.Preference I(int r1) {
            r0 = this;
            java.util.ArrayList r0 = r0.f32951q0
            java.lang.Object r0 = r0.get(r1)
            androidx.preference.Preference r0 = (androidx.preference.Preference) r0
            return r0
    }

    @Override // androidx.preference.Preference
    public final void e(android.os.Bundle r4) {
            r3 = this;
            super.e(r4)
            java.util.ArrayList r0 = r3.f32951q0
            int r0 = r0.size()
            r1 = 0
        La:
            if (r1 >= r0) goto L16
            androidx.preference.Preference r2 = r3.I(r1)
            r2.e(r4)
            int r1 = r1 + 1
            goto La
        L16:
            return
    }

    @Override // androidx.preference.Preference
    public final void g(android.os.Bundle r4) {
            r3 = this;
            super.g(r4)
            java.util.ArrayList r0 = r3.f32951q0
            int r0 = r0.size()
            r1 = 0
        La:
            if (r1 >= r0) goto L16
            androidx.preference.Preference r2 = r3.I(r1)
            r2.g(r4)
            int r1 = r1 + 1
            goto La
        L16:
            return
    }

    @Override // androidx.preference.Preference
    public final void s(boolean r5) {
            r4 = this;
            super.s(r5)
            java.util.ArrayList r0 = r4.f32951q0
            int r0 = r0.size()
            r1 = 0
        La:
            if (r1 >= r0) goto L25
            androidx.preference.Preference r2 = r4.I(r1)
            boolean r3 = r2.f32918X
            if (r3 != r5) goto L22
            r3 = r5 ^ 1
            r2.f32918X = r3
            boolean r3 = r2.F()
            r2.s(r3)
            r2.r()
        L22:
            int r1 = r1 + 1
            goto La
        L25:
            return
    }

    @Override // androidx.preference.Preference
    public final void t() {
            r3 = this;
            super.t()
            r0 = 1
            r3.f32954t0 = r0
            java.util.ArrayList r0 = r3.f32951q0
            int r0 = r0.size()
            r1 = 0
        Ld:
            if (r1 >= r0) goto L19
            androidx.preference.Preference r2 = r3.I(r1)
            r2.t()
            int r1 = r1 + 1
            goto Ld
        L19:
            return
    }

    @Override // androidx.preference.Preference
    public final void x() {
            r3 = this;
            super.x()
            r0 = 0
            r3.f32954t0 = r0
            java.util.ArrayList r1 = r3.f32951q0
            int r1 = r1.size()
        Lc:
            if (r0 >= r1) goto L18
            androidx.preference.Preference r2 = r3.I(r0)
            r2.x()
            int r0 = r0 + 1
            goto Lc
        L18:
            return
    }

    @Override // androidx.preference.Preference
    public final void z(android.os.Parcelable r3) {
            r2 = this;
            java.lang.Class r0 = r3.getClass()
            java.lang.Class<androidx.preference.PreferenceGroup$a> r1 = androidx.preference.PreferenceGroup.a.class
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L10
            super.z(r3)
            return
        L10:
            androidx.preference.PreferenceGroup$a r3 = (androidx.preference.PreferenceGroup.a) r3
            int r0 = r3.f32956a
            r2.f32955u0 = r0
            android.os.Parcelable r3 = r3.getSuperState()
            super.z(r3)
            return
    }
}
