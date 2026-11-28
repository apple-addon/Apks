package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class r extends com.google.android.gms.internal.measurement.AbstractC4643m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.ArrayList f53868c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.ArrayList f53869d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.gms.internal.measurement.C4646m2 f53870e;

    public r(com.google.android.gms.internal.measurement.r r3) {
            r2 = this;
            java.lang.String r0 = r3.f53814a
            r2.<init>(r0)
            java.util.ArrayList r0 = new java.util.ArrayList
            java.util.ArrayList r1 = r3.f53868c
            int r1 = r1.size()
            r0.<init>(r1)
            r2.f53868c = r0
            java.util.ArrayList r1 = r3.f53868c
            r0.addAll(r1)
            java.util.ArrayList r0 = new java.util.ArrayList
            java.util.ArrayList r1 = r3.f53869d
            int r1 = r1.size()
            r0.<init>(r1)
            r2.f53869d = r0
            java.util.ArrayList r1 = r3.f53869d
            r0.addAll(r1)
            com.google.android.gms.internal.measurement.m2 r3 = r3.f53870e
            r2.f53870e = r3
            return
    }

    public r(java.lang.String r1, java.util.ArrayList r2, java.util.List r3, com.google.android.gms.internal.measurement.C4646m2 r4) {
            r0 = this;
            r0.<init>(r1)
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r0.f53868c = r1
            r0.f53870e = r4
            boolean r1 = r2.isEmpty()
            if (r1 != 0) goto L2c
            java.util.Iterator r1 = r2.iterator()
        L16:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L2c
            java.lang.Object r2 = r1.next()
            com.google.android.gms.internal.measurement.q r2 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r2
            java.util.ArrayList r4 = r0.f53868c
            java.lang.String r2 = r2.e()
            r4.add(r2)
            goto L16
        L2c:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>(r3)
            r0.f53869d = r1
            return
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4643m
    public final com.google.android.gms.internal.measurement.InterfaceC4671q a(com.google.android.gms.internal.measurement.C4646m2 r6, java.util.List<com.google.android.gms.internal.measurement.InterfaceC4671q> r7) {
            r5 = this;
            com.google.android.gms.internal.measurement.m2 r0 = r5.f53870e
            com.google.android.gms.internal.measurement.m2 r0 = r0.d()
            r1 = 0
        L7:
            java.util.ArrayList r2 = r5.f53868c
            int r3 = r2.size()
            com.google.android.gms.internal.measurement.x r4 = com.google.android.gms.internal.measurement.InterfaceC4671q.f53848v
            if (r1 >= r3) goto L39
            int r3 = r7.size()
            if (r1 >= r3) goto L2d
            java.lang.Object r2 = r2.get(r1)
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r3 = r7.get(r1)
            com.google.android.gms.internal.measurement.q r3 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r3
            com.google.android.gms.internal.measurement.C r4 = r6.f53817b
            com.google.android.gms.internal.measurement.q r3 = r4.a(r6, r3)
            r0.e(r2, r3)
            goto L36
        L2d:
            java.lang.Object r2 = r2.get(r1)
            java.lang.String r2 = (java.lang.String) r2
            r0.e(r2, r4)
        L36:
            int r1 = r1 + 1
            goto L7
        L39:
            java.util.ArrayList r5 = r5.f53869d
            java.util.Iterator r5 = r5.iterator()
        L3f:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L62
            java.lang.Object r6 = r5.next()
            com.google.android.gms.internal.measurement.q r6 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r6
            com.google.android.gms.internal.measurement.C r7 = r0.f53817b
            com.google.android.gms.internal.measurement.q r1 = r7.a(r0, r6)
            boolean r2 = r1 instanceof com.google.android.gms.internal.measurement.C4691t
            if (r2 == 0) goto L59
            com.google.android.gms.internal.measurement.q r1 = r7.a(r0, r6)
        L59:
            boolean r6 = r1 instanceof com.google.android.gms.internal.measurement.C4629k
            if (r6 == 0) goto L3f
            com.google.android.gms.internal.measurement.k r1 = (com.google.android.gms.internal.measurement.C4629k) r1
            com.google.android.gms.internal.measurement.q r5 = r1.f53792a
            return r5
        L62:
            return r4
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4643m, com.google.android.gms.internal.measurement.InterfaceC4671q
    public final com.google.android.gms.internal.measurement.InterfaceC4671q c() {
            r1 = this;
            com.google.android.gms.internal.measurement.r r0 = new com.google.android.gms.internal.measurement.r
            r0.<init>(r1)
            return r0
    }
}
