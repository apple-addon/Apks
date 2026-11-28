package p453w7;

/* JADX INFO: renamed from: w7.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6565b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final H0.h f80451a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final H0.h f80452b = null;

    /* JADX INFO: renamed from: w7.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final p453w7.C6565b.a f80453a = null;

        static {
                w7.b$a r0 = new w7.b$a
                r0.<init>()
                p453w7.C6565b.a.f80453a = r0
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r9, java.lang.Integer r10) {
                r8 = this;
                r5 = r9
                z0.n r5 = (p506z0.InterfaceC6988n) r5
                java.lang.Number r10 = (java.lang.Number) r10
                int r8 = r10.intValue()
                r8 = r8 & 3
                r9 = 2
                if (r8 != r9) goto L19
                boolean r8 = r5.j()
                if (r8 != 0) goto L15
                goto L19
            L15:
                r5.I()
                goto L39
            L19:
                r8 = 2131232319(0x7f08063f, float:1.8080744E38)
                r9 = 54
                b1.d r0 = p411u1.f.b(r8, r5, r9)
                z0.E1 r8 = Rb.n.f17009d
                java.lang.Object r8 = r5.y(r8)
                bc.a r8 = (p036bc.a) r8
                long r3 = r8.l
                r8 = 2132018191(0x7f14040f, float:1.9674682E38)
                java.lang.String r1 = O1.q.s(r5, r8)
                r2 = 0
                r6 = 0
                r7 = 4
                p446w0.R1.c(r0, r1, r2, r3, r5, r6, r7)
            L39:
                kotlin.Unit r8 = kotlin.Unit.f62964a
                return r8
        }
    }

    /* JADX INFO: renamed from: w7.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0865b implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final p453w7.C6565b.C0865b f80454a = null;

        static {
                w7.b$b r0 = new w7.b$b
                r0.<init>()
                p453w7.C6565b.C0865b.f80454a = r0
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r9, java.lang.Integer r10) {
                r8 = this;
                r5 = r9
                z0.n r5 = (p506z0.InterfaceC6988n) r5
                java.lang.Number r10 = (java.lang.Number) r10
                int r8 = r10.intValue()
                r8 = r8 & 3
                r9 = 2
                if (r8 != r9) goto L19
                boolean r8 = r5.j()
                if (r8 != 0) goto L15
                goto L19
            L15:
                r5.I()
                goto L32
            L19:
                r8 = 2131231938(0x7f0804c2, float:1.8079971E38)
                r9 = 54
                b1.d r0 = p411u1.f.b(r8, r5, r9)
                long r3 = p453w7.I.f80369a
                r8 = 2132018938(0x7f1406fa, float:1.9676197E38)
                java.lang.String r1 = O1.q.s(r5, r8)
                r2 = 0
                r6 = 3072(0xc00, float:4.305E-42)
                r7 = 4
                p446w0.R1.c(r0, r1, r2, r3, r5, r6, r7)
            L32:
                kotlin.Unit r8 = kotlin.Unit.f62964a
                return r8
        }
    }

    static {
            w7.b$a r0 = p453w7.C6565b.a.f80453a
            H0.h r1 = new H0.h
            r2 = -1667998513(0xffffffff9c945ccf, float:-9.817809E-22)
            r3 = 0
            r1.<init>(r2, r0, r3)
            p453w7.C6565b.f80451a = r1
            w7.b$b r0 = p453w7.C6565b.C0865b.f80454a
            H0.h r1 = new H0.h
            r2 = 395569919(0x1793eaff, float:9.558974E-25)
            r1.<init>(r2, r0, r3)
            p453w7.C6565b.f80452b = r1
            return
    }
}
