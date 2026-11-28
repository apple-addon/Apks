package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c6 extends com.google.android.gms.internal.measurement.AbstractC4643m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.gms.internal.measurement.C4566b f53706c;

    @Override // com.google.android.gms.internal.measurement.AbstractC4643m
    public final com.google.android.gms.internal.measurement.InterfaceC4671q a(com.google.android.gms.internal.measurement.C4646m2 r5, java.util.List<com.google.android.gms.internal.measurement.InterfaceC4671q> r6) {
            r4 = this;
            java.lang.String r0 = r4.f53814a
            r1 = 3
            com.google.android.gms.internal.measurement.C4735z1.e(r1, r0, r6)
            r0 = 0
            java.lang.Object r0 = r6.get(r0)
            com.google.android.gms.internal.measurement.q r0 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r0
            com.google.android.gms.internal.measurement.C r1 = r5.f53817b
            com.google.android.gms.internal.measurement.q r0 = r1.a(r5, r0)
            r0.e()
            r0 = 1
            java.lang.Object r1 = r6.get(r0)
            com.google.android.gms.internal.measurement.q r1 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r1
            com.google.android.gms.internal.measurement.C r2 = r5.f53817b
            com.google.android.gms.internal.measurement.q r1 = r2.a(r5, r1)
            boolean r2 = r1 instanceof com.google.android.gms.internal.measurement.r
            if (r2 == 0) goto Lc0
            r2 = 2
            java.lang.Object r6 = r6.get(r2)
            com.google.android.gms.internal.measurement.q r6 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r6
            com.google.android.gms.internal.measurement.C r2 = r5.f53817b
            com.google.android.gms.internal.measurement.q r5 = r2.a(r5, r6)
            boolean r6 = r5 instanceof com.google.android.gms.internal.measurement.C4664p
            if (r6 == 0) goto Lb8
            com.google.android.gms.internal.measurement.p r5 = (com.google.android.gms.internal.measurement.C4664p) r5
            java.util.HashMap r6 = r5.f53839a
            java.lang.String r2 = "type"
            boolean r6 = r6.containsKey(r2)
            if (r6 == 0) goto Lb0
            com.google.android.gms.internal.measurement.q r6 = r5.n(r2)
            java.lang.String r6 = r6.e()
            java.util.HashMap r2 = r5.f53839a
            java.lang.String r3 = "priority"
            boolean r2 = r2.containsKey(r3)
            if (r2 == 0) goto L67
            com.google.android.gms.internal.measurement.q r5 = r5.n(r3)
            java.lang.Double r5 = r5.d()
            double r2 = r5.doubleValue()
            int r5 = com.google.android.gms.internal.measurement.C4735z1.i(r2)
            goto L69
        L67:
            r5 = 1000(0x3e8, float:1.401E-42)
        L69:
            com.google.android.gms.internal.measurement.r r1 = (com.google.android.gms.internal.measurement.r) r1
            com.google.android.gms.internal.measurement.b r4 = r4.f53706c
            r4.getClass()
            java.lang.String r2 = "create"
            boolean r2 = r2.equals(r6)
            if (r2 == 0) goto L7b
            java.util.TreeMap<java.lang.Integer, com.google.android.gms.internal.measurement.r> r4 = r4.f53687b
            goto L85
        L7b:
            java.lang.String r2 = "edit"
            boolean r2 = r2.equals(r6)
            if (r2 == 0) goto La4
            java.util.TreeMap<java.lang.Integer, com.google.android.gms.internal.measurement.r> r4 = r4.f53686a
        L85:
            java.lang.Integer r6 = java.lang.Integer.valueOf(r5)
            boolean r6 = r4.containsKey(r6)
            if (r6 == 0) goto L9a
            java.lang.Object r5 = r4.lastKey()
            java.lang.Integer r5 = (java.lang.Integer) r5
            int r5 = r5.intValue()
            int r5 = r5 + r0
        L9a:
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            r4.put(r5, r1)
            com.google.android.gms.internal.measurement.x r4 = com.google.android.gms.internal.measurement.InterfaceC4671q.f53848v
            return r4
        La4:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "Unknown callback type: "
            java.lang.String r5 = A.b.e(r5, r6)
            r4.<init>(r5)
            throw r4
        Lb0:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r5 = "Undefined rule type"
            r4.<init>(r5)
            throw r4
        Lb8:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r5 = "Invalid callback params"
            r4.<init>(r5)
            throw r4
        Lc0:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r5 = "Invalid callback type"
            r4.<init>(r5)
            throw r4
    }
}
