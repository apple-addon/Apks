package p478xd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p323pd.a
public class c extends p478xd.k {

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public static final hd.p.a f83786U = null;
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public transient p498yd.l f83787H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final boolean f83788L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final java.lang.Object f83789M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final java.lang.Class<?>[] f83790Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final transient java.util.HashMap<java.lang.Object, java.lang.Object> f83791T;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p205jd.e f83792c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p303od.r f83793d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p303od.g f83794e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p303od.g f83795f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public p303od.g f83796g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p422ud.g f83797h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public transient java.lang.reflect.Method f83798j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public transient java.lang.reflect.Field f83799k;
    public p303od.l<java.lang.Object> l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public p303od.l<java.lang.Object> f83800x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public p440vd.d f83801y;

    static {
            hd.p$a r0 = hd.p.a.NON_EMPTY
            p478xd.c.f83786U = r0
            return
    }

    public c() {
            r2 = this;
            od.q r0 = p303od.q.f67390k
            r2.<init>(r0)
            r0 = 0
            r2.f83797h = r0
            r2.f83792c = r0
            r2.f83793d = r0
            r2.f83790Q = r0
            r2.f83794e = r0
            r2.l = r0
            r2.f83787H = r0
            r2.f83801y = r0
            r2.f83795f = r0
            r2.f83798j = r0
            r2.f83799k = r0
            r1 = 0
            r2.f83788L = r1
            r2.f83789M = r0
            r2.f83800x = r0
            return
    }

    public c(p422ud.p r2, p422ud.g r3, Bd.a r4, p303od.g r5, p303od.l<?> r6, p440vd.d r7, p303od.g r8, boolean r9, java.lang.Object r10, java.lang.Class<?>[] r11) {
            r1 = this;
            od.q r4 = r2.s()
            r1.<init>(r4)
            r1.f83797h = r3
            jd.e r4 = new jd.e
            java.lang.String r0 = r2.t()
            r4.<init>(r0)
            r1.f83792c = r4
            r2.w()
            r2 = 0
            r1.f83793d = r2
            r1.f83794e = r5
            r1.l = r6
            if (r6 != 0) goto L23
            yd.l$b r4 = yd.l.b.f85235a
            goto L24
        L23:
            r4 = r2
        L24:
            r1.f83787H = r4
            r1.f83801y = r7
            r1.f83795f = r8
            boolean r4 = r3 instanceof p422ud.C6307e
            if (r4 == 0) goto L37
            r1.f83798j = r2
            ud.e r3 = (p422ud.C6307e) r3
            java.lang.reflect.Field r3 = r3.f76761d
            r1.f83799k = r3
            goto L48
        L37:
            boolean r4 = r3 instanceof p422ud.h
            if (r4 == 0) goto L44
            ud.h r3 = (p422ud.h) r3
            java.lang.reflect.Method r3 = r3.f76772e
            r1.f83798j = r3
            r1.f83799k = r2
            goto L48
        L44:
            r1.f83798j = r2
            r1.f83799k = r2
        L48:
            r1.f83788L = r9
            r1.f83789M = r10
            r1.f83800x = r2
            r1.f83790Q = r11
            return
    }

    public c(p478xd.c r2) {
            r1 = this;
            jd.e r0 = r2.f83792c
            r1.<init>(r2, r0)
            return
    }

    public c(p478xd.c r2, p205jd.e r3) {
            r1 = this;
            r1.<init>(r2)
            r1.f83792c = r3
            od.r r3 = r2.f83793d
            r1.f83793d = r3
            ud.g r3 = r2.f83797h
            r1.f83797h = r3
            od.g r3 = r2.f83794e
            r1.f83794e = r3
            java.lang.reflect.Method r3 = r2.f83798j
            r1.f83798j = r3
            java.lang.reflect.Field r3 = r2.f83799k
            r1.f83799k = r3
            od.l<java.lang.Object> r3 = r2.l
            r1.l = r3
            od.l<java.lang.Object> r3 = r2.f83800x
            r1.f83800x = r3
            java.util.HashMap<java.lang.Object, java.lang.Object> r3 = r2.f83791T
            if (r3 == 0) goto L2e
            java.util.HashMap r3 = new java.util.HashMap
            java.util.HashMap<java.lang.Object, java.lang.Object> r0 = r2.f83791T
            r3.<init>(r0)
            r1.f83791T = r3
        L2e:
            od.g r3 = r2.f83795f
            r1.f83795f = r3
            yd.l r3 = r2.f83787H
            r1.f83787H = r3
            boolean r3 = r2.f83788L
            r1.f83788L = r3
            java.lang.Object r3 = r2.f83789M
            r1.f83789M = r3
            java.lang.Class<?>[] r3 = r2.f83790Q
            r1.f83790Q = r3
            vd.d r3 = r2.f83801y
            r1.f83801y = r3
            od.g r2 = r2.f83796g
            r1.f83796g = r2
            return
    }

