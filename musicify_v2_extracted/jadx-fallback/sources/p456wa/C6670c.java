package p456wa;

/* JADX INFO: renamed from: wa.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6670c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final H0.h f82046a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final H0.h f82047b = null;

    /* JADX INFO: renamed from: wa.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.q<U.InterfaceC2404d, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final p456wa.C6670c.a f82048a = null;

        static {
                wa.c$a r0 = new wa.c$a
                r0.<init>()
                p456wa.C6670c.a.f82048a = r0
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
                goto L24
            L20:
                r0 = 0
                p456wa.y0.c(r2, r0)
            L24:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    /* JADX INFO: renamed from: wa.c$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p308oi.q<U.InterfaceC2404d, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final p456wa.C6670c.b f82049a = null;

        static {
                wa.c$b r0 = new wa.c$b
                r0.<init>()
                p456wa.C6670c.b.f82049a = r0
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
                goto L24
            L20:
                r0 = 0
                p456wa.y0.c(r2, r0)
            L24:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    static {
            wa.c$a r0 = p456wa.C6670c.a.f82048a
            H0.h r1 = new H0.h
            r2 = 319283440(0x1307e0f0, float:1.7150298E-27)
            r3 = 0
            r1.<init>(r2, r0, r3)
            p456wa.C6670c.f82046a = r1
            wa.c$b r0 = p456wa.C6670c.b.f82049a
            H0.h r1 = new H0.h
            r2 = 800947725(0x2fbd7e0d, float:3.4468464E-10)
            r1.<init>(r2, r0, r3)
            p456wa.C6670c.f82047b = r1
            return
    }
}
