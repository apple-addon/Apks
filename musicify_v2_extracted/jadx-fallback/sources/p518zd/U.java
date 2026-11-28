package p518zd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class U<T> extends p303od.l<T> implements java.io.Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final java.lang.Object f87387b = null;
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Class<T> f87388a;

    static {
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            p518zd.U.f87387b = r0
            return
    }

    public U(int r1, java.lang.Class r2) {
            r0 = this;
            r0.<init>()
            r0.f87388a = r2
            return
    }

    public U(java.lang.Class<T> r1) {
            r0 = this;
            r0.<init>()
            r0.f87388a = r1
            return
    }

    public U(p303od.g r1) {
            r0 = this;
            r0.<init>()
            java.lang.Class<?> r1 = r1.f67370b
            r0.f87388a = r1
            return
    }

    public U(p518zd.U<?> r1) {
            r0 = this;
            r0.<init>()
            java.lang.Class<T> r1 = r1.f87388a
            r0.f87388a = r1
            return
    }

    public static p303od.l j(p303od.w r5, p303od.c r6, p303od.l r7) throws p303od.i {
            java.lang.Object r0 = p518zd.U.f87387b
            qd.e$a r1 = r5.f67410d
            java.util.HashMap r1 = r1.f74280b
            if (r1 == 0) goto L14
            java.lang.Object r1 = r1.get(r0)
            if (r1 == 0) goto L14
            java.lang.Object r2 = qd.e.a.f74278d
            if (r1 != r2) goto L1a
            r1 = 0
            goto L1a
        L14:
            java.util.Map r1 = java.util.Collections.EMPTY_MAP
            java.lang.Object r1 = r1.get(r0)
        L1a:
            java.util.Map r1 = (java.util.Map) r1
            if (r1 == 0) goto L25
            java.lang.Object r0 = r1.get(r6)
            if (r0 == 0) goto L4b
            return r7
        L25:
            java.util.IdentityHashMap r1 = new java.util.IdentityHashMap
            r1.<init>()
            qd.e$a r2 = r5.f67410d
            qd.e$a r3 = qd.e.a.f74277c
            r2.getClass()
            java.util.Map r3 = java.util.Collections.EMPTY_MAP
            java.util.HashMap r3 = r2.f74280b
            if (r3 != 0) goto L46
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            r2.put(r0, r1)
            qd.e$a r0 = new qd.e$a
            r0.<init>(r2)
            r2 = r0
            goto L49
        L46:
            r3.put(r0, r1)
        L49:
            r5.f67410d = r2
        L4b:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r1.put(r6, r0)
            od.u r0 = r5.f67407a     // Catch: java.lang.Throwable -> Lae
            od.a r0 = r0.c()     // Catch: java.lang.Throwable -> Lae
            if (r6 == 0) goto L5a
            r2 = 1
            goto L5b
        L5a:
            r2 = 0
        L5b:
            if (r2 == 0) goto La3
            ud.g r2 = r6.a()     // Catch: java.lang.Throwable -> Lae
            if (r2 == 0) goto La3
            java.lang.Object r0 = r0.D(r2)     // Catch: java.lang.Throwable -> Lae
            if (r0 == 0) goto La3
            r6.a()     // Catch: java.lang.Throwable -> Lae
            Bd.h r0 = r5.b(r0)     // Catch: java.lang.Throwable -> Lae
            r5.o()     // Catch: java.lang.Throwable -> Lae
            od.g r2 = r0.a()     // Catch: java.lang.Throwable -> Lae
            if (r7 != 0) goto L9c
            boolean r3 = r2.y1()     // Catch: java.lang.Throwable -> Lae
            if (r3 != 0) goto L9c
            yd.m r3 = r5.f67414h     // Catch: java.lang.Throwable -> Lae
            od.l r3 = r3.b(r2)     // Catch: java.lang.Throwable -> Lae
            if (r3 != 0) goto L9d
            ge.A r3 = r5.f67409c     // Catch: java.lang.Throwable -> Lae
            od.l r3 = r3.b(r2)     // Catch: java.lang.Throwable -> Lae
            if (r3 != 0) goto L9d
            od.l r3 = r5.e(r2)     // Catch: java.lang.Throwable -> Lae
            if (r3 != 0) goto L9d
            java.lang.Class<?> r3 = r2.f67370b     // Catch: java.lang.Throwable -> Lae
            od.l r3 = r5.p(r3)     // Catch: java.lang.Throwable -> Lae
            goto L9d
        L9c:
            r3 = r7
        L9d:
            zd.M r4 = new zd.M     // Catch: java.lang.Throwable -> Lae
            r4.<init>(r0, r2, r3)     // Catch: java.lang.Throwable -> Lae
            goto La4
        La3:
            r4 = r7
        La4:
            if (r4 == 0) goto Lb0
            od.l r5 = r5.r(r4, r6)     // Catch: java.lang.Throwable -> Lae
            r1.remove(r6)
            return r5
        Lae:
            r5 = move-exception
            goto Lb4
        Lb0:
            r1.remove(r6)
            return r7
        Lb4:
            r1.remove(r6)
            throw r5
    }

    public static p164hd.InterfaceC5015i.d k(p303od.w r0, p303od.c r1, java.lang.Class r2) {
            if (r1 == 0) goto L9
            od.u r0 = r0.f67407a
            hd.i$d r0 = r1.b(r0, r2)
            return r0
        L9:
            od.u r0 = r0.f67407a
            hd.i$d r0 = r0.d(r2)
            return r0
    }

    public static void m(p303od.w r1, java.lang.Exception r2, java.lang.Object r3, int r4) throws java.io.IOException {
        L0:
            boolean r0 = r2 instanceof java.lang.reflect.InvocationTargetException
            if (r0 == 0) goto Lf
            java.lang.Throwable r0 = r2.getCause()
            if (r0 == 0) goto Lf
            java.lang.Throwable r2 = r2.getCause()
            goto L0
        Lf:
            java.lang.annotation.Annotation[] r0 = Bd.g.f1245a
            boolean r0 = r2 instanceof java.lang.Error
            if (r0 != 0) goto L47
            if (r1 == 0) goto L24
            od.v r0 = p303od.v.WRAP_EXCEPTIONS
            od.u r1 = r1.f67407a
            boolean r1 = r1.j(r0)
            if (r1 == 0) goto L22
            goto L24
        L22:
            r1 = 0
            goto L25
        L24:
            r1 = 1
        L25:
            boolean r0 = r2 instanceof java.io.IOException
            if (r0 == 0) goto L32
            if (r1 == 0) goto L2f
            boolean r1 = r2 instanceof p303od.i
            if (r1 != 0) goto L37
        L2f:
            java.io.IOException r2 = (java.io.IOException) r2
            throw r2
        L32:
            if (r1 != 0) goto L37
            Bd.g.q(r2)
        L37:
            int r1 = p303od.i.f67375d
            od.i$a r1 = new od.i$a
            r1.<init>()
            r1.f67378a = r3
            r1.f67380c = r4
            od.i r1 = p303od.i.e(r2, r1)
            throw r1
        L47:
            java.lang.Error r2 = (java.lang.Error) r2
            throw r2
    }

    public static void n(p303od.w r1, java.lang.Exception r2, java.lang.Object r3, java.lang.String r4) throws java.io.IOException {
        L0:
            boolean r0 = r2 instanceof java.lang.reflect.InvocationTargetException
            if (r0 == 0) goto Lf
            java.lang.Throwable r0 = r2.getCause()
            if (r0 == 0) goto Lf
            java.lang.Throwable r2 = r2.getCause()
            goto L0
        Lf:
            java.lang.annotation.Annotation[] r0 = Bd.g.f1245a
            boolean r0 = r2 instanceof java.lang.Error
            if (r0 != 0) goto L43
            if (r1 == 0) goto L24
            od.v r0 = p303od.v.WRAP_EXCEPTIONS
            od.u r1 = r1.f67407a
            boolean r1 = r1.j(r0)
            if (r1 == 0) goto L22
            goto L24
        L22:
            r1 = 0
            goto L25
        L24:
            r1 = 1
        L25:
            boolean r0 = r2 instanceof java.io.IOException
            if (r0 == 0) goto L32
            if (r1 == 0) goto L2f
            boolean r1 = r2 instanceof p303od.i
            if (r1 != 0) goto L37
        L2f:
            java.io.IOException r2 = (java.io.IOException) r2
            throw r2
        L32:
            if (r1 != 0) goto L37
            Bd.g.q(r2)
        L37:
            int r1 = p303od.i.f67375d
            od.i$a r1 = new od.i$a
            r1.<init>(r3, r4)
            od.i r1 = p303od.i.e(r2, r1)
            throw r1
        L43:
            java.lang.Error r2 = (java.lang.Error) r2
            throw r2
    }

    @Override // p303od.l
    public final java.lang.Class<T> c() {
            r0 = this;
            java.lang.Class<T> r0 = r0.f87388a
            return r0
    }

    public final void l(java.lang.Object r4, p303od.w r5) throws p303od.i {
            r3 = this;
            od.u r0 = r5.f67407a
            r0.getClass()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Cannot resolve PropertyFilter with id '"
            r0.<init>(r1)
            r0.append(r4)
            java.lang.String r4 = "'; no FilterProvider configured"
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            r0 = 0
            java.lang.Class<T> r3 = r3.f87388a
            if (r3 != 0) goto L1e
            goto L27
        L1e:
            Ad.n r1 = r5.o()
            Ad.m r2 = Ad.n.f464d
            r1.b(r0, r3, r2)
        L27:
            r5.u(r4)
            throw r0
    }
}
