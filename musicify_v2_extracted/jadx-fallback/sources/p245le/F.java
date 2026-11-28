package p245le;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class F implements Ve.InterfaceC2602e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p245le.C5400e f64347a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f64348b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p245le.C5396a f64349c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f64350d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f64351e;

    public F(p245le.C5400e r1, int r2, p245le.C5396a r3, long r4, long r6) {
            r0 = this;
            r0.<init>()
            r0.f64347a = r1
            r0.f64348b = r2
            r0.f64349c = r3
            r0.f64350d = r4
            r0.f64351e = r6
            return
    }

    public static p283ne.C5530e a(p245le.C5419y r4, p283ne.AbstractC5527b r5, int r6) {
            ne.Y r5 = r5.f65947Z
            r0 = 0
            if (r5 != 0) goto L7
            r5 = r0
            goto L9
        L7:
            ne.e r5 = r5.f65934d
        L9:
            if (r5 == 0) goto L35
            boolean r1 = r5.f65987b
            if (r1 == 0) goto L35
            int[] r1 = r5.f65989d
            r2 = 0
            if (r1 != 0) goto L24
            int[] r1 = r5.f65991f
            if (r1 != 0) goto L19
            goto L2b
        L19:
            int r3 = r1.length
            if (r2 >= r3) goto L2b
            r3 = r1[r2]
            if (r3 != r6) goto L21
            return r0
        L21:
            int r2 = r2 + 1
            goto L19
        L24:
            int r3 = r1.length
            if (r2 >= r3) goto L35
            r3 = r1[r2]
            if (r3 != r6) goto L32
        L2b:
            int r4 = r4.f64469q
            int r6 = r5.f65990e
            if (r4 >= r6) goto L35
            return r5
        L32:
            int r2 = r2 + 1
            goto L24
        L35:
            return r0
    }

    @Override // Ve.InterfaceC2602e
    public final void b(Ve.k r26) {
            r25 = this;
            r0 = r25
            le.e r1 = r0.f64347a
            boolean r2 = r1.f()
            if (r2 != 0) goto Lc
            goto Le7
        Lc:
            ne.n r2 = p283ne.C5539n.a()
            ne.o r2 = r2.f66036a
            if (r2 == 0) goto L18
            boolean r3 = r2.f66038b
            if (r3 == 0) goto Le7
        L18:
            le.a r3 = r0.f64349c
            java.util.concurrent.ConcurrentHashMap r4 = r1.f64414k
            java.lang.Object r3 = r4.get(r3)
            le.y r3 = (p245le.C5419y) r3
            if (r3 == 0) goto Le7
            ke.a$f r4 = r3.f64460g
            boolean r5 = r4 instanceof p283ne.AbstractC5527b
            if (r5 == 0) goto Le7
            ne.b r4 = (p283ne.AbstractC5527b) r4
            long r5 = r0.f64350d
            r7 = 0
            int r9 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            r10 = 0
            r11 = 1
            if (r9 <= 0) goto L38
            r12 = r11
            goto L39
        L38:
            r12 = r10
        L39:
            int r13 = r4.f65941T
            r14 = 100
            if (r2 == 0) goto L6c
            boolean r15 = r2.f66039c
            r12 = r12 & r15
            ne.Y r15 = r4.f65947Z
            if (r15 == 0) goto L48
            r15 = r11
            goto L49
        L48:
            r15 = r10
        L49:
            int r7 = r2.f66040d
            int r8 = r2.f66037a
            if (r15 == 0) goto L69
            boolean r15 = r4.b()
            if (r15 != 0) goto L69
            int r2 = r0.f64348b
            ne.e r2 = a(r3, r4, r2)
            if (r2 == 0) goto Le7
            boolean r3 = r2.f65988c
            if (r3 == 0) goto L64
            if (r9 <= 0) goto L64
            goto L65
        L64:
            r11 = r10
        L65:
            int r2 = r2.f65990e
            r12 = r11
            goto L70
        L69:
            int r2 = r2.f66041e
            goto L70
        L6c:
            r7 = 5000(0x1388, float:7.006E-42)
            r8 = r10
            r2 = r14
        L70:
            boolean r3 = r26.o()
            r4 = -1
            if (r3 == 0) goto L79
            r15 = r10
            goto L9f
        L79:
            boolean r3 = r26.m()
            if (r3 == 0) goto L82
            r10 = r4
            r15 = r14
            goto L9f
        L82:
            java.lang.Exception r3 = r26.j()
            boolean r9 = r3 instanceof p227ke.b
            if (r9 == 0) goto L9c
            ke.b r3 = (p227ke.b) r3
            com.google.android.gms.common.api.Status r3 = r3.f62858a
            int r10 = r3.f52827a
            je.b r3 = r3.f52830d
            if (r3 != 0) goto L97
        L94:
            r15 = r10
            r10 = r4
            goto L9f
        L97:
            int r3 = r3.f61141b
            r15 = r10
            r10 = r3
            goto L9f
        L9c:
            r10 = 101(0x65, float:1.42E-43)
            goto L94
        L9f:
            if (r12 == 0) goto Lb9
            long r3 = java.lang.System.currentTimeMillis()
            long r11 = android.os.SystemClock.elapsedRealtime()
            r9 = r2
            r16 = r3
            long r2 = r0.f64351e
            long r11 = r11 - r2
            int r4 = (int) r11
            r19 = r16
            r17 = r5
        Lb4:
            r24 = r4
            r23 = r13
            goto Lbf
        Lb9:
            r9 = r2
            r17 = 0
            r19 = 0
            goto Lb4
        Lbf:
            ne.k r13 = new ne.k
            r22 = 0
            int r14 = r0.f64348b
            r21 = 0
            r16 = r10
            r13.<init>(r14, r15, r16, r17, r19, r21, r22, r23, r24)
            r19 = r13
            long r2 = (long) r7
            le.G r18 = new le.G
            r21 = r2
            r20 = r8
            r23 = r9
            r18.<init>(r19, r20, r21, r23)
            r0 = r18
            Ge.f r1 = r1.f64403H
            r2 = 18
            android.os.Message r0 = r1.obtainMessage(r2, r0)
            r1.sendMessage(r0)
        Le7:
            return
    }
}
