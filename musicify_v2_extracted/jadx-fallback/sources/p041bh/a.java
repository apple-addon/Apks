package p041bh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends kotlin.jvm.internal.n implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36150a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f36151b;

    public /* synthetic */ a(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f36150a = r2
            r0.f36151b = r1
            r1 = 0
            r0.<init>(r1)
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r15 = this;
            int r0 = r15.f36150a
            switch(r0) {
                case 0: goto L7e;
                default: goto L5;
            }
        L5:
            java.lang.Object r15 = r15.f36151b
            m1.M0 r15 = (p252m1.M0) r15
            m1.P r15 = r15.a()
            o1.E r0 = r15.f64866a
            java.util.List r1 = r0.B()
            B0.c$a r1 = (B0.c.a) r1
            B0.c<T> r1 = r1.f758a
            int r1 = r1.f757c
            int r2 = r15.f64863H
            if (r2 == r1) goto L7b
            F.K<o1.E, m1.P$b> r15 = r15.f64871f
            java.lang.Object[] r1 = r15.f3549c
            long[] r15 = r15.f3547a
            int r2 = r15.length
            int r2 = r2 + (-2)
            r3 = 7
            r4 = 0
            if (r2 < 0) goto L64
            r5 = r4
        L2b:
            r6 = r15[r5]
            long r8 = ~r6
            long r8 = r8 << r3
            long r8 = r8 & r6
            r10 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r8 = r8 & r10
            int r8 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r8 == 0) goto L5f
            int r8 = r5 - r2
            int r8 = ~r8
            int r8 = r8 >>> 31
            r9 = 8
            int r8 = 8 - r8
            r10 = r4
        L44:
            if (r10 >= r8) goto L5d
            r11 = 255(0xff, double:1.26E-321)
            long r11 = r11 & r6
            r13 = 128(0x80, double:6.3E-322)
            int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r11 >= 0) goto L59
            int r11 = r5 << 3
            int r11 = r11 + r10
            r11 = r1[r11]
            m1.P$b r11 = (m1.P.b) r11
            r12 = 1
            r11.f64883d = r12
        L59:
            long r6 = r6 >> r9
            int r10 = r10 + 1
            goto L44
        L5d:
            if (r8 != r9) goto L64
        L5f:
            if (r5 == r2) goto L64
            int r5 = r5 + 1
            goto L2b
        L64:
            o1.E r15 = r0.f66495j
            if (r15 == 0) goto L72
            o1.J r15 = r0.f66496j0
            boolean r15 = r15.f66533e
            if (r15 != 0) goto L7b
            p291o1.E.e0(r0, r4, r3)
            goto L7b
        L72:
            boolean r15 = r0.D()
            if (r15 != 0) goto L7b
            p291o1.E.g0(r0, r4, r3)
        L7b:
            kotlin.Unit r15 = kotlin.Unit.f62964a
            return r15
        L7e:
            bh.h r0 = new bh.h
            java.lang.Object r15 = r15.f36151b
            K2.i r15 = (K2.InterfaceC1581i) r15
            r0.<init>(r15)
            return r0
    }
}
