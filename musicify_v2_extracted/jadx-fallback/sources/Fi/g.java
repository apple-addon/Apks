package Fi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface g extends java.lang.Iterable<Fi.b>, p328pi.a {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Fi.g.a.C0051a f4448a = null;

        /* JADX INFO: renamed from: Fi.g$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0051a implements Fi.g {
            @Override // Fi.g
            public final boolean c0(p087dj.c r1) {
                    r0 = this;
                    boolean r0 = Fi.g.b.b(r0, r1)
                    return r0
            }

            @Override // Fi.g
            public final boolean isEmpty() {
                    r0 = this;
                    r0 = 1
                    return r0
            }

            @Override // java.lang.Iterable
            public final java.util.Iterator<Fi.b> iterator() {
                    r0 = this;
                    bi.w r0 = p042bi.w.f36257a
                    return r0
            }

            public final java.lang.String toString() {
                    r0 = this;
                    java.lang.String r0 = "EMPTY"
                    return r0
            }

            @Override // Fi.g
            public final Fi.b x(p087dj.c r1) {
                    r0 = this;
                    java.lang.String r0 = "fqName"
                    kotlin.jvm.internal.l.g(r1, r0)
                    r0 = 0
                    return r0
            }
        }

        static {
                Fi.g$a$a r0 = new Fi.g$a$a
                r0.<init>()
                Fi.g.a.f4448a = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        public static Fi.b a(Fi.g r2, p087dj.c r3) {
                java.lang.String r0 = "fqName"
                kotlin.jvm.internal.l.g(r3, r0)
                java.util.Iterator r2 = r2.iterator()
            L9:
                boolean r0 = r2.hasNext()
                if (r0 == 0) goto L21
                java.lang.Object r0 = r2.next()
                r1 = r0
                Fi.b r1 = (Fi.b) r1
                dj.c r1 = r1.c()
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 == 0) goto L9
                goto L22
            L21:
                r0 = 0
            L22:
                Fi.b r0 = (Fi.b) r0
                return r0
        }

        public static boolean b(Fi.g r1, p087dj.c r2) {
                java.lang.String r0 = "fqName"
                kotlin.jvm.internal.l.g(r2, r0)
                Fi.b r1 = r1.x(r2)
                if (r1 == 0) goto Ld
                r1 = 1
                return r1
            Ld:
                r1 = 0
                return r1
        }
    }

    boolean c0(p087dj.c r1);

    boolean isEmpty();

    Fi.b x(p087dj.c r1);
}
