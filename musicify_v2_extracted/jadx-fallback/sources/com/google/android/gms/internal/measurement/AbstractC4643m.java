package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC4643m implements com.google.android.gms.internal.measurement.InterfaceC4636l, com.google.android.gms.internal.measurement.InterfaceC4671q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f53814a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.HashMap f53815b;

    public AbstractC4643m(java.lang.String r2) {
            r1 = this;
            r1.<init>()
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1.f53815b = r0
            r1.f53814a = r2
            return
    }

    public abstract com.google.android.gms.internal.measurement.InterfaceC4671q a(com.google.android.gms.internal.measurement.C4646m2 r1, java.util.List<com.google.android.gms.internal.measurement.InterfaceC4671q> r2);

    @Override // com.google.android.gms.internal.measurement.InterfaceC4671q
    public com.google.android.gms.internal.measurement.InterfaceC4671q c() {
            r0 = this;
            return r0
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4671q
    public final java.lang.Double d() {
            r2 = this;
            r0 = 9221120237041090560(0x7ff8000000000000, double:NaN)
            java.lang.Double r2 = java.lang.Double.valueOf(r0)
            return r2
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4671q
    public final java.lang.String e() {
            r0 = this;
            java.lang.String r0 = r0.f53814a
            return r0
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L4
            r2 = 1
            return r2
        L4:
            boolean r0 = r3 instanceof com.google.android.gms.internal.measurement.AbstractC4643m
            r1 = 0
            if (r0 != 0) goto La
            return r1
        La:
            com.google.android.gms.internal.measurement.m r3 = (com.google.android.gms.internal.measurement.AbstractC4643m) r3
            java.lang.String r2 = r2.f53814a
            if (r2 == 0) goto L17
            java.lang.String r3 = r3.f53814a
            boolean r2 = r2.equals(r3)
            return r2
        L17:
            return r1
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4671q
    public final java.lang.Boolean f() {
            r0 = this;
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            return r0
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4671q
    public final java.util.Iterator<com.google.android.gms.internal.measurement.InterfaceC4671q> g() {
            r1 = this;
            java.util.HashMap r1 = r1.f53815b
            java.util.Set r1 = r1.keySet()
            java.util.Iterator r1 = r1.iterator()
            com.google.android.gms.internal.measurement.n r0 = new com.google.android.gms.internal.measurement.n
            r0.<init>(r1)
            return r0
    }

    public final int hashCode() {
            r0 = this;
            java.lang.String r0 = r0.f53814a
            if (r0 == 0) goto L9
            int r0 = r0.hashCode()
            return r0
        L9:
            r0 = 0
            return r0
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4636l
    public final com.google.android.gms.internal.measurement.InterfaceC4671q n(java.lang.String r2) {
            r1 = this;
            java.util.HashMap r1 = r1.f53815b
            boolean r0 = r1.containsKey(r2)
            if (r0 == 0) goto Lf
            java.lang.Object r1 = r1.get(r2)
            com.google.android.gms.internal.measurement.q r1 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r1
            return r1
        Lf:
            com.google.android.gms.internal.measurement.x r1 = com.google.android.gms.internal.measurement.InterfaceC4671q.f53848v
            return r1
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4636l
    public final boolean q(java.lang.String r1) {
            r0 = this;
            java.util.HashMap r0 = r0.f53815b
            boolean r0 = r0.containsKey(r1)
            return r0
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4671q
    public final com.google.android.gms.internal.measurement.InterfaceC4671q r(java.lang.String r2, com.google.android.gms.internal.measurement.C4646m2 r3, java.util.ArrayList r4) {
            r1 = this;
            java.lang.String r0 = "toString"
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L10
            com.google.android.gms.internal.measurement.s r2 = new com.google.android.gms.internal.measurement.s
            java.lang.String r1 = r1.f53814a
            r2.<init>(r1)
            return r2
        L10:
            com.google.android.gms.internal.measurement.s r0 = new com.google.android.gms.internal.measurement.s
            r0.<init>(r2)
            com.google.android.gms.internal.measurement.q r1 = B3.h.r(r1, r0, r3, r4)
            return r1
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4636l
    public final void s(java.lang.String r1, com.google.android.gms.internal.measurement.InterfaceC4671q r2) {
            r0 = this;
            java.util.HashMap r0 = r0.f53815b
            if (r2 != 0) goto L8
            r0.remove(r1)
            return
        L8:
            r0.put(r1, r2)
            return
    }
}