    public c(p478xd.c r2, p303od.r r3) {
            r1 = this;
            r1.<init>(r2)
            jd.e r0 = new jd.e
            java.lang.String r3 = r3.f67400a
            r0.<init>(r3)
            r1.f83792c = r0
            od.r r3 = r2.f83793d
            r1.f83793d = r3
            od.g r3 = r2.f83794e
            r1.f83794e = r3
            ud.g r3 = r2.f83797h
            r1.f83797h = r3
            java.lang.reflect.Method r3 = r2.f83798j
            r1.f83798j = r3
            java.lang.reflect.Field r3 = r2.f83799k
            r1.f83799k = r3
            od.l<java.lang.Object> r3 = r2.l
            r1.l = r3
            od.l<java.lang.Object> r3 = r2.f83800x
            r1.f83800x = r3
            java.util.HashMap<java.lang.Object, java.lang.Object> r3 = r2.f83791T
            if (r3 == 0) goto L35
            java.util.HashMap r3 = new java.util.HashMap
            java.util.HashMap<java.lang.Object, java.lang.Object> r0 = r2.f83791T
            r3.<init>(r0)
            r1.f83791T = r3
        L35:
            od.g r3 = r2.f83795f
            r1.f83795f = r3
            yd.l r3 = r2.f83787H
            r1.f83787H = r3
            boolean r3 = r2.f83788L
            r1.f83788L = r3
            java.lang.Object r3 = r2.f83789M
            r1.f83789M = r3
            java.lang.Class<?>[] r3 = r2.f83790Q
            r1.f83790Q = r3
            vd.d r3 = r2.f83801y
            r1.f83801y = r3
            od.g r2 = r2.f83796g
            r1.f83796g = r2
            return
    }

    @Override // p303od.c
    public final p422ud.g a() {
            r0 = this;
            ud.g r0 = r0.f83797h
            return r0
    }

    public p303od.l<java.lang.Object> d(p498yd.l r3, java.lang.Class<?> r4, p303od.w r5) throws p303od.i {
            r2 = this;
            od.g r0 = r2.f83796g
            if (r0 == 0) goto L1b
            od.g r4 = r5.a(r4, r0)
            r3.getClass()
            od.l r5 = r5.k(r4, r2)
            yd.l$d r0 = new yd.l$d
            java.lang.Class<?> r4 = r4.f67370b
            yd.l r4 = r3.b(r4, r5)
            r0.<init>(r5, r4)
            goto L53
        L1b:
            r3.getClass()
            yd.m r0 = r5.f67414h
            od.l r0 = r0.a(r4)
            if (r0 != 0) goto L46
            ge.A r0 = r5.f67409c
            od.l r1 = r0.a(r4)
            if (r1 != 0) goto L45
            od.u r1 = r5.f67407a
            od.g r1 = r1.b(r4)
            od.l r0 = r0.b(r1)
            if (r0 != 0) goto L46
            od.l r0 = r5.d(r4)
            if (r0 != 0) goto L46
            od.l r5 = r5.p(r4)
            goto L4a
        L45:
            r0 = r1
        L46:
            od.l r5 = r5.q(r0, r2)
        L4a:
            yd.l$d r0 = new yd.l$d
            yd.l r4 = r3.b(r4, r5)
            r0.<init>(r5, r4)
        L53:
            yd.l r4 = r0.f85238b
            if (r3 == r4) goto L59
            r2.f83787H = r4
        L59:
            od.l<java.lang.Object> r2 = r0.f85237a
            return r2
    }

    public final void e(p303od.w r2, p303od.l r3) throws p303od.i {
            r1 = this;
            od.v r1 = p303od.v.FAIL_ON_SELF_REFERENCES
            od.u r0 = r2.f67407a
            boolean r1 = r0.j(r1)
            if (r1 == 0) goto L1c
            boolean r1 = r3.i()
            if (r1 != 0) goto L1c
            boolean r1 = r3 instanceof p518zd.AbstractC7063d
            if (r1 != 0) goto L15
            goto L1c
        L15:
            java.lang.String r1 = "Direct self-reference leading to cycle"
            r2.u(r1)
            r1 = 0
            throw r1
        L1c:
            return
    }

