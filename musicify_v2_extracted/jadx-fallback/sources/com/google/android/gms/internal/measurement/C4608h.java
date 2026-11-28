package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4608h implements com.google.android.gms.internal.measurement.InterfaceC4671q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f53764a;

    public C4608h(java.lang.Boolean r1) {
            r0 = this;
            r0.<init>()
            if (r1 != 0) goto L9
            r1 = 0
            r0.f53764a = r1
            return
        L9:
            boolean r1 = r1.booleanValue()
            r0.f53764a = r1
            return
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4671q
    public final com.google.android.gms.internal.measurement.InterfaceC4671q c() {
            r1 = this;
            com.google.android.gms.internal.measurement.h r0 = new com.google.android.gms.internal.measurement.h
            boolean r1 = r1.f53764a
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r0.<init>(r1)
            return r0
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4671q
    public final java.lang.Double d() {
            r2 = this;
            boolean r2 = r2.f53764a
            if (r2 == 0) goto L7
            r0 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            goto L9
        L7:
            r0 = 0
        L9:
            java.lang.Double r2 = java.lang.Double.valueOf(r0)
            return r2
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4671q
    public final java.lang.String e() {
            r0 = this;
            boolean r0 = r0.f53764a
            java.lang.String r0 = java.lang.Boolean.toString(r0)
            return r0
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof com.google.android.gms.internal.measurement.C4608h
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.google.android.gms.internal.measurement.h r4 = (com.google.android.gms.internal.measurement.C4608h) r4
            boolean r3 = r3.f53764a
            boolean r4 = r4.f53764a
            if (r3 != r4) goto L13
            return r0
        L13:
            return r2
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4671q
    public final java.lang.Boolean f() {
            r0 = this;
            boolean r0 = r0.f53764a
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4671q
    public final java.util.Iterator<com.google.android.gms.internal.measurement.InterfaceC4671q> g() {
            r0 = this;
            r0 = 0
            return r0
    }

    public final int hashCode() {
            r0 = this;
            boolean r0 = r0.f53764a
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            int r0 = r0.hashCode()
            return r0
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4671q
    public final com.google.android.gms.internal.measurement.InterfaceC4671q r(java.lang.String r2, com.google.android.gms.internal.measurement.C4646m2 r3, java.util.ArrayList r4) {
            r1 = this;
            java.lang.String r3 = "toString"
            boolean r3 = r3.equals(r2)
            boolean r1 = r1.f53764a
            if (r3 == 0) goto L14
            com.google.android.gms.internal.measurement.s r2 = new com.google.android.gms.internal.measurement.s
            java.lang.String r1 = java.lang.Boolean.toString(r1)
            r2.<init>(r1)
            return r2
        L14:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r1 = java.lang.Boolean.toString(r1)
            java.lang.String r4 = "."
            java.lang.String r0 = " is not a function."
            java.lang.String r1 = I3.C1283d.d(r1, r4, r2, r0)
            r3.<init>(r1)
            throw r3
    }

    public final java.lang.String toString() {
            r0 = this;
            boolean r0 = r0.f53764a
            java.lang.String r0 = java.lang.String.valueOf(r0)
            return r0
    }
}
