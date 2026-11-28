package androidx.preference;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class MultiSelectListPreference extends androidx.preference.DialogPreference {

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public final java.lang.CharSequence[] f32906v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public final java.lang.CharSequence[] f32907w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public final java.util.HashSet f32908x0;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends androidx.preference.Preference.b {
        public static final android.os.Parcelable.Creator<androidx.preference.MultiSelectListPreference.a> CREATOR = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public java.util.HashSet f32909a;

        /* JADX INFO: renamed from: androidx.preference.MultiSelectListPreference$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public class C0391a implements android.os.Parcelable.Creator<androidx.preference.MultiSelectListPreference.a> {
            @Override // android.os.Parcelable.Creator
            public final androidx.preference.MultiSelectListPreference.a createFromParcel(android.os.Parcel r1) {
                    r0 = this;
                    androidx.preference.MultiSelectListPreference$a r0 = new androidx.preference.MultiSelectListPreference$a
                    r0.<init>(r1)
                    return r0
            }

            @Override // android.os.Parcelable.Creator
            public final androidx.preference.MultiSelectListPreference.a[] newArray(int r1) {
                    r0 = this;
                    androidx.preference.MultiSelectListPreference$a[] r0 = new androidx.preference.MultiSelectListPreference.a[r1]
                    return r0
            }
        }

        static {
                androidx.preference.MultiSelectListPreference$a$a r0 = new androidx.preference.MultiSelectListPreference$a$a
                r0.<init>()
                androidx.preference.MultiSelectListPreference.a.CREATOR = r0
                return
        }

        public a() {
                r1 = this;
                android.view.AbsSavedState r0 = android.view.AbsSavedState.EMPTY_STATE
                r1.<init>(r0)
                return
        }

        public a(android.os.Parcel r3) {
                r2 = this;
                r2.<init>(r3)
                int r0 = r3.readInt()
                java.util.HashSet r1 = new java.util.HashSet
                r1.<init>()
                r2.f32909a = r1
                java.lang.String[] r0 = new java.lang.String[r0]
                r3.readStringArray(r0)
                java.util.HashSet r2 = r2.f32909a
                java.util.Collections.addAll(r2, r0)
                return
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(android.os.Parcel r1, int r2) {
                r0 = this;
                super.writeToParcel(r1, r2)
                java.util.HashSet r2 = r0.f32909a
                int r2 = r2.size()
                r1.writeInt(r2)
                java.util.HashSet r0 = r0.f32909a
                int r2 = r0.size()
                java.lang.String[] r2 = new java.lang.String[r2]
                java.lang.Object[] r0 = r0.toArray(r2)
                java.lang.String[] r0 = (java.lang.String[]) r0
                r1.writeStringArray(r0)
                return
        }
    }

    public MultiSelectListPreference(android.content.Context r4, android.util.AttributeSet r5) {
            r3 = this;
            r0 = 2130969063(0x7f0401e7, float:1.7546797E38)
            r1 = 16842897(0x1010091, float:2.3693964E-38)
            int r0 = p253m2.i.a(r4, r0, r1)
            r1 = 0
            r3.<init>(r4, r5, r0, r1)
            java.util.HashSet r2 = new java.util.HashSet
            r2.<init>()
            r3.f32908x0 = r2
            int[] r2 = W4.i.f24783f
            android.content.res.TypedArray r4 = r4.obtainStyledAttributes(r5, r2, r0, r1)
            r5 = 2
            java.lang.CharSequence[] r5 = r4.getTextArray(r5)
            if (r5 != 0) goto L26
            java.lang.CharSequence[] r5 = r4.getTextArray(r1)
        L26:
            r3.f32906v0 = r5
            r5 = 3
            java.lang.CharSequence[] r5 = r4.getTextArray(r5)
            if (r5 != 0) goto L34
            r5 = 1
            java.lang.CharSequence[] r5 = r4.getTextArray(r5)
        L34:
            r3.f32907w0 = r5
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
            androidx.preference.MultiSelectListPreference$a r0 = new androidx.preference.MultiSelectListPreference$a
            r0.<init>()
            java.util.HashSet r2 = r2.f32908x0
            r0.f32909a = r2
            return r0
    }

    @Override // androidx.preference.Preference
    public final void B(java.lang.Object r3) {
            r2 = this;
            java.util.Set r3 = (java.util.Set) r3
            boolean r0 = r2.G()
            if (r0 != 0) goto L9
            goto L15
        L9:
            W4.f r0 = r2.f32923b
            android.content.SharedPreferences r0 = r0.c()
            java.lang.String r1 = r2.f32946x
            java.util.Set r3 = r0.getStringSet(r1, r3)
        L15:
            r2.H(r3)
            return
    }

    public final void H(java.util.Set<java.lang.String> r4) {
            r3 = this;
            java.util.HashSet r0 = r3.f32908x0
            r0.clear()
            r0.addAll(r4)
            boolean r0 = r3.G()
            if (r0 != 0) goto Lf
            goto L3e
        Lf:
            boolean r0 = r3.G()
            r1 = 0
            if (r0 != 0) goto L17
            goto L23
        L17:
            W4.f r0 = r3.f32923b
            android.content.SharedPreferences r0 = r0.c()
            java.lang.String r2 = r3.f32946x
            java.util.Set r1 = r0.getStringSet(r2, r1)
        L23:
            boolean r0 = r4.equals(r1)
            if (r0 == 0) goto L2a
            goto L3e
        L2a:
            W4.f r0 = r3.f32923b
            android.content.SharedPreferences$Editor r0 = r0.b()
            java.lang.String r1 = r3.f32946x
            r0.putStringSet(r1, r4)
            W4.f r4 = r3.f32923b
            boolean r4 = r4.f24764e
            if (r4 != 0) goto L3e
            r0.apply()
        L3e:
            r3.r()
            return
    }

    @Override // androidx.preference.Preference
    public final java.lang.Object y(android.content.res.TypedArray r3, int r4) {
            r2 = this;
            java.lang.CharSequence[] r2 = r3.getTextArray(r4)
            java.util.HashSet r3 = new java.util.HashSet
            r3.<init>()
            int r4 = r2.length
            r0 = 0
        Lb:
            if (r0 >= r4) goto L19
            r1 = r2[r0]
            java.lang.String r1 = r1.toString()
            r3.add(r1)
            int r0 = r0 + 1
            goto Lb
        L19:
            return r3
    }

    @Override // androidx.preference.Preference
    public final void z(android.os.Parcelable r3) {
            r2 = this;
            java.lang.Class r0 = r3.getClass()
            java.lang.Class<androidx.preference.MultiSelectListPreference$a> r1 = androidx.preference.MultiSelectListPreference.a.class
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L10
            super.z(r3)
            return
        L10:
            androidx.preference.MultiSelectListPreference$a r3 = (androidx.preference.MultiSelectListPreference.a) r3
            android.os.Parcelable r0 = r3.getSuperState()
            super.z(r0)
            java.util.HashSet r3 = r3.f32909a
            r2.H(r3)
            return
    }
}
