package p444vh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p444vh.a.C0857a f77880a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final vh.a.b f77881b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final vh.a.c f77882c = null;

    /* JADX INFO: renamed from: vh.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static class C0857a extends vh.a.d {
        @Override // vh.a.d
        public final java.lang.ClassLoader a() throws java.lang.Throwable {
                r0 = this;
                java.lang.Thread r0 = java.lang.Thread.currentThread()
                java.lang.ClassLoader r0 = r0.getContextClassLoader()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b extends vh.a.d {
        @Override // vh.a.d
        public final java.lang.ClassLoader a() throws java.lang.Throwable {
                r0 = this;
                java.lang.Class<vh.a> r0 = p444vh.a.class
                java.lang.ClassLoader r0 = r0.getClassLoader()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c extends vh.a.d {
        @Override // vh.a.d
        public final java.lang.ClassLoader a() throws java.lang.Throwable {
                r0 = this;
                java.lang.ClassLoader r0 = java.lang.ClassLoader.getSystemClassLoader()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class d {
        public abstract java.lang.ClassLoader a() throws java.lang.Throwable;
    }

    static {
            vh.a$a r0 = new vh.a$a
            r0.<init>()
            p444vh.a.f77880a = r0
            vh.a$b r0 = new vh.a$b
            r0.<init>()
            p444vh.a.f77881b = r0
            vh.a$c r0 = new vh.a$c
            r0.<init>()
            p444vh.a.f77882c = r0
            return
    }

    public a() {
            r0 = this;
            r0.<init>()
            return
    }

    public static <T> java.lang.Class<T> a(java.lang.String r2) throws p444vh.d {
            vh.a$a r0 = p444vh.a.f77880a
            r1 = 0
            java.lang.ClassLoader r0 = r0.a()     // Catch: java.lang.Throwable -> L8
            goto L9
        L8:
            r0 = r1
        L9:
            if (r0 == 0) goto L10
            java.lang.Class r0 = r0.loadClass(r2)     // Catch: java.lang.ClassNotFoundException -> L10
            goto L11
        L10:
            r0 = r1
        L11:
            if (r0 != 0) goto L23
            vh.a$b r0 = p444vh.a.f77881b
            java.lang.ClassLoader r0 = r0.a()     // Catch: java.lang.Throwable -> L1a
            goto L1b
        L1a:
            r0 = r1
        L1b:
            if (r0 == 0) goto L22
            java.lang.Class r0 = r0.loadClass(r2)     // Catch: java.lang.ClassNotFoundException -> L22
            goto L23
        L22:
            r0 = r1
        L23:
            if (r0 != 0) goto L34
            vh.a$c r0 = p444vh.a.f77882c
            java.lang.ClassLoader r0 = r0.a()     // Catch: java.lang.Throwable -> L2c
            goto L2d
        L2c:
            r0 = r1
        L2d:
            if (r0 == 0) goto L33
            java.lang.Class r1 = r0.loadClass(r2)     // Catch: java.lang.ClassNotFoundException -> L33
        L33:
            r0 = r1
        L34:
            if (r0 != 0) goto L52
            java.lang.String r0 = "Unable to load class named ["
            java.lang.String r1 = "] from the thread context, current, or system/application ClassLoaders.  All heuristics have been exhausted.  Class could not be found."
            java.lang.String r0 = F9.j.c(r0, r2, r1)
            java.lang.String r1 = "io.jsonwebtoken.impl"
            boolean r2 = r2.startsWith(r1)
            if (r2 == 0) goto L4c
            java.lang.String r2 = "  Have you remembered to include the jjwt-impl.jar in your runtime classpath?"
            java.lang.String r0 = A.c.d(r0, r2)
        L4c:
            vh.d r2 = new vh.d
            r2.<init>(r0)
            throw r2
        L52:
            return r0
    }

    public static <T> T b(java.lang.Class<T> r4) {
            java.lang.Object r4 = r4.newInstance()     // Catch: java.lang.Exception -> L5
            return r4
        L5:
            r0 = move-exception
            u1.e r1 = new u1.e
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Unable to instantiate class ["
            r2.<init>(r3)
            java.lang.String r4 = r4.getName()
            r2.append(r4)
            java.lang.String r4 = "]"
            r2.append(r4)
            java.lang.String r4 = r2.toString()
            r1.<init>(r4, r0)
            throw r1
    }
}