    public void f(p303od.l<java.lang.Object> r4) {
            r3 = this;
            od.l<java.lang.Object> r0 = r3.f83800x
            if (r0 == 0) goto L1f
            if (r0 != r4) goto L7
            goto L1f
        L7:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            od.l<java.lang.Object> r3 = r3.f83800x
            java.lang.String r3 = Bd.g.d(r3)
            java.lang.String r4 = Bd.g.d(r4)
            java.lang.String r1 = "Cannot override _nullSerializer: had a "
            java.lang.String r2 = ", trying to set to "
            java.lang.String r3 = J4.C1480w1.d(r1, r3, r2, r4)
            r0.<init>(r3)
            throw r0
        L1f:
            r3.f83800x = r4
            return
    }

    public void g(p303od.l<java.lang.Object> r4) {
            r3 = this;
            od.l<java.lang.Object> r0 = r3.l
            if (r0 == 0) goto L1f
            if (r0 != r4) goto L7
            goto L1f
        L7:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            od.l<java.lang.Object> r3 = r3.l
            java.lang.String r3 = Bd.g.d(r3)
            java.lang.String r4 = Bd.g.d(r4)
            java.lang.String r1 = "Cannot override _serializer: had a "
            java.lang.String r2 = ", trying to set to "
            java.lang.String r3 = J4.C1480w1.d(r1, r3, r2, r4)
            r0.<init>(r3)
            throw r0
        L1f:
            r3.l = r4
            return
    }

    public p478xd.c h(Bd.n r3) {
            r2 = this;
            jd.e r0 = r2.f83792c
            java.lang.String r1 = r0.f61106a
            java.lang.String r3 = r3.a(r1)
            java.lang.String r0 = r0.f61106a
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L11
            return r2
        L11:
            od.r r3 = p303od.r.a(r3)
            xd.c r0 = new xd.c
            r0.<init>(r2, r3)
            return r0
    }

    public void i(java.lang.Object r5, com.fasterxml.jackson.core.f r6, p303od.w r7) throws java.lang.Exception {
            r4 = this;
            java.lang.reflect.Method r0 = r4.f83798j
            r1 = 0
            if (r0 != 0) goto Lc
            java.lang.reflect.Field r0 = r4.f83799k
            java.lang.Object r0 = r0.get(r5)
            goto L10
        Lc:
            java.lang.Object r0 = r0.invoke(r5, r1)
        L10:
            if (r0 != 0) goto L1e
            od.l<java.lang.Object> r4 = r4.f83800x
            if (r4 == 0) goto L1a
            r4.f(r1, r6, r7)
            return
        L1a:
            r6.p()
            return
        L1e:
            od.l<java.lang.Object> r1 = r4.l
            if (r1 != 0) goto L34
            java.lang.Class r1 = r0.getClass()
            yd.l r2 = r4.f83787H
            od.l r3 = r2.c(r1)
            if (r3 != 0) goto L33
            od.l r1 = r4.d(r2, r1, r7)
            goto L34
        L33:
            r1 = r3
        L34:
            java.lang.Object r2 = r4.f83789M
            if (r2 == 0) goto L50
            hd.p$a r3 = p478xd.c.f83786U
            if (r3 != r2) goto L46
            boolean r2 = r1.d(r0, r7)
            if (r2 == 0) goto L50
            r4.k(r6, r7)
            return
        L46:
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L50
            r4.k(r6, r7)
            return
        L50:
            if (r0 != r5) goto L55
            r4.e(r7, r1)
        L55:
            vd.d r4 = r4.f83801y
            if (r4 != 0) goto L5d
            r1.f(r0, r6, r7)
            return
        L5d:
            r1.g(r0, r6, r7, r4)
            return
    }

