package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.gms.internal.measurement.U0 f53379a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.google.android.gms.internal.measurement.C4646m2 f53380b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.gms.internal.measurement.C4580d f53381c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.gms.internal.measurement.C4566b f53382d;

    public A() {
            r7 = this;
            com.google.android.gms.internal.measurement.U0 r0 = new com.google.android.gms.internal.measurement.U0
            r0.<init>()
            r7.<init>()
            r7.f53379a = r0
            com.google.android.gms.internal.measurement.m2 r1 = r0.f53610b
            com.google.android.gms.internal.measurement.m2 r1 = r1.d()
            r7.f53380b = r1
            com.google.android.gms.internal.measurement.d r1 = new com.google.android.gms.internal.measurement.d
            r1.<init>()
            com.google.android.gms.internal.measurement.e r2 = new com.google.android.gms.internal.measurement.e
            java.lang.String r3 = ""
            r4 = 0
            r6 = 0
            r2.<init>(r3, r4, r6)
            r1.f53707a = r2
            com.google.android.gms.internal.measurement.e r2 = new com.google.android.gms.internal.measurement.e
            r2.<init>(r3, r4, r6)
            r1.f53708b = r2
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r1.f53709c = r2
            r7.f53381c = r1
            com.google.android.gms.internal.measurement.b r1 = new com.google.android.gms.internal.measurement.b
            r1.<init>()
            r7.f53382d = r1
            com.google.android.gms.internal.measurement.a r1 = new com.google.android.gms.internal.measurement.a
            r1.<init>()
            r1.f53674a = r7
            com.google.android.gms.internal.measurement.K3 r0 = r0.f53612d
            java.util.HashMap r2 = r0.f53473a
            java.lang.String r3 = "internal.registerCallback"
            r2.put(r3, r1)
            com.google.android.gms.internal.measurement.i0 r1 = new com.google.android.gms.internal.measurement.i0
            r1.<init>()
            r1.f53780a = r7
            java.util.HashMap r7 = r0.f53473a
            java.lang.String r0 = "internal.eventLogger"
            r7.put(r0, r1)
            return
    }

    public final void a(com.google.android.gms.internal.measurement.C4583d2 r7) throws com.google.android.gms.internal.measurement.Y {
            r6 = this;
            com.google.android.gms.internal.measurement.U0 r0 = r6.f53379a
            com.google.android.gms.internal.measurement.m2 r1 = r0.f53610b     // Catch: java.lang.Throwable -> Lb8
            com.google.android.gms.internal.measurement.m2 r1 = r1.d()     // Catch: java.lang.Throwable -> Lb8
            r6.f53380b = r1     // Catch: java.lang.Throwable -> Lb8
            com.google.android.gms.internal.measurement.C3 r1 = r7.u()     // Catch: java.lang.Throwable -> Lb8
            com.google.android.gms.internal.measurement.m2 r2 = r6.f53380b     // Catch: java.lang.Throwable -> Lb8
            r3 = 0
            com.google.android.gms.internal.measurement.e2[] r3 = new com.google.android.gms.internal.measurement.C4590e2[r3]     // Catch: java.lang.Throwable -> Lb8
            java.lang.Object[] r1 = r1.toArray(r3)     // Catch: java.lang.Throwable -> Lb8
            com.google.android.gms.internal.measurement.e2[] r1 = (com.google.android.gms.internal.measurement.C4590e2[]) r1     // Catch: java.lang.Throwable -> Lb8
            com.google.android.gms.internal.measurement.q r1 = r0.a(r2, r1)     // Catch: java.lang.Throwable -> Lb8
            boolean r1 = r1 instanceof com.google.android.gms.internal.measurement.C4629k     // Catch: java.lang.Throwable -> Lb8
            if (r1 != 0) goto Lb0
            com.google.android.gms.internal.measurement.b2 r7 = r7.t()     // Catch: java.lang.Throwable -> Lb8
            java.util.List r7 = r7.v()     // Catch: java.lang.Throwable -> Lb8
            java.util.Iterator r7 = r7.iterator()     // Catch: java.lang.Throwable -> Lb8
        L2d:
            boolean r1 = r7.hasNext()     // Catch: java.lang.Throwable -> Lb8
            if (r1 == 0) goto Laf
            java.lang.Object r1 = r7.next()     // Catch: java.lang.Throwable -> Lb8
            com.google.android.gms.internal.measurement.c2 r1 = (com.google.android.gms.internal.measurement.C4576c2) r1     // Catch: java.lang.Throwable -> Lb8
            com.google.android.gms.internal.measurement.C3 r2 = r1.u()     // Catch: java.lang.Throwable -> Lb8
            java.lang.String r1 = r1.t()     // Catch: java.lang.Throwable -> Lb8
            java.util.Iterator r2 = r2.iterator()     // Catch: java.lang.Throwable -> Lb8
        L45:
            boolean r3 = r2.hasNext()     // Catch: java.lang.Throwable -> Lb8
            if (r3 == 0) goto L2d
            java.lang.Object r3 = r2.next()     // Catch: java.lang.Throwable -> Lb8
            com.google.android.gms.internal.measurement.e2 r3 = (com.google.android.gms.internal.measurement.C4590e2) r3     // Catch: java.lang.Throwable -> Lb8
            com.google.android.gms.internal.measurement.m2 r4 = r6.f53380b     // Catch: java.lang.Throwable -> Lb8
            com.google.android.gms.internal.measurement.e2[] r3 = new com.google.android.gms.internal.measurement.C4590e2[]{r3}     // Catch: java.lang.Throwable -> Lb8
            com.google.android.gms.internal.measurement.q r3 = r0.a(r4, r3)     // Catch: java.lang.Throwable -> Lb8
            boolean r4 = r3 instanceof com.google.android.gms.internal.measurement.C4664p     // Catch: java.lang.Throwable -> Lb8
            if (r4 == 0) goto La7
            com.google.android.gms.internal.measurement.m2 r4 = r6.f53380b     // Catch: java.lang.Throwable -> Lb8
            boolean r5 = r4.f(r1)     // Catch: java.lang.Throwable -> Lb8
            if (r5 != 0) goto L69
            r4 = 0
            goto L73
        L69:
            com.google.android.gms.internal.measurement.q r4 = r4.c(r1)     // Catch: java.lang.Throwable -> Lb8
            boolean r5 = r4 instanceof com.google.android.gms.internal.measurement.AbstractC4643m     // Catch: java.lang.Throwable -> Lb8
            if (r5 == 0) goto L93
            com.google.android.gms.internal.measurement.m r4 = (com.google.android.gms.internal.measurement.AbstractC4643m) r4     // Catch: java.lang.Throwable -> Lb8
        L73:
            if (r4 == 0) goto L7f
            com.google.android.gms.internal.measurement.m2 r5 = r6.f53380b     // Catch: java.lang.Throwable -> Lb8
            java.util.List r3 = java.util.Collections.singletonList(r3)     // Catch: java.lang.Throwable -> Lb8
            r4.a(r5, r3)     // Catch: java.lang.Throwable -> Lb8
            goto L45
        L7f:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> Lb8
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lb8
            java.lang.String r0 = "Rule function is undefined: "
            r7.<init>(r0)     // Catch: java.lang.Throwable -> Lb8
            r7.append(r1)     // Catch: java.lang.Throwable -> Lb8
            java.lang.String r7 = r7.toString()     // Catch: java.lang.Throwable -> Lb8
            r6.<init>(r7)     // Catch: java.lang.Throwable -> Lb8
            throw r6     // Catch: java.lang.Throwable -> Lb8
        L93:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> Lb8
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lb8
            java.lang.String r0 = "Invalid function name: "
            r7.<init>(r0)     // Catch: java.lang.Throwable -> Lb8
            r7.append(r1)     // Catch: java.lang.Throwable -> Lb8
            java.lang.String r7 = r7.toString()     // Catch: java.lang.Throwable -> Lb8
            r6.<init>(r7)     // Catch: java.lang.Throwable -> Lb8
            throw r6     // Catch: java.lang.Throwable -> Lb8
        La7:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException     // Catch: java.lang.Throwable -> Lb8
            java.lang.String r7 = "Invalid rule definition"
            r6.<init>(r7)     // Catch: java.lang.Throwable -> Lb8
            throw r6     // Catch: java.lang.Throwable -> Lb8
        Laf:
            return
        Lb0:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> Lb8
            java.lang.String r7 = "Program loading failed"
            r6.<init>(r7)     // Catch: java.lang.Throwable -> Lb8
            throw r6     // Catch: java.lang.Throwable -> Lb8
        Lb8:
            r6 = move-exception
            com.google.android.gms.internal.measurement.Y r7 = new com.google.android.gms.internal.measurement.Y
            r7.<init>(r6)
            throw r7
    }

    public final boolean b(com.google.android.gms.internal.measurement.C4587e r6) throws com.google.android.gms.internal.measurement.Y {
            r5 = this;
            com.google.android.gms.internal.measurement.d r0 = r5.f53381c
            r0.f53707a = r6     // Catch: java.lang.Throwable -> L4b
            java.lang.Object r6 = r6.clone()     // Catch: java.lang.Throwable -> L4b
            com.google.android.gms.internal.measurement.e r6 = (com.google.android.gms.internal.measurement.C4587e) r6     // Catch: java.lang.Throwable -> L4b
            r0.f53708b = r6     // Catch: java.lang.Throwable -> L4b
            java.util.ArrayList r6 = r0.f53709c     // Catch: java.lang.Throwable -> L4b
            r6.clear()     // Catch: java.lang.Throwable -> L4b
            com.google.android.gms.internal.measurement.U0 r6 = r5.f53379a     // Catch: java.lang.Throwable -> L4b
            com.google.android.gms.internal.measurement.m2 r6 = r6.f53611c     // Catch: java.lang.Throwable -> L4b
            java.lang.String r1 = "runtime.counter"
            com.google.android.gms.internal.measurement.j r2 = new com.google.android.gms.internal.measurement.j     // Catch: java.lang.Throwable -> L4b
            r3 = 0
            java.lang.Double r3 = java.lang.Double.valueOf(r3)     // Catch: java.lang.Throwable -> L4b
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L4b
            r6.g(r1, r2)     // Catch: java.lang.Throwable -> L4b
            com.google.android.gms.internal.measurement.b r6 = r5.f53382d     // Catch: java.lang.Throwable -> L4b
            com.google.android.gms.internal.measurement.m2 r1 = r5.f53380b     // Catch: java.lang.Throwable -> L4b
            com.google.android.gms.internal.measurement.m2 r1 = r1.d()     // Catch: java.lang.Throwable -> L4b
            r6.a(r1, r0)     // Catch: java.lang.Throwable -> L4b
            com.google.android.gms.internal.measurement.d r6 = r5.f53381c     // Catch: java.lang.Throwable -> L4b
            com.google.android.gms.internal.measurement.e r0 = r6.f53708b     // Catch: java.lang.Throwable -> L4b
            com.google.android.gms.internal.measurement.e r6 = r6.f53707a     // Catch: java.lang.Throwable -> L4b
            boolean r6 = r0.equals(r6)     // Catch: java.lang.Throwable -> L4b
            if (r6 == 0) goto L49
            com.google.android.gms.internal.measurement.d r5 = r5.f53381c     // Catch: java.lang.Throwable -> L4b
            java.util.ArrayList r5 = r5.f53709c     // Catch: java.lang.Throwable -> L4b
            boolean r5 = r5.isEmpty()     // Catch: java.lang.Throwable -> L4b
            if (r5 != 0) goto L47
            goto L49
        L47:
            r5 = 0
            return r5
        L49:
            r5 = 1
            return r5
        L4b:
            r5 = move-exception
            com.google.android.gms.internal.measurement.Y r6 = new com.google.android.gms.internal.measurement.Y
            r6.<init>(r5)
            throw r6
    }
}
