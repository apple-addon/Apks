package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4587e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Uf.L<java.lang.String> f53716d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.lang.String f53717a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f53718b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.HashMap f53719c;

    static {
            r0 = 3
            java.lang.String r1 = "_syn"
            java.lang.String r2 = "_err"
            java.lang.String r3 = "_el"
            java.lang.Object[] r1 = new java.lang.Object[]{r1, r2, r3}
            Uf.L r0 = Uf.L.u(r0, r1)
            com.google.android.gms.internal.measurement.C4587e.f53716d = r0
            return
    }

    public C4587e(java.lang.String r1, long r2, java.util.HashMap r4) {
            r0 = this;
            r0.<init>()
            r0.f53717a = r1
            r0.f53718b = r2
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            r0.f53719c = r1
            if (r4 == 0) goto L13
            r1.putAll(r4)
        L13:
            return
    }

    public static java.lang.Object a(java.lang.String r1, java.lang.Object r2, java.lang.Object r3) {
            Uf.L<java.lang.String> r0 = com.google.android.gms.internal.measurement.C4587e.f53716d
            boolean r0 = r0.contains(r1)
            if (r0 == 0) goto L1b
            boolean r0 = r3 instanceof java.lang.Double
            if (r0 == 0) goto L1b
            java.lang.Double r3 = (java.lang.Double) r3
            double r1 = r3.doubleValue()
            long r1 = java.lang.Math.round(r1)
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            return r1
        L1b:
            java.lang.String r0 = "_"
            boolean r1 = r1.startsWith(r0)
            if (r1 == 0) goto L2b
            boolean r1 = r2 instanceof java.lang.String
            if (r1 == 0) goto L28
            return r3
        L28:
            if (r2 == 0) goto L4c
            return r2
        L2b:
            boolean r1 = r2 instanceof java.lang.Double
            if (r1 == 0) goto L30
            return r3
        L30:
            boolean r1 = r2 instanceof java.lang.Long
            if (r1 == 0) goto L43
            java.lang.Double r3 = (java.lang.Double) r3
            double r1 = r3.doubleValue()
            long r1 = java.lang.Math.round(r1)
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            return r1
        L43:
            boolean r1 = r2 instanceof java.lang.String
            if (r1 == 0) goto L4c
            java.lang.String r1 = r3.toString()
            return r1
        L4c:
            return r3
    }

    public final /* synthetic */ java.lang.Object clone() throws java.lang.CloneNotSupportedException {
            r5 = this;
            com.google.android.gms.internal.measurement.e r0 = new com.google.android.gms.internal.measurement.e
            java.lang.String r1 = r5.f53717a
            java.util.HashMap r2 = new java.util.HashMap
            java.util.HashMap r3 = r5.f53719c
            r2.<init>(r3)
            long r3 = r5.f53718b
            r0.<init>(r1, r3, r2)
            return r0
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            if (r4 != r5) goto L4
            r4 = 1
            return r4
        L4:
            boolean r0 = r5 instanceof com.google.android.gms.internal.measurement.C4587e
            if (r0 != 0) goto L9
            goto L1e
        L9:
            com.google.android.gms.internal.measurement.e r5 = (com.google.android.gms.internal.measurement.C4587e) r5
            long r0 = r5.f53718b
            long r2 = r4.f53718b
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 == 0) goto L14
            goto L1e
        L14:
            java.lang.String r0 = r4.f53717a
            java.lang.String r1 = r5.f53717a
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L20
        L1e:
            r4 = 0
            return r4
        L20:
            java.util.HashMap r4 = r4.f53719c
            java.util.HashMap r5 = r5.f53719c
            boolean r4 = r4.equals(r5)
            return r4
    }

    public final int hashCode() {
            r5 = this;
            java.lang.String r0 = r5.f53717a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            long r1 = r5.f53718b
            r3 = 32
            long r3 = r1 >>> r3
            long r1 = r1 ^ r3
            int r1 = (int) r1
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.util.HashMap r5 = r5.f53719c
            int r5 = r5.hashCode()
            int r5 = r5 + r0
            return r5
    }

    public final java.lang.String toString() {
            r4 = this;
            java.lang.String r0 = r4.f53717a
            java.util.HashMap r1 = r4.f53719c
            java.lang.String r1 = java.lang.String.valueOf(r1)
            java.lang.String r2 = "Event{name='"
            java.lang.String r3 = "', timestamp="
            java.lang.StringBuilder r0 = H.C1151a.h(r2, r0, r3)
            long r2 = r4.f53718b
            r0.append(r2)
            java.lang.String r4 = ", params="
            r0.append(r4)
            r0.append(r1)
            java.lang.String r4 = "}"
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            return r4
    }
}
