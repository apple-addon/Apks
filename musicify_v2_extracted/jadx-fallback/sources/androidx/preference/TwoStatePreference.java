package androidx.preference;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class TwoStatePreference extends androidx.preference.Preference {

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public boolean f32983p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public java.lang.String f32984q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public java.lang.String f32985r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public boolean f32986s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public boolean f32987t0;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends androidx.preference.Preference.b {
        public static final android.os.Parcelable.Creator<androidx.preference.TwoStatePreference.a> CREATOR = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f32988a;

        /* JADX INFO: renamed from: androidx.preference.TwoStatePreference$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public class C0393a implements android.os.Parcelable.Creator<androidx.preference.TwoStatePreference.a> {
            @Override // android.os.Parcelable.Creator
            public final androidx.preference.TwoStatePreference.a createFromParcel(android.os.Parcel r1) {
                    r0 = this;
                    androidx.preference.TwoStatePreference$a r0 = new androidx.preference.TwoStatePreference$a
                    r0.<init>(r1)
                    return r0
            }

            @Override // android.os.Parcelable.Creator
            public final androidx.preference.TwoStatePreference.a[] newArray(int r1) {
                    r0 = this;
                    androidx.preference.TwoStatePreference$a[] r0 = new androidx.preference.TwoStatePreference.a[r1]
                    return r0
            }
        }

        static {
                androidx.preference.TwoStatePreference$a$a r0 = new androidx.preference.TwoStatePreference$a$a
                r0.<init>()
                androidx.preference.TwoStatePreference.a.CREATOR = r0
                return
        }

        public a() {
                r1 = this;
                android.view.AbsSavedState r0 = android.view.AbsSavedState.EMPTY_STATE
                r1.<init>(r0)
                return
        }

        public a(android.os.Parcel r2) {
                r1 = this;
                r1.<init>(r2)
                int r2 = r2.readInt()
                r0 = 1
                if (r2 != r0) goto Lb
                goto Lc
            Lb:
                r0 = 0
            Lc:
                r1.f32988a = r0
                return
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(android.os.Parcel r1, int r2) {
                r0 = this;
                super.writeToParcel(r1, r2)
                boolean r0 = r0.f32988a
                r1.writeInt(r0)
                return
        }
    }

    public TwoStatePreference(android.content.Context r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r0)
            return
    }

    public TwoStatePreference(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r3, r0)
            return
    }

    public TwoStatePreference(android.content.Context r2, android.util.AttributeSet r3, int r4) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r3, r4, r0)
            return
    }

    public TwoStatePreference(android.content.Context r1, android.util.AttributeSet r2, int r3, int r4) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4)
            return
    }

    @Override // androidx.preference.Preference
    public final android.os.Parcelable A() {
            r2 = this;
            super.A()
            android.view.AbsSavedState r0 = android.view.AbsSavedState.EMPTY_STATE
            boolean r1 = r2.f32914T
            if (r1 == 0) goto La
            return r0
        La:
            androidx.preference.TwoStatePreference$a r0 = new androidx.preference.TwoStatePreference$a
            r0.<init>()
            boolean r2 = r2.f32983p0
            r0.f32988a = r2
            return r0
    }

    @Override // androidx.preference.Preference
    public final void B(java.lang.Object r3) {
            r2 = this;
            if (r3 != 0) goto L4
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
        L4:
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            boolean r0 = r2.G()
            if (r0 != 0) goto L11
            goto L1d
        L11:
            W4.f r0 = r2.f32923b
            android.content.SharedPreferences r0 = r0.c()
            java.lang.String r1 = r2.f32946x
            boolean r3 = r0.getBoolean(r1, r3)
        L1d:
            r2.H(r3)
            return
    }

    @Override // androidx.preference.Preference
    public final boolean F() {
            r3 = this;
            boolean r0 = r3.f32987t0
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L9
            boolean r0 = r3.f32983p0
            goto L10
        L9:
            boolean r0 = r3.f32983p0
            if (r0 != 0) goto Lf
            r0 = r2
            goto L10
        Lf:
            r0 = r1
        L10:
            if (r0 != 0) goto L1a
            boolean r3 = super.F()
            if (r3 == 0) goto L19
            goto L1a
        L19:
            return r1
        L1a:
            return r2
    }

    public final void H(boolean r5) {
            r4 = this;
            boolean r0 = r4.f32983p0
            r1 = 1
            if (r0 == r5) goto L7
            r0 = r1
            goto L8
        L7:
            r0 = 0
        L8:
            if (r0 != 0) goto Le
            boolean r2 = r4.f32986s0
            if (r2 != 0) goto L51
        Le:
            r4.f32983p0 = r5
            r4.f32986s0 = r1
            boolean r1 = r4.G()
            if (r1 != 0) goto L19
            goto L45
        L19:
            r1 = r5 ^ 1
            boolean r2 = r4.G()
            if (r2 != 0) goto L22
            goto L2e
        L22:
            W4.f r2 = r4.f32923b
            android.content.SharedPreferences r2 = r2.c()
            java.lang.String r3 = r4.f32946x
            boolean r1 = r2.getBoolean(r3, r1)
        L2e:
            if (r5 != r1) goto L31
            goto L45
        L31:
            W4.f r1 = r4.f32923b
            android.content.SharedPreferences$Editor r1 = r1.b()
            java.lang.String r2 = r4.f32946x
            r1.putBoolean(r2, r5)
            W4.f r5 = r4.f32923b
            boolean r5 = r5.f24764e
            if (r5 != 0) goto L45
            r1.apply()
        L45:
            if (r0 == 0) goto L51
            boolean r5 = r4.F()
            r4.s(r5)
            r4.r()
        L51:
            return
    }

    public final void I(android.view.View r4) {
            r3 = this;
            boolean r0 = r4 instanceof android.widget.TextView
            if (r0 != 0) goto L5
            goto L4c
        L5:
            android.widget.TextView r4 = (android.widget.TextView) r4
            boolean r0 = r3.f32983p0
            r1 = 0
            if (r0 == 0) goto L1b
            java.lang.String r0 = r3.f32984q0
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L1b
            java.lang.String r0 = r3.f32984q0
            r4.setText(r0)
        L19:
            r0 = r1
            goto L2e
        L1b:
            boolean r0 = r3.f32983p0
            if (r0 != 0) goto L2d
            java.lang.String r0 = r3.f32985r0
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L2d
            java.lang.String r0 = r3.f32985r0
            r4.setText(r0)
            goto L19
        L2d:
            r0 = 1
        L2e:
            if (r0 == 0) goto L3e
            java.lang.CharSequence r3 = r3.p()
            boolean r2 = android.text.TextUtils.isEmpty(r3)
            if (r2 != 0) goto L3e
            r4.setText(r3)
            r0 = r1
        L3e:
            if (r0 != 0) goto L41
            goto L43
        L41:
            r1 = 8
        L43:
            int r3 = r4.getVisibility()
            if (r1 == r3) goto L4c
            r4.setVisibility(r1)
        L4c:
            return
    }

    @Override // androidx.preference.Preference
    public final void w() {
            r2 = this;
            boolean r0 = r2.f32983p0
            r0 = r0 ^ 1
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)
            boolean r1 = r2.a(r1)
            if (r1 == 0) goto L11
            r2.H(r0)
        L11:
            return
    }

    @Override // androidx.preference.Preference
    public final java.lang.Object y(android.content.res.TypedArray r1, int r2) {
            r0 = this;
            r0 = 0
            boolean r0 = r1.getBoolean(r2, r0)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
    }

    @Override // androidx.preference.Preference
    public final void z(android.os.Parcelable r3) {
            r2 = this;
            java.lang.Class r0 = r3.getClass()
            java.lang.Class<androidx.preference.TwoStatePreference$a> r1 = androidx.preference.TwoStatePreference.a.class
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L10
            super.z(r3)
            return
        L10:
            androidx.preference.TwoStatePreference$a r3 = (androidx.preference.TwoStatePreference.a) r3
            android.os.Parcelable r0 = r3.getSuperState()
            super.z(r0)
            boolean r3 = r3.f32988a
            r2.H(r3)
            return
    }
}
