package p221k8;

/* JADX INFO: renamed from: k8.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5200k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final H0.h f62400a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final H0.h f62401b = null;

    /* JADX INFO: renamed from: k8.k$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.q<U.InterfaceC2404d, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final p221k8.C5200k.a f62402a = null;

        static {
                k8.k$a r0 = new k8.k$a
                r0.<init>()
                p221k8.C5200k.a.f62402a = r0
                return
        }

        @Override // p308oi.q
        public final kotlin.Unit invoke(U.InterfaceC2404d r1, p506z0.InterfaceC6988n r2, java.lang.Integer r3) {
                r0 = this;
                U.d r1 = (U.InterfaceC2404d) r1
                z0.n r2 = (p506z0.InterfaceC6988n) r2
                java.lang.Number r3 = (java.lang.Number) r3
                int r0 = r3.intValue()
                java.lang.String r3 = "$this$item"
                kotlin.jvm.internal.l.g(r1, r3)
                r0 = r0 & 17
                r1 = 16
                if (r0 != r1) goto L20
                boolean r0 = r2.j()
                if (r0 != 0) goto L1c
                goto L20
            L1c:
                r2.I()
                goto L33
            L20:
                O0.i$a r0 = O0.i.a.f14365a
                z0.E1 r1 = Rb.n.f17008c
                java.lang.Object r1 = r2.y(r1)
                bc.l r1 = (p036bc.l) r1
                float r1 = r1.f35823h
                O0.i r0 = S.C2062f1.f(r0, r1)
                E1.M.c(r0, r2)
            L33:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    /* JADX INFO: renamed from: k8.k$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final p221k8.C5200k.b f62403a = null;

        static {
                k8.k$b r0 = new k8.k$b
                r0.<init>()
                p221k8.C5200k.b.f62403a = r0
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
                goto L26
            L19:
                Ba.C r0 = Ba.C.f988a
                r3 = 0
                r4 = 0
                r1 = 0
                r2 = 0
                r6 = 24576(0x6000, float:3.4438E-41)
                r7 = 15
                r0.a(r1, r2, r3, r4, r5, r6, r7)
            L26:
                kotlin.Unit r8 = kotlin.Unit.f62964a
                return r8
        }
    }

    static {
            k8.k$a r0 = p221k8.C5200k.a.f62402a
            H0.h r1 = new H0.h
            r2 = -793499624(0xffffffffd0b42818, float:-2.4180212E10)
            r3 = 0
            r1.<init>(r2, r0, r3)
            p221k8.C5200k.f62400a = r1
            k8.k$b r0 = p221k8.C5200k.b.f62403a
            H0.h r1 = new H0.h
            r2 = 995473935(0x3b55ba0f, float:0.003261212)
            r1.<init>(r2, r0, r3)
            p221k8.C5200k.f62401b = r1
            return
    }
}
