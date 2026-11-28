package p236l3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a extends kotlin.jvm.internal.C5267k implements p308oi.a<p236l3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final l3.e.a f63416a = null;

        static {
                l3.e$a r0 = new l3.e$a
                java.lang.String r4 = "<init>()V"
                r5 = 0
                r1 = 0
                java.lang.Class<l3.a> r2 = p236l3.a.class
                java.lang.String r3 = "<init>"
                r0.<init>(r1, r2, r3, r4, r5)
                l3.e.a.f63416a = r0
                return
        }

        @Override // p308oi.a
        public final p236l3.a invoke() {
                r0 = this;
                l3.a r0 = new l3.a
                r0.<init>()
                return r0
        }
    }

    public static final void a(java.lang.String r9, X2.s r10, p236l3.f r11, int r12, p506z0.InterfaceC6988n r13, int r14, int r15) {
            r0 = -192911377(0xfffffffff48067ef, float:-8.138697E31)
            z0.q r13 = r13.i(r0)
            boolean r0 = r13.O(r9)
            if (r0 == 0) goto Lf
            r0 = 4
            goto L10
        Lf:
            r0 = 2
        L10:
            r0 = r0 | r14
            r1 = r15 & 2
            if (r1 == 0) goto L18
            r0 = r0 | 48
            goto L28
        L18:
            r2 = r14 & 48
            if (r2 != 0) goto L28
            boolean r2 = r13.O(r10)
            if (r2 == 0) goto L25
            r2 = 32
            goto L27
        L25:
            r2 = 16
        L27:
            r0 = r0 | r2
        L28:
            boolean r2 = r13.O(r11)
            if (r2 == 0) goto L31
            r2 = 256(0x100, float:3.59E-43)
            goto L33
        L31:
            r2 = 128(0x80, float:1.8E-43)
        L33:
            r0 = r0 | r2
            r2 = r15 & 8
            if (r2 == 0) goto L3b
            r0 = r0 | 3072(0xc00, float:4.305E-42)
            goto L4b
        L3b:
            r3 = r14 & 3072(0xc00, float:4.305E-42)
            if (r3 != 0) goto L4b
            boolean r3 = r13.e(r12)
            if (r3 == 0) goto L48
            r3 = 2048(0x800, float:2.87E-42)
            goto L4a
        L48:
            r3 = 1024(0x400, float:1.435E-42)
        L4a:
            r0 = r0 | r3
        L4b:
            r0 = r0 & 1171(0x493, float:1.641E-42)
            r3 = 1170(0x492, float:1.64E-42)
            if (r0 != r3) goto L5f
            boolean r0 = r13.j()
            if (r0 != 0) goto L58
            goto L5f
        L58:
            r13.I()
        L5b:
            r4 = r10
            r6 = r12
            goto L104
        L5f:
            r13.z0()
            r0 = r14 & 1
            if (r0 == 0) goto L71
            boolean r0 = r13.g0()
            if (r0 == 0) goto L6d
            goto L71
        L6d:
            r13.I()
            goto L7a
        L71:
            if (r1 == 0) goto L75
            X2.s$a r10 = X2.s.a.f25535a
        L75:
            if (r2 == 0) goto L7a
            r12 = 2147483647(0x7fffffff, float:NaN)
        L7a:
            r13.Z()
            r0 = 1849434622(0x6e3c21fe, float:1.4556069E28)
            r13.z(r0)
            java.lang.Object r0 = r13.A()
            z0.n$a$a r1 = p506z0.InterfaceC6988n.a.f86081a
            if (r0 != r1) goto L90
            l3.e$a r0 = l3.e.a.f63416a
            r13.t(r0)
        L90:
            vi.g r0 = (p445vi.g) r0
            r1 = 0
            r13.Y(r1)
            oi.a r0 = (p308oi.a) r0
            r2 = -1115894518(0xffffffffbd7ccd0a, float:-0.061718978)
            r13.z(r2)
            r2 = 1886828752(0x7076b8d0, float:3.0542695E29)
            r13.z(r2)
            p.b r2 = r13.f86142a
            boolean r2 = r2 instanceof X2.C2700b
            if (r2 == 0) goto L116
            r13.l()
            boolean r2 = r13.f86139S
            if (r2 == 0) goto Lba
            X2.t r2 = new X2.t
            r2.<init>(r0)
            r13.H(r2)
            goto Lbd
        Lba:
            r13.r()
        Lbd:
            Qj.s r0 = new Qj.s
            r2 = 2
            r0.<init>(r2)
            p506z0.H1.c(r9, r0, r13)
            L0.c r0 = new L0.c
            r2 = 1
            r0.<init>(r2)
            p506z0.H1.c(r10, r0, r13)
            W.t0 r0 = new W.t0
            r2 = 1
            r0.<init>(r2)
            p506z0.H1.c(r11, r0, r13)
            K.o1 r0 = new K.o1
            r2 = 1
            r0.<init>(r2)
            boolean r2 = r13.f86139S
            if (r2 != 0) goto Lf0
            java.lang.Object r2 = r13.A()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r12)
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 != 0) goto Lfe
        Lf0:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r12)
            r13.t(r2)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r12)
            r13.a(r2, r0)
        Lfe:
            r0 = 1
            F9.k.g(r13, r0, r1, r1)
            goto L5b
        L104:
            z0.S0 r10 = r13.a0()
            if (r10 == 0) goto L115
            l3.d r2 = new l3.d
            r3 = r9
            r5 = r11
            r7 = r14
            r8 = r15
            r2.<init>(r3, r4, r5, r6, r7, r8)
            r10.f85921d = r2
        L115:
            return
        L116:
            Nj.K.g()
            r9 = 0
            throw r9
    }
}
