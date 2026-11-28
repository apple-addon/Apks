package p221k8;

/* JADX INFO: renamed from: k8.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5215p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final H0.h f62471a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final H0.h f62472b = null;

    /* JADX INFO: renamed from: k8.p$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.q<U.InterfaceC2404d, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final p221k8.C5215p.a f62473a = null;

        static {
                k8.p$a r0 = new k8.p$a
                r0.<init>()
                p221k8.C5215p.a.f62473a = r0
                return
        }

        @Override // p308oi.q
        public final kotlin.Unit invoke(U.InterfaceC2404d r9, p506z0.InterfaceC6988n r10, java.lang.Integer r11) {
                r8 = this;
                U.d r9 = (U.InterfaceC2404d) r9
                r5 = r10
                z0.n r5 = (p506z0.InterfaceC6988n) r5
                java.lang.Number r11 = (java.lang.Number) r11
                int r8 = r11.intValue()
                java.lang.String r10 = "$this$item"
                kotlin.jvm.internal.l.g(r9, r10)
                r8 = r8 & 17
                r9 = 16
                if (r8 != r9) goto L21
                boolean r8 = r5.j()
                if (r8 != 0) goto L1d
                goto L21
            L1d:
                r5.I()
                goto L44
            L21:
                O0.i$a r8 = O0.i.a.f14365a
                z0.E1 r9 = Rb.n.f17008c
                java.lang.Object r9 = r5.y(r9)
                bc.l r9 = (p036bc.l) r9
                float r9 = r9.f35817b
                r10 = 0
                r11 = 2
                O0.i r0 = S.O0.h(r8, r9, r10, r11)
                r8 = 2132018034(0x7f140372, float:1.9674363E38)
                java.lang.String r1 = O1.q.s(r5, r8)
                r6 = 384(0x180, float:5.38E-43)
                r7 = 24
                r2 = 0
                r3 = 0
                r4 = 0
                Sb.T3.a(r0, r1, r2, r3, r4, r5, r6, r7)
            L44:
                kotlin.Unit r8 = kotlin.Unit.f62964a
                return r8
        }
    }

    /* JADX INFO: renamed from: k8.p$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p308oi.q<U.InterfaceC2404d, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final p221k8.C5215p.b f62474a = null;

        static {
                k8.p$b r0 = new k8.p$b
                r0.<init>()
                p221k8.C5215p.b.f62474a = r0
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

    static {
            k8.p$a r0 = p221k8.C5215p.a.f62473a
            H0.h r1 = new H0.h
            r2 = -461529074(0xffffffffe47da00e, float:-1.8714238E22)
            r3 = 0
            r1.<init>(r2, r0, r3)
            p221k8.C5215p.f62471a = r1
            k8.p$b r0 = p221k8.C5215p.b.f62474a
            H0.h r1 = new H0.h
            r2 = -1630912236(0xffffffff9eca4114, float:-2.1414498E-20)
            r1.<init>(r2, r0, r3)
            p221k8.C5215p.f62472b = r1
            return
    }
}
