package p221k8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class A1 {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p200j8.C f61903a;

        public a(p200j8.C r1) {
                r0 = this;
                r0.<init>()
                r0.f61903a = r1
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r10, java.lang.Integer r11) {
                r9 = this;
                r6 = r10
                z0.n r6 = (p506z0.InterfaceC6988n) r6
                java.lang.Number r11 = (java.lang.Number) r11
                int r10 = r11.intValue()
                r10 = r10 & 3
                r11 = 2
                if (r10 != r11) goto L19
                boolean r10 = r6.j()
                if (r10 != 0) goto L15
                goto L19
            L15:
                r6.I()
                goto L46
            L19:
                b1.d r1 = p371s0.c.a()
                r10 = -1732986873(0xffffffff98b4b807, float:-4.671473E-24)
                r6.P(r10)
                java.lang.Object r10 = r6.A()
                z0.n$a$a r11 = p506z0.InterfaceC6988n.a.f86081a
                if (r10 != r11) goto L34
                Vb.O r10 = new Vb.O
                r11 = 7
                r10.<init>(r11)
                r6.t(r10)
            L34:
                r2 = r10
                oi.a r2 = (p308oi.a) r2
                r6.J()
                r7 = 24960(0x6180, float:3.4976E-41)
                r8 = 40
                j8.C r0 = r9.f61903a
                r3 = 0
                r4 = 1
                r5 = 0
                p221k8.C5220q1.a(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            L46:
                kotlin.Unit r9 = kotlin.Unit.f62964a
                return r9
        }
    }

    public static final void a(p200j8.C r9, p506z0.InterfaceC6988n r10, int r11) {
            java.lang.String r0 = "selectedLocationState"
            kotlin.jvm.internal.l.g(r9, r0)
            r0 = -1035726722(0xffffffffc244107e, float:-49.016106)
            z0.q r6 = r10.i(r0)
            boolean r10 = r6.O(r9)
            r0 = 2
            if (r10 == 0) goto L15
            r10 = 4
            goto L16
        L15:
            r10 = r0
        L16:
            r10 = r10 | r11
            r10 = r10 & 3
            if (r10 != r0) goto L26
            boolean r10 = r6.j()
            if (r10 != 0) goto L22
            goto L26
        L22:
            r6.I()
            goto L4c
        L26:
            r10 = 2132019473(0x7f140911, float:1.9677282E38)
            java.lang.String r1 = O1.q.s(r6, r10)
            k8.A1$a r10 = new k8.A1$a
            r10.<init>(r9)
            r0 = 1356269035(0x50d705eb, float:2.8859914E10)
            r2 = 1
            H0.h r4 = H0.i.c(r0, r2, r10, r6)
            z0.E1 r10 = Rb.n.f17011f
            java.lang.Object r10 = r6.y(r10)
            bc.f r10 = (p036bc.f) r10
            a0.g r5 = r10.f35686k
            r2 = 0
            r3 = 0
            r7 = 3072(0xc00, float:4.305E-42)
            r8 = 6
            p221k8.C5243y1.a(r1, r2, r3, r4, r5, r6, r7, r8)
        L4c:
            z0.S0 r10 = r6.a0()
            if (r10 == 0) goto L59
            S.O r0 = new S.O
            r0.<init>(r9, r11)
            r10.f85921d = r0
        L59:
            return
    }
}