    public void j(java.lang.Object r6, com.fasterxml.jackson.core.f r7, p303od.w r8) throws java.lang.Exception {
            r5 = this;
            java.lang.reflect.Method r0 = r5.f83798j
            r1 = 0
            if (r0 != 0) goto Lc
            java.lang.reflect.Field r0 = r5.f83799k
            java.lang.Object r0 = r0.get(r6)
            goto L10
        Lc:
            java.lang.Object r0 = r0.invoke(r6, r1)
        L10:
            jd.e r2 = r5.f83792c
            if (r0 != 0) goto L21
            od.l<java.lang.Object> r6 = r5.f83800x
            if (r6 == 0) goto L4c
            r7.o(r2)
            od.l<java.lang.Object> r5 = r5.f83800x
            r5.f(r1, r7, r8)
            return
        L21:
            od.l<java.lang.Object> r1 = r5.l
            if (r1 != 0) goto L37
            java.lang.Class r1 = r0.getClass()
            yd.l r3 = r5.f83787H
            od.l r4 = r3.c(r1)
            if (r4 != 0) goto L36
            od.l r1 = r5.d(r3, r1, r8)
            goto L37
        L36:
            r1 = r4
        L37:
            java.lang.Object r3 = r5.f83789M
            if (r3 == 0) goto L4d
            hd.p$a r4 = p478xd.c.f83786U
            if (r4 != r3) goto L46
            boolean r3 = r1.d(r0, r8)
            if (r3 == 0) goto L4d
            goto L4c
        L46:
            boolean r3 = r3.equals(r0)
            if (r3 == 0) goto L4d
        L4c:
            return
        L4d:
            if (r0 != r6) goto L52
            r5.e(r8, r1)
        L52:
            r7.o(r2)
            vd.d r5 = r5.f83801y
            if (r5 != 0) goto L5d
            r1.f(r0, r7, r8)
            return
        L5d:
            r1.g(r0, r7, r8, r5)
            return
    }

    public final void k(com.fasterxml.jackson.core.f r2, p303od.w r3) throws java.lang.Exception {
            r1 = this;
            od.l<java.lang.Object> r1 = r1.f83800x
            if (r1 == 0) goto L9
            r0 = 0
            r1.f(r0, r2, r3)
            return
        L9:
            r2.p()
            return
    }

    public java.lang.Object readResolve() {
            r3 = this;
            ud.g r0 = r3.f83797h
            boolean r1 = r0 instanceof p422ud.C6307e
            r2 = 0
            if (r1 == 0) goto L12
            r3.f83798j = r2
            java.lang.reflect.Member r0 = r0.j1()
            java.lang.reflect.Field r0 = (java.lang.reflect.Field) r0
            r3.f83799k = r0
            goto L20
        L12:
            boolean r1 = r0 instanceof p422ud.h
            if (r1 == 0) goto L20
            java.lang.reflect.Member r0 = r0.j1()
            java.lang.reflect.Method r0 = (java.lang.reflect.Method) r0
            r3.f83798j = r0
            r3.f83799k = r2
        L20:
            od.l<java.lang.Object> r0 = r3.l
            if (r0 != 0) goto L28
            yd.l$b r0 = yd.l.b.f85235a
            r3.f83787H = r0
        L28:
            return r3
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r1 = 40
            r0.<init>(r1)
            java.lang.String r1 = "property '"
            r0.append(r1)
            jd.e r1 = r3.f83792c
            java.lang.String r1 = r1.f61106a
            r0.append(r1)
            java.lang.String r1 = "' ("
            r0.append(r1)
            java.lang.reflect.Method r1 = r3.f83798j
            java.lang.String r2 = "#"
            if (r1 == 0) goto L3d
            java.lang.String r1 = "via method "
            r0.append(r1)
            java.lang.reflect.Method r1 = r3.f83798j
            java.lang.Class r1 = r1.getDeclaringClass()
            java.lang.String r1 = r1.getName()
            r0.append(r1)
            r0.append(r2)
            java.lang.reflect.Method r1 = r3.f83798j
            java.lang.String r1 = r1.getName()
            r0.append(r1)
            goto L65
        L3d:
            java.lang.reflect.Field r1 = r3.f83799k
            if (r1 == 0) goto L60
            java.lang.String r1 = "field \""
            r0.append(r1)
            java.lang.reflect.Field r1 = r3.f83799k
            java.lang.Class r1 = r1.getDeclaringClass()
            java.lang.String r1 = r1.getName()
            r0.append(r1)
            r0.append(r2)
            java.lang.reflect.Field r1 = r3.f83799k
            java.lang.String r1 = r1.getName()
            r0.append(r1)
            goto L65
        L60:
            java.lang.String r1 = "virtual"
            r0.append(r1)
        L65:
            od.l<java.lang.Object> r3 = r3.l
            if (r3 != 0) goto L6f
            java.lang.String r3 = ", no static serializer"
            r0.append(r3)
            goto L80
        L6f:
            java.lang.Class r3 = r3.getClass()
            java.lang.String r3 = r3.getName()
            java.lang.String r1 = ", static serializer of type "
            java.lang.String r3 = r1.concat(r3)
            r0.append(r3)
        L80:
            r3 = 41
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }
}
