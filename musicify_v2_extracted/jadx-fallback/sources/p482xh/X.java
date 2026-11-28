package p482xh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class X {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final H0.h f83990a = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final xh.X.a f83991a = null;

        static {
                xh.X$a r0 = new xh.X$a
                r1 = 2
                r0.<init>(r1)
                xh.X.a.f83991a = r0
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r10, java.lang.Integer r11) {
                r9 = this;
                r7 = r10
                z0.n r7 = (p506z0.InterfaceC6988n) r7
                java.lang.Number r11 = (java.lang.Number) r11
                int r9 = r11.intValue()
                r9 = r9 & 11
                r10 = 2
                if (r9 != r10) goto L19
                boolean r9 = r7.j()
                if (r9 != 0) goto L15
                goto L19
            L15:
                r7.I()
                goto L26
            L19:
                w0.A r0 = p446w0.A.f77935a
                r3 = 0
                r8 = 196608(0x30000, float:2.75506E-40)
                r1 = 0
                r2 = 0
                r4 = 0
                r5 = 0
                r0.a(r1, r2, r3, r4, r5, r7, r8)
            L26:
                kotlin.Unit r9 = kotlin.Unit.f62964a
                return r9
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.q<p446w0.W4, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final xh.X.b f83992a = null;

        static {
                xh.X$b r0 = new xh.X$b
                r1 = 3
                r0.<init>(r1)
                xh.X.b.f83992a = r0
                return
        }

        @Override // p308oi.q
        public final kotlin.Unit invoke(p446w0.W4 r7, p506z0.InterfaceC6988n r8, java.lang.Integer r9) {
                r6 = this;
                r0 = r7
                w0.W4 r0 = (p446w0.W4) r0
                r3 = r8
                z0.n r3 = (p506z0.InterfaceC6988n) r3
                java.lang.Number r9 = (java.lang.Number) r9
                int r6 = r9.intValue()
                java.lang.String r7 = "it"
                kotlin.jvm.internal.l.g(r0, r7)
                r7 = r6 & 14
                if (r7 != 0) goto L1f
                boolean r7 = r3.O(r0)
                if (r7 == 0) goto L1d
                r7 = 4
                goto L1e
            L1d:
                r7 = 2
            L1e:
                r6 = r6 | r7
            L1f:
                r7 = r6 & 91
                r8 = 18
                if (r7 != r8) goto L30
                boolean r7 = r3.j()
                if (r7 != 0) goto L2c
                goto L30
            L2c:
                r3.I()
                goto L38
            L30:
                r4 = r6 & 14
                r2 = 0
                r5 = 6
                r1 = 0
                p446w0.T4.b(r0, r1, r2, r3, r4, r5)
            L38:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    static {
            H0.h r0 = new H0.h
            xh.X$a r1 = xh.X.a.f83991a
            r2 = 1260304570(0x4b1eb8ba, float:1.0401978E7)
            r3 = 0
            r0.<init>(r2, r1, r3)
            H0.h r0 = new H0.h
            r1 = 850949364(0x32b874f4, float:2.1473603E-8)
            xh.X$b r2 = xh.X.b.f83992a
            r0.<init>(r1, r2, r3)
            p482xh.X.f83990a = r0
            return
    }
}
