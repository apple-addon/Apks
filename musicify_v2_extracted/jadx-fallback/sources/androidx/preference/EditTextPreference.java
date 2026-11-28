package androidx.preference;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class EditTextPreference extends androidx.preference.DialogPreference {

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public java.lang.String f32896v0;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends androidx.preference.Preference.b {
        public static final android.os.Parcelable.Creator<androidx.preference.EditTextPreference.a> CREATOR = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public java.lang.String f32897a;

        /* JADX INFO: renamed from: androidx.preference.EditTextPreference$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public class C0389a implements android.os.Parcelable.Creator<androidx.preference.EditTextPreference.a> {
            @Override // android.os.Parcelable.Creator
            public final androidx.preference.EditTextPreference.a createFromParcel(android.os.Parcel r1) {
                    r0 = this;
                    androidx.preference.EditTextPreference$a r0 = new androidx.preference.EditTextPreference$a
                    r0.<init>(r1)
                    return r0
            }

            @Override // android.os.Parcelable.Creator
            public final androidx.preference.EditTextPreference.a[] newArray(int r1) {
                    r0 = this;
                    androidx.preference.EditTextPreference$a[] r0 = new androidx.preference.EditTextPreference.a[r1]
                    return r0
            }
        }

        static {
                androidx.preference.EditTextPreference$a$a r0 = new androidx.preference.EditTextPreference$a$a
                r0.<init>()
                androidx.preference.EditTextPreference.a.CREATOR = r0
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
                r0.f32897a = r1
                return
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(android.os.Parcel r1, int r2) {
                r0 = this;
                super.writeToParcel(r1, r2)
                java.lang.String r0 = r0.f32897a
                r1.writeString(r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements androidx.preference.Preference.f<androidx.preference.EditTextPreference> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static androidx.preference.EditTextPreference.b f32898a;

        @Override // androidx.preference.Preference.f
        public final java.lang.CharSequence a(androidx.preference.Preference r1) {
                r0 = this;
                androidx.preference.EditTextPreference r1 = (androidx.preference.EditTextPreference) r1
                java.lang.String r0 = r1.f32896v0
                boolean r0 = android.text.TextUtils.isEmpty(r0)
                if (r0 == 0) goto L14
                r0 = 2132019097(0x7f140799, float:1.967652E38)
                android.content.Context r1 = r1.f32921a
                java.lang.String r0 = r1.getString(r0)
                return r0
            L14:
                java.lang.String r0 = r1.f32896v0
                return r0
        }
    }

    public EditTextPreference(android.content.Context r4, android.util.AttributeSet r5) {
            r3 = this;
            r0 = 2130969107(0x7f040213, float:1.7546887E38)
            r1 = 16842898(0x1010092, float:2.3693967E-38)
            int r0 = p253m2.i.a(r4, r0, r1)
            r1 = 0
            r3.<init>(r4, r5, r0, r1)
            int[] r2 = W4.i.f24781d
            android.content.res.TypedArray r4 = r4.obtainStyledAttributes(r5, r2, r0, r1)
            boolean r5 = r4.getBoolean(r1, r1)
            boolean r5 = r4.getBoolean(r1, r5)
            if (r5 == 0) goto L30
            androidx.preference.EditTextPreference$b r5 = androidx.preference.EditTextPreference.b.f32898a
            if (r5 != 0) goto L29
            androidx.preference.EditTextPreference$b r5 = new androidx.preference.EditTextPreference$b
            r5.<init>()
            androidx.preference.EditTextPreference.b.f32898a = r5
        L29:
            androidx.preference.EditTextPreference$b r5 = androidx.preference.EditTextPreference.b.f32898a
            r3.f32944n0 = r5
            r3.r()
        L30:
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
            androidx.preference.EditTextPreference$a r0 = new androidx.preference.EditTextPreference$a
            r0.<init>()
            java.lang.String r2 = r2.f32896v0
            r0.f32897a = r2
            return r0
    }

    @Override // androidx.preference.Preference
    public final void B(java.lang.Object r1) {
            r0 = this;
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r1 = r0.o(r1)
            r0.H(r1)
            return
    }

    @Override // androidx.preference.Preference
    public final boolean F() {
            r1 = this;
            java.lang.String r0 = r1.f32896v0
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L11
            boolean r1 = super.F()
            if (r1 == 0) goto Lf
            goto L11
        Lf:
            r1 = 0
            return r1
        L11:
            r1 = 1
            return r1
    }

    public final void H(java.lang.String r2) {
            r1 = this;
            boolean r0 = r1.F()
            r1.f32896v0 = r2
            r1.D(r2)
            boolean r2 = r1.F()
            if (r2 == r0) goto L12
            r1.s(r2)
        L12:
            r1.r()
            return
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
            java.lang.Class<androidx.preference.EditTextPreference$a> r1 = androidx.preference.EditTextPreference.a.class
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L10
            super.z(r3)
            return
        L10:
            androidx.preference.EditTextPreference$a r3 = (androidx.preference.EditTextPreference.a) r3
            android.os.Parcelable r0 = r3.getSuperState()
            super.z(r0)
            java.lang.String r3 = r3.f32897a
            r2.H(r3)
            return
    }
}
