package androidx.preference;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class ListPreference extends androidx.preference.DialogPreference {

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public final java.lang.CharSequence[] f32899v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public final java.lang.CharSequence[] f32900w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public java.lang.String f32901x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public final java.lang.String f32902y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public boolean f32903z0;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends androidx.preference.Preference.b {
        public static final android.os.Parcelable.Creator<androidx.preference.ListPreference.a> CREATOR = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public java.lang.String f32904a;

        /* JADX INFO: renamed from: androidx.preference.ListPreference$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public class C0390a implements android.os.Parcelable.Creator<androidx.preference.ListPreference.a> {
            @Override // android.os.Parcelable.Creator
            public final androidx.preference.ListPreference.a createFromParcel(android.os.Parcel r1) {
                    r0 = this;
                    androidx.preference.ListPreference$a r0 = new androidx.preference.ListPreference$a
                    r0.<init>(r1)
                    return r0
            }

            @Override // android.os.Parcelable.Creator
            public final androidx.preference.ListPreference.a[] newArray(int r1) {
                    r0 = this;
                    androidx.preference.ListPreference$a[] r0 = new androidx.preference.ListPreference.a[r1]
                    return r0
            }
        }

        static {
                androidx.preference.ListPreference$a$a r0 = new androidx.preference.ListPreference$a$a
                r0.<init>()
                androidx.preference.ListPreference.a.CREATOR = r0
                return
        }

        public a() {
                r1 = this;
                android.view.AbsSavedState r0 = android.view.AbsSavedState.EMPTY_STATE
                r1.<init>(r0)
                return
        }

        public a(android.os.Parcel r1) {
                r0 = this;
                r0.<init>(r1)
                java.lang.String r1 = r1.readString()
                r0.f32904a = r1
                return
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(android.os.Parcel r1, int r2) {
                r0 = this;
                super.writeToParcel(r1, r2)
                java.lang.String r0 = r0.f32904a
                r1.writeString(r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements androidx.preference.Preference.f<androidx.preference.ListPreference> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static androidx.preference.ListPreference.b f32905a;

        @Override // androidx.preference.Preference.f
        public final java.lang.CharSequence a(androidx.preference.Preference r3) {
                r2 = this;
                androidx.preference.ListPreference r3 = (androidx.preference.ListPreference) r3
                java.lang.String r2 = r3.f32901x0
                int r2 = r3.H(r2)
                r0 = 0
                if (r2 < 0) goto L12
                java.lang.CharSequence[] r1 = r3.f32899v0
                if (r1 == 0) goto L12
                r2 = r1[r2]
                goto L13
            L12:
                r2 = r0
            L13:
                boolean r2 = android.text.TextUtils.isEmpty(r2)
                if (r2 == 0) goto L23
                r2 = 2132019097(0x7f140799, float:1.967652E38)
                android.content.Context r3 = r3.f32921a
                java.lang.String r2 = r3.getString(r2)
                return r2
            L23:
                java.lang.String r2 = r3.f32901x0
                int r2 = r3.H(r2)
                if (r2 < 0) goto L32
                java.lang.CharSequence[] r3 = r3.f32899v0
                if (r3 == 0) goto L32
                r2 = r3[r2]
                return r2
            L32:
                return r0
        }
    }

    public ListPreference(android.content.Context r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r0)
            return
    }

    public ListPreference(android.content.Context r3, android.util.AttributeSet r4) {
            r2 = this;
            r0 = 2130969063(0x7f0401e7, float:1.7546797E38)
            r1 = 16842897(0x1010091, float:2.3693964E-38)
            int r0 = p253m2.i.a(r3, r0, r1)
            r2.<init>(r3, r4, r0)
            return
    }

    public ListPreference(android.content.Context r2, android.util.AttributeSet r3, int r4) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r3, r4, r0)
            return
    }

    public ListPreference(android.content.Context r4, android.util.AttributeSet r5, int r6, int r7) {
            r3 = this;
            r3.<init>(r4, r5, r6, r7)
            int[] r0 = W4.i.f24782e
            android.content.res.TypedArray r0 = r4.obtainStyledAttributes(r5, r0, r6, r7)
            r1 = 2
            java.lang.CharSequence[] r1 = r0.getTextArray(r1)
            r2 = 0
            if (r1 != 0) goto L15
            java.lang.CharSequence[] r1 = r0.getTextArray(r2)
        L15:
            r3.f32899v0 = r1
            r1 = 3
            java.lang.CharSequence[] r1 = r0.getTextArray(r1)
            if (r1 != 0) goto L23
            r1 = 1
            java.lang.CharSequence[] r1 = r0.getTextArray(r1)
        L23:
            r3.f32900w0 = r1
            r1 = 4
            boolean r2 = r0.getBoolean(r1, r2)
            boolean r1 = r0.getBoolean(r1, r2)
            if (r1 == 0) goto L42
            androidx.preference.ListPreference$b r1 = androidx.preference.ListPreference.b.f32905a
            if (r1 != 0) goto L3b
            androidx.preference.ListPreference$b r1 = new androidx.preference.ListPreference$b
            r1.<init>()
            androidx.preference.ListPreference.b.f32905a = r1
        L3b:
            androidx.preference.ListPreference$b r1 = androidx.preference.ListPreference.b.f32905a
            r3.f32944n0 = r1
            r3.r()
        L42:
            r0.recycle()
            int[] r0 = W4.i.f24784g
            android.content.res.TypedArray r4 = r4.obtainStyledAttributes(r5, r0, r6, r7)
            r5 = 33
            java.lang.String r5 = r4.getString(r5)
            if (r5 != 0) goto L58
            r5 = 7
            java.lang.String r5 = r4.getString(r5)
        L58:
            r3.f32902y0 = r5
            r4.recycle()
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
            androidx.preference.ListPreference$a r0 = new androidx.preference.ListPreference$a
            r0.<init>()
            java.lang.String r2 = r2.f32901x0
            r0.f32904a = r2
            return r0
    }

    @Override // androidx.preference.Preference
    public final void B(java.lang.Object r1) {
            r0 = this;
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r1 = r0.o(r1)
            r0.I(r1)
            return
    }

    public final int H(java.lang.String r3) {
            r2 = this;
            if (r3 == 0) goto L1b
            java.lang.CharSequence[] r2 = r2.f32900w0
            if (r2 == 0) goto L1b
            int r0 = r2.length
            int r0 = r0 + (-1)
        L9:
            if (r0 < 0) goto L1b
            r1 = r2[r0]
            java.lang.String r1 = r1.toString()
            boolean r1 = android.text.TextUtils.equals(r1, r3)
            if (r1 == 0) goto L18
            return r0
        L18:
            int r0 = r0 + (-1)
            goto L9
        L1b:
            r2 = -1
            return r2
    }

    public void I(java.lang.String r3) {
            r2 = this;
            java.lang.String r0 = r2.f32901x0
            boolean r0 = android.text.TextUtils.equals(r0, r3)
            if (r0 == 0) goto Lc
            boolean r1 = r2.f32903z0
            if (r1 != 0) goto L19
        Lc:
            r2.f32901x0 = r3
            r1 = 1
            r2.f32903z0 = r1
            r2.D(r3)
            if (r0 != 0) goto L19
            r2.r()
        L19:
            return
    }

    @Override // androidx.preference.Preference
    public final java.lang.CharSequence p() {
            r2 = this;
            androidx.preference.Preference$f r0 = r2.f32944n0
            if (r0 == 0) goto L9
            java.lang.CharSequence r2 = r0.a(r2)
            return r2
        L9:
            java.lang.String r0 = r2.f32901x0
            int r0 = r2.H(r0)
            if (r0 < 0) goto L18
            java.lang.CharSequence[] r1 = r2.f32899v0
            if (r1 == 0) goto L18
            r0 = r1[r0]
            goto L19
        L18:
            r0 = 0
        L19:
            java.lang.CharSequence r1 = super.p()
            java.lang.String r2 = r2.f32902y0
            if (r2 != 0) goto L22
            goto L34
        L22:
            if (r0 != 0) goto L26
            java.lang.String r0 = ""
        L26:
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r2 = java.lang.String.format(r2, r0)
            boolean r0 = android.text.TextUtils.equals(r2, r1)
            if (r0 == 0) goto L35
        L34:
            return r1
        L35:
            return r2
    }

    @Override // androidx.preference.Preference
    public final java.lang.Object y(android.content.res.TypedArray r1, int r2) {
            r0 = this;
            java.lang.String r0 = r1.getString(r2)
            return r0
    }

    @Override // androidx.preference.Preference
    public final void z(android.os.Parcelable r3) {
            r2 = this;
            java.lang.Class r0 = r3.getClass()
            java.lang.Class<androidx.preference.ListPreference$a> r1 = androidx.preference.ListPreference.a.class
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L10
            super.z(r3)
            return
        L10:
            androidx.preference.ListPreference$a r3 = (androidx.preference.ListPreference.a) r3
            android.os.Parcelable r0 = r3.getSuperState()
            super.z(r0)
            java.lang.String r3 = r3.f32904a
            r2.I(r3)
            return
    }
}
