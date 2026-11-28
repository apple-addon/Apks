package p008a6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface a {

    /* JADX INFO: renamed from: a6.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0330a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public wk.z f28774a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final wk.t f28775b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final double f28776c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final long f28777d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final long f28778e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final Xj.b f28779f;

        public C0330a() {
                r2 = this;
                r2.<init>()
                wk.t r0 = wk.l.f82434a
                r2.f28775b = r0
                r0 = 4581421828931458171(0x3f947ae147ae147b, double:0.02)
                r2.f28776c = r0
                r0 = 10485760(0xa00000, double:5.180654E-317)
                r2.f28777d = r0
                r0 = 262144000(0xfa00000, double:1.295163447E-315)
                r2.f28778e = r0
                Xj.c r0 = Nj.Y.f13596a
                Xj.b r0 = Xj.b.f26480b
                r2.f28779f = r0
                return
        }

        public final p008a6.f a() {
                r12 = this;
                wk.z r5 = r12.f28774a
                if (r5 == 0) goto L43
                double r0 = r12.f28776c
                r2 = 0
                int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r2 <= 0) goto L36
                java.io.File r2 = r5.o()     // Catch: java.lang.Exception -> L32
                r2.mkdir()     // Catch: java.lang.Exception -> L32
                java.lang.String r2 = r2.getAbsolutePath()     // Catch: java.lang.Exception -> L32
                android.os.StatFs r3 = new android.os.StatFs     // Catch: java.lang.Exception -> L32
                r3.<init>(r2)     // Catch: java.lang.Exception -> L32
                long r6 = r3.getBlockCountLong()     // Catch: java.lang.Exception -> L32
                double r6 = (double) r6     // Catch: java.lang.Exception -> L32
                double r0 = r0 * r6
                long r2 = r3.getBlockSizeLong()     // Catch: java.lang.Exception -> L32
                double r2 = (double) r2     // Catch: java.lang.Exception -> L32
                double r0 = r0 * r2
                long r6 = (long) r0     // Catch: java.lang.Exception -> L32
                long r8 = r12.f28777d     // Catch: java.lang.Exception -> L32
                long r10 = r12.f28778e     // Catch: java.lang.Exception -> L32
                long r0 = p425ui.j.j(r6, r8, r10)     // Catch: java.lang.Exception -> L32
                goto L34
            L32:
                long r0 = r12.f28777d
            L34:
                r1 = r0
                goto L39
            L36:
                r0 = 0
                goto L34
            L39:
                a6.f r0 = new a6.f
                wk.t r4 = r12.f28775b
                Xj.b r3 = r12.f28779f
                r0.<init>(r1, r3, r4, r5)
                return r0
            L43:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r0 = "directory == null"
                r12.<init>(r0)
                throw r12
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b extends java.io.Closeable {
        wk.z getData();

        wk.z getMetadata();

        a6.f.a r0();
    }

    a6.f.a a(java.lang.String r1);

    a6.f.b b(java.lang.String r1);

    wk.l c();
}
