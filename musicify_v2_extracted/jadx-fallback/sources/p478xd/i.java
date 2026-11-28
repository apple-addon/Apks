package p478xd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class i extends p303od.w implements java.io.Serializable {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public transient java.util.ArrayList<p164hd.G<?>> f83812H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public transient p185id.a f83813L;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public transient java.util.AbstractMap f83814y;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends p478xd.i {
        private static final long serialVersionUID = 1;
    }

    public static java.io.IOException y(p185id.a r2, java.lang.Exception r3) {
            boolean r0 = r3 instanceof java.io.IOException
            if (r0 == 0) goto L7
            java.io.IOException r3 = (java.io.IOException) r3
            return r3
        L7:
            java.lang.String r0 = Bd.g.f(r3)
            if (r0 != 0) goto L28
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "[no message for "
            r0.<init>(r1)
            java.lang.Class r1 = r3.getClass()
            java.lang.String r1 = r1.getName()
            r0.append(r1)
            java.lang.String r1 = "]"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
        L28:
            od.i r1 = new od.i
            r1.<init>(r2, r0, r3)
            return r1
    }

    @Override // p303od.w
    public final p498yd.t j(java.lang.Object r5, p164hd.G<?> r6) {
            r4 = this;
            java.util.AbstractMap r0 = r4.f83814y
            if (r0 != 0) goto L1c
            od.v r0 = p303od.v.USE_EQUALITY_FOR_OBJECT_ID
            od.u r1 = r4.f67407a
            boolean r0 = r1.j(r0)
            if (r0 == 0) goto L14
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            goto L19
        L14:
            java.util.IdentityHashMap r0 = new java.util.IdentityHashMap
            r0.<init>()
        L19:
            r4.f83814y = r0
            goto L25
        L1c:
            java.lang.Object r0 = r0.get(r5)
            yd.t r0 = (p498yd.t) r0
            if (r0 == 0) goto L25
            return r0
        L25:
            java.util.ArrayList<hd.G<?>> r0 = r4.f83812H
            if (r0 != 0) goto L33
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 8
            r0.<init>(r1)
            r4.f83812H = r0
            goto L4c
        L33:
            int r0 = r0.size()
            r1 = 0
        L38:
            if (r1 >= r0) goto L4c
            java.util.ArrayList<hd.G<?>> r2 = r4.f83812H
            java.lang.Object r2 = r2.get(r1)
            hd.G r2 = (p164hd.G) r2
            boolean r3 = r2.a(r6)
            if (r3 == 0) goto L49
            goto L4d
        L49:
            int r1 = r1 + 1
            goto L38
        L4c:
            r2 = 0
        L4d:
            if (r2 != 0) goto L58
            yd.k r2 = r6.e()
            java.util.ArrayList<hd.G<?>> r6 = r4.f83812H
            r6.add(r2)
        L58:
            yd.t r6 = new yd.t
            r6.<init>(r2)
            java.util.AbstractMap r4 = r4.f83814y
            r4.put(r5, r6)
            return r6
    }

    @Override // p303od.w
    public final java.lang.Object s(java.lang.Class r2) {
            r1 = this;
            if (r2 != 0) goto L4
            r1 = 0
            return r1
        L4:
            od.u r1 = r1.f67407a
            r1.e()
            od.n r0 = p303od.n.CAN_OVERRIDE_ACCESS_MODIFIERS
            boolean r1 = r1.g(r0)
            java.lang.Object r1 = Bd.g.e(r2, r1)
            return r1
    }

    @Override // p303od.w
    public final boolean t(java.lang.Object r9) throws p303od.i {
            r8 = this;
            r0 = 0
            boolean r8 = r9.equals(r0)     // Catch: java.lang.Throwable -> L6
            return r8
        L6:
            r1 = move-exception
            java.lang.Class r2 = r9.getClass()
            java.lang.String r2 = r2.getName()
            java.lang.Class r3 = r1.getClass()
            java.lang.String r3 = r3.getName()
            java.lang.String r4 = Bd.g.f(r1)
            java.lang.String r5 = "Problem determining whether filter of type '"
            java.lang.String r6 = "' should filter out `null` values: ("
            java.lang.String r7 = ") "
            java.lang.StringBuilder r2 = A6.m.b(r5, r2, r6, r3, r7)
            r2.append(r4)
            java.lang.String r2 = r2.toString()
            java.lang.Class r9 = r9.getClass()
            id.a r3 = r8.f83813L
            Ad.n r8 = r8.o()
            Ad.m r4 = Ad.n.f464d
            r8.b(r0, r9, r4)
            sd.a r8 = new sd.a
            r8.<init>(r3, r2)
            r8.initCause(r1)
            throw r8
    }

    @Override // p303od.w
    public final p303od.l<java.lang.Object> x(p082de.AbstractC4927f r3, java.lang.Object r4) throws p303od.i {
            r2 = this;
            boolean r0 = r4 instanceof p303od.l
            if (r0 == 0) goto L7
            od.l r4 = (p303od.l) r4
            goto L33
        L7:
            boolean r0 = r4 instanceof java.lang.Class
            r1 = 0
            if (r0 == 0) goto L5d
            java.lang.Class r4 = (java.lang.Class) r4
            java.lang.Class<od.l$a> r0 = od.l.a.class
            if (r4 == r0) goto L5c
            boolean r0 = Bd.g.l(r4)
            if (r0 == 0) goto L19
            goto L5c
        L19:
            java.lang.Class<od.l> r0 = p303od.l.class
            boolean r0 = r0.isAssignableFrom(r4)
            if (r0 == 0) goto L3e
            od.u r3 = r2.f67407a
            r3.e()
            od.n r0 = p303od.n.CAN_OVERRIDE_ACCESS_MODIFIERS
            boolean r3 = r3.g(r0)
            java.lang.Object r3 = Bd.g.e(r4, r3)
            r4 = r3
            od.l r4 = (p303od.l) r4
        L33:
            boolean r3 = r4 instanceof p478xd.l
            if (r3 == 0) goto L3d
            r3 = r4
            xd.l r3 = (p478xd.l) r3
            r3.b(r2)
        L3d:
            return r4
        L3e:
            r3.V0()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r0 = "AnnotationIntrospector returned Class "
            r3.<init>(r0)
            java.lang.String r4 = r4.getName()
            r3.append(r4)
            java.lang.String r4 = "; expected Class<JsonSerializer>"
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            r2.u(r3)
            throw r1
        L5c:
            return r1
        L5d:
            r3.V0()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r0 = "AnnotationIntrospector returned serializer definition of type "
            r3.<init>(r0)
            java.lang.Class r4 = r4.getClass()
            java.lang.String r4 = r4.getName()
            r3.append(r4)
            java.lang.String r4 = "; expected type JsonSerializer or Class<JsonSerializer> instead"
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            r2.u(r3)
            throw r1
    }

    public final void z(p185id.a r7, java.lang.Object r8) throws java.io.IOException {
            r6 = this;
            r6.f83813L = r7
            if (r8 != 0) goto L13
            zd.u r6 = r6.f67412f
            r6.getClass()     // Catch: java.lang.Exception -> Ld
            r7.p()     // Catch: java.lang.Exception -> Ld
            return
        Ld:
            r6 = move-exception
            java.io.IOException r6 = y(r7, r6)
            throw r6
        L13:
            java.lang.Class r0 = r8.getClass()
            r1 = 0
            od.l r1 = r6.l(r0, r1)
            od.u r2 = r6.f67407a
            r2.getClass()
            od.v r3 = p303od.v.WRAP_ROOT_VALUE
            boolean r3 = r2.j(r3)
            if (r3 == 0) goto La4
            Bd.p r3 = r2.f74289g
            r3.getClass()
            Ad.b r4 = new Ad.b
            r4.<init>()
            r4.f424b = r0
            java.lang.String r5 = r0.getName()
            r4.f423a = r5
            int r5 = r5.hashCode()
            r4.f425c = r5
            Bd.j<Ad.b, od.r> r3 = r3.f1266a
            java.util.concurrent.ConcurrentHashMap<K, V> r5 = r3.f1257b
            java.lang.Object r5 = r5.get(r4)
            od.r r5 = (p303od.r) r5
            if (r5 == 0) goto L4e
            goto L78
        L4e:
            od.g r5 = r2.b(r0)
            ud.n r5 = r2.f(r5)
            od.a r2 = r2.c()
            ud.a r5 = r5.f76802e
            od.r r2 = r2.C(r5)
            if (r2 == 0) goto L6c
            java.lang.String r5 = r2.f67400a
            int r5 = r5.length()
            if (r5 <= 0) goto L6c
            r5 = r2
            goto L75
        L6c:
            java.lang.String r0 = r0.getSimpleName()
            od.r r0 = p303od.r.a(r0)
            r5 = r0
        L75:
            r3.a(r4, r5)
        L78:
            r7.f0()     // Catch: java.lang.Exception -> L9e
            od.u r0 = r6.f67407a     // Catch: java.lang.Exception -> L9e
            jd.e r2 = r5.f67402c     // Catch: java.lang.Exception -> L9e
            if (r2 != 0) goto L94
            java.lang.String r2 = r5.f67400a     // Catch: java.lang.Exception -> L9e
            if (r0 != 0) goto L8c
            jd.e r0 = new jd.e     // Catch: java.lang.Exception -> L9e
            r0.<init>(r2)     // Catch: java.lang.Exception -> L9e
        L8a:
            r2 = r0
            goto L92
        L8c:
            jd.e r0 = new jd.e     // Catch: java.lang.Exception -> L9e
            r0.<init>(r2)     // Catch: java.lang.Exception -> L9e
            goto L8a
        L92:
            r5.f67402c = r2     // Catch: java.lang.Exception -> L9e
        L94:
            r7.o(r2)     // Catch: java.lang.Exception -> L9e
            r1.f(r8, r7, r6)     // Catch: java.lang.Exception -> L9e
            r7.m()     // Catch: java.lang.Exception -> L9e
            return
        L9e:
            r6 = move-exception
            java.io.IOException r6 = y(r7, r6)
            throw r6
        La4:
            r1.f(r8, r7, r6)     // Catch: java.lang.Exception -> La8
            return
        La8:
            r6 = move-exception
            java.io.IOException r6 = y(r7, r6)
            throw r6
    }
}
