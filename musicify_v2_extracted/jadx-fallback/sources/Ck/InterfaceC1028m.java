package Ck;

/* JADX INFO: renamed from: Ck.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface InterfaceC1028m<T> {

    /* JADX INFO: renamed from: Ck.m$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static java.util.ArrayList a(Ck.InterfaceC1028m r10, Ck.C1017b r11) {
                java.lang.String r0 = "padding"
                kotlin.jvm.internal.l.g(r11, r0)
                Ck.s0 r11 = r10.j(r11)
                O.D0 r0 = r10.a()
                int[] r1 = Ck.InterfaceC1028m.b.f2375a
                int r0 = r0.ordinal()
                r0 = r1[r0]
                float r1 = r11.f2400a
                r2 = 1
                float r11 = r11.f2401b
                if (r0 == r2) goto L64
                r2 = 2
                if (r0 != r2) goto L5e
                java.util.ArrayList r10 = r10.h()
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                java.util.Iterator r10 = r10.iterator()
            L2c:
                boolean r2 = r10.hasNext()
                if (r2 == 0) goto L5d
                java.lang.Object r2 = r10.next()
                r3 = r2
                Ck.l r3 = (Ck.InterfaceC1027l) r3
                long r4 = r3.d()
                r6 = 32
                long r4 = r4 >> r6
                int r4 = (int) r4
                float r4 = (float) r4
                int r4 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
                if (r4 < 0) goto L2c
                long r4 = r3.d()
                long r4 = r4 >> r6
                int r4 = (int) r4
                long r7 = r3.a()
                long r5 = r7 >> r6
                int r3 = (int) r5
                int r4 = r4 + r3
                float r3 = (float) r4
                int r3 = (r3 > r11 ? 1 : (r3 == r11 ? 0 : -1))
                if (r3 > 0) goto L2c
                r0.add(r2)
                goto L2c
            L5d:
                return r0
            L5e:
                ai.n r10 = new ai.n
                r10.<init>()
                throw r10
            L64:
                java.util.ArrayList r10 = r10.h()
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                java.util.Iterator r10 = r10.iterator()
            L71:
                boolean r2 = r10.hasNext()
                if (r2 == 0) goto La5
                java.lang.Object r2 = r10.next()
                r3 = r2
                Ck.l r3 = (Ck.InterfaceC1027l) r3
                long r4 = r3.d()
                r6 = 4294967295(0xffffffff, double:2.1219957905E-314)
                long r4 = r4 & r6
                int r4 = (int) r4
                float r4 = (float) r4
                int r4 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
                if (r4 < 0) goto L71
                long r4 = r3.d()
                long r4 = r4 & r6
                int r4 = (int) r4
                long r8 = r3.a()
                long r5 = r8 & r6
                int r3 = (int) r5
                int r4 = r4 + r3
                float r3 = (float) r4
                int r3 = (r3 > r11 ? 1 : (r3 == r11 ? 0 : -1))
                if (r3 > 0) goto L71
                r0.add(r2)
                goto L71
            La5:
                return r0
        }

        public static <T> int b(Ck.InterfaceC1028m<? extends T> r4) {
                O.D0 r0 = r4.a()
                int[] r1 = Ck.InterfaceC1028m.b.f2375a
                int r0 = r0.ordinal()
                r0 = r1[r0]
                r1 = 1
                if (r0 == r1) goto L21
                r1 = 2
                if (r0 != r1) goto L1b
                long r0 = r4.c()
                r4 = 32
                long r0 = r0 >> r4
            L19:
                int r4 = (int) r0
                return r4
            L1b:
                ai.n r4 = new ai.n
                r4.<init>()
                throw r4
            L21:
                long r0 = r4.c()
                r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
                long r0 = r0 & r2
                goto L19
        }

        public static <T> Ck.s0 c(Ck.InterfaceC1028m<? extends T> r4, Ck.C1017b r5) {
                java.lang.String r0 = "padding"
                kotlin.jvm.internal.l.g(r5, r0)
                O.D0 r0 = r4.a()
                int[] r1 = Ck.InterfaceC1028m.b.f2375a
                int r0 = r0.ordinal()
                r0 = r1[r0]
                r1 = 1
                if (r0 == r1) goto L26
                r1 = 2
                if (r0 != r1) goto L20
                long r0 = r4.c()
                r4 = 32
                long r0 = r0 >> r4
            L1e:
                int r4 = (int) r0
                goto L31
            L20:
                ai.n r4 = new ai.n
                r4.<init>()
                throw r4
            L26:
                long r0 = r4.c()
                r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
                long r0 = r0 & r2
                goto L1e
            L31:
                float r4 = (float) r4
                float r0 = r5.f2299b
                float r4 = r4 - r0
                Ck.s0 r0 = new Ck.s0
                float r5 = r5.f2298a
                r0.<init>(r5, r4)
                return r0
        }
    }

    /* JADX INFO: renamed from: Ck.m$b */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f2375a = null;

        static {
                O.D0[] r0 = O.D0.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                O.D0 r1 = O.D0.Vertical     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                O.D0 r1 = O.D0.Horizontal     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                Ck.InterfaceC1028m.b.f2375a = r0
                return
        }
    }

    O.D0 a();

    boolean b();

    long c();

    int d();

    java.util.ArrayList h();

    java.util.List<Ck.InterfaceC1027l<T>> i(Ck.C1015a r1);

    Ck.s0 j(Ck.C1017b r1);

    int k();

    Ck.s0 l(Ck.C1015a r1);
}
