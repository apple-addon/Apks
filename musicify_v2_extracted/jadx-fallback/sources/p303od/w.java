package p303od;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class w extends p303od.d {
    public static final p498yd.c l = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final p498yd.q f67406x = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p303od.u f67407a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p478xd.f f67408b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p146ge.A f67409c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public transient qd.e.a f67410d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p498yd.q f67411e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p518zd.C7079u f67412f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p498yd.c f67413g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p498yd.m f67414h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public java.text.DateFormat f67415j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f67416k;

    static {
            yd.c r0 = new yd.c
            r0.<init>()
            p303od.w.l = r0
            yd.q r0 = new yd.q
            java.lang.Class<java.lang.Object> r1 = java.lang.Object.class
            r0.<init>(r1)
            p303od.w.f67406x = r0
            return
    }

    public w() {
            r2 = this;
            r2.<init>()
            yd.q r0 = p303od.w.f67406x
            r2.f67411e = r0
            zd.u r0 = p518zd.C7079u.f87440c
            r2.f67412f = r0
            yd.c r0 = p303od.w.l
            r2.f67413g = r0
            r0 = 0
            r2.f67407a = r0
            r2.f67408b = r0
            ge.A r1 = new ge.A
            r1.<init>()
            r2.f67409c = r1
            r2.f67414h = r0
            r2.f67410d = r0
            r0 = 1
            r2.f67416k = r0
            return
    }

    public w(p303od.w r3, p303od.u r4, p478xd.f r5) {
            r2 = this;
            r2.<init>()
            yd.q r0 = p303od.w.f67406x
            r2.f67411e = r0
            zd.u r0 = p518zd.C7079u.f87440c
            r2.f67412f = r0
            yd.c r0 = p303od.w.l
            r2.f67413g = r0
            r2.f67408b = r5
            r2.f67407a = r4
            ge.A r5 = r3.f67409c
            r2.f67409c = r5
            yd.q r1 = r3.f67411e
            r2.f67411e = r1
            zd.u r1 = r3.f67412f
            r2.f67412f = r1
            yd.c r3 = r3.f67413g
            r2.f67413g = r3
            if (r1 != r0) goto L27
            r3 = 1
            goto L28
        L27:
            r3 = 0
        L28:
            r2.f67416k = r3
            r4.getClass()
            qd.e$a r3 = r4.f74288f
            r2.f67410d = r3
            java.io.Serializable r3 = r5.f58724b
            java.util.concurrent.atomic.AtomicReference r3 = (java.util.concurrent.atomic.AtomicReference) r3
            java.lang.Object r3 = r3.get()
            yd.m r3 = (p498yd.m) r3
            if (r3 == 0) goto L3e
            goto L60
        L3e:
            monitor-enter(r5)
            java.io.Serializable r3 = r5.f58724b     // Catch: java.lang.Throwable -> L5d
            java.util.concurrent.atomic.AtomicReference r3 = (java.util.concurrent.atomic.AtomicReference) r3     // Catch: java.lang.Throwable -> L5d
            java.lang.Object r3 = r3.get()     // Catch: java.lang.Throwable -> L5d
            yd.m r3 = (p498yd.m) r3     // Catch: java.lang.Throwable -> L5d
            if (r3 != 0) goto L5f
            java.lang.Object r3 = r5.f58723a     // Catch: java.lang.Throwable -> L5d
            java.util.HashMap r3 = (java.util.HashMap) r3     // Catch: java.lang.Throwable -> L5d
            yd.m r4 = new yd.m     // Catch: java.lang.Throwable -> L5d
            r4.<init>(r3)     // Catch: java.lang.Throwable -> L5d
            java.io.Serializable r3 = r5.f58724b     // Catch: java.lang.Throwable -> L5d
            java.util.concurrent.atomic.AtomicReference r3 = (java.util.concurrent.atomic.AtomicReference) r3     // Catch: java.lang.Throwable -> L5d
            r3.set(r4)     // Catch: java.lang.Throwable -> L5d
            r3 = r4
            goto L5f
        L5d:
            r2 = move-exception
            goto L63
        L5f:
            monitor-exit(r5)
        L60:
            r2.f67414h = r3
            return
        L63:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L5d
            throw r2
    }

    @Override // p303od.d
    public final p342qd.f c() {
            r0 = this;
            od.u r0 = r0.f67407a
            return r0
    }

    public final p303od.l<java.lang.Object> d(java.lang.Class<?> r7) throws p303od.i {
            r6 = this;
            od.u r0 = r6.f67407a
            od.g r0 = r0.b(r7)
            od.l r1 = r6.f(r0)     // Catch: java.lang.IllegalArgumentException -> L48
            if (r1 == 0) goto L47
            ge.A r2 = r6.f67409c
            monitor-enter(r2)
            java.lang.Object r3 = r2.f58723a     // Catch: java.lang.Throwable -> L41
            java.util.HashMap r3 = (java.util.HashMap) r3     // Catch: java.lang.Throwable -> L41
            Bd.u r4 = new Bd.u     // Catch: java.lang.Throwable -> L41
            r5 = 0
            r4.<init>(r7, r5)     // Catch: java.lang.Throwable -> L41
            java.lang.Object r7 = r3.put(r4, r1)     // Catch: java.lang.Throwable -> L41
            java.lang.Object r3 = r2.f58723a     // Catch: java.lang.Throwable -> L41
            java.util.HashMap r3 = (java.util.HashMap) r3     // Catch: java.lang.Throwable -> L41
            Bd.u r4 = new Bd.u     // Catch: java.lang.Throwable -> L41
            r4.<init>(r0)     // Catch: java.lang.Throwable -> L41
            java.lang.Object r0 = r3.put(r4, r1)     // Catch: java.lang.Throwable -> L41
            if (r7 == 0) goto L2e
            if (r0 != 0) goto L36
        L2e:
            java.io.Serializable r7 = r2.f58724b     // Catch: java.lang.Throwable -> L41
            java.util.concurrent.atomic.AtomicReference r7 = (java.util.concurrent.atomic.AtomicReference) r7     // Catch: java.lang.Throwable -> L41
            r0 = 0
            r7.set(r0)     // Catch: java.lang.Throwable -> L41
        L36:
            boolean r7 = r1 instanceof p478xd.l     // Catch: java.lang.Throwable -> L41
            if (r7 == 0) goto L43
            r7 = r1
            xd.l r7 = (p478xd.l) r7     // Catch: java.lang.Throwable -> L41
            r7.b(r6)     // Catch: java.lang.Throwable -> L41
            goto L43
        L41:
            r6 = move-exception
            goto L45
        L43:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L41
            return r1
        L45:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L41
            throw r6
        L47:
            return r1
        L48:
            r7 = move-exception
            java.lang.String r0 = Bd.g.f(r7)
            xd.i r6 = (p478xd.i) r6
            id.a r6 = r6.f83813L
            od.i r1 = new od.i
            r1.<init>(r6, r0, r7)
            throw r1
    }

    public final p303od.l<java.lang.Object> e(p303od.g r5) throws p303od.i {
            r4 = this;
            od.l r0 = r4.f(r5)     // Catch: java.lang.IllegalArgumentException -> L32
            if (r0 == 0) goto L31
            ge.A r1 = r4.f67409c
            monitor-enter(r1)
            java.lang.Object r2 = r1.f58723a     // Catch: java.lang.Throwable -> L21
            java.util.HashMap r2 = (java.util.HashMap) r2     // Catch: java.lang.Throwable -> L21
            Bd.u r3 = new Bd.u     // Catch: java.lang.Throwable -> L21
            r3.<init>(r5)     // Catch: java.lang.Throwable -> L21
            java.lang.Object r5 = r2.put(r3, r0)     // Catch: java.lang.Throwable -> L21
            if (r5 != 0) goto L23
            java.io.Serializable r5 = r1.f58724b     // Catch: java.lang.Throwable -> L21
            java.util.concurrent.atomic.AtomicReference r5 = (java.util.concurrent.atomic.AtomicReference) r5     // Catch: java.lang.Throwable -> L21
            r2 = 0
            r5.set(r2)     // Catch: java.lang.Throwable -> L21
            goto L23
        L21:
            r4 = move-exception
            goto L2f
        L23:
            boolean r5 = r0 instanceof p478xd.l     // Catch: java.lang.Throwable -> L21
            if (r5 == 0) goto L2d
            r5 = r0
            xd.l r5 = (p478xd.l) r5     // Catch: java.lang.Throwable -> L21
            r5.b(r4)     // Catch: java.lang.Throwable -> L21
        L2d:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L21
            return r0
        L2f:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L21
            throw r4
        L31:
            return r0
        L32:
            r5 = move-exception
            java.lang.String r0 = Bd.g.f(r5)
            xd.i r4 = (p478xd.i) r4
            id.a r4 = r4.f83813L
            od.i r1 = new od.i
            r1.<init>(r4, r0, r5)
            throw r1
    }

    public final p303od.l<java.lang.Object> f(p303od.g r3) throws p303od.i {
            r2 = this;
            ge.A r0 = r2.f67409c
            monitor-enter(r0)
            xd.f r1 = r2.f67408b     // Catch: java.lang.Throwable -> Lb
            od.l r2 = r1.k(r2, r3)     // Catch: java.lang.Throwable -> Lb
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lb
            return r2
        Lb:
            r2 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lb
            throw r2
    }

    public final java.text.DateFormat g() {
            r1 = this;
            java.text.DateFormat r0 = r1.f67415j
            if (r0 == 0) goto L5
            return r0
        L5:
            od.u r0 = r1.f67407a
            qd.a r0 = r0.f74283b
            java.text.DateFormat r0 = r0.f74272d
            java.lang.Object r0 = r0.clone()
            java.text.DateFormat r0 = (java.text.DateFormat) r0
            r1.f67415j = r0
            return r0
    }

    public final void h(com.fasterxml.jackson.core.f r3) throws java.io.IOException {
            r2 = this;
            boolean r0 = r2.f67416k
            if (r0 == 0) goto L8
            r3.p()
            return
        L8:
            zd.u r0 = r2.f67412f
            r1 = 0
            r0.f(r1, r3, r2)
            return
    }

    public final p303od.l<java.lang.Object> i(p303od.g r5, p303od.c r6) throws p303od.i {
            r4 = this;
            xd.f r0 = r4.f67408b
            r0.getClass()
            java.lang.Class<?> r0 = r5.f67370b
            od.u r1 = r4.f67407a
            od.g r0 = r1.b(r0)
            r1.f(r0)
            r0 = 0
            java.lang.Class<?> r2 = r5.f67370b
            zd.U r0 = p518zd.S.a(r2, r0)
            if (r0 != 0) goto L6d
            ud.n r5 = r1.i(r5)
            ud.g r5 = r5.c()
            if (r5 == 0) goto L48
            java.lang.Class r0 = r5.T0()
            r2 = 1
            zd.U r0 = p518zd.S.a(r0, r2)
            od.n r2 = p303od.n.CAN_OVERRIDE_ACCESS_MODIFIERS
            boolean r2 = r1.g(r2)
            if (r2 == 0) goto L41
            java.lang.reflect.Member r2 = r5.j1()
            od.n r3 = p303od.n.OVERRIDE_PUBLIC_ACCESS_MODIFIERS
            boolean r1 = r1.g(r3)
            Bd.g.c(r2, r1)
        L41:
            zd.s r1 = new zd.s
            r1.<init>(r5, r0)
            r0 = r1
            goto L6d
        L48:
            if (r2 == 0) goto L65
            java.lang.Class<java.lang.Enum> r5 = java.lang.Enum.class
            if (r2 != r5) goto L55
            zd.S$b r5 = new zd.S$b
            r5.<init>()
        L53:
            r0 = r5
            goto L6d
        L55:
            boolean r5 = r2.isEnum()
            if (r5 == 0) goto L65
            Bd.i r5 = Bd.i.a(r1, r2)
            zd.S$c r0 = new zd.S$c
            r0.<init>(r2, r5)
            goto L6d
        L65:
            zd.S$a r5 = new zd.S$a
            r0 = 8
            r5.<init>(r0, r2)
            goto L53
        L6d:
            boolean r5 = r0 instanceof p478xd.l
            if (r5 == 0) goto L77
            r5 = r0
            xd.l r5 = (p478xd.l) r5
            r5.b(r4)
        L77:
            od.l r4 = r4.r(r0, r6)
            return r4
    }

    public abstract p498yd.t j(java.lang.Object r1, p164hd.G<?> r2);

    public final p303od.l<java.lang.Object> k(p303od.g r2, p303od.c r3) throws p303od.i {
            r1 = this;
            yd.m r0 = r1.f67414h
            od.l r0 = r0.b(r2)
            if (r0 != 0) goto L1d
            ge.A r0 = r1.f67409c
            od.l r0 = r0.b(r2)
            if (r0 != 0) goto L1d
            od.l r0 = r1.e(r2)
            if (r0 != 0) goto L1d
            java.lang.Class<?> r2 = r2.f67370b
            od.l r1 = r1.p(r2)
            return r1
        L1d:
            od.l r1 = r1.q(r0, r3)
            return r1
    }

    public final p303od.l l(java.lang.Class r7, p303od.c r8) throws p303od.i {
            r6 = this;
            yd.m r0 = r6.f67414h
            r0.getClass()
            java.lang.String r1 = r7.getName()
            int r1 = r1.hashCode()
            r2 = 1
            int r1 = r1 + r2
            int r3 = r0.f85244b
            r1 = r1 & r3
            yd.m$a[] r0 = r0.f85243a
            r0 = r0[r1]
            r1 = 0
            if (r0 != 0) goto L1b
        L19:
            r0 = r1
            goto L34
        L1b:
            java.lang.Class<?> r3 = r0.f85247c
            if (r3 != r7) goto L26
            boolean r3 = r0.f85249e
            if (r3 == 0) goto L26
            od.l<java.lang.Object> r0 = r0.f85245a
            goto L34
        L26:
            yd.m$a r0 = r0.f85246b
            if (r0 == 0) goto L19
            java.lang.Class<?> r3 = r0.f85247c
            if (r3 != r7) goto L26
            boolean r3 = r0.f85249e
            if (r3 == 0) goto L26
            od.l<java.lang.Object> r0 = r0.f85245a
        L34:
            if (r0 == 0) goto L37
            return r0
        L37:
            ge.A r0 = r6.f67409c
            monitor-enter(r0)
            java.lang.Object r3 = r0.f58723a     // Catch: java.lang.Throwable -> L89
            java.util.HashMap r3 = (java.util.HashMap) r3     // Catch: java.lang.Throwable -> L89
            Bd.u r4 = new Bd.u     // Catch: java.lang.Throwable -> L89
            r4.<init>(r7, r2)     // Catch: java.lang.Throwable -> L89
            java.lang.Object r3 = r3.get(r4)     // Catch: java.lang.Throwable -> L89
            od.l r3 = (p303od.l) r3     // Catch: java.lang.Throwable -> L89
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L89
            if (r3 == 0) goto L4d
            return r3
        L4d:
            od.l r0 = r6.m(r7, r8)
            xd.f r3 = r6.f67408b
            od.u r4 = r6.f67407a
            od.g r5 = r4.b(r7)
            vd.d r3 = r3.e(r4, r5)
            if (r3 == 0) goto L69
            vd.d r8 = r3.a(r8)
            yd.p r3 = new yd.p
            r3.<init>(r8, r0)
            r0 = r3
        L69:
            ge.A r6 = r6.f67409c
            monitor-enter(r6)
            java.lang.Object r8 = r6.f58723a     // Catch: java.lang.Throwable -> L83
            java.util.HashMap r8 = (java.util.HashMap) r8     // Catch: java.lang.Throwable -> L83
            Bd.u r3 = new Bd.u     // Catch: java.lang.Throwable -> L83
            r3.<init>(r7, r2)     // Catch: java.lang.Throwable -> L83
            java.lang.Object r7 = r8.put(r3, r0)     // Catch: java.lang.Throwable -> L83
            if (r7 != 0) goto L85
            java.io.Serializable r7 = r6.f58724b     // Catch: java.lang.Throwable -> L83
            java.util.concurrent.atomic.AtomicReference r7 = (java.util.concurrent.atomic.AtomicReference) r7     // Catch: java.lang.Throwable -> L83
            r7.set(r1)     // Catch: java.lang.Throwable -> L83
            goto L85
        L83:
            r7 = move-exception
            goto L87
        L85:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L83
            return r0
        L87:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L83
            throw r7
        L89:
            r6 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L89
            throw r6
    }

    public final p303od.l<java.lang.Object> m(java.lang.Class<?> r3, p303od.c r4) throws p303od.i {
            r2 = this;
            yd.m r0 = r2.f67414h
            od.l r0 = r0.a(r3)
            if (r0 != 0) goto L28
            ge.A r0 = r2.f67409c
            od.l r1 = r0.a(r3)
            if (r1 != 0) goto L27
            od.u r1 = r2.f67407a
            od.g r1 = r1.b(r3)
            od.l r0 = r0.b(r1)
            if (r0 != 0) goto L28
            od.l r0 = r2.d(r3)
            if (r0 != 0) goto L28
            od.l r2 = r2.p(r3)
            return r2
        L27:
            r0 = r1
        L28:
            od.l r2 = r2.r(r0, r4)
            return r2
    }

    public final p303od.l<java.lang.Object> n(p303od.g r2, p303od.c r3) throws p303od.i {
            r1 = this;
            if (r2 == 0) goto L24
            yd.m r0 = r1.f67414h
            od.l r0 = r0.b(r2)
            if (r0 != 0) goto L1f
            ge.A r0 = r1.f67409c
            od.l r0 = r0.b(r2)
            if (r0 != 0) goto L1f
            od.l r0 = r1.e(r2)
            if (r0 != 0) goto L1f
            java.lang.Class<?> r2 = r2.f67370b
            od.l r1 = r1.p(r2)
            return r1
        L1f:
            od.l r1 = r1.r(r0, r3)
            return r1
        L24:
            xd.i r1 = (p478xd.i) r1
            id.a r1 = r1.f83813L
            od.i r2 = new od.i
            r3 = 0
            java.lang.String r0 = "Null passed for `valueType` of `findValueSerializer()`"
            r2.<init>(r1, r0, r3)
            throw r2
    }

    public final Ad.n o() {
            r0 = this;
            od.u r0 = r0.f67407a
            qd.a r0 = r0.f74283b
            Ad.n r0 = r0.f74271c
            return r0
    }

    public final p303od.l<java.lang.Object> p(java.lang.Class<?> r2) {
            r1 = this;
            java.lang.Class<java.lang.Object> r0 = java.lang.Object.class
            if (r2 != r0) goto L7
            yd.q r1 = r1.f67411e
            return r1
        L7:
            yd.q r1 = new yd.q
            r0 = 0
            r1.<init>(r0, r2)
            return r1
    }

    public final p303od.l<?> q(p303od.l<?> r2, p303od.c r3) throws p303od.i {
            r1 = this;
            if (r2 == 0) goto Ld
            boolean r0 = r2 instanceof p478xd.h
            if (r0 == 0) goto Ld
            xd.h r2 = (p478xd.h) r2
            od.l r1 = r2.a(r1, r3)
            return r1
        Ld:
            return r2
    }

    public final p303od.l<?> r(p303od.l<?> r2, p303od.c r3) throws p303od.i {
            r1 = this;
            if (r2 == 0) goto Ld
            boolean r0 = r2 instanceof p478xd.h
            if (r0 == 0) goto Ld
            xd.h r2 = (p478xd.h) r2
            od.l r1 = r2.a(r1, r3)
            return r1
        Ld:
            return r2
    }

    public abstract java.lang.Object s(java.lang.Class r1) throws p303od.i;

    public abstract boolean t(java.lang.Object r1) throws p303od.i;

    public final java.lang.Object u(java.lang.String r2) throws p303od.i {
            r1 = this;
            xd.i r1 = (p478xd.i) r1
            id.a r1 = r1.f83813L
            sd.a r0 = new sd.a
            r0.<init>(r1, r2)
            throw r0
    }

    public final void v(p422ud.n r3, p422ud.p r4, java.lang.String r5, java.lang.Object... r6) throws p303od.i {
            r2 = this;
            int r0 = r6.length
            if (r0 <= 0) goto L7
            java.lang.String r5 = java.lang.String.format(r5, r6)
        L7:
            java.lang.String r4 = r4.t()
            if (r4 == 0) goto L3f
            int r6 = r4.length()
            r0 = 500(0x1f4, float:7.0E-43)
            if (r6 > r0) goto L16
            goto L38
        L16:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            r1 = 0
            java.lang.String r1 = r4.substring(r1, r0)
            r6.append(r1)
            java.lang.String r1 = "]...["
            r6.append(r1)
            int r1 = r4.length()
            int r1 = r1 - r0
            java.lang.String r4 = r4.substring(r1)
            r6.append(r4)
            java.lang.String r4 = r6.toString()
        L38:
            java.lang.String r6 = "\""
            java.lang.String r4 = F9.j.c(r6, r4, r6)
            goto L41
        L3f:
            java.lang.String r4 = "[N/A]"
        L41:
            od.g r3 = r3.f67365a
            java.lang.Class<?> r3 = r3.f67370b
            java.lang.String r3 = Bd.g.o(r3)
            java.lang.String r6 = "Invalid definition for property "
            java.lang.String r0 = " (of type "
            java.lang.String r1 = "): "
            java.lang.StringBuilder r3 = A6.m.b(r6, r4, r0, r3, r1)
            r3.append(r5)
            java.lang.String r3 = r3.toString()
            xd.i r2 = (p478xd.i) r2
            id.a r2 = r2.f83813L
            sd.a r4 = new sd.a
            r4.<init>(r2, r3)
            throw r4
    }

    public final void w(p422ud.n r2, java.lang.String r3, java.lang.Object... r4) throws p303od.i {
            r1 = this;
            od.g r2 = r2.f67365a
            java.lang.Class<?> r2 = r2.f67370b
            java.lang.String r2 = Bd.g.o(r2)
            int r0 = r4.length
            if (r0 <= 0) goto Lf
            java.lang.String r3 = java.lang.String.format(r3, r4)
        Lf:
            java.lang.String r4 = "Invalid type definition for type "
            java.lang.String r0 = ": "
            java.lang.String r2 = J4.C1480w1.d(r4, r2, r0, r3)
            xd.i r1 = (p478xd.i) r1
            id.a r1 = r1.f83813L
            sd.a r3 = new sd.a
            r3.<init>(r1, r2)
            throw r3
    }

    public abstract p303od.l<java.lang.Object> x(p082de.AbstractC4927f r1, java.lang.Object r2) throws p303od.i;
}
