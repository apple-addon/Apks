package com.google.android.material.datepicker;

/* JADX INFO: renamed from: com.google.android.material.datepicker.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4843a implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<com.google.android.material.datepicker.C4843a> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.material.datepicker.v f54636a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.material.datepicker.v f54637b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.material.datepicker.C4843a.c f54638c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.material.datepicker.v f54639d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f54640e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f54641f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f54642g;

    /* JADX INFO: renamed from: com.google.android.material.datepicker.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public class C0635a implements android.os.Parcelable.Creator<com.google.android.material.datepicker.C4843a> {
        @Override // android.os.Parcelable.Creator
        public final com.google.android.material.datepicker.C4843a createFromParcel(android.os.Parcel r8) {
                r7 = this;
                java.lang.Class<com.google.android.material.datepicker.v> r7 = com.google.android.material.datepicker.v.class
                java.lang.ClassLoader r0 = r7.getClassLoader()
                android.os.Parcelable r0 = r8.readParcelable(r0)
                r2 = r0
                com.google.android.material.datepicker.v r2 = (com.google.android.material.datepicker.v) r2
                java.lang.ClassLoader r0 = r7.getClassLoader()
                android.os.Parcelable r0 = r8.readParcelable(r0)
                r3 = r0
                com.google.android.material.datepicker.v r3 = (com.google.android.material.datepicker.v) r3
                java.lang.ClassLoader r7 = r7.getClassLoader()
                android.os.Parcelable r7 = r8.readParcelable(r7)
                r5 = r7
                com.google.android.material.datepicker.v r5 = (com.google.android.material.datepicker.v) r5
                java.lang.Class<com.google.android.material.datepicker.a$c> r7 = com.google.android.material.datepicker.C4843a.c.class
                java.lang.ClassLoader r7 = r7.getClassLoader()
                android.os.Parcelable r7 = r8.readParcelable(r7)
                r4 = r7
                com.google.android.material.datepicker.a$c r4 = (com.google.android.material.datepicker.C4843a.c) r4
                int r6 = r8.readInt()
                com.google.android.material.datepicker.a r1 = new com.google.android.material.datepicker.a
                r1.<init>(r2, r3, r4, r5, r6)
                return r1
        }

        @Override // android.os.Parcelable.Creator
        public final com.google.android.material.datepicker.C4843a[] newArray(int r1) {
                r0 = this;
                com.google.android.material.datepicker.a[] r0 = new com.google.android.material.datepicker.C4843a[r1]
                return r0
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final /* synthetic */ int f54643c = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public java.lang.Long f54644a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public com.google.android.material.datepicker.C4843a.c f54645b;

        static {
                r0 = 1900(0x76c, float:2.662E-42)
                r1 = 0
                com.google.android.material.datepicker.v r0 = com.google.android.material.datepicker.v.a(r0, r1)
                long r0 = r0.f54737f
                com.google.android.material.datepicker.E.a(r0)
                r0 = 2100(0x834, float:2.943E-42)
                r1 = 11
                com.google.android.material.datepicker.v r0 = com.google.android.material.datepicker.v.a(r0, r1)
                long r0 = r0.f54737f
                com.google.android.material.datepicker.E.a(r0)
                return
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.a$c */
    /* JADX INFO: compiled from: MusicApp */
    public interface c extends android.os.Parcelable {
        boolean H(long r1);
    }

    static {
            com.google.android.material.datepicker.a$a r0 = new com.google.android.material.datepicker.a$a
            r0.<init>()
            com.google.android.material.datepicker.C4843a.CREATOR = r0
            return
    }

    public C4843a(com.google.android.material.datepicker.v r2, com.google.android.material.datepicker.v r3, com.google.android.material.datepicker.C4843a.c r4, com.google.android.material.datepicker.v r5, int r6) {
            r1 = this;
            r1.<init>()
            java.lang.String r0 = "start cannot be null"
            java.util.Objects.requireNonNull(r2, r0)
            java.lang.String r0 = "end cannot be null"
            java.util.Objects.requireNonNull(r3, r0)
            java.lang.String r0 = "validator cannot be null"
            java.util.Objects.requireNonNull(r4, r0)
            r1.f54636a = r2
            r1.f54637b = r3
            r1.f54639d = r5
            r1.f54640e = r6
            r1.f54638c = r4
            if (r5 == 0) goto L31
            java.util.Calendar r4 = r2.f54732a
            java.util.Calendar r0 = r5.f54732a
            int r4 = r4.compareTo(r0)
            if (r4 > 0) goto L29
            goto L31
        L29:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "start Month cannot be after current Month"
            r1.<init>(r2)
            throw r1
        L31:
            if (r5 == 0) goto L46
            java.util.Calendar r4 = r5.f54732a
            java.util.Calendar r5 = r3.f54732a
            int r4 = r4.compareTo(r5)
            if (r4 > 0) goto L3e
            goto L46
        L3e:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "current Month cannot be after end Month"
            r1.<init>(r2)
            throw r1
        L46:
            if (r6 < 0) goto L66
            r4 = 0
            java.util.Calendar r4 = com.google.android.material.datepicker.E.e(r4)
            r5 = 7
            int r4 = r4.getMaximum(r5)
            if (r6 > r4) goto L66
            int r4 = r2.p(r3)
            int r4 = r4 + 1
            r1.f54642g = r4
            int r3 = r3.f54734c
            int r2 = r2.f54734c
            int r3 = r3 - r2
            int r3 = r3 + 1
            r1.f54641f = r3
            return
        L66:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "firstDayOfWeek is not valid"
            r1.<init>(r2)
            throw r1
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
            r0 = this;
            r0 = 0
            return r0
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.google.android.material.datepicker.C4843a
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.google.android.material.datepicker.a r5 = (com.google.android.material.datepicker.C4843a) r5
            com.google.android.material.datepicker.v r1 = r5.f54636a
            com.google.android.material.datepicker.v r3 = r4.f54636a
            boolean r1 = r3.equals(r1)
            if (r1 == 0) goto L3b
            com.google.android.material.datepicker.v r1 = r4.f54637b
            com.google.android.material.datepicker.v r3 = r5.f54637b
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L3b
            com.google.android.material.datepicker.v r1 = r4.f54639d
            com.google.android.material.datepicker.v r3 = r5.f54639d
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L3b
            int r1 = r4.f54640e
            int r3 = r5.f54640e
            if (r1 != r3) goto L3b
            com.google.android.material.datepicker.a$c r4 = r4.f54638c
            com.google.android.material.datepicker.a$c r5 = r5.f54638c
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L3b
            return r0
        L3b:
            return r2
    }

    public final int hashCode() {
            r4 = this;
            int r0 = r4.f54640e
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            com.google.android.material.datepicker.a$c r1 = r4.f54638c
            com.google.android.material.datepicker.v r2 = r4.f54636a
            com.google.android.material.datepicker.v r3 = r4.f54637b
            com.google.android.material.datepicker.v r4 = r4.f54639d
            java.lang.Object[] r4 = new java.lang.Object[]{r2, r3, r4, r0, r1}
            int r4 = java.util.Arrays.hashCode(r4)
            return r4
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r2, int r3) {
            r1 = this;
            com.google.android.material.datepicker.v r3 = r1.f54636a
            r0 = 0
            r2.writeParcelable(r3, r0)
            com.google.android.material.datepicker.v r3 = r1.f54637b
            r2.writeParcelable(r3, r0)
            com.google.android.material.datepicker.v r3 = r1.f54639d
            r2.writeParcelable(r3, r0)
            com.google.android.material.datepicker.a$c r3 = r1.f54638c
            r2.writeParcelable(r3, r0)
            int r1 = r1.f54640e
            r2.writeInt(r1)
            return
    }
}
