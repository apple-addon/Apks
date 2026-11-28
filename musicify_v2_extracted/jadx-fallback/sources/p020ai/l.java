package p020ai;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class l {

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f29110a = null;

        static {
                ai.m[] r0 = p020ai.m.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                ai.m r1 = p020ai.m.SYNCHRONIZED     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                ai.m r1 = p020ai.m.PUBLICATION     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                ai.m r1 = p020ai.m.NONE     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                ai.l.a.f29110a = r0
                return
        }
    }

    public static <T> p020ai.k<T> a(p020ai.m r2, p308oi.a<? extends T> r3) {
            java.lang.String r0 = "mode"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "initializer"
            kotlin.jvm.internal.l.g(r3, r0)
            int[] r0 = ai.l.a.f29110a
            int r2 = r2.ordinal()
            r2 = r0[r2]
            r0 = 1
            if (r2 == r0) goto L37
            ai.B r0 = p020ai.B.f29092a
            r1 = 2
            if (r2 == r1) goto L2d
            r1 = 3
            if (r2 != r1) goto L27
            ai.F r2 = new ai.F
            r2.<init>()
            r2.f29097a = r3
            r2.f29098b = r0
            return r2
        L27:
            ai.n r2 = new ai.n
            r2.<init>()
            throw r2
        L2d:
            ai.s r2 = new ai.s
            r2.<init>()
            r2.f29114a = r3
            r2.f29115b = r0
            return r2
        L37:
            ai.t r2 = new ai.t
            r2.<init>(r3)
            return r2
    }

    public static p020ai.t b(p308oi.a r1) {
            java.lang.String r0 = "initializer"
            kotlin.jvm.internal.l.g(r1, r0)
            ai.t r0 = new ai.t
            r0.<init>(r1)
            return r0
    }
}
