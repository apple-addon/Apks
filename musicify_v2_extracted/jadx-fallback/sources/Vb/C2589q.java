package Vb;

/* JADX INFO: renamed from: Vb.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2589q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final H0.h f24042a = null;

    /* JADX INFO: renamed from: Vb.q$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.q<O0.i, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Vb.C2589q.a f24043a = null;

        static {
                Vb.q$a r0 = new Vb.q$a
                r0.<init>()
                Vb.C2589q.a.f24043a = r0
                return
        }

        @Override // p308oi.q
        public final kotlin.Unit invoke(O0.i r12, p506z0.InterfaceC6988n r13, java.lang.Integer r14) {
                r11 = this;
                r0 = r12
                O0.i r0 = (O0.i) r0
                r8 = r13
                z0.n r8 = (p506z0.InterfaceC6988n) r8
                java.lang.Number r14 = (java.lang.Number) r14
                int r11 = r14.intValue()
                java.lang.String r12 = "it"
                kotlin.jvm.internal.l.g(r0, r12)
                r12 = r11 & 6
                if (r12 != 0) goto L1f
                boolean r12 = r8.O(r0)
                if (r12 == 0) goto L1d
                r12 = 4
                goto L1e
            L1d:
                r12 = 2
            L1e:
                r11 = r11 | r12
            L1f:
                r12 = r11 & 19
                r13 = 18
                if (r12 != r13) goto L30
                boolean r12 = r8.j()
                if (r12 != 0) goto L2c
                goto L30
            L2c:
                r8.I()
                goto L4b
            L30:
                long r1 = Rb.C1872a.f(r8)
                r12 = 0
                r14 = 1
                long r4 = Rb.C1872a.h(r12, r8, r14)
                float r3 = Vb.C2588p.f24034h
                r12 = 0
                float r7 = (float) r12
                r11 = r11 & 14
                r12 = 196992(0x30180, float:2.76045E-40)
                r9 = r11 | r12
                r10 = 0
                r6 = 1
                p446w0.C6522w3.a(r0, r1, r3, r4, r6, r7, r8, r9, r10)
            L4b:
                kotlin.Unit r11 = kotlin.Unit.f62964a
                return r11
        }
    }

    static {
            Vb.q$a r0 = Vb.C2589q.a.f24043a
            H0.h r1 = new H0.h
            r2 = -1078721264(0xffffffffbfb40510, float:-1.4064045)
            r3 = 0
            r1.<init>(r2, r0, r3)
            Vb.C2589q.f24042a = r1
            return
    }
}
