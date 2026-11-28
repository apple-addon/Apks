package com.google.android.material.datepicker;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class v implements java.lang.Comparable<com.google.android.material.datepicker.v>, android.os.Parcelable {
    public static final android.os.Parcelable.Creator<com.google.android.material.datepicker.v> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.Calendar f54732a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f54733b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f54734c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f54735d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f54736e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f54737f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public java.lang.String f54738g;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements android.os.Parcelable.Creator<com.google.android.material.datepicker.v> {
        @Override // android.os.Parcelable.Creator
        public final com.google.android.material.datepicker.v createFromParcel(android.os.Parcel r1) {
                r0 = this;
                int r0 = r1.readInt()
                int r1 = r1.readInt()
                com.google.android.material.datepicker.v r0 = com.google.android.material.datepicker.v.a(r0, r1)
                return r0
        }

        @Override // android.os.Parcelable.Creator
        public final com.google.android.material.datepicker.v[] newArray(int r1) {
                r0 = this;
                com.google.android.material.datepicker.v[] r0 = new com.google.android.material.datepicker.v[r1]
                return r0
        }
    }

    static {
            com.google.android.material.datepicker.v$a r0 = new com.google.android.material.datepicker.v$a
            r0.<init>()
            com.google.android.material.datepicker.v.CREATOR = r0
            return
    }

    public v(java.util.Calendar r4) {
            r3 = this;
            r3.<init>()
            r0 = 5
            r1 = 1
            r4.set(r0, r1)
            java.util.Calendar r4 = com.google.android.material.datepicker.E.c(r4)
            r3.f54732a = r4
            r2 = 2
            int r2 = r4.get(r2)
            r3.f54733b = r2
            int r1 = r4.get(r1)
            r3.f54734c = r1
            r1 = 7
            int r1 = r4.getMaximum(r1)
            r3.f54735d = r1
            int r0 = r4.getActualMaximum(r0)
            r3.f54736e = r0
            long r0 = r4.getTimeInMillis()
            r3.f54737f = r0
            return
    }

    public static com.google.android.material.datepicker.v a(int r2, int r3) {
            r0 = 0
            java.util.Calendar r0 = com.google.android.material.datepicker.E.e(r0)
            r1 = 1
            r0.set(r1, r2)
            r2 = 2
            r0.set(r2, r3)
            com.google.android.material.datepicker.v r2 = new com.google.android.material.datepicker.v
            r2.<init>(r0)
            return r2
    }

    public static com.google.android.material.datepicker.v n(long r1) {
            r0 = 0
            java.util.Calendar r0 = com.google.android.material.datepicker.E.e(r0)
            r0.setTimeInMillis(r1)
            com.google.android.material.datepicker.v r1 = new com.google.android.material.datepicker.v
            r1.<init>(r0)
            return r1
    }

    @Override // java.lang.Comparable
    public final int compareTo(com.google.android.material.datepicker.v r1) {
            r0 = this;
            com.google.android.material.datepicker.v r1 = (com.google.android.material.datepicker.v) r1
            java.util.Calendar r0 = r0.f54732a
            java.util.Calendar r1 = r1.f54732a
            int r0 = r0.compareTo(r1)
            return r0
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
            boolean r1 = r5 instanceof com.google.android.material.datepicker.v
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.google.android.material.datepicker.v r5 = (com.google.android.material.datepicker.v) r5
            int r1 = r5.f54733b
            int r3 = r4.f54733b
            if (r3 != r1) goto L19
            int r4 = r4.f54734c
            int r5 = r5.f54734c
            if (r4 != r5) goto L19
            return r0
        L19:
            return r2
    }

    public final int hashCode() {
            r1 = this;
            int r0 = r1.f54733b
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            int r1 = r1.f54734c
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Object[] r1 = new java.lang.Object[]{r0, r1}
            int r1 = java.util.Arrays.hashCode(r1)
            return r1
    }

    public final java.lang.String o() {
            r4 = this;
            java.lang.String r0 = r4.f54738g
            if (r0 != 0) goto L1f
            java.util.Calendar r0 = r4.f54732a
            long r0 = r0.getTimeInMillis()
            java.util.Locale r2 = java.util.Locale.getDefault()
            java.lang.String r3 = "yMMMM"
            android.icu.text.DateFormat r2 = com.google.android.material.datepicker.E.b(r3, r2)
            java.util.Date r3 = new java.util.Date
            r3.<init>(r0)
            java.lang.String r0 = r2.format(r3)
            r4.f54738g = r0
        L1f:
            java.lang.String r4 = r4.f54738g
            return r4
    }

    public final int p(com.google.android.material.datepicker.v r3) {
            r2 = this;
            java.util.Calendar r0 = r2.f54732a
            boolean r0 = r0 instanceof java.util.GregorianCalendar
            if (r0 == 0) goto L14
            int r0 = r3.f54734c
            int r1 = r2.f54734c
            int r0 = r0 - r1
            int r0 = r0 * 12
            int r3 = r3.f54733b
            int r2 = r2.f54733b
            int r3 = r3 - r2
            int r3 = r3 + r0
            return r3
        L14:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "Only Gregorian calendars are supported."
            r2.<init>(r3)
            throw r2
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r1, int r2) {
            r0 = this;
            int r2 = r0.f54734c
            r1.writeInt(r2)
            int r0 = r0.f54733b
            r1.writeInt(r0)
            return
    }
}
