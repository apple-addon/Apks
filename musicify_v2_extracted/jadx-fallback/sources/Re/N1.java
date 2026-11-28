package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class N1 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17486a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f17487b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f17488c;

    public /* synthetic */ N1() {
            r1 = this;
            r0 = 0
            r1.f17486a = r0
            r1.<init>()
            return
    }

    public /* synthetic */ N1(com.android.billingclient.api.b r2, p377s6.InterfaceC6269m r3) {
            r1 = this;
            r0 = 3
            r1.f17486a = r0
            r1.<init>()
            r1.f17487b = r2
            r1.f17488c = r3
            return
    }

    public /* synthetic */ N1(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f17486a = r2
            r0.f17487b = r3
            r0.f17488c = r1
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r12 = this;
            r0 = 0
            int r1 = r12.f17486a
            switch(r1) {
                case 0: goto Lb2;
                case 1: goto L86;
                case 2: goto L1f;
                default: goto L6;
            }
        L6:
            com.google.android.gms.internal.play_billing.A2 r0 = com.google.android.gms.internal.play_billing.A2.zzx
            com.android.billingclient.api.d r1 = com.android.billingclient.api.i.f37738k
            r2 = 9
            java.lang.Object r3 = r12.f17487b
            com.android.billingclient.api.b r3 = (com.android.billingclient.api.b) r3
            r3.u(r2, r1, r0)
            com.google.android.gms.internal.play_billing.A r0 = com.google.android.gms.internal.play_billing.D.f53943b
            com.google.android.gms.internal.play_billing.J r0 = com.google.android.gms.internal.play_billing.J.f53966e
            java.lang.Object r12 = r12.f17488c
            s6.m r12 = (p377s6.InterfaceC6269m) r12
            r12.onQueryPurchasesResponse(r1, r0)
            return
        L1f:
            java.lang.Object r1 = r12.f17488c
            T5.b r1 = (T5.b) r1
            N5.Z r1 = r1.f21140a
            N5.p r1 = r1.f13014f
            java.lang.Object r2 = r12.f17487b
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r3 = r1.f13109k
            monitor-enter(r3)
            N5.j0 r1 = r1.c(r2)     // Catch: java.lang.Throwable -> L38
            if (r1 == 0) goto L3b
            U5.z r0 = r1.f13051a     // Catch: java.lang.Throwable -> L38
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L38
            goto L3c
        L38:
            r0 = move-exception
            r12 = r0
            goto L84
        L3b:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L38
        L3c:
            if (r0 == 0) goto L83
            M5.e r1 = M5.C1645e.f12254j
            M5.e r2 = r0.f22178j
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            if (r1 != 0) goto L83
            java.lang.Object r1 = r12.f17488c
            T5.b r1 = (T5.b) r1
            java.lang.Object r1 = r1.f21142c
            monitor-enter(r1)
            java.lang.Object r2 = r12.f17488c     // Catch: java.lang.Throwable -> L7f
            T5.b r2 = (T5.b) r2     // Catch: java.lang.Throwable -> L7f
            java.util.HashMap r2 = r2.f21145f     // Catch: java.lang.Throwable -> L7f
            U5.r r3 = Gj.f.j(r0)     // Catch: java.lang.Throwable -> L7f
            r2.put(r3, r0)     // Catch: java.lang.Throwable -> L7f
            java.lang.Object r2 = r12.f17488c     // Catch: java.lang.Throwable -> L7f
            T5.b r2 = (T5.b) r2     // Catch: java.lang.Throwable -> L7f
            Q5.i r3 = r2.f21147h     // Catch: java.lang.Throwable -> L7f
            V5.b r2 = r2.f21141b     // Catch: java.lang.Throwable -> L7f
            Nj.C r2 = r2.a()     // Catch: java.lang.Throwable -> L7f
            java.lang.Object r4 = r12.f17488c     // Catch: java.lang.Throwable -> L7f
            T5.b r4 = (T5.b) r4     // Catch: java.lang.Throwable -> L7f
            Nj.J0 r2 = Q5.k.a(r3, r0, r2, r4)     // Catch: java.lang.Throwable -> L7f
            java.lang.Object r12 = r12.f17488c     // Catch: java.lang.Throwable -> L7f
            T5.b r12 = (T5.b) r12     // Catch: java.lang.Throwable -> L7f
            java.util.HashMap r12 = r12.f21146g     // Catch: java.lang.Throwable -> L7f
            U5.r r0 = Gj.f.j(r0)     // Catch: java.lang.Throwable -> L7f
            r12.put(r0, r2)     // Catch: java.lang.Throwable -> L7f
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L7f
            goto L83
        L7f:
            r0 = move-exception
            r12 = r0
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L7f
            throw r12
        L83:
            return
        L84:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L38
            throw r12
        L86:
            java.lang.Object r0 = r12.f17487b
            Re.k4 r0 = (Re.k4) r0
            java.lang.Object r12 = r12.f17488c
            Re.K2 r12 = (Re.K2) r12
            Re.U r1 = r12.f17447d
            if (r1 != 0) goto L9e
            Re.m0 r12 = r12.j()
            java.lang.String r0 = "Failed to send consent settings to service"
            Re.o0 r12 = r12.f17991f
            r12.b(r0)
            goto Lb1
        L9e:
            r1.r3(r0)     // Catch: android.os.RemoteException -> La5
            r12.A()     // Catch: android.os.RemoteException -> La5
            goto Lb1
        La5:
            r0 = move-exception
            Re.m0 r12 = r12.j()
            java.lang.String r1 = "Failed to send consent settings to the service"
            Re.o0 r12 = r12.f17991f
            r12.a(r0, r1)
        Lb1:
            return
        Lb2:
            java.lang.Object r1 = r12.f17488c
            android.os.Bundle r1 = (android.os.Bundle) r1
            boolean r2 = r1.isEmpty()
            java.lang.Object r12 = r12.f17487b
            Re.I1 r12 = (Re.I1) r12
            if (r2 == 0) goto Lc3
            r2 = r1
            goto L1a7
        Lc3:
            android.os.Bundle r2 = new android.os.Bundle
            Re.x0 r3 = r12.d()
            Re.z0 r3 = r3.f18196b0
            android.os.Bundle r3 = r3.a()
            r2.<init>(r3)
            java.util.Set r3 = r1.keySet()
            java.util.Iterator r3 = r3.iterator()
        Lda:
            boolean r4 = r3.hasNext()
            G5.m r5 = r12.f17424Y
            Re.R0 r6 = r12.f18141a
            if (r4 == 0) goto L150
            java.lang.Object r4 = r3.next()
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r11 = r1.get(r4)
            if (r11 == 0) goto L11d
            boolean r7 = r11 instanceof java.lang.String
            if (r7 != 0) goto L11d
            boolean r7 = r11 instanceof java.lang.Long
            if (r7 != 0) goto L11d
            boolean r7 = r11 instanceof java.lang.Double
            if (r7 != 0) goto L11d
            r12.e()
            boolean r6 = Re.o4.T(r11)
            if (r6 == 0) goto L111
            r12.e()
            r7 = 27
            r8 = 0
            r6 = 0
            r9 = 0
            r10 = 0
            Re.o4.A(r5, r6, r7, r8, r9, r10)
        L111:
            Re.m0 r5 = r12.j()
            java.lang.String r6 = "Invalid default event parameter type. Name, value"
            Re.o0 r5 = r5.l
            r5.c(r6, r4, r11)
            goto Lda
        L11d:
            boolean r5 = Re.o4.m0(r4)
            if (r5 == 0) goto L12f
            Re.m0 r5 = r12.j()
            java.lang.String r6 = "Invalid default event parameter name. Name"
            Re.o0 r5 = r5.l
            r5.a(r4, r6)
            goto Lda
        L12f:
            if (r11 != 0) goto L135
            r2.remove(r4)
            goto Lda
        L135:
            Re.o4 r5 = r12.e()
            Re.j r6 = r6.f17595g
            r6.getClass()
            r6 = 500(0x1f4, float:7.0E-43)
            java.lang.String r7 = "param"
            boolean r5 = r5.P(r6, r11, r7, r4)
            if (r5 == 0) goto Lda
            Re.o4 r5 = r12.e()
            r5.E(r2, r4, r11)
            goto Lda
        L150:
            r12.e()
            Re.j r3 = r6.f17595g
            Re.o4 r3 = r3.e()
            r4 = 201500000(0xc02a560, float:1.0064601E-31)
            boolean r3 = r3.Z(r4)
            if (r3 == 0) goto L165
            r3 = 100
            goto L167
        L165:
            r3 = 25
        L167:
            int r4 = r2.size()
            if (r4 > r3) goto L16e
            goto L1a7
        L16e:
            java.util.TreeSet r4 = new java.util.TreeSet
            java.util.Set r6 = r2.keySet()
            r4.<init>(r6)
            java.util.Iterator r4 = r4.iterator()
            r6 = 0
        L17c:
            boolean r7 = r4.hasNext()
            if (r7 == 0) goto L190
            java.lang.Object r7 = r4.next()
            java.lang.String r7 = (java.lang.String) r7
            int r6 = r6 + 1
            if (r6 <= r3) goto L17c
            r2.remove(r7)
            goto L17c
        L190:
            r12.e()
            r7 = 26
            r8 = 0
            r6 = 0
            r9 = 0
            r10 = 0
            Re.o4.A(r5, r6, r7, r8, r9, r10)
            Re.m0 r3 = r12.j()
            java.lang.String r4 = "Too many default event parameters set. Discarding beyond event parameter limit"
            Re.o0 r3 = r3.l
            r3.b(r4)
        L1a7:
            Re.x0 r3 = r12.d()
            Re.z0 r3 = r3.f18196b0
            r3.b(r2)
            boolean r1 = r1.isEmpty()
            Re.R0 r12 = r12.f18141a
            if (r1 == 0) goto L1c2
            Re.j r1 = r12.f17595g
            Re.S<java.lang.Boolean> r3 = Re.I.f17359d1
            boolean r0 = r1.r(r0, r3)
            if (r0 == 0) goto L1c9
        L1c2:
            Re.K2 r12 = r12.s()
            r12.r(r2)
        L1c9:
            return
    }
}
