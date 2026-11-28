package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.p4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4669p4 extends com.google.android.gms.internal.measurement.C4664p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.gms.internal.measurement.C4580d f53841b;

    public C4669p4(com.google.android.gms.internal.measurement.C4580d r1) {
            r0 = this;
            r0.<init>()
            r0.f53841b = r1
            return
    }

    @Override // com.google.android.gms.internal.measurement.C4664p, com.google.android.gms.internal.measurement.InterfaceC4671q
    public final com.google.android.gms.internal.measurement.InterfaceC4671q r(java.lang.String r13, com.google.android.gms.internal.measurement.C4646m2 r14, java.util.ArrayList r15) {
            r12 = this;
            java.lang.String r0 = "setEventName"
            java.lang.String r1 = "setParamValue"
            java.lang.String r2 = "getParams"
            r3 = 2
            java.lang.String r4 = "getParamValue"
            java.lang.String r5 = "getTimestamp"
            java.lang.String r6 = "getEventName"
            r7 = 1
            com.google.android.gms.internal.measurement.d r8 = r12.f53841b
            r9 = 0
            r10 = -1
            int r11 = r13.hashCode()
            switch(r11) {
                case 21624207: goto L47;
                case 45521504: goto L3e;
                case 146575578: goto L35;
                case 700587132: goto L2c;
                case 920706790: goto L23;
                case 1570616835: goto L1a;
                default: goto L19;
            }
        L19:
            goto L4f
        L1a:
            boolean r11 = r13.equals(r0)
            if (r11 != 0) goto L21
            goto L4f
        L21:
            r10 = 5
            goto L4f
        L23:
            boolean r11 = r13.equals(r1)
            if (r11 != 0) goto L2a
            goto L4f
        L2a:
            r10 = 4
            goto L4f
        L2c:
            boolean r11 = r13.equals(r2)
            if (r11 != 0) goto L33
            goto L4f
        L33:
            r10 = 3
            goto L4f
        L35:
            boolean r11 = r13.equals(r4)
            if (r11 != 0) goto L3c
            goto L4f
        L3c:
            r10 = r3
            goto L4f
        L3e:
            boolean r11 = r13.equals(r5)
            if (r11 != 0) goto L45
            goto L4f
        L45:
            r10 = r7
            goto L4f
        L47:
            boolean r11 = r13.equals(r6)
            if (r11 != 0) goto L4e
            goto L4f
        L4e:
            r10 = r9
        L4f:
            switch(r10) {
                case 0: goto L130;
                case 1: goto L11e;
                case 2: goto Lf6;
                case 3: goto Lc9;
                case 4: goto L90;
                case 5: goto L57;
                default: goto L52;
            }
        L52:
            com.google.android.gms.internal.measurement.q r12 = super.r(r13, r14, r15)
            return r12
        L57:
            com.google.android.gms.internal.measurement.C4735z1.e(r7, r0, r15)
            java.lang.Object r12 = r15.get(r9)
            com.google.android.gms.internal.measurement.q r12 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r12
            com.google.android.gms.internal.measurement.C r13 = r14.f53817b
            com.google.android.gms.internal.measurement.q r12 = r13.a(r14, r12)
            com.google.android.gms.internal.measurement.x r13 = com.google.android.gms.internal.measurement.InterfaceC4671q.f53848v
            boolean r13 = r13.equals(r12)
            if (r13 != 0) goto L88
            com.google.android.gms.internal.measurement.o r13 = com.google.android.gms.internal.measurement.InterfaceC4671q.w
            boolean r13 = r13.equals(r12)
            if (r13 != 0) goto L88
            com.google.android.gms.internal.measurement.e r13 = r8.f53708b
            java.lang.String r14 = r12.e()
            r13.f53717a = r14
            com.google.android.gms.internal.measurement.s r13 = new com.google.android.gms.internal.measurement.s
            java.lang.String r12 = r12.e()
            r13.<init>(r12)
            return r13
        L88:
            java.lang.IllegalArgumentException r12 = new java.lang.IllegalArgumentException
            java.lang.String r13 = "Illegal event name"
            r12.<init>(r13)
            throw r12
        L90:
            com.google.android.gms.internal.measurement.C4735z1.e(r3, r1, r15)
            java.lang.Object r12 = r15.get(r9)
            com.google.android.gms.internal.measurement.q r12 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r12
            com.google.android.gms.internal.measurement.C r13 = r14.f53817b
            com.google.android.gms.internal.measurement.q r12 = r13.a(r14, r12)
            java.lang.String r12 = r12.e()
            java.lang.Object r13 = r15.get(r7)
            com.google.android.gms.internal.measurement.q r13 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r13
            com.google.android.gms.internal.measurement.C r15 = r14.f53817b
            com.google.android.gms.internal.measurement.q r13 = r15.a(r14, r13)
            com.google.android.gms.internal.measurement.e r14 = r8.f53708b
            java.lang.Object r15 = com.google.android.gms.internal.measurement.C4735z1.c(r13)
            java.util.HashMap r14 = r14.f53719c
            if (r15 != 0) goto Lbd
            r14.remove(r12)
            return r13
        Lbd:
            java.lang.Object r0 = r14.get(r12)
            java.lang.Object r15 = com.google.android.gms.internal.measurement.C4587e.a(r12, r0, r15)
            r14.put(r12, r15)
            return r13
        Lc9:
            com.google.android.gms.internal.measurement.C4735z1.e(r9, r2, r15)
            com.google.android.gms.internal.measurement.e r12 = r8.f53708b
            java.util.HashMap r12 = r12.f53719c
            com.google.android.gms.internal.measurement.p r13 = new com.google.android.gms.internal.measurement.p
            r13.<init>()
            java.util.Set r14 = r12.keySet()
            java.util.Iterator r14 = r14.iterator()
        Ldd:
            boolean r15 = r14.hasNext()
            if (r15 == 0) goto Lf5
            java.lang.Object r15 = r14.next()
            java.lang.String r15 = (java.lang.String) r15
            java.lang.Object r0 = r12.get(r15)
            com.google.android.gms.internal.measurement.q r0 = com.google.android.gms.internal.measurement.Y2.b(r0)
            r13.s(r15, r0)
            goto Ldd
        Lf5:
            return r13
        Lf6:
            com.google.android.gms.internal.measurement.C4735z1.e(r7, r4, r15)
            java.lang.Object r12 = r15.get(r9)
            com.google.android.gms.internal.measurement.q r12 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r12
            com.google.android.gms.internal.measurement.C r13 = r14.f53817b
            com.google.android.gms.internal.measurement.q r12 = r13.a(r14, r12)
            java.lang.String r12 = r12.e()
            com.google.android.gms.internal.measurement.e r13 = r8.f53708b
            java.util.HashMap r13 = r13.f53719c
            boolean r14 = r13.containsKey(r12)
            if (r14 == 0) goto L118
            java.lang.Object r12 = r13.get(r12)
            goto L119
        L118:
            r12 = 0
        L119:
            com.google.android.gms.internal.measurement.q r12 = com.google.android.gms.internal.measurement.Y2.b(r12)
            return r12
        L11e:
            com.google.android.gms.internal.measurement.C4735z1.e(r9, r5, r15)
            com.google.android.gms.internal.measurement.e r12 = r8.f53708b
            com.google.android.gms.internal.measurement.j r13 = new com.google.android.gms.internal.measurement.j
            long r14 = r12.f53718b
            double r14 = (double) r14
            java.lang.Double r12 = java.lang.Double.valueOf(r14)
            r13.<init>(r12)
            return r13
        L130:
            com.google.android.gms.internal.measurement.C4735z1.e(r9, r6, r15)
            com.google.android.gms.internal.measurement.e r12 = r8.f53708b
            com.google.android.gms.internal.measurement.s r13 = new com.google.android.gms.internal.measurement.s
            java.lang.String r12 = r12.f53717a
            r13.<init>(r12)
            return r13
    }
}
