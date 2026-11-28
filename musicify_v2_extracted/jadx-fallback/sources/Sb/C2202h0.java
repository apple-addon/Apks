package Sb;

/* JADX INFO: renamed from: Sb.h0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2202h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final H0.h f20183a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final H0.h f20184b = null;

    /* JADX INFO: renamed from: Sb.h0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Sb.C2202h0.a f20185a = null;

        static {
                Sb.h0$a r0 = new Sb.h0$a
                r0.<init>()
                Sb.C2202h0.a.f20185a = r0
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r1, java.lang.Integer r2) {
                r0 = this;
                z0.n r1 = (p506z0.InterfaceC6988n) r1
                java.lang.Number r2 = (java.lang.Number) r2
                int r0 = r2.intValue()
                r0 = r0 & 3
                r2 = 2
                if (r0 != r2) goto L17
                boolean r0 = r1.j()
                if (r0 != 0) goto L14
                goto L17
            L14:
                r1.I()
            L17:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    /* JADX INFO: renamed from: Sb.h0$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Sb.C2202h0.b f20186a = null;

        static {
                Sb.h0$b r0 = new Sb.h0$b
                r0.<init>()
                Sb.C2202h0.b.f20186a = r0
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r1, java.lang.Integer r2) {
                r0 = this;
                z0.n r1 = (p506z0.InterfaceC6988n) r1
                java.lang.Number r2 = (java.lang.Number) r2
                int r0 = r2.intValue()
                r0 = r0 & 3
                r2 = 2
                if (r0 != r2) goto L17
                boolean r0 = r1.j()
                if (r0 != 0) goto L14
                goto L17
            L14:
                r1.I()
            L17:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    static {
            Sb.h0$a r0 = Sb.C2202h0.a.f20185a
            H0.h r1 = new H0.h
            r2 = 1756546521(0x68b2c5d9, float:6.753847E24)
            r3 = 0
            r1.<init>(r2, r0, r3)
            Sb.C2202h0.f20183a = r1
            Sb.h0$b r0 = Sb.C2202h0.b.f20186a
            H0.h r1 = new H0.h
            r2 = -25083620(0xfffffffffe81411c, float:-8.590424E37)
            r1.<init>(r2, r0, r3)
            Sb.C2202h0.f20184b = r1
            return
    }
}
