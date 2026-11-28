package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class Y0 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17676a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.String f17677b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f17678c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ android.os.Parcelable f17679d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f17680e;

    public /* synthetic */ Y0() {
            r1 = this;
            r0 = 0
            r1.f17676a = r0
            r1.<init>()
            return
    }

    public Y0(K2.K r2, java.lang.String r3, java.lang.String r4, android.os.Bundle r5) {
            r1 = this;
            r0 = 1
            r1.f17676a = r0
            r1.<init>()
            r1.f17677b = r3
            r1.f17678c = r4
            r1.f17679d = r5
            r1.f17680e = r2
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r23 = this;
            r0 = r23
            int r1 = r0.f17676a
            switch(r1) {
                case 0: goto L3c;
                default: goto L7;
            }
        L7:
            java.lang.Object r1 = r0.f17680e
            K2.K r1 = (K2.K) r1
            java.lang.Object r2 = r1.f9928a
            Re.c4 r2 = (Re.c4) r2
            Re.o4 r3 = r2.h0()
            java.lang.Object r1 = r1.f9928a
            Re.c4 r1 = (Re.c4) r1
            se.a r2 = r1.b()
            r2.getClass()
            long r7 = java.lang.System.currentTimeMillis()
            java.lang.Object r2 = r0.f17678c
            r4 = r2
            java.lang.String r4 = (java.lang.String) r4
            android.os.Parcelable r2 = r0.f17679d
            r5 = r2
            android.os.Bundle r5 = (android.os.Bundle) r5
            java.lang.String r6 = "auto"
            r9 = 0
            Re.G r2 = r3.r(r4, r5, r6, r7, r9)
            p283ne.C5538m.h(r2)
            java.lang.String r0 = r0.f17677b
            r1.r(r2, r0)
            return
        L3c:
            java.lang.Object r1 = r0.f17680e
            Re.a0 r1 = (Re.InterfaceC1887a0) r1
            java.lang.Object r2 = r0.f17678c
            Re.V0 r2 = (Re.V0) r2
            Re.c4 r3 = r2.f17654f
            r3.i0()
            Re.c4 r2 = r2.f17654f
            Re.j r3 = r2.Y()
            Re.S<java.lang.Boolean> r4 = Re.I.f17325O0
            r5 = 0
            boolean r3 = r3.r(r5, r4)
            java.lang.String r4 = r0.f17677b
            if (r3 != 0) goto L63
            Re.W3 r0 = new Re.W3
            java.util.List r3 = java.util.Collections.EMPTY_LIST
            r0.<init>(r3)
            goto L1e7
        L63:
            F9.k.f(r2)
            Re.o r3 = r2.f17760c
            Re.c4.t(r3)
            Re.S<java.lang.Integer> r6 = Re.I.f17298B
            java.lang.Object r6 = r6.a(r5)
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r6 = r6.intValue()
            android.os.Parcelable r0 = r0.f17679d
            Re.U3 r0 = (Re.U3) r0
            java.util.List r0 = r3.A(r4, r0, r6)
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r0 = r0.iterator()
        L88:
            boolean r6 = r0.hasNext()
            if (r6 == 0) goto L1e2
            java.lang.Object r6 = r0.next()
            Re.h4 r6 = (Re.h4) r6
            java.lang.String r7 = r6.f17860c
            boolean r7 = r2.S(r4, r7)
            long r8 = r6.f17858a
            if (r7 != 0) goto Lb0
            Re.m0 r7 = r2.j()
            java.lang.Long r8 = java.lang.Long.valueOf(r8)
            java.lang.String r6 = r6.f17860c
            Re.o0 r7 = r7.f17987H
            java.lang.String r9 = "[sgtm] batch skipped due to destination in backoff. appId, rowId, url"
            r7.d(r9, r4, r8, r6)
            goto L88
        Lb0:
            int r7 = r6.f17865h
            if (r7 > 0) goto Lb7
            r23 = r6
            goto Lfb
        Lb7:
            Re.S<java.lang.Integer> r10 = Re.I.f17411z
            java.lang.Object r10 = r10.a(r5)
            java.lang.Integer r10 = (java.lang.Integer) r10
            int r10 = r10.intValue()
            long r11 = r6.f17864g
            if (r7 > r10) goto L1ce
            Re.S<java.lang.Long> r10 = Re.I.f17407x
            java.lang.Object r10 = r10.a(r5)
            java.lang.Long r10 = (java.lang.Long) r10
            long r13 = r10.longValue()
            int r7 = r7 + (-1)
            r15 = 1
            long r15 = r15 << r7
            long r13 = r13 * r15
            Re.S<java.lang.Long> r7 = Re.I.f17409y
            java.lang.Object r7 = r7.a(r5)
            java.lang.Long r7 = (java.lang.Long) r7
            r23 = r6
            long r5 = r7.longValue()
            long r5 = java.lang.Math.min(r13, r5)
            se.a r7 = r2.b()
            r7.getClass()
            long r13 = java.lang.System.currentTimeMillis()
            long r5 = r5 + r11
            int r5 = (r13 > r5 ? 1 : (r13 == r5 ? 0 : -1))
            if (r5 < 0) goto L1ce
        Lfb:
            android.os.Bundle r5 = new android.os.Bundle
            r5.<init>()
            r6 = r23
            java.util.HashMap r7 = r6.f17861d
            java.util.Set r7 = r7.entrySet()
            java.util.Iterator r7 = r7.iterator()
        L10c:
            boolean r8 = r7.hasNext()
            if (r8 == 0) goto L128
            java.lang.Object r8 = r7.next()
            java.util.Map$Entry r8 = (java.util.Map.Entry) r8
            java.lang.Object r9 = r8.getKey()
            java.lang.String r9 = (java.lang.String) r9
            java.lang.Object r8 = r8.getValue()
            java.lang.String r8 = (java.lang.String) r8
            r5.putString(r9, r8)
            goto L10c
        L128:
            Re.R3 r13 = new Re.R3
            com.google.android.gms.internal.measurement.N1 r7 = r6.f17859b
            byte[] r16 = r7.j()
            Re.B2 r7 = r6.f17862e
            int r19 = r7.a()
            java.lang.String r7 = r6.f17860c
            long r8 = r6.f17863f
            long r14 = r6.f17858a
            java.lang.String r22 = ""
            r18 = r5
            r17 = r7
            r20 = r8
            r13.<init>(r14, r16, r17, r18, r19, r20, r22)
            com.google.android.gms.internal.measurement.N1$a r5 = com.google.android.gms.internal.measurement.N1.C()     // Catch: com.google.android.gms.internal.measurement.B3 -> L1c2
            byte[] r6 = r13.f17610b     // Catch: com.google.android.gms.internal.measurement.B3 -> L1c2
            com.google.android.gms.internal.measurement.t3$b r5 = Re.j4.y(r5, r6)     // Catch: com.google.android.gms.internal.measurement.B3 -> L1c2
            com.google.android.gms.internal.measurement.N1$a r5 = (com.google.android.gms.internal.measurement.N1.a) r5     // Catch: com.google.android.gms.internal.measurement.B3 -> L1c2
            r6 = 0
        L154:
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r7 = r5.f53885b     // Catch: com.google.android.gms.internal.measurement.B3 -> L1c2
            com.google.android.gms.internal.measurement.N1 r7 = (com.google.android.gms.internal.measurement.N1) r7     // Catch: com.google.android.gms.internal.measurement.B3 -> L1c2
            int r7 = r7.t()     // Catch: com.google.android.gms.internal.measurement.B3 -> L1c2
            if (r6 >= r7) goto L194
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r7 = r5.f53885b     // Catch: com.google.android.gms.internal.measurement.B3 -> L1c2
            com.google.android.gms.internal.measurement.N1 r7 = (com.google.android.gms.internal.measurement.N1) r7     // Catch: com.google.android.gms.internal.measurement.B3 -> L1c2
            com.google.android.gms.internal.measurement.O1 r7 = r7.v(r6)     // Catch: com.google.android.gms.internal.measurement.B3 -> L1c2
            com.google.android.gms.internal.measurement.t3$b r7 = r7.p()     // Catch: com.google.android.gms.internal.measurement.B3 -> L1c2
            com.google.android.gms.internal.measurement.O1$a r7 = (com.google.android.gms.internal.measurement.O1.a) r7     // Catch: com.google.android.gms.internal.measurement.B3 -> L1c2
            se.a r8 = r2.b()     // Catch: com.google.android.gms.internal.measurement.B3 -> L1c2
            r8.getClass()     // Catch: com.google.android.gms.internal.measurement.B3 -> L1c2
            long r8 = java.lang.System.currentTimeMillis()     // Catch: com.google.android.gms.internal.measurement.B3 -> L1c2
            r7.k()     // Catch: com.google.android.gms.internal.measurement.B3 -> L1c2
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r11 = r7.f53885b     // Catch: com.google.android.gms.internal.measurement.B3 -> L1c2
            com.google.android.gms.internal.measurement.O1 r11 = (com.google.android.gms.internal.measurement.O1) r11     // Catch: com.google.android.gms.internal.measurement.B3 -> L1c2
            com.google.android.gms.internal.measurement.O1.R1(r11, r8)     // Catch: com.google.android.gms.internal.measurement.B3 -> L1c2
            r5.k()     // Catch: com.google.android.gms.internal.measurement.B3 -> L1c2
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r8 = r5.f53885b     // Catch: com.google.android.gms.internal.measurement.B3 -> L1c2
            com.google.android.gms.internal.measurement.N1 r8 = (com.google.android.gms.internal.measurement.N1) r8     // Catch: com.google.android.gms.internal.measurement.B3 -> L1c2
            com.google.android.gms.internal.measurement.t3 r7 = r7.i()     // Catch: com.google.android.gms.internal.measurement.B3 -> L1c2
            com.google.android.gms.internal.measurement.O1 r7 = (com.google.android.gms.internal.measurement.O1) r7     // Catch: com.google.android.gms.internal.measurement.B3 -> L1c2
            com.google.android.gms.internal.measurement.N1.w(r8, r6, r7)     // Catch: com.google.android.gms.internal.measurement.B3 -> L1c2
            int r6 = r6 + 1
            goto L154
        L194:
            com.google.android.gms.internal.measurement.t3 r6 = r5.i()     // Catch: com.google.android.gms.internal.measurement.B3 -> L1c2
            com.google.android.gms.internal.measurement.N1 r6 = (com.google.android.gms.internal.measurement.N1) r6     // Catch: com.google.android.gms.internal.measurement.B3 -> L1c2
            byte[] r6 = r6.j()     // Catch: com.google.android.gms.internal.measurement.B3 -> L1c2
            r13.f17610b = r6     // Catch: com.google.android.gms.internal.measurement.B3 -> L1c2
            Re.m0 r6 = r2.j()     // Catch: com.google.android.gms.internal.measurement.B3 -> L1c2
            r7 = 2
            boolean r6 = r6.q(r7)     // Catch: com.google.android.gms.internal.measurement.B3 -> L1c2
            if (r6 == 0) goto L1bc
            Re.j4 r6 = r2.f17768g     // Catch: com.google.android.gms.internal.measurement.B3 -> L1c2
            Re.c4.t(r6)     // Catch: com.google.android.gms.internal.measurement.B3 -> L1c2
            com.google.android.gms.internal.measurement.t3 r5 = r5.i()     // Catch: com.google.android.gms.internal.measurement.B3 -> L1c2
            com.google.android.gms.internal.measurement.N1 r5 = (com.google.android.gms.internal.measurement.N1) r5     // Catch: com.google.android.gms.internal.measurement.B3 -> L1c2
            java.lang.String r5 = r6.z(r5)     // Catch: com.google.android.gms.internal.measurement.B3 -> L1c2
            r13.f17615g = r5     // Catch: com.google.android.gms.internal.measurement.B3 -> L1c2
        L1bc:
            r3.add(r13)
        L1bf:
            r5 = 0
            goto L88
        L1c2:
            Re.m0 r5 = r2.j()
            java.lang.String r6 = "Failed to parse queued batch. appId"
            Re.o0 r5 = r5.f17994j
            r5.a(r4, r6)
            goto L1bf
        L1ce:
            Re.m0 r5 = r2.j()
            java.lang.Long r6 = java.lang.Long.valueOf(r8)
            java.lang.Long r7 = java.lang.Long.valueOf(r11)
            Re.o0 r5 = r5.f17987H
            java.lang.String r8 = "[sgtm] batch skipped waiting for next retry. appId, rowId, lastUploadMillis"
            r5.d(r8, r4, r6, r7)
            goto L1bf
        L1e2:
            Re.W3 r0 = new Re.W3
            r0.<init>(r3)
        L1e7:
            r1.r1(r0)     // Catch: android.os.RemoteException -> L200
            Re.m0 r1 = r2.j()     // Catch: android.os.RemoteException -> L200
            Re.o0 r1 = r1.f17987H     // Catch: android.os.RemoteException -> L200
            java.lang.String r3 = "[sgtm] Sending queued upload batches to client. appId, count"
            java.util.List<Re.R3> r0 = r0.f17669a     // Catch: android.os.RemoteException -> L200
            int r0 = r0.size()     // Catch: android.os.RemoteException -> L200
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: android.os.RemoteException -> L200
            r1.c(r3, r4, r0)     // Catch: android.os.RemoteException -> L200
            goto L20c
        L200:
            r0 = move-exception
            Re.m0 r1 = r2.j()
            java.lang.String r2 = "[sgtm] Failed to return upload batches for app"
            Re.o0 r1 = r1.f17991f
            r1.c(r2, r4, r0)
        L20c:
            return
    }
}
