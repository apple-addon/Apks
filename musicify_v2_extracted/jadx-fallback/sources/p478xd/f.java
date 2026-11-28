package p478xd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f extends p478xd.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p478xd.f f83811c = null;
    private static final long serialVersionUID = 1;

    static {
            xd.f r0 = new xd.f
            r0.<init>()
            p478xd.f.f83811c = r0
            return
    }

    public final p478xd.c i(p303od.w r20, p422ud.p r21, p478xd.j r22, boolean r23, p422ud.g r24) throws p303od.i {
            r19 = this;
            r0 = r19
            r1 = r20
            r3 = r21
            r13 = r22
            r4 = r24
            od.g r6 = r4.V0()
            od.c$a r5 = new od.c$a
            r3.w()
            od.q r7 = r3.s()
            r5.<init>(r6, r4, r7)
            od.l r7 = p478xd.b.g(r1, r4)
            boolean r8 = r7 instanceof p478xd.l
            if (r8 == 0) goto L28
            r8 = r7
            xd.l r8 = (p478xd.l) r8
            r8.b(r1)
        L28:
            od.l r7 = r1.q(r7, r5)
            boolean r5 = r6.x1()
            r8 = 0
            od.u r9 = r1.f67407a
            if (r5 != 0) goto L3e
            boolean r5 = r6.Y0()
            if (r5 == 0) goto L3c
            goto L3e
        L3c:
            r5 = r8
            goto L5b
        L3e:
            od.g r5 = r6.l1()
            od.a r10 = r9.c()
            vd.c r10 = r10.u(r9, r4, r6)
            if (r10 != 0) goto L51
            vd.d r5 = r0.e(r9, r5)
            goto L5b
        L51:
            wd.h r11 = r9.f74287e
            java.util.ArrayList r11 = r11.e(r9, r4, r5)
            wd.l r5 = r10.a(r9, r5, r11)
        L5b:
            od.a r10 = r9.c()
            vd.c r10 = r10.A(r9, r4, r6)
            if (r10 != 0) goto L6a
            vd.d r0 = r0.e(r9, r6)
            goto L74
        L6a:
            wd.h r0 = r9.f74287e
            java.util.ArrayList r0 = r0.e(r9, r4, r6)
            wd.l r0 = r10.a(r9, r6, r0)
        L74:
            ud.n r10 = r13.f83816b
            r11 = 0
            r12 = r23
            od.g r12 = r13.a(r4, r12, r6)     // Catch: p303od.i -> L2ba
            if (r5 == 0) goto La9
            if (r12 != 0) goto L82
            r12 = r6
        L82:
            od.g r14 = r12.l1()
            if (r14 == 0) goto L90
            od.g r12 = r12.C1(r5)
            r12.getClass()
            goto La9
        L90:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "serialization type "
            r0.<init>(r2)
            r0.append(r12)
            java.lang.String r2 = " has no content"
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            java.lang.Object[] r2 = new java.lang.Object[r11]
            r1.v(r10, r3, r0, r2)
            throw r8
        La9:
            if (r12 != 0) goto Lad
            r5 = r6
            goto Lae
        Lad:
            r5 = r12
        Lae:
            ud.g r14 = r3.o()
            if (r14 == 0) goto L2af
            java.lang.Class r14 = r14.T0()
            java.lang.Class<?> r15 = r5.f67370b
            od.u r11 = r13.f83815a
            qd.c r15 = r11.h(r15)
            r15.getClass()
            qd.c r14 = r11.h(r14)
            r14.getClass()
            hd.p$b r14 = r13.f83819e
            hd.p$b[] r14 = new hd.p.b[]{r14, r8, r8}
            hd.p$b r15 = hd.p.b.f59216e
            r16 = r8
            r15 = 0
            r17 = 1
        Ld7:
            r2 = 3
            if (r15 >= r2) goto Lea
            r2 = r14[r15]
            if (r2 == 0) goto Le7
            if (r8 != 0) goto Le2
        Le0:
            r8 = r2
            goto Le7
        Le2:
            hd.p$b r2 = r8.a(r2)
            goto Le0
        Le7:
            int r15 = r15 + 1
            goto Ld7
        Lea:
            hd.p$b r14 = r3.e()
            hd.p$b r8 = r8.a(r14)
            hd.p$a r14 = hd.p.a.USE_DEFAULTS
            hd.p$a r15 = r8.f59217a
            if (r15 != r14) goto Lfa
            hd.p$a r15 = hd.p.a.ALWAYS
        Lfa:
            int[] r14 = xd.j.a.f83821a
            int r15 = r15.ordinal()
            r14 = r14[r15]
            qd.f<?> r15 = r10.f76800c
            ud.a r2 = r10.f76802e
            r18 = r0
            r0 = r17
            if (r14 == r0) goto L152
            r0 = 2
            if (r14 == r0) goto L146
            r0 = 3
            if (r14 == r0) goto L143
            r0 = 4
            if (r14 == r0) goto L132
            r0 = 5
            if (r14 == r0) goto L11a
            r0 = 0
            goto L11b
        L11a:
            r0 = 1
        L11b:
            boolean r5 = r5.x1()
            if (r5 == 0) goto L12e
            od.v r5 = p303od.v.WRITE_EMPTY_JSON_ARRAYS
            boolean r5 = r11.j(r5)
            if (r5 != 0) goto L12e
            hd.p$a r5 = p478xd.c.f83786U
        L12b:
            r11 = r5
            goto L25d
        L12e:
            r11 = r16
            goto L25d
        L132:
            java.lang.Class<?> r0 = r8.f59219c
            java.lang.Object r5 = r1.s(r0)
            if (r5 != 0) goto L13e
        L13a:
            r11 = r5
        L13b:
            r0 = 1
            goto L25d
        L13e:
            boolean r0 = r1.t(r5)
            goto L12b
        L143:
            hd.p$a r5 = p478xd.c.f83786U
            goto L13a
        L146:
            boolean r0 = r5.Y0()
            if (r0 == 0) goto L14f
            hd.p$a r5 = p478xd.c.f83786U
            goto L13a
        L14f:
            r11 = r16
            goto L13b
        L152:
            boolean r0 = r13.f83820f
            if (r0 == 0) goto L242
            java.lang.Object r0 = r13.f83818d
            if (r0 != 0) goto L1da
            od.n r0 = p303od.n.CAN_OVERRIDE_ACCESS_MODIFIERS
            boolean r0 = r11.g(r0)
            ud.a$a r8 = r2.h1()
            ud.c r8 = r8.f76747a
            if (r8 != 0) goto L16b
            r0 = r16
            goto L185
        L16b:
            if (r0 == 0) goto L17c
            od.n r0 = p303od.n.OVERRIDE_PUBLIC_ACCESS_MODIFIERS
            boolean r0 = r15.g(r0)
            java.lang.reflect.Member r14 = r8.j1()
            if (r14 == 0) goto L17c
            Bd.g.c(r14, r0)
        L17c:
            java.lang.reflect.Constructor<?> r0 = r8.f76755e     // Catch: java.lang.Exception -> L18c
            r8 = 0
            java.lang.Object[] r14 = new java.lang.Object[r8]     // Catch: java.lang.Exception -> L18c
            java.lang.Object r0 = r0.newInstance(r14)     // Catch: java.lang.Exception -> L18c
        L185:
            if (r0 != 0) goto L189
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
        L189:
            r13.f83818d = r0
            goto L1da
        L18c:
            r0 = move-exception
        L18d:
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L198
            java.lang.Throwable r0 = r0.getCause()
            goto L18d
        L198:
            java.lang.annotation.Annotation[] r1 = Bd.g.f1245a
            boolean r1 = r0 instanceof java.lang.Error
            if (r1 != 0) goto L1d7
            Bd.g.q(r0)
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Failed to instantiate bean of type "
            r3.<init>(r4)
            java.lang.Class<?> r2 = r2.f76737c
            java.lang.String r2 = r2.getName()
            r3.append(r2)
            java.lang.String r2 = ": ("
            r3.append(r2)
            java.lang.Class r2 = r0.getClass()
            java.lang.String r2 = r2.getName()
            r3.append(r2)
            java.lang.String r2 = ") "
            r3.append(r2)
            java.lang.String r2 = Bd.g.f(r0)
            r3.append(r2)
            java.lang.String r2 = r3.toString()
            r1.<init>(r2, r0)
            throw r1
        L1d7:
            java.lang.Error r0 = (java.lang.Error) r0
            throw r0
        L1da:
            java.lang.Boolean r8 = java.lang.Boolean.FALSE
            if (r0 != r8) goto L1e1
            r8 = r16
            goto L1e4
        L1e1:
            java.lang.Object r0 = r13.f83818d
            r8 = r0
        L1e4:
            if (r8 == 0) goto L242
            od.n r0 = p303od.n.CAN_OVERRIDE_ACCESS_MODIFIERS
            boolean r0 = r9.g(r0)
            if (r0 == 0) goto L1fd
            od.n r0 = p303od.n.OVERRIDE_PUBLIC_ACCESS_MODIFIERS
            boolean r0 = r11.g(r0)
            java.lang.reflect.Member r5 = r4.j1()
            if (r5 == 0) goto L1fd
            Bd.g.c(r5, r0)
        L1fd:
            java.lang.Object r0 = r4.k1(r8)     // Catch: java.lang.Exception -> L204
            r11 = 0
        L202:
            r5 = r0
            goto L248
        L204:
            r0 = move-exception
            java.lang.String r1 = r3.t()
        L209:
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L214
            java.lang.Throwable r0 = r0.getCause()
            goto L209
        L214:
            java.lang.annotation.Annotation[] r2 = Bd.g.f1245a
            boolean r2 = r0 instanceof java.lang.Error
            if (r2 != 0) goto L23f
            Bd.g.q(r0)
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "Failed to get property '"
            java.lang.String r3 = "' of default "
            java.lang.StringBuilder r1 = H.C1151a.h(r2, r1, r3)
            java.lang.Class r2 = r8.getClass()
            java.lang.String r2 = r2.getName()
            r1.append(r2)
            java.lang.String r2 = " instance"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L23f:
            java.lang.Error r0 = (java.lang.Error) r0
            throw r0
        L242:
            java.lang.Object r0 = Bd.e.a(r5)
            r11 = 1
            goto L202
        L248:
            if (r5 != 0) goto L24c
            goto L13a
        L24c:
            java.lang.Class r0 = r5.getClass()
            boolean r0 = r0.isArray()
            if (r0 == 0) goto L25a
            Bd.b r5 = Bd.c.j(r5)
        L25a:
            r0 = r11
            goto L12b
        L25d:
            java.lang.Class[] r5 = r3.n()
            if (r5 != 0) goto L285
            boolean r5 = r10.f76804g
            if (r5 != 0) goto L283
            r5 = 1
            r10.f76804g = r5
            od.a r5 = r10.f76801d
            if (r5 != 0) goto L271
            r8 = r16
            goto L275
        L271:
            java.lang.Class[] r8 = r5.O(r2)
        L275:
            if (r8 != 0) goto L281
            od.n r5 = p303od.n.DEFAULT_VIEW_INCLUSION
            boolean r5 = r15.g(r5)
            if (r5 != 0) goto L281
            java.lang.Class<?>[] r8 = p422ud.n.f76798j
        L281:
            r10.f76803f = r8
        L283:
            java.lang.Class<?>[] r5 = r10.f76803f
        L285:
            xd.c r8 = new xd.c
            Bd.a r2 = r2.f76744k
            r10 = r0
            r9 = r12
            r12 = r5
            r5 = r2
            r2 = r8
            r8 = r18
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            od.a r0 = r13.f83817c
            java.lang.Object r3 = r0.q(r4)
            if (r3 == 0) goto L2a2
            od.l r1 = r1.x(r4, r3)
            r2.f(r1)
        L2a2:
            Bd.n r0 = r0.N(r4)
            if (r0 == 0) goto L2ae
            yd.r r1 = new yd.r
            r1.<init>(r2, r0)
            return r1
        L2ae:
            return r2
        L2af:
            r16 = r8
            java.lang.String r0 = "could not determine property type"
            r8 = 0
            java.lang.Object[] r2 = new java.lang.Object[r8]
            r1.v(r10, r3, r0, r2)
            throw r16
        L2ba:
            r0 = move-exception
            r16 = r8
            r8 = r11
            java.lang.String r0 = Bd.g.f(r0)
            java.lang.Object[] r2 = new java.lang.Object[r8]
            r1.v(r10, r3, r0, r2)
            throw r16
    }

    public final p303od.l j(p303od.w r36, p303od.g r37, p422ud.n r38, boolean r39) throws p303od.i {
            r35 = this;
            r0 = r35
            r1 = r36
            r6 = r37
            r7 = r38
            java.lang.Class<java.util.TimeZone> r2 = java.util.TimeZone.class
            java.lang.Class<java.net.InetSocketAddress> r3 = java.net.InetSocketAddress.class
            java.lang.Class<java.nio.ByteBuffer> r4 = java.nio.ByteBuffer.class
            boolean r5 = r6.x1()
            od.u r11 = r1.f67407a
            ud.a r12 = r7.f76802e
            java.lang.Class<java.util.Map> r13 = java.util.Map.class
            if (r5 == 0) goto L2c1
            if (r39 != 0) goto L21
            boolean r5 = p478xd.b.h(r11, r7)
            goto L23
        L21:
            r5 = r39
        L23:
            if (r5 != 0) goto L3b
            boolean r10 = r6.f67374f
            if (r10 == 0) goto L3b
            boolean r10 = r6.x1()
            if (r10 == 0) goto L39
            od.g r10 = r6.l1()
            boolean r10 = r10.y1()
            if (r10 != 0) goto L3b
        L39:
            r10 = 1
            goto L3c
        L3b:
            r10 = r5
        L3c:
            od.g r14 = r6.l1()
            vd.d r22 = r0.e(r11, r14)
            if (r22 == 0) goto L49
            r21 = 0
            goto L4b
        L49:
            r21 = r10
        L4b:
            od.a r10 = r11.c()
            java.lang.Object r10 = r10.c(r12)
            if (r10 == 0) goto L5c
            od.l r10 = r1.x(r12, r10)
            r24 = r10
            goto L5e
        L5c:
            r24 = 0
        L5e:
            boolean r10 = r6.z1()
            if (r10 == 0) goto L181
            r10 = r6
            Ad.f r10 = (Ad.f) r10
            od.a r14 = r11.c()
            java.lang.Object r14 = r14.l(r12)
            if (r14 == 0) goto L78
            od.l r14 = r1.x(r12, r14)
            r23 = r14
            goto L7a
        L78:
            r23 = 0
        L7a:
            java.lang.Class<?> r14 = r10.f67370b
            boolean r14 = r13.isAssignableFrom(r14)
            if (r14 == 0) goto L15d
            Ad.g r10 = (Ad.g) r10
            hd.i$d r14 = r7.b()
            if (r14 == 0) goto L95
            hd.i$c r15 = p164hd.InterfaceC5015i.c.OBJECT
            hd.i$c r14 = r14.f59204b
            if (r14 != r15) goto L95
        L90:
            r39 = r5
        L92:
            r14 = 0
            goto L2ba
        L95:
            Bd.d r14 = r0.l()
            r15 = 0
        L9a:
            boolean r19 = r14.hasNext()
            if (r19 == 0) goto Lac
            java.lang.Object r15 = r14.next()
            xd.m r15 = (p478xd.m) r15
            od.l r15 = r15.e()
            if (r15 == 0) goto L9a
        Lac:
            if (r15 != 0) goto L158
            zd.U r14 = p478xd.b.f(r1, r10, r7)
            if (r14 != 0) goto L159
            od.a r14 = r11.c()
            java.lang.Object r25 = r14.g(r12)
            od.a r14 = r11.c()
            hd.n$a r14 = r14.x(r12)
            qd.d r15 = r11.f74290h
            r15.getClass()
            hd.n$a r15 = hd.n.a.f59210f
            if (r14 != 0) goto Lce
            r14 = 0
        Lce:
            if (r14 != 0) goto Ld5
            r19 = 0
        Ld2:
            r20 = r10
            goto Le1
        Ld5:
            boolean r15 = r14.f59213c
            if (r15 == 0) goto Ldc
            java.util.Set r14 = java.util.Collections.EMPTY_SET
            goto Lde
        Ldc:
            java.util.Set<java.lang.String> r14 = r14.f59211a
        Lde:
            r19 = r14
            goto Ld2
        Le1:
            zd.t r10 = p518zd.C7078t.r(r19, r20, r21, r22, r23, r24, r25)
            od.g r14 = r10.f87432f
            hd.p$b r15 = p478xd.b.d(r1, r7, r14, r13)
            if (r15 != 0) goto Lf2
            hd.p$a r19 = hd.p.a.USE_DEFAULTS
            r9 = r19
            goto Lf4
        Lf2:
            hd.p$a r9 = r15.f59218b
        Lf4:
            hd.p$a r8 = hd.p.a.USE_DEFAULTS
            if (r9 == r8) goto L148
            hd.p$a r8 = hd.p.a.ALWAYS
            if (r9 != r8) goto Lfd
            goto L148
        Lfd:
            int[] r8 = xd.b.a.f83785b
            int r9 = r9.ordinal()
            r8 = r8[r9]
            r9 = 1
            if (r8 == r9) goto L12e
            r9 = 2
            if (r8 == r9) goto L125
            r9 = 3
            if (r8 == r9) goto L122
            r9 = 4
            if (r8 == r9) goto L114
        L111:
            r8 = 0
        L112:
            r9 = 1
            goto L143
        L114:
            java.lang.Class<?> r8 = r15.f59220d
            java.lang.Object r8 = r1.s(r8)
            if (r8 != 0) goto L11d
            goto L112
        L11d:
            boolean r9 = r1.t(r8)
            goto L143
        L122:
            hd.p$a r8 = p518zd.C7078t.f87426Q
            goto L112
        L125:
            boolean r8 = r14.Y0()
            if (r8 == 0) goto L111
            hd.p$a r8 = p518zd.C7078t.f87426Q
            goto L112
        L12e:
            java.lang.Object r8 = Bd.e.a(r14)
            if (r8 == 0) goto L112
            java.lang.Class r9 = r8.getClass()
            boolean r9 = r9.isArray()
            if (r9 == 0) goto L112
            Bd.b r8 = Bd.c.j(r8)
            goto L112
        L143:
            zd.t r10 = r10.w(r8, r9)
            goto L156
        L148:
            od.v r8 = p303od.v.WRITE_NULL_MAP_VALUES
            boolean r8 = r11.j(r8)
            if (r8 != 0) goto L156
            r8 = 0
            r9 = 1
            zd.t r10 = r10.w(r8, r9)
        L156:
            r14 = r10
            goto L159
        L158:
            r14 = r15
        L159:
            r39 = r5
            goto L2ba
        L15d:
            Bd.d r8 = r0.l()
            r9 = 0
        L162:
            boolean r10 = r8.hasNext()
            if (r10 == 0) goto L174
            java.lang.Object r9 = r8.next()
            xd.m r9 = (p478xd.m) r9
            od.l r9 = r9.b()
            if (r9 == 0) goto L162
        L174:
            if (r9 != 0) goto L17b
            zd.U r8 = p478xd.b.f(r36, r37, r38)
            goto L17c
        L17b:
            r8 = r9
        L17c:
            r39 = r5
            r14 = r8
            goto L2ba
        L181:
            boolean r8 = r6.w1()
            if (r8 == 0) goto L269
            r8 = r6
            Ad.d r8 = (Ad.d) r8
            java.lang.Class<java.util.Collection> r9 = java.util.Collection.class
            java.lang.Class<?> r10 = r8.f67370b
            boolean r9 = r9.isAssignableFrom(r10)
            if (r9 == 0) goto L246
            Ad.e r8 = (Ad.e) r8
            Bd.d r9 = r0.l()
            r10 = 0
        L19b:
            boolean r14 = r9.hasNext()
            if (r14 == 0) goto L1ad
            java.lang.Object r10 = r9.next()
            xd.m r10 = (p478xd.m) r10
            od.l r10 = r10.d()
            if (r10 == 0) goto L19b
        L1ad:
            if (r10 != 0) goto L240
            zd.U r9 = p478xd.b.f(r1, r8, r7)
            if (r9 != 0) goto L23d
            hd.i$d r10 = r7.b()
            if (r10 == 0) goto L1c3
            hd.i$c r14 = p164hd.InterfaceC5015i.c.OBJECT
            hd.i$c r10 = r10.f59204b
            if (r10 != r14) goto L1c3
            goto L90
        L1c3:
            java.lang.Class<java.util.EnumSet> r10 = java.util.EnumSet.class
            java.lang.Class<?> r14 = r8.f67370b
            boolean r10 = r10.isAssignableFrom(r14)
            od.g r15 = r8.l
            if (r10 == 0) goto L1ee
            java.lang.Class<?> r8 = r15.f67370b
            boolean r8 = r8.isEnum()
            if (r8 != 0) goto L1da
            r21 = 0
            goto L1dc
        L1da:
            r21 = r15
        L1dc:
            zd.n r19 = new zd.n
            java.lang.Class<java.util.EnumSet> r20 = java.util.EnumSet.class
            r22 = 1
            r23 = 0
            r24 = 0
            r19.<init>(r20, r21, r22, r23, r24)
            r39 = r5
            r9 = r19
            goto L243
        L1ee:
            java.lang.Class<?> r10 = r15.f67370b
            r39 = r5
            java.lang.Class<java.util.RandomAccess> r5 = java.util.RandomAccess.class
            boolean r5 = r5.isAssignableFrom(r14)
            java.lang.Class<java.lang.String> r14 = java.lang.String.class
            if (r5 == 0) goto L223
            if (r10 != r14) goto L20d
            boolean r5 = Bd.g.m(r24)
            if (r5 == 0) goto L206
            yd.g r9 = p498yd.g.f85213d
        L206:
            r8 = r21
            r5 = r22
        L20a:
            r20 = r24
            goto L233
        L20d:
            yd.f r19 = new yd.f
            java.lang.Class<java.util.List> r20 = java.util.List.class
            od.g r5 = r8.l
            r23 = r22
            r22 = r21
            r21 = r5
            r19.<init>(r20, r21, r22, r23, r24)
            r8 = r22
            r5 = r23
            r9 = r19
            goto L20a
        L223:
            r8 = r21
            r5 = r22
            r20 = r24
            if (r10 != r14) goto L233
            boolean r10 = Bd.g.m(r20)
            if (r10 == 0) goto L233
            yd.o r9 = p498yd.o.f85252d
        L233:
            if (r9 != 0) goto L243
            zd.j r9 = new zd.j
            r10 = r20
            r9.<init>(r15, r8, r5, r10)
            goto L243
        L23d:
            r39 = r5
            goto L243
        L240:
            r39 = r5
            r9 = r10
        L243:
            r14 = r9
            goto L2ba
        L246:
            r39 = r5
            Bd.d r5 = r0.l()
            r8 = 0
        L24d:
            boolean r9 = r5.hasNext()
            if (r9 == 0) goto L25f
            java.lang.Object r8 = r5.next()
            xd.m r8 = (p478xd.m) r8
            od.l r8 = r8.g()
            if (r8 == 0) goto L24d
        L25f:
            if (r8 != 0) goto L266
            zd.U r5 = p478xd.b.f(r36, r37, r38)
            goto L267
        L266:
            r5 = r8
        L267:
            r14 = r5
            goto L2ba
        L269:
            r39 = r5
            r8 = r21
            r5 = r22
            r10 = r24
            boolean r9 = r6 instanceof Ad.a
            if (r9 == 0) goto L92
            r9 = r6
            Ad.a r9 = (Ad.a) r9
            Bd.d r14 = r0.l()
            r15 = 0
        L27d:
            boolean r19 = r14.hasNext()
            if (r19 == 0) goto L28f
            java.lang.Object r15 = r14.next()
            xd.m r15 = (p478xd.m) r15
            od.l r15 = r15.c()
            if (r15 == 0) goto L27d
        L28f:
            if (r15 != 0) goto L2b9
            if (r10 == 0) goto L299
            boolean r14 = Bd.g.m(r10)
            if (r14 == 0) goto L2af
        L299:
            java.lang.Class<java.lang.String[]> r14 = java.lang.String[].class
            java.lang.Class<?> r15 = r9.f67370b
            if (r14 != r15) goto L2a2
            yd.n r15 = p498yd.n.f85250f
            goto L2af
        L2a2:
            java.util.HashMap<java.lang.String, od.l<?>> r14 = p518zd.L.f87379a
            java.lang.String r15 = r15.getName()
            java.lang.Object r14 = r14.get(r15)
            r15 = r14
            od.l r15 = (p303od.l) r15
        L2af:
            if (r15 != 0) goto L2b9
            zd.E r14 = new zd.E
            od.g r9 = r9.l
            r14.<init>(r9, r8, r5, r10)
            r15 = r14
        L2b9:
            r14 = r15
        L2ba:
            if (r14 == 0) goto L2bd
            return r14
        L2bd:
            r8 = r39
            goto L3ab
        L2c1:
            boolean r5 = r6.Y0()
            if (r5 == 0) goto L38b
            r5 = r6
            Ad.i r5 = (Ad.i) r5
            od.g r8 = r5.l
            java.lang.Object r9 = r8.f67373e
            vd.d r9 = (p440vd.d) r9
            if (r9 != 0) goto L2d6
            vd.d r9 = r0.e(r11, r8)
        L2d6:
            java.lang.Object r10 = r8.f67372d
            od.l r10 = (p303od.l) r10
            Bd.d r14 = r0.l()
        L2de:
            boolean r15 = r14.hasNext()
            if (r15 == 0) goto L2f4
            java.lang.Object r15 = r14.next()
            xd.m r15 = (p478xd.m) r15
            od.l r15 = r15.a()
            if (r15 == 0) goto L2de
            r27 = r15
            goto L388
        L2f4:
            java.lang.Class<java.util.concurrent.atomic.AtomicReference> r14 = java.util.concurrent.atomic.AtomicReference.class
            java.lang.Class<?> r15 = r5.f67370b
            if (r15 == r14) goto L305
            boolean r15 = r14.isAssignableFrom(r15)
            if (r15 == 0) goto L301
            goto L305
        L301:
            r27 = 0
            goto L388
        L305:
            hd.p$b r14 = p478xd.b.d(r1, r7, r8, r14)
            if (r14 != 0) goto L310
            hd.p$a r15 = hd.p.a.USE_DEFAULTS
        L30d:
            r19 = r8
            goto L313
        L310:
            hd.p$a r15 = r14.f59218b
            goto L30d
        L313:
            hd.p$a r8 = hd.p.a.USE_DEFAULTS
            if (r15 == r8) goto L36c
            hd.p$a r8 = hd.p.a.ALWAYS
            if (r15 != r8) goto L31c
            goto L36c
        L31c:
            int[] r8 = xd.b.a.f83785b
            int r15 = r15.ordinal()
            r8 = r8[r15]
            r15 = 1
            if (r8 == r15) goto L357
            r15 = 2
            if (r8 == r15) goto L34c
            r15 = 3
            if (r8 == r15) goto L349
            r15 = 4
            if (r8 == r15) goto L335
            r33 = 0
        L332:
            r34 = 1
            goto L370
        L335:
            java.lang.Class<?> r8 = r14.f59220d
            java.lang.Object r8 = r1.s(r8)
            if (r8 != 0) goto L340
        L33d:
            r33 = r8
            goto L332
        L340:
            boolean r14 = r1.t(r8)
            r33 = r8
            r34 = r14
            goto L370
        L349:
            hd.p$a r8 = p518zd.C7078t.f87426Q
            goto L33d
        L34c:
            boolean r8 = r19.Y0()
            if (r8 == 0) goto L355
            hd.p$a r8 = p518zd.C7078t.f87426Q
            goto L33d
        L355:
            r8 = 0
            goto L33d
        L357:
            java.lang.Object r8 = Bd.e.a(r19)
            if (r8 == 0) goto L33d
            java.lang.Class r14 = r8.getClass()
            boolean r14 = r14.isArray()
            if (r14 == 0) goto L33d
            Bd.b r8 = Bd.c.j(r8)
            goto L33d
        L36c:
            r33 = 0
            r34 = 0
        L370:
            zd.c r8 = new zd.c
            r8.<init>(r5, r9, r10)
            zd.c r27 = new zd.c
            r29 = 0
            vd.d r5 = r8.f87370e
            od.l<java.lang.Object> r9 = r8.f87371f
            r32 = 0
            r30 = r5
            r28 = r8
            r31 = r9
            r27.<init>(r28, r29, r30, r31, r32, r33, r34)
        L388:
            r14 = r27
            goto L3a3
        L38b:
            Bd.d r5 = r0.l()
            r8 = 0
        L390:
            boolean r9 = r5.hasNext()
            if (r9 == 0) goto L3a2
            java.lang.Object r8 = r5.next()
            xd.m r8 = (p478xd.m) r8
            od.l r8 = r8.f()
            if (r8 == 0) goto L390
        L3a2:
            r14 = r8
        L3a3:
            if (r14 != 0) goto L2bd
            zd.U r14 = p478xd.b.f(r36, r37, r38)
            goto L2bd
        L3ab:
            if (r14 != 0) goto Laaf
            java.lang.Class<?> r9 = r6.f67370b
            java.lang.String r5 = r9.getName()
            java.util.HashMap<java.lang.String, od.l<?>> r10 = p478xd.b.f83782a
            java.lang.Object r10 = r10.get(r5)
            od.l r10 = (p303od.l) r10
            if (r10 != 0) goto L3d0
            java.util.HashMap<java.lang.String, java.lang.Class<? extends od.l<?>>> r14 = p478xd.b.f83783b
            java.lang.Object r5 = r14.get(r5)
            java.lang.Class r5 = (java.lang.Class) r5
            if (r5 == 0) goto L3d0
            r14 = 0
            java.lang.Object r5 = Bd.g.e(r5, r14)
            od.l r5 = (p303od.l) r5
            r14 = r5
            goto L3d1
        L3d0:
            r14 = r10
        L3d1:
            if (r14 != 0) goto Laaf
            td.d r5 = p402td.d.f76246c
            r5.getClass()
            td.a r5 = p402td.d.f76245b
            java.lang.Class<java.lang.Object> r10 = java.lang.Object.class
            if (r5 == 0) goto L3e5
            td.c r5 = r5.c(r9)
            if (r5 == 0) goto L3e5
            goto L43b
        L3e5:
            java.lang.Class<?> r5 = p402td.d.f76244a
            if (r5 == 0) goto L3ff
            boolean r5 = r5.isAssignableFrom(r9)
            if (r5 == 0) goto L3ff
            java.lang.String r5 = "com.fasterxml.jackson.databind.ext.DOMSerializer"
            java.lang.Class r5 = java.lang.Class.forName(r5)     // Catch: java.lang.Throwable -> L3fb
            r14 = 0
            java.lang.Object r5 = Bd.g.e(r5, r14)     // Catch: java.lang.Throwable -> L3fb
            goto L3fc
        L3fb:
            r5 = 0
        L3fc:
            od.l r5 = (p303od.l) r5
            goto L43b
        L3ff:
            java.lang.String r5 = r9.getName()
            java.lang.String r14 = "javax.xml."
            boolean r5 = r5.startsWith(r14)
            if (r5 != 0) goto L424
            java.lang.Class r5 = r9.getSuperclass()
        L40f:
            if (r5 == 0) goto L433
            if (r5 != r10) goto L414
            goto L433
        L414:
            java.lang.String r15 = r5.getName()
            boolean r15 = r15.startsWith(r14)
            if (r15 == 0) goto L41f
            goto L424
        L41f:
            java.lang.Class r5 = r5.getSuperclass()
            goto L40f
        L424:
            java.lang.String r5 = "com.fasterxml.jackson.databind.ext.CoreXMLSerializers"
            java.lang.Class r5 = java.lang.Class.forName(r5)     // Catch: java.lang.Throwable -> L430
            r14 = 0
            java.lang.Object r5 = Bd.g.e(r5, r14)     // Catch: java.lang.Throwable -> L430
            goto L431
        L430:
            r5 = 0
        L431:
            if (r5 != 0) goto L435
        L433:
            r5 = 0
            goto L43b
        L435:
            xd.m r5 = (p478xd.m) r5
            od.l r5 = r5.f()
        L43b:
            if (r5 == 0) goto L440
            r2 = r5
            goto L5e1
        L440:
            java.lang.Class<java.util.Calendar> r5 = java.util.Calendar.class
            boolean r5 = r5.isAssignableFrom(r9)
            if (r5 == 0) goto L44c
            zd.h r2 = p518zd.C7067h.f87411f
            goto L5e1
        L44c:
            java.lang.Class<java.util.Date> r5 = java.util.Date.class
            boolean r5 = r5.isAssignableFrom(r9)
            if (r5 == 0) goto L458
            zd.k r2 = p518zd.C7070k.f87412f
            goto L5e1
        L458:
            java.lang.Class<java.util.Map$Entry> r5 = java.util.Map.Entry.class
            boolean r14 = r5.isAssignableFrom(r9)
            if (r14 == 0) goto L52c
            od.g r2 = r6.j1(r5)
            r14 = 0
            od.g r3 = r2.h1(r14)
            if (r3 != 0) goto L46f
            Ad.k r3 = Ad.n.j()
        L46f:
            r29 = r3
            r15 = 1
            od.g r2 = r2.h1(r15)
            if (r2 != 0) goto L47c
            Ad.k r2 = Ad.n.j()
        L47c:
            hd.i$d r3 = r11.d(r5)
            hd.i$d r4 = r7.b()
            if (r4 != 0) goto L487
            goto L48b
        L487:
            hd.i$d r3 = r4.d(r3)
        L48b:
            hd.i$c r3 = r3.f59204b
            hd.i$c r4 = p164hd.InterfaceC5015i.c.OBJECT
            if (r3 != r4) goto L494
        L491:
            r2 = 0
            goto L5e1
        L494:
            yd.i r27 = new yd.i
            vd.d r32 = r0.e(r11, r2)
            r33 = 0
            r30 = r2
            r28 = r2
            r31 = r8
            r27.<init>(r28, r29, r30, r31, r32, r33)
            r2 = r27
            od.g r3 = r2.f85218f
            hd.p$b r4 = p478xd.b.d(r1, r7, r3, r5)
            if (r4 != 0) goto L4b2
            hd.p$a r5 = hd.p.a.USE_DEFAULTS
            goto L4b4
        L4b2:
            hd.p$a r5 = r4.f59218b
        L4b4:
            hd.p$a r14 = hd.p.a.USE_DEFAULTS
            if (r5 == r14) goto L4bc
            hd.p$a r14 = hd.p.a.ALWAYS
            if (r5 != r14) goto L4c0
        L4bc:
            r27 = r2
            goto L528
        L4c0:
            int[] r14 = xd.b.a.f83785b
            int r5 = r5.ordinal()
            r5 = r14[r5]
            r15 = 1
            if (r5 == r15) goto L4fb
            r15 = 2
            if (r5 == r15) goto L4f0
            r15 = 3
            if (r5 == r15) goto L4ed
            r15 = 4
            if (r5 == r15) goto L4d9
            r23 = 0
        L4d6:
            r24 = 1
            goto L510
        L4d9:
            java.lang.Class<?> r3 = r4.f59220d
            java.lang.Object r3 = r1.s(r3)
            if (r3 != 0) goto L4e4
        L4e1:
            r23 = r3
            goto L4d6
        L4e4:
            boolean r4 = r1.t(r3)
            r23 = r3
            r24 = r4
            goto L510
        L4ed:
            hd.p$a r3 = p518zd.C7078t.f87426Q
            goto L4e1
        L4f0:
            boolean r3 = r3.Y0()
            if (r3 == 0) goto L4f9
            hd.p$a r3 = p518zd.C7078t.f87426Q
            goto L4e1
        L4f9:
            r3 = 0
            goto L4e1
        L4fb:
            java.lang.Object r3 = Bd.e.a(r3)
            if (r3 == 0) goto L4e1
            java.lang.Class r4 = r3.getClass()
            boolean r4 = r4.isArray()
            if (r4 == 0) goto L4e1
            Bd.b r3 = Bd.c.j(r3)
            goto L4e1
        L510:
            if (r23 != 0) goto L515
            if (r24 != 0) goto L515
            goto L4bc
        L515:
            yd.i r19 = new yd.i
            od.l<java.lang.Object> r3 = r2.f85219g
            od.l<java.lang.Object> r4 = r2.f85220h
            r20 = r2
            r21 = r3
            r22 = r4
            r19.<init>(r20, r21, r22, r23, r24)
            r2 = r19
            goto L5e1
        L528:
            r2 = r27
            goto L5e1
        L52c:
            boolean r5 = r4.isAssignableFrom(r9)
            if (r5 == 0) goto L539
            zd.g r2 = new zd.g
            r2.<init>(r4)
            goto L5e1
        L539:
            java.lang.Class<java.net.InetAddress> r4 = java.net.InetAddress.class
            boolean r4 = r4.isAssignableFrom(r9)
            if (r4 == 0) goto L549
            zd.p r2 = new zd.p
            r14 = 0
            r2.<init>(r14)
            goto L5e1
        L549:
            boolean r4 = r3.isAssignableFrom(r9)
            if (r4 == 0) goto L556
            zd.q r2 = new zd.q
            r2.<init>(r3)
            goto L5e1
        L556:
            boolean r3 = r2.isAssignableFrom(r9)
            if (r3 == 0) goto L564
            zd.W r3 = new zd.W
            r3.<init>(r2)
            r2 = r3
            goto L5e1
        L564:
            java.lang.Class<java.nio.charset.Charset> r2 = java.nio.charset.Charset.class
            boolean r2 = r2.isAssignableFrom(r9)
            if (r2 == 0) goto L570
            zd.X r2 = p518zd.X.f87389c
            goto L5e1
        L570:
            java.lang.Class<java.lang.Number> r2 = java.lang.Number.class
            boolean r2 = r2.isAssignableFrom(r9)
            if (r2 == 0) goto L598
            hd.i$d r2 = r7.b()
            if (r2 == 0) goto L595
            int[] r3 = xd.b.a.f83784a
            hd.i$c r2 = r2.f59204b
            int r2 = r2.ordinal()
            r2 = r3[r2]
            r15 = 1
            if (r2 == r15) goto L592
            r15 = 2
            if (r2 == r15) goto L491
            r15 = 3
            if (r2 == r15) goto L491
            goto L595
        L592:
            zd.X r2 = p518zd.X.f87389c
            goto L5e1
        L595:
            zd.v r2 = p518zd.C7080v.f87441c
            goto L5e1
        L598:
            java.lang.Class<java.lang.Enum> r2 = java.lang.Enum.class
            boolean r2 = r2.isAssignableFrom(r9)
            if (r2 == 0) goto L491
            hd.i$d r2 = r7.b()
            if (r2 == 0) goto L5d1
            hd.i$c r3 = p164hd.InterfaceC5015i.c.OBJECT
            hd.i$c r4 = r2.f59204b
            if (r4 != r3) goto L5d1
            java.util.List r2 = r7.a()
            java.util.Iterator r2 = r2.iterator()
        L5b4:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L491
            java.lang.Object r3 = r2.next()
            ud.p r3 = (p422ud.p) r3
            java.lang.String r3 = r3.t()
            java.lang.String r4 = "declaringClass"
            boolean r3 = r3.equals(r4)
            if (r3 == 0) goto L5b4
            r2.remove()
            goto L491
        L5d1:
            Bd.i r3 = Bd.i.a(r11, r9)
            r4 = 0
            r15 = 1
            java.lang.Boolean r2 = p518zd.C7072m.o(r9, r2, r15, r4)
            zd.m r4 = new zd.m
            r4.<init>(r3, r2)
            r2 = r4
        L5e1:
            if (r2 != 0) goto Laae
            java.lang.annotation.Annotation[] r2 = Bd.g.f1245a
            boolean r2 = r9.isAnnotation()
            if (r2 == 0) goto L5ee
            java.lang.String r2 = "annotation"
            goto L60a
        L5ee:
            boolean r2 = r9.isArray()
            if (r2 == 0) goto L5f7
            java.lang.String r2 = "array"
            goto L60a
        L5f7:
            boolean r2 = r9.isEnum()
            if (r2 == 0) goto L600
            java.lang.String r2 = "enum"
            goto L60a
        L600:
            boolean r2 = r9.isPrimitive()
            if (r2 == 0) goto L609
            java.lang.String r2 = "primitive"
            goto L60a
        L609:
            r2 = 0
        L60a:
            od.g r14 = r7.f67365a
            if (r2 != 0) goto L622
            java.lang.String r2 = r9.getName()
            java.lang.String r3 = "net.sf.cglib.proxy."
            boolean r3 = r2.startsWith(r3)
            if (r3 != 0) goto L622
            java.lang.String r3 = "org.hibernate.proxy."
            boolean r2 = r2.startsWith(r3)
            if (r2 == 0) goto L62f
        L622:
            boolean r2 = r9.isEnum()
            if (r2 != 0) goto L62f
            r31 = r8
            r18 = r14
            r8 = 0
            goto L9eb
        L62f:
            java.lang.Class<?> r2 = r14.f67370b
            if (r2 != r10) goto L63e
            od.l r2 = r1.p(r10)
            r31 = r8
            r18 = r14
            r8 = r2
            goto L9eb
        L63e:
            xd.e r10 = new xd.e
            r10.<init>(r7)
            r10.f83804b = r11
            java.util.List r2 = r7.a()
            od.a r3 = r11.c()
            java.util.HashMap r4 = new java.util.HashMap
            r4.<init>()
            java.util.Iterator r5 = r2.iterator()
        L656:
            boolean r15 = r5.hasNext()
            if (r15 == 0) goto L6a2
            java.lang.Object r15 = r5.next()
            ud.p r15 = (p422ud.p) r15
            ud.g r18 = r15.o()
            if (r18 != 0) goto L66c
            r5.remove()
            goto L656
        L66c:
            java.lang.Class r15 = r15.u()
            java.lang.Object r18 = r4.get(r15)
            java.lang.Boolean r18 = (java.lang.Boolean) r18
            if (r18 != 0) goto L696
            qd.c r18 = r11.h(r15)
            r18.getClass()
            od.g r0 = r11.b(r15)
            ud.n r0 = r11.f(r0)
            ud.a r0 = r0.f76802e
            java.lang.Boolean r0 = r3.Y(r0)
            if (r0 != 0) goto L691
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
        L691:
            r4.put(r15, r0)
            r18 = r0
        L696:
            boolean r0 = r18.booleanValue()
            if (r0 == 0) goto L69f
            r5.remove()
        L69f:
            r0 = r35
            goto L656
        L6a2:
            od.n r0 = p303od.n.REQUIRE_SETTERS_FOR_GETTERS
            boolean r0 = r11.g(r0)
            if (r0 == 0) goto L6ca
            java.util.Iterator r0 = r2.iterator()
        L6ae:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L6ca
            java.lang.Object r3 = r0.next()
            ud.p r3 = (p422ud.p) r3
            boolean r4 = r3.a()
            if (r4 != 0) goto L6ae
            boolean r3 = r3.x()
            if (r3 != 0) goto L6ae
            r0.remove()
            goto L6ae
        L6ca:
            boolean r0 = r2.isEmpty()
            if (r0 == 0) goto L6d5
            r15 = 0
        L6d1:
            r0 = r35
            goto L75a
        L6d5:
            boolean r4 = p478xd.b.h(r11, r7)
            xd.j r3 = new xd.j
            r3.<init>(r11, r7)
            java.util.ArrayList r15 = new java.util.ArrayList
            int r0 = r2.size()
            r15.<init>(r0)
            java.util.Iterator r18 = r2.iterator()
        L6eb:
            boolean r0 = r18.hasNext()
            if (r0 == 0) goto L6d1
            java.lang.Object r0 = r18.next()
            r2 = r0
            ud.p r2 = (p422ud.p) r2
            ud.g r0 = r2.o()
            boolean r5 = r2.y()
            if (r5 == 0) goto L729
            if (r0 == 0) goto L6eb
            ud.g r2 = r10.f83809g
            if (r2 != 0) goto L70b
            r10.f83809g = r0
            goto L6eb
        L70b:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Multiple type ids specified with "
            r2.<init>(r3)
            ud.g r3 = r10.f83809g
            r2.append(r3)
            java.lang.String r3 = " and "
            r2.append(r3)
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1.<init>(r0)
            throw r1
        L729:
            od.a$a r5 = r2.g()
            if (r5 == 0) goto L738
            od.a$a$a r5 = r5.f67364a
            od.a$a$a r1 = p303od.a.C0790a.EnumC0791a.BACK_REFERENCE
            if (r5 != r1) goto L738
            r1 = r36
            goto L6eb
        L738:
            boolean r1 = r0 instanceof p422ud.h
            if (r1 == 0) goto L74b
            r5 = r0
            ud.h r5 = (p422ud.h) r5
            r0 = r35
            r1 = r36
            xd.c r2 = r0.i(r1, r2, r3, r4, r5)
            r15.add(r2)
            goto L6eb
        L74b:
            r5 = r0
            ud.e r5 = (p422ud.C6307e) r5
            r0 = r35
            r1 = r36
            xd.c r2 = r0.i(r1, r2, r3, r4, r5)
            r15.add(r2)
            goto L6eb
        L75a:
            if (r15 != 0) goto L763
            java.util.ArrayList r15 = new java.util.ArrayList
            r15.<init>()
            goto L7cd
        L763:
            int r2 = r15.size()
            r3 = 0
        L768:
            if (r3 >= r2) goto L7cd
            java.lang.Object r4 = r15.get(r3)
            xd.c r4 = (p478xd.c) r4
            vd.d r5 = r4.f83801y
            r39 = r2
            if (r5 == 0) goto L7c5
            hd.A$a r2 = r5.c()
            r18 = r3
            hd.A$a r3 = hd.A.a.EXTERNAL_PROPERTY
            if (r2 == r3) goto L783
        L780:
            r26 = 1
            goto L7c8
        L783:
            java.lang.String r2 = r5.b()
            od.r r2 = p303od.r.a(r2)
            java.util.Iterator r3 = r15.iterator()
        L78f:
            boolean r5 = r3.hasNext()
            if (r5 == 0) goto L780
            java.lang.Object r5 = r3.next()
            xd.c r5 = (p478xd.c) r5
            r19 = r3
            if (r5 == r4) goto L7c2
            od.r r3 = r5.f83793d
            if (r3 == 0) goto L7a8
            boolean r3 = r3.equals(r2)
            goto L7bc
        L7a8:
            jd.e r3 = r5.f83792c
            java.lang.String r3 = r3.f61106a
            java.lang.String r5 = r2.f67400a
            boolean r3 = r5.equals(r3)
            if (r3 == 0) goto L7bb
            java.lang.String r3 = r2.f67401b
            if (r3 == 0) goto L7b9
            goto L7bb
        L7b9:
            r3 = 1
            goto L7bc
        L7bb:
            r3 = 0
        L7bc:
            if (r3 == 0) goto L7c2
            r3 = 0
            r4.f83801y = r3
            goto L780
        L7c2:
            r3 = r19
            goto L78f
        L7c5:
            r18 = r3
            goto L780
        L7c8:
            int r3 = r18 + 1
            r2 = r39
            goto L768
        L7cd:
            od.a r2 = r11.c()
            r2.a(r11, r12, r15)
            java.lang.Class<?> r2 = r14.f67370b
            od.a r2 = r11.c()
            hd.n$a r2 = r2.x(r12)
            qd.d r3 = r11.f74290h
            r3.getClass()
            hd.n$a r3 = hd.n.a.f59210f
            if (r2 != 0) goto L7e8
            r2 = 0
        L7e8:
            if (r2 == 0) goto L817
            boolean r3 = r2.f59213c
            if (r3 == 0) goto L7f1
            java.util.Set r2 = java.util.Collections.EMPTY_SET
            goto L7f3
        L7f1:
            java.util.Set<java.lang.String> r2 = r2.f59211a
        L7f3:
            boolean r3 = r2.isEmpty()
            if (r3 != 0) goto L817
            java.util.Iterator r3 = r15.iterator()
        L7fd:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L817
            java.lang.Object r4 = r3.next()
            xd.c r4 = (p478xd.c) r4
            jd.e r4 = r4.f83792c
            java.lang.String r4 = r4.f61106a
            boolean r4 = r2.contains(r4)
            if (r4 == 0) goto L7fd
            r3.remove()
            goto L7fd
        L817:
            ud.v r2 = r7.f76806i
            if (r2 != 0) goto L822
            r31 = r8
            r18 = r14
            r2 = 0
            goto L8d0
        L822:
            java.lang.Class<?> r3 = r2.f76832d
            java.lang.Class<? extends hd.G<?>> r4 = r2.f76830b
            java.lang.Class<hd.I> r5 = p164hd.I.class
            r31 = r8
            boolean r8 = r2.f76833e
            od.r r2 = r2.f76829a
            if (r4 != r5) goto L895
            java.lang.String r2 = r2.f67400a
            int r4 = r15.size()
            r5 = 0
        L837:
            if (r5 == r4) goto L86e
            java.lang.Object r18 = r15.get(r5)
            r39 = r4
            r4 = r18
            xd.c r4 = (p478xd.c) r4
            jd.e r6 = r4.f83792c
            java.lang.String r6 = r6.f61106a
            boolean r6 = r2.equals(r6)
            if (r6 == 0) goto L865
            if (r5 <= 0) goto L856
            r15.remove(r5)
            r2 = 0
            r15.add(r2, r4)
        L856:
            yd.k r2 = new yd.k
            r2.<init>(r3, r4)
            od.g r3 = r4.f83794e
            r4 = 0
            yd.j r2 = p498yd.j.a(r3, r4, r2, r8)
            r18 = r14
            goto L8d0
        L865:
            r26 = 1
            int r5 = r5 + 1
            r6 = r37
            r4 = r39
            goto L837
        L86e:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "Invalid Object Id definition for "
            r1.<init>(r3)
            java.lang.Class<?> r3 = r14.f67370b
            java.lang.String r3 = r3.getName()
            r1.append(r3)
            java.lang.String r3 = ": cannot find property with name '"
            r1.append(r3)
            r1.append(r2)
            java.lang.String r2 = "'"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L895:
            if (r4 != 0) goto L89b
            r18 = r14
            r5 = 0
            goto L8a8
        L89b:
            Ad.n r5 = r1.o()
            Ad.m r6 = Ad.n.f464d
            r18 = r14
            r14 = 0
            od.g r5 = r5.b(r14, r4, r6)
        L8a8:
            Ad.n r6 = r1.o()
            r6.getClass()
            java.lang.Class<hd.G> r6 = p164hd.G.class
            od.g[] r5 = Ad.n.h(r6, r5)
            r16 = 0
            r5 = r5[r16]
            r11.e()
            od.n r6 = p303od.n.CAN_OVERRIDE_ACCESS_MODIFIERS
            boolean r6 = r11.g(r6)
            java.lang.Object r4 = Bd.g.e(r4, r6)
            hd.G r4 = (p164hd.G) r4
            yd.k r3 = r4.b(r3)
            yd.j r2 = p498yd.j.a(r5, r2, r3, r8)
        L8d0:
            r10.f83810h = r2
            r10.f83805c = r15
            od.a r2 = r11.c()
            java.lang.Object r2 = r2.g(r12)
            r10.f83808f = r2
            ud.w r2 = r7.f76799b
            if (r2 != 0) goto L8e4
        L8e2:
            r2 = 0
            goto L918
        L8e4:
            boolean r3 = r2.f76843j
            if (r3 != 0) goto L8eb
            r2.f()
        L8eb:
            java.util.LinkedList<ud.g> r3 = r2.f76845m
            if (r3 == 0) goto L8e2
            int r3 = r3.size()
            r15 = 1
            if (r3 > r15) goto L8ff
            java.util.LinkedList<ud.g> r2 = r2.f76845m
            java.lang.Object r2 = r2.getFirst()
            ud.g r2 = (p422ud.g) r2
            goto L918
        L8ff:
            java.util.LinkedList<ud.g> r0 = r2.f76845m
            r14 = 0
            java.lang.Object r0 = r0.get(r14)
            java.util.LinkedList<ud.g> r1 = r2.f76845m
            java.lang.Object r1 = r1.get(r15)
            java.lang.Object[] r0 = new java.lang.Object[]{r0, r1}
            java.lang.String r1 = "Multiple 'any-getters' defined (%s vs %s)"
            r2.g(r1, r0)
            r17 = 0
            throw r17
        L918:
            if (r2 == 0) goto L942
            java.lang.Class r3 = r2.T0()
            boolean r3 = r13.isAssignableFrom(r3)
            if (r3 == 0) goto L925
            goto L942
        L925:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "Invalid 'any-getter' annotation on method "
            r1.<init>(r3)
            java.lang.String r2 = r2.getName()
            r1.append(r2)
            java.lang.String r2 = "(): return type is not instance of java.util.Map"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L942:
            if (r2 == 0) goto L97d
            od.g r20 = r2.V0()
            od.n r3 = p303od.n.USE_STATIC_TYPING
            boolean r21 = r11.g(r3)
            od.g r3 = r20.l1()
            vd.d r22 = r0.e(r11, r3)
            od.l r4 = p478xd.b.g(r1, r2)
            if (r4 != 0) goto L968
            r19 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            zd.t r4 = p518zd.C7078t.r(r19, r20, r21, r22, r23, r24, r25)
        L968:
            java.lang.String r5 = r2.getName()
            p303od.r.a(r5)
            od.c$a r5 = new od.c$a
            od.q r6 = p303od.q.f67389j
            r5.<init>(r3, r2, r6)
            xd.a r3 = new xd.a
            r3.<init>(r5, r2, r4)
            r10.f83807e = r3
        L97d:
            java.util.List<xd.c> r2 = r10.f83805c
            od.n r3 = p303od.n.DEFAULT_VIEW_INCLUSION
            boolean r3 = r11.g(r3)
            int r4 = r2.size()
            xd.c[] r5 = new p478xd.c[r4]
            r6 = 0
            r8 = 0
        L98d:
            if (r6 >= r4) goto L9bd
            java.lang.Object r13 = r2.get(r6)
            xd.c r13 = (p478xd.c) r13
            java.lang.Class<?>[] r14 = r13.f83790Q
            if (r14 != 0) goto L9a1
            if (r3 == 0) goto L99d
            r5[r6] = r13
        L99d:
            r19 = r2
            r15 = 1
            goto L9b9
        L9a1:
            r15 = 1
            int r8 = r8 + r15
            r19 = r2
            int r2 = r14.length
            if (r2 != r15) goto L9b2
            yd.e r2 = new yd.e
            r16 = 0
            r14 = r14[r16]
            r2.<init>(r14, r13)
            goto L9b7
        L9b2:
            yd.d r2 = new yd.d
            r2.<init>(r13, r14)
        L9b7:
            r5[r6] = r2
        L9b9:
            int r6 = r6 + r15
            r2 = r19
            goto L98d
        L9bd:
            if (r3 == 0) goto L9c2
            if (r8 != 0) goto L9c2
            goto L9cc
        L9c2:
            java.util.List<xd.c> r2 = r10.f83805c
            int r2 = r2.size()
            if (r4 != r2) goto La90
            r10.f83806d = r5
        L9cc:
            xd.d r8 = r10.a()     // Catch: java.lang.RuntimeException -> La75
            if (r8 != 0) goto L9eb
            Bd.a r2 = r12.f76744k
            int r2 = r2.size()
            if (r2 <= 0) goto L9dc
            r2 = 1
            goto L9dd
        L9dc:
            r2 = 0
        L9dd:
            if (r2 == 0) goto L9eb
            ud.n r2 = r10.f83803a
            od.g r2 = r2.f67365a
            xd.d r8 = new xd.d
            xd.c[] r3 = p518zd.AbstractC7063d.l
            r4 = 0
            r8.<init>(r2, r4, r3, r4)
        L9eb:
            if (r8 != 0) goto La73
            java.lang.Class<java.util.Iterator> r2 = java.util.Iterator.class
            boolean r3 = r2.isAssignableFrom(r9)
            if (r3 == 0) goto La24
            qd.a r3 = r11.f74283b
            Ad.n r3 = r3.f74271c
            r3.getClass()
            r6 = r37
            od.g[] r2 = Ad.n.h(r2, r6)
            if (r2 == 0) goto La0f
            int r3 = r2.length
            r15 = 1
            if (r3 == r15) goto La09
            goto La0f
        La09:
            r16 = 0
            r2 = r2[r16]
        La0d:
            r7 = r2
            goto La14
        La0f:
            Ad.k r2 = Ad.n.j()
            goto La0d
        La14:
            yd.h r5 = new yd.h
            vd.d r9 = r0.e(r11, r7)
            java.lang.Class<java.util.Iterator> r6 = java.util.Iterator.class
            r10 = 0
            r8 = r31
            r5.<init>(r6, r7, r8, r9, r10)
        La22:
            r10 = r5
            goto La66
        La24:
            r6 = r37
            r8 = r31
            java.lang.Class<java.lang.Iterable> r2 = java.lang.Iterable.class
            boolean r3 = r2.isAssignableFrom(r9)
            if (r3 == 0) goto La5a
            qd.a r3 = r11.f74283b
            Ad.n r3 = r3.f74271c
            r3.getClass()
            od.g[] r2 = Ad.n.h(r2, r6)
            if (r2 == 0) goto La48
            int r3 = r2.length
            r15 = 1
            if (r3 == r15) goto La42
            goto La48
        La42:
            r16 = 0
            r2 = r2[r16]
        La46:
            r7 = r2
            goto La4d
        La48:
            Ad.k r2 = Ad.n.j()
            goto La46
        La4d:
            zd.r r5 = new zd.r
            vd.d r9 = r0.e(r11, r7)
            java.lang.Class<java.lang.Iterable> r6 = java.lang.Iterable.class
            r10 = 0
            r5.<init>(r6, r7, r8, r9, r10)
            goto La22
        La5a:
            java.lang.Class<java.lang.CharSequence> r0 = java.lang.CharSequence.class
            boolean r0 = r0.isAssignableFrom(r9)
            if (r0 == 0) goto La65
            zd.X r10 = p518zd.X.f87389c
            goto La66
        La65:
            r10 = 0
        La66:
            if (r10 != 0) goto La71
            r2 = r18
            java.lang.Class<?> r0 = r2.f67370b
            od.l r14 = r1.p(r0)
            goto Laaf
        La71:
            r14 = r10
            goto Laaf
        La73:
            r14 = r8
            goto Laaf
        La75:
            r0 = move-exception
            r2 = r18
            java.lang.Class r3 = r0.getClass()
            java.lang.String r3 = r3.getName()
            java.lang.String r0 = r0.getMessage()
            java.lang.Object[] r0 = new java.lang.Object[]{r2, r3, r0}
            java.lang.String r2 = "Failed to construct BeanSerializer for %s: (%s) %s"
            r1.w(r7, r2, r0)
            r17 = 0
            throw r17
        La90:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.Integer r1 = java.lang.Integer.valueOf(r4)
            java.util.List<xd.c> r2 = r10.f83805c
            int r2 = r2.size()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Object[] r1 = new java.lang.Object[]{r1, r2}
            java.lang.String r2 = "Trying to set %d filtered properties; must match length of non-filtered `properties` (%d)"
            java.lang.String r1 = java.lang.String.format(r2, r1)
            r0.<init>(r1)
            throw r0
        Laae:
            r14 = r2
        Laaf:
            return r14
    }

    public final p303od.l<java.lang.Object> k(p303od.w r9, p303od.g r10) throws p303od.i {
            r8 = this;
            od.u r0 = r9.f67407a
            ud.n r1 = r0.i(r10)
            ud.a r2 = r1.f76802e
            od.l r3 = p478xd.b.g(r9, r2)
            if (r3 == 0) goto Lf
            return r3
        Lf:
            od.a r4 = r0.c()
            r5 = 0
            r6 = 0
            od.g r2 = r4.a0(r0, r2, r10)     // Catch: p303od.i -> Lb7
            r4 = 1
            if (r2 != r10) goto L1d
            goto L2a
        L1d:
            java.lang.Class<?> r10 = r10.f67370b
            boolean r10 = r2.v1(r10)
            if (r10 != 0) goto L29
            ud.n r1 = r0.i(r2)
        L29:
            r6 = r4
        L2a:
            od.a r10 = r1.f76801d
            if (r10 != 0) goto L2f
            goto L85
        L2f:
            ud.a r7 = r1.f76802e
            java.lang.Object r10 = r10.E(r7)
            if (r10 != 0) goto L38
            goto L85
        L38:
            boolean r7 = r10 instanceof Bd.h
            if (r7 == 0) goto L40
            r5 = r10
            Bd.h r5 = (Bd.h) r5
            goto L85
        L40:
            java.lang.Class r10 = (java.lang.Class) r10
            java.lang.Class<Bd.h$a> r7 = Bd.h.a.class
            if (r10 == r7) goto L85
            boolean r7 = Bd.g.l(r10)
            if (r7 == 0) goto L4d
            goto L85
        L4d:
            java.lang.Class<Bd.h> r5 = Bd.h.class
            boolean r5 = r5.isAssignableFrom(r10)
            if (r5 == 0) goto L68
            qd.f<?> r5 = r1.f76800c
            r5.e()
            od.n r7 = p303od.n.CAN_OVERRIDE_ACCESS_MODIFIERS
            boolean r5 = r5.g(r7)
            java.lang.Object r10 = Bd.g.e(r10, r5)
            r5 = r10
            Bd.h r5 = (Bd.h) r5
            goto L85
        L68:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r0 = "AnnotationIntrospector returned Class "
            r9.<init>(r0)
            java.lang.String r10 = r10.getName()
            r9.append(r10)
            java.lang.String r10 = "; expected Class<Converter>"
            r9.append(r10)
            java.lang.String r9 = r9.toString()
            r8.<init>(r9)
            throw r8
        L85:
            if (r5 != 0) goto L8c
            od.l r8 = r8.j(r9, r2, r1, r6)
            return r8
        L8c:
            r9.o()
            od.g r10 = r5.a()
            java.lang.Class<?> r2 = r2.f67370b
            boolean r2 = r10.v1(r2)
            if (r2 != 0) goto La5
            ud.n r1 = r0.i(r10)
            ud.a r0 = r1.f76802e
            od.l r3 = p478xd.b.g(r9, r0)
        La5:
            if (r3 != 0) goto Lb1
            boolean r0 = r10.y1()
            if (r0 != 0) goto Lb1
            od.l r3 = r8.j(r9, r10, r1, r4)
        Lb1:
            zd.M r8 = new zd.M
            r8.<init>(r5, r10, r3)
            return r8
        Lb7:
            r8 = move-exception
            java.lang.String r8 = r8.c()
            java.lang.Object[] r10 = new java.lang.Object[r6]
            r9.w(r1, r8, r10)
            throw r5
    }

    public final Bd.d l() {
            r1 = this;
            Bd.d r1 = new Bd.d
            xd.m[] r0 = p342qd.h.f74291a
            r1.<init>(r0)
            return r1
    }
}
