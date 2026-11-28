package p242la;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class H1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final H0.h f63561a = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.r<p268mh.C5525w, p242la.C5325c, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final la.H1.a f63562a = null;

        static {
                la.H1$a r0 = new la.H1$a
                r0.<init>()
                la.H1.a.f63562a = r0
                return
        }

        @Override // p308oi.r
        public final kotlin.Unit invoke(p268mh.C5525w r2, p242la.C5325c r3, p506z0.InterfaceC6988n r4, java.lang.Integer r5) {
                r1 = this;
                mh.w r2 = (p268mh.C5525w) r2
                la.c r3 = (p242la.C5325c) r3
                z0.n r4 = (p506z0.InterfaceC6988n) r4
                java.lang.Number r5 = (java.lang.Number) r5
                int r1 = r5.intValue()
                java.lang.String r5 = "hazeState"
                kotlin.jvm.internal.l.g(r2, r5)
                java.lang.String r5 = "geometry"
                kotlin.jvm.internal.l.g(r3, r5)
                r5 = r1 & 6
                if (r5 != 0) goto L25
                boolean r5 = r4.O(r2)
                if (r5 == 0) goto L22
                r5 = 4
                goto L23
            L22:
                r5 = 2
            L23:
                r5 = r5 | r1
                goto L26
            L25:
                r5 = r1
            L26:
                r1 = r1 & 48
                if (r1 != 0) goto L36
                boolean r1 = r4.O(r3)
                if (r1 == 0) goto L33
                r1 = 32
                goto L35
            L33:
                r1 = 16
            L35:
                r5 = r5 | r1
            L36:
                r1 = r5 & 147(0x93, float:2.06E-43)
                r0 = 146(0x92, float:2.05E-43)
                if (r1 != r0) goto L47
                boolean r1 = r4.j()
                if (r1 != 0) goto L43
                goto L47
            L43:
                r4.I()
                goto L4c
            L47:
                r1 = r5 & 126(0x7e, float:1.77E-43)
                p242la.C5365p0.b(r2, r3, r4, r1)
            L4c:
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    static {
            la.H1$a r0 = la.H1.a.f63562a
            H0.h r1 = new H0.h
            r2 = 485765919(0x1cf4331f, float:1.615978E-21)
            r3 = 0
            r1.<init>(r2, r0, r3)
            p242la.H1.f63561a = r1
            return
    }
}
