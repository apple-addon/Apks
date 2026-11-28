package sk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e extends sk.h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.reflect.Method f75808c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.reflect.Method f75809d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.lang.reflect.Method f75810e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.lang.Class<?> f75811f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final java.lang.Class<?> f75812g;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements java.lang.reflect.InvocationHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.ArrayList f75813a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f75814b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public java.lang.String f75815c;

        public a(java.util.ArrayList r1) {
                r0 = this;
                r0.<init>()
                r0.f75813a = r1
                return
        }

        @Override // java.lang.reflect.InvocationHandler
        public final java.lang.Object invoke(java.lang.Object r8, java.lang.reflect.Method r9, java.lang.Object[] r10) throws java.lang.Throwable {
                r7 = this;
                java.lang.String r0 = "proxy"
                kotlin.jvm.internal.l.g(r8, r0)
                java.lang.String r8 = "method"
                kotlin.jvm.internal.l.g(r9, r8)
                r8 = 0
                if (r10 != 0) goto Lf
                java.lang.Object[] r10 = new java.lang.Object[r8]
            Lf:
                java.lang.String r0 = r9.getName()
                java.lang.Class r1 = r9.getReturnType()
                java.lang.String r2 = "supports"
                boolean r2 = kotlin.jvm.internal.l.c(r0, r2)
                if (r2 == 0) goto L2a
                java.lang.Class r2 = java.lang.Boolean.TYPE
                boolean r2 = kotlin.jvm.internal.l.c(r2, r1)
                if (r2 == 0) goto L2a
                java.lang.Boolean r7 = java.lang.Boolean.TRUE
                return r7
            L2a:
                java.lang.String r2 = "unsupported"
                boolean r2 = kotlin.jvm.internal.l.c(r0, r2)
                r3 = 1
                r4 = 0
                if (r2 == 0) goto L3f
                java.lang.Class r2 = java.lang.Void.TYPE
                boolean r2 = kotlin.jvm.internal.l.c(r2, r1)
                if (r2 == 0) goto L3f
                r7.f75814b = r3
                return r4
            L3f:
                java.lang.String r2 = "protocols"
                boolean r2 = kotlin.jvm.internal.l.c(r0, r2)
                java.util.ArrayList r5 = r7.f75813a
                if (r2 == 0) goto L4d
                int r2 = r10.length
                if (r2 != 0) goto L4d
                return r5
            L4d:
                java.lang.String r2 = "selectProtocol"
                boolean r2 = kotlin.jvm.internal.l.c(r0, r2)
                java.lang.String r6 = "null cannot be cast to non-null type kotlin.String"
                if (r2 != 0) goto L5f
                java.lang.String r2 = "select"
                boolean r2 = kotlin.jvm.internal.l.c(r0, r2)
                if (r2 == 0) goto L9e
            L5f:
                java.lang.Class<java.lang.String> r2 = java.lang.String.class
                boolean r1 = r2.equals(r1)
                if (r1 == 0) goto L9e
                int r1 = r10.length
                if (r1 != r3) goto L9e
                r1 = r10[r8]
                boolean r2 = r1 instanceof java.util.List
                if (r2 == 0) goto L9e
                java.lang.String r9 = "null cannot be cast to non-null type kotlin.collections.List<*>"
                kotlin.jvm.internal.l.e(r1, r9)
                java.util.List r1 = (java.util.List) r1
                int r9 = r1.size()
                if (r9 < 0) goto L95
                r10 = r8
            L7e:
                java.lang.Object r0 = r1.get(r10)
                kotlin.jvm.internal.l.e(r0, r6)
                java.lang.String r0 = (java.lang.String) r0
                boolean r2 = r5.contains(r0)
                if (r2 == 0) goto L90
                r7.f75815c = r0
                return r0
            L90:
                if (r10 == r9) goto L95
                int r10 = r10 + 1
                goto L7e
            L95:
                java.lang.Object r8 = r5.get(r8)
                java.lang.String r8 = (java.lang.String) r8
                r7.f75815c = r8
                return r8
            L9e:
                java.lang.String r1 = "protocolSelected"
                boolean r1 = kotlin.jvm.internal.l.c(r0, r1)
                if (r1 != 0) goto Lae
                java.lang.String r1 = "selected"
                boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
                if (r0 == 0) goto Lbb
            Lae:
                int r0 = r10.length
                if (r0 != r3) goto Lbb
                r8 = r10[r8]
                kotlin.jvm.internal.l.e(r8, r6)
                java.lang.String r8 = (java.lang.String) r8
                r7.f75815c = r8
                return r4
            Lbb:
                int r8 = r10.length
                java.lang.Object[] r8 = java.util.Arrays.copyOf(r10, r8)
                java.lang.Object r7 = r9.invoke(r7, r8)
                return r7
        }
    }

    public e(java.lang.reflect.Method r1, java.lang.reflect.Method r2, java.lang.reflect.Method r3, java.lang.Class<?> r4, java.lang.Class<?> r5) {
            r0 = this;
            r0.<init>()
            r0.f75808c = r1
            r0.f75809d = r2
            r0.f75810e = r3
            r0.f75811f = r4
            r0.f75812g = r5
            return
    }

    @Override // sk.h
    public final void a(javax.net.ssl.SSLSocket r3) {
            r2 = this;
            java.lang.String r0 = "failed to remove ALPN"
            java.lang.reflect.Method r2 = r2.f75810e     // Catch: java.lang.reflect.InvocationTargetException -> Ld java.lang.IllegalAccessException -> Lf
            java.lang.Object[] r3 = new java.lang.Object[]{r3}     // Catch: java.lang.reflect.InvocationTargetException -> Ld java.lang.IllegalAccessException -> Lf
            r1 = 0
            r2.invoke(r1, r3)     // Catch: java.lang.reflect.InvocationTargetException -> Ld java.lang.IllegalAccessException -> Lf
            return
        Ld:
            r2 = move-exception
            goto L11
        Lf:
            r2 = move-exception
            goto L17
        L11:
            java.lang.AssertionError r3 = new java.lang.AssertionError
            r3.<init>(r0, r2)
            throw r3
        L17:
            java.lang.AssertionError r3 = new java.lang.AssertionError
            r3.<init>(r0, r2)
            throw r3
    }

    @Override // sk.h
    public final void d(javax.net.ssl.SSLSocket r5, java.lang.String r6, java.util.List<? extends jk.z> r7) {
            r4 = this;
            java.lang.String r6 = "failed to set ALPN"
            java.lang.String r0 = "protocols"
            kotlin.jvm.internal.l.g(r7, r0)
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r7 = r7.iterator()
        L12:
            boolean r1 = r7.hasNext()
            if (r1 == 0) goto L27
            java.lang.Object r1 = r7.next()
            r2 = r1
            jk.z r2 = (jk.z) r2
            jk.z r3 = jk.z.HTTP_1_0
            if (r2 == r3) goto L12
            r0.add(r1)
            goto L12
        L27:
            java.util.ArrayList r7 = new java.util.ArrayList
            r1 = 10
            int r1 = p042bi.p.A(r0, r1)
            r7.<init>(r1)
            java.util.Iterator r0 = r0.iterator()
        L36:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L4a
            java.lang.Object r1 = r0.next()
            jk.z r1 = (jk.z) r1
            java.lang.String r1 = r1.toString()
            r7.add(r1)
            goto L36
        L4a:
            java.lang.Class<sk.h> r0 = sk.h.class
            java.lang.ClassLoader r0 = r0.getClassLoader()     // Catch: java.lang.IllegalAccessException -> L6c java.lang.reflect.InvocationTargetException -> L6e
            java.lang.Class<?> r1 = r4.f75811f     // Catch: java.lang.IllegalAccessException -> L6c java.lang.reflect.InvocationTargetException -> L6e
            java.lang.Class<?> r2 = r4.f75812g     // Catch: java.lang.IllegalAccessException -> L6c java.lang.reflect.InvocationTargetException -> L6e
            java.lang.Class[] r1 = new java.lang.Class[]{r1, r2}     // Catch: java.lang.IllegalAccessException -> L6c java.lang.reflect.InvocationTargetException -> L6e
            sk.e$a r2 = new sk.e$a     // Catch: java.lang.IllegalAccessException -> L6c java.lang.reflect.InvocationTargetException -> L6e
            r2.<init>(r7)     // Catch: java.lang.IllegalAccessException -> L6c java.lang.reflect.InvocationTargetException -> L6e
            java.lang.Object r7 = java.lang.reflect.Proxy.newProxyInstance(r0, r1, r2)     // Catch: java.lang.IllegalAccessException -> L6c java.lang.reflect.InvocationTargetException -> L6e
            java.lang.reflect.Method r4 = r4.f75808c     // Catch: java.lang.IllegalAccessException -> L6c java.lang.reflect.InvocationTargetException -> L6e
            java.lang.Object[] r5 = new java.lang.Object[]{r5, r7}     // Catch: java.lang.IllegalAccessException -> L6c java.lang.reflect.InvocationTargetException -> L6e
            r7 = 0
            r4.invoke(r7, r5)     // Catch: java.lang.IllegalAccessException -> L6c java.lang.reflect.InvocationTargetException -> L6e
            return
        L6c:
            r4 = move-exception
            goto L70
        L6e:
            r4 = move-exception
            goto L76
        L70:
            java.lang.AssertionError r5 = new java.lang.AssertionError
            r5.<init>(r6, r4)
            throw r5
        L76:
            java.lang.AssertionError r5 = new java.lang.AssertionError
            r5.<init>(r6, r4)
            throw r5
    }

    @Override // sk.h
    public final java.lang.String e(javax.net.ssl.SSLSocket r4) {
            r3 = this;
            java.lang.String r0 = "failed to get ALPN selected protocol"
            java.lang.reflect.Method r3 = r3.f75809d     // Catch: java.lang.IllegalAccessException -> L2d java.lang.reflect.InvocationTargetException -> L2f
            java.lang.Object[] r4 = new java.lang.Object[]{r4}     // Catch: java.lang.IllegalAccessException -> L2d java.lang.reflect.InvocationTargetException -> L2f
            r1 = 0
            java.lang.Object r3 = r3.invoke(r1, r4)     // Catch: java.lang.IllegalAccessException -> L2d java.lang.reflect.InvocationTargetException -> L2f
            java.lang.reflect.InvocationHandler r3 = java.lang.reflect.Proxy.getInvocationHandler(r3)     // Catch: java.lang.IllegalAccessException -> L2d java.lang.reflect.InvocationTargetException -> L2f
            java.lang.String r4 = "null cannot be cast to non-null type okhttp3.internal.platform.Jdk8WithJettyBootPlatform.AlpnProvider"
            kotlin.jvm.internal.l.e(r3, r4)     // Catch: java.lang.IllegalAccessException -> L2d java.lang.reflect.InvocationTargetException -> L2f
            sk.e$a r3 = (sk.e.a) r3     // Catch: java.lang.IllegalAccessException -> L2d java.lang.reflect.InvocationTargetException -> L2f
            boolean r4 = r3.f75814b     // Catch: java.lang.IllegalAccessException -> L2d java.lang.reflect.InvocationTargetException -> L2f
            if (r4 != 0) goto L27
            java.lang.String r2 = r3.f75815c     // Catch: java.lang.IllegalAccessException -> L2d java.lang.reflect.InvocationTargetException -> L2f
            if (r2 != 0) goto L27
            java.lang.String r3 = "ALPN callback dropped: HTTP/2 is disabled. Is alpn-boot on the boot class path?"
            r4 = 4
            sk.h.g(r4, r3, r1)     // Catch: java.lang.IllegalAccessException -> L2d java.lang.reflect.InvocationTargetException -> L2f
            return r1
        L27:
            if (r4 == 0) goto L2a
            return r1
        L2a:
            java.lang.String r3 = r3.f75815c     // Catch: java.lang.IllegalAccessException -> L2d java.lang.reflect.InvocationTargetException -> L2f
            return r3
        L2d:
            r3 = move-exception
            goto L31
        L2f:
            r3 = move-exception
            goto L37
        L31:
            java.lang.AssertionError r4 = new java.lang.AssertionError
            r4.<init>(r0, r3)
            throw r4
        L37:
            java.lang.AssertionError r4 = new java.lang.AssertionError
            r4.<init>(r0, r3)
            throw r4
    }
}
