package tk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class f implements tk.j {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final tk.e f76321f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Class<? super javax.net.ssl.SSLSocket> f76322a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.reflect.Method f76323b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.reflect.Method f76324c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.reflect.Method f76325d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.lang.reflect.Method f76326e;

    static {
            tk.e r0 = new tk.e
            r0.<init>()
            tk.f.f76321f = r0
            return
    }

    public f(java.lang.Class<? super javax.net.ssl.SSLSocket> r3) {
            r2 = this;
            r2.<init>()
            r2.f76322a = r3
            java.lang.Class r0 = java.lang.Boolean.TYPE
            java.lang.Class[] r0 = new java.lang.Class[]{r0}
            java.lang.String r1 = "setUseSessionTickets"
            java.lang.reflect.Method r0 = r3.getDeclaredMethod(r1, r0)
            java.lang.String r1 = "sslSocketClass.getDeclar…:class.javaPrimitiveType)"
            kotlin.jvm.internal.l.f(r0, r1)
            r2.f76323b = r0
            java.lang.Class<java.lang.String> r0 = java.lang.String.class
            java.lang.Class[] r0 = new java.lang.Class[]{r0}
            java.lang.String r1 = "setHostname"
            java.lang.reflect.Method r0 = r3.getMethod(r1, r0)
            r2.f76324c = r0
            r0 = 0
            java.lang.Class[] r0 = new java.lang.Class[r0]
            java.lang.String r1 = "getAlpnSelectedProtocol"
            java.lang.reflect.Method r0 = r3.getMethod(r1, r0)
            r2.f76325d = r0
            java.lang.Class<byte[]> r0 = byte[].class
            java.lang.Class[] r0 = new java.lang.Class[]{r0}
            java.lang.String r1 = "setAlpnProtocols"
            java.lang.reflect.Method r3 = r3.getMethod(r1, r0)
            r2.f76326e = r3
            return
    }

    @Override // tk.j
    public final boolean a() {
            r0 = this;
            int r0 = sk.b.f75802c
            r0 = 0
            return r0
    }

    @Override // tk.j
    public final boolean b(javax.net.ssl.SSLSocket r1) {
            r0 = this;
            java.lang.Class<? super javax.net.ssl.SSLSocket> r0 = r0.f76322a
            boolean r0 = r0.isInstance(r1)
            return r0
    }

    @Override // tk.j
    public final java.lang.String c(javax.net.ssl.SSLSocket r2) {
            r1 = this;
            java.lang.Class<? super javax.net.ssl.SSLSocket> r0 = r1.f76322a
            boolean r0 = r0.isInstance(r2)
            if (r0 != 0) goto L9
            goto L35
        L9:
            java.lang.reflect.Method r1 = r1.f76325d     // Catch: java.lang.reflect.InvocationTargetException -> L1e java.lang.IllegalAccessException -> L3d
            r0 = 0
            java.lang.Object[] r0 = new java.lang.Object[r0]     // Catch: java.lang.reflect.InvocationTargetException -> L1e java.lang.IllegalAccessException -> L3d
            java.lang.Object r1 = r1.invoke(r2, r0)     // Catch: java.lang.reflect.InvocationTargetException -> L1e java.lang.IllegalAccessException -> L3d
            byte[] r1 = (byte[]) r1     // Catch: java.lang.reflect.InvocationTargetException -> L1e java.lang.IllegalAccessException -> L3d
            if (r1 == 0) goto L35
            java.lang.String r2 = new java.lang.String     // Catch: java.lang.reflect.InvocationTargetException -> L1e java.lang.IllegalAccessException -> L3d
            java.nio.charset.Charset r0 = Gj.C1150b.f5517b     // Catch: java.lang.reflect.InvocationTargetException -> L1e java.lang.IllegalAccessException -> L3d
            r2.<init>(r1, r0)     // Catch: java.lang.reflect.InvocationTargetException -> L1e java.lang.IllegalAccessException -> L3d
            return r2
        L1e:
            r1 = move-exception
            java.lang.Throwable r2 = r1.getCause()
            boolean r0 = r2 instanceof java.lang.NullPointerException
            if (r0 == 0) goto L37
            java.lang.NullPointerException r2 = (java.lang.NullPointerException) r2
            java.lang.String r2 = r2.getMessage()
            java.lang.String r0 = "ssl == null"
            boolean r2 = kotlin.jvm.internal.l.c(r2, r0)
            if (r2 == 0) goto L37
        L35:
            r1 = 0
            return r1
        L37:
            java.lang.AssertionError r2 = new java.lang.AssertionError
            r2.<init>(r1)
            throw r2
        L3d:
            r1 = move-exception
            java.lang.AssertionError r2 = new java.lang.AssertionError
            r2.<init>(r1)
            throw r2
    }

    @Override // tk.j
    public final void d(javax.net.ssl.SSLSocket r3, java.lang.String r4, java.util.List<? extends jk.z> r5) {
            r2 = this;
            java.lang.String r0 = "protocols"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.Class<? super javax.net.ssl.SSLSocket> r0 = r2.f76322a
            boolean r0 = r0.isInstance(r3)
            if (r0 == 0) goto L41
            java.lang.reflect.Method r0 = r2.f76323b     // Catch: java.lang.reflect.InvocationTargetException -> L33 java.lang.IllegalAccessException -> L3a
            java.lang.Boolean r1 = java.lang.Boolean.TRUE     // Catch: java.lang.reflect.InvocationTargetException -> L33 java.lang.IllegalAccessException -> L3a
            java.lang.Object[] r1 = new java.lang.Object[]{r1}     // Catch: java.lang.reflect.InvocationTargetException -> L33 java.lang.IllegalAccessException -> L3a
            r0.invoke(r3, r1)     // Catch: java.lang.reflect.InvocationTargetException -> L33 java.lang.IllegalAccessException -> L3a
            if (r4 == 0) goto L23
            java.lang.reflect.Method r0 = r2.f76324c     // Catch: java.lang.reflect.InvocationTargetException -> L33 java.lang.IllegalAccessException -> L3a
            java.lang.Object[] r4 = new java.lang.Object[]{r4}     // Catch: java.lang.reflect.InvocationTargetException -> L33 java.lang.IllegalAccessException -> L3a
            r0.invoke(r3, r4)     // Catch: java.lang.reflect.InvocationTargetException -> L33 java.lang.IllegalAccessException -> L3a
        L23:
            java.lang.reflect.Method r2 = r2.f76326e     // Catch: java.lang.reflect.InvocationTargetException -> L33 java.lang.IllegalAccessException -> L3a
            sk.h r4 = sk.h.f75819a     // Catch: java.lang.reflect.InvocationTargetException -> L33 java.lang.IllegalAccessException -> L3a
            byte[] r4 = sk.h.a.b(r5)     // Catch: java.lang.reflect.InvocationTargetException -> L33 java.lang.IllegalAccessException -> L3a
            java.lang.Object[] r4 = new java.lang.Object[]{r4}     // Catch: java.lang.reflect.InvocationTargetException -> L33 java.lang.IllegalAccessException -> L3a
            r2.invoke(r3, r4)     // Catch: java.lang.reflect.InvocationTargetException -> L33 java.lang.IllegalAccessException -> L3a
            return
        L33:
            r2 = move-exception
            java.lang.AssertionError r3 = new java.lang.AssertionError
            r3.<init>(r2)
            throw r3
        L3a:
            r2 = move-exception
            java.lang.AssertionError r3 = new java.lang.AssertionError
            r3.<init>(r2)
            throw r3
        L41:
            return
    }
}
