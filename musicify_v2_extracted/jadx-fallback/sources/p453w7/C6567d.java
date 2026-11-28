package p453w7;

/* JADX INFO: renamed from: w7.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6567d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final H0.h f80470a = null;

    /* JADX INFO: renamed from: w7.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final p453w7.C6567d.a f80471a = null;

        static {
                w7.d$a r0 = new w7.d$a
                r0.<init>()
                p453w7.C6567d.a.f80471a = r0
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
                goto L3c
            L19:
                r8 = 2131232666(0x7f08079a, float:1.8081448E38)
                r9 = 6
                Z0.c r0 = p411u1.c.a(r8, r5, r9)
                O0.i$a r8 = O0.i.a.f14365a
                long r9 = V0.C2558y.f23310h
                a0.g r1 = p003a0.h.f28635a
                O0.i r2 = K.C1565w.b(r8, r9, r1)
                z0.E1 r8 = Rb.n.f17009d
                java.lang.Object r8 = r5.y(r8)
                bc.a r8 = (p036bc.a) r8
                long r3 = r8.l
                r1 = 0
                r6 = 56
                r7 = 0
                p446w0.R1.b(r0, r1, r2, r3, r5, r6, r7)
            L3c:
                kotlin.Unit r8 = kotlin.Unit.f62964a
                return r8
        }
    }

    static {
            w7.d$a r0 = p453w7.C6567d.a.f80471a
            H0.h r1 = new H0.h
            r2 = -165173477(0xfffffffff627a71b, float:-8.501005E32)
            r3 = 0
            r1.<init>(r2, r0, r3)
            p453w7.C6567d.f80470a = r1
            return
    }
}
