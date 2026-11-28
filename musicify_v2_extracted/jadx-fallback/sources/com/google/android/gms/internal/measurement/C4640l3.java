package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.l3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4640l3 extends com.google.android.gms.internal.measurement.AbstractC4643m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.gms.internal.measurement.C4580d f53807c;

    public C4640l3(com.google.android.gms.internal.measurement.C4580d r2) {
            r1 = this;
            java.lang.String r0 = "internal.eventLogger"
            r1.<init>(r0)
            r1.f53807c = r2
            return
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4643m
    public final com.google.android.gms.internal.measurement.InterfaceC4671q a(com.google.android.gms.internal.measurement.C4646m2 r8, java.util.List<com.google.android.gms.internal.measurement.InterfaceC4671q> r9) {
            r7 = this;
            java.lang.String r0 = r7.f53814a
            r1 = 3
            com.google.android.gms.internal.measurement.C4735z1.e(r1, r0, r9)
            r0 = 0
            java.lang.Object r0 = r9.get(r0)
            com.google.android.gms.internal.measurement.q r0 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r0
            com.google.android.gms.internal.measurement.C r1 = r8.f53817b
            com.google.android.gms.internal.measurement.q r0 = r1.a(r8, r0)
            java.lang.String r0 = r0.e()
            r1 = 1
            java.lang.Object r1 = r9.get(r1)
            com.google.android.gms.internal.measurement.q r1 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r1
            com.google.android.gms.internal.measurement.C r2 = r8.f53817b
            com.google.android.gms.internal.measurement.q r1 = r2.a(r8, r1)
            java.lang.Double r1 = r1.d()
            double r1 = r1.doubleValue()
            double r1 = com.google.android.gms.internal.measurement.C4735z1.a(r1)
            long r1 = (long) r1
            r3 = 2
            java.lang.Object r9 = r9.get(r3)
            com.google.android.gms.internal.measurement.q r9 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r9
            com.google.android.gms.internal.measurement.C r3 = r8.f53817b
            com.google.android.gms.internal.measurement.q r8 = r3.a(r8, r9)
            boolean r9 = r8 instanceof com.google.android.gms.internal.measurement.C4664p
            if (r9 == 0) goto L49
            com.google.android.gms.internal.measurement.p r8 = (com.google.android.gms.internal.measurement.C4664p) r8
            java.util.HashMap r8 = com.google.android.gms.internal.measurement.C4735z1.d(r8)
            goto L4e
        L49:
            java.util.HashMap r8 = new java.util.HashMap
            r8.<init>()
        L4e:
            com.google.android.gms.internal.measurement.d r7 = r7.f53807c
            r7.getClass()
            java.util.HashMap r9 = new java.util.HashMap
            r9.<init>()
            java.util.Set r3 = r8.keySet()
            java.util.Iterator r3 = r3.iterator()
        L60:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L88
            java.lang.Object r4 = r3.next()
            java.lang.String r4 = (java.lang.String) r4
            com.google.android.gms.internal.measurement.e r5 = r7.f53707a
            java.util.HashMap r5 = r5.f53719c
            boolean r6 = r5.containsKey(r4)
            if (r6 == 0) goto L7b
            java.lang.Object r5 = r5.get(r4)
            goto L7c
        L7b:
            r5 = 0
        L7c:
            java.lang.Object r6 = r8.get(r4)
            java.lang.Object r5 = com.google.android.gms.internal.measurement.C4587e.a(r4, r5, r6)
            r9.put(r4, r5)
            goto L60
        L88:
            java.util.ArrayList r7 = r7.f53709c
            com.google.android.gms.internal.measurement.e r8 = new com.google.android.gms.internal.measurement.e
            r8.<init>(r0, r1, r9)
            r7.add(r8)
            com.google.android.gms.internal.measurement.x r7 = com.google.android.gms.internal.measurement.InterfaceC4671q.f53848v
            return r7
    }
}
