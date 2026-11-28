package p386sh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.util.List<sh.a.d> f75700a = null;

    /* JADX INFO: renamed from: sh.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static class C0825a implements sh.a.d {
        @Override // sh.a.d
        public final java.lang.ClassLoader a() {
                r0 = this;
                java.lang.Thread r0 = java.lang.Thread.currentThread()
                java.lang.ClassLoader r0 = r0.getContextClassLoader()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b implements sh.a.d {
        @Override // sh.a.d
        public final java.lang.ClassLoader a() {
                r0 = this;
                java.lang.Class<sh.a> r0 = p386sh.a.class
                java.lang.ClassLoader r0 = r0.getClassLoader()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c implements sh.a.d {
        @Override // sh.a.d
        public final java.lang.ClassLoader a() {
                r0 = this;
                java.lang.ClassLoader r0 = java.lang.ClassLoader.getSystemClassLoader()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface d {
        java.lang.ClassLoader a();
    }

    static {
            sh.a$a r0 = new sh.a$a
            r0.<init>()
            sh.a$b r1 = new sh.a$b
            r1.<init>()
            sh.a$c r2 = new sh.a$c
            r2.<init>()
            r3 = 3
            sh.a$d[] r3 = new sh.a.d[r3]
            r4 = 0
            r3[r4] = r0
            r0 = 1
            r3[r0] = r1
            r0 = 2
            r3[r0] = r2
            java.util.List r0 = java.util.Arrays.asList(r3)
            p386sh.a.f75700a = r0
            return
    }

    public a() {
            r0 = this;
            r0.<init>()
            return
    }

    public static java.lang.Object a() {
            java.util.List<sh.a$d> r0 = p386sh.a.f75700a
            java.util.Iterator r0 = r0.iterator()
        L6:
            boolean r1 = r0.hasNext()
            java.lang.Class<th.n> r2 = p406th.n.class
            if (r1 == 0) goto L33
            java.lang.Object r1 = r0.next()
            sh.a$d r1 = (sh.a.d) r1
            java.lang.ClassLoader r1 = r1.a()
            java.util.ServiceLoader r1 = java.util.ServiceLoader.load(r2, r1)
            java.util.Iterator r2 = r1.iterator()
            boolean r2 = r2.hasNext()
            if (r2 == 0) goto L2f
            java.util.Iterator r1 = r1.iterator()
            java.lang.Object r1 = r1.next()
            goto L30
        L2f:
            r1 = 0
        L30:
            if (r1 == 0) goto L6
            return r1
        L33:
            sh.b r0 = new sh.b
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "Unable to find an implementation for "
            r1.<init>(r3)
            r1.append(r2)
            java.lang.String r2 = " using java.util.ServiceLoader. Ensure you include a backing implementation .jar in the classpath, for example jjwt-impl.jar, or your own .jar for custom implementations."
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
    }
}
