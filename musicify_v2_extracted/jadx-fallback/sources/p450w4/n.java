package p450w4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface n {

    /* JADX INFO: compiled from: MusicApp */
    public interface a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final w4.n.a.C0861a f80233a = null;

        /* JADX INFO: renamed from: w4.n$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public class C0861a implements w4.n.a {
            @Override // w4.n.a
            public final boolean a(p509z3.r r1) {
                    r0 = this;
                    r0 = 0
                    return r0
            }

            @Override // w4.n.a
            public final int b(p509z3.r r1) {
                    r0 = this;
                    r0 = 1
                    return r0
            }

            @Override // w4.n.a
            public final p450w4.n c(p509z3.r r1) {
                    r0 = this;
                    java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                    java.lang.String r1 = "This SubtitleParser.Factory doesn't support any formats."
                    r0.<init>(r1)
                    throw r0
            }
        }

        static {
                w4.n$a$a r0 = new w4.n$a$a
                r0.<init>()
                w4.n.a.f80233a = r0
                return
        }

        boolean a(p509z3.r r1);

        int b(p509z3.r r1);

        p450w4.n c(p509z3.r r1);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final w4.n.b f80234c = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f80235a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f80236b;

        static {
                w4.n$b r0 = new w4.n$b
                r1 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                r3 = 0
                r0.<init>(r1, r3)
                w4.n.b.f80234c = r0
                return
        }

        public b(long r1, boolean r3) {
                r0 = this;
                r0.<init>()
                r0.f80235a = r1
                r0.f80236b = r3
                return
        }
    }

    default p450w4.h a(byte[] r7, int r8, int r9) {
            r6 = this;
            Uf.E$b r8 = Uf.E.f22670b
            Uf.E$a r8 = new Uf.E$a
            r8.<init>()
            w4.n$b r4 = w4.n.b.f80234c
            I3.W r5 = new I3.W
            r0 = 6
            r5.<init>(r8, r0)
            r2 = 0
            r0 = r6
            r1 = r7
            r3 = r9
            r0.b(r1, r2, r3, r4, r5)
            w4.d r6 = new w4.d
            Uf.l0 r7 = r8.g()
            r6.<init>(r7)
            return r6
    }

    void b(byte[] r1, int r2, int r3, w4.n.b r4, C3.InterfaceC0997o<p450w4.c> r5);

    default void reset() {
            r0 = this;
            return
    }
}
