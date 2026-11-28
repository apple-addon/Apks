package p518zd;

/* JADX INFO: renamed from: zd.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7063d extends p518zd.U<java.lang.Object> implements p478xd.h, p478xd.l {
    public static final p478xd.c[] l = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p303od.g f87400c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p478xd.c[] f87401d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p478xd.c[] f87402e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p478xd.a f87403f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final java.lang.Object f87404g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p422ud.g f87405h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final p498yd.j f87406j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final p164hd.InterfaceC5015i.c f87407k;

    /* JADX INFO: renamed from: zd.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f87408a = null;

        static {
                hd.i$c[] r0 = p164hd.InterfaceC5015i.c.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                p518zd.AbstractC7063d.a.f87408a = r0
                hd.i$c r1 = p164hd.InterfaceC5015i.c.STRING     // Catch: java.lang.NoSuchFieldError -> L12
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L12
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L12
            L12:
                int[] r0 = p518zd.AbstractC7063d.a.f87408a     // Catch: java.lang.NoSuchFieldError -> L1d
                hd.i$c r1 = p164hd.InterfaceC5015i.c.NUMBER     // Catch: java.lang.NoSuchFieldError -> L1d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1d
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L1d
            L1d:
                int[] r0 = p518zd.AbstractC7063d.a.f87408a     // Catch: java.lang.NoSuchFieldError -> L28
                hd.i$c r1 = p164hd.InterfaceC5015i.c.NUMBER_INT     // Catch: java.lang.NoSuchFieldError -> L28
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L28
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L28
            L28:
                return
        }
    }

    static {
            od.r r0 = new od.r
            r1 = 0
            java.lang.String r2 = "#object-ref"
            r0.<init>(r2, r1)
            r0 = 0
            xd.c[] r0 = new p478xd.c[r0]
            p518zd.AbstractC7063d.l = r0
            return
    }

    public AbstractC7063d(p303od.g r1, p478xd.e r2, p478xd.c[] r3, p478xd.c[] r4) {
            r0 = this;
            r0.<init>(r1)
            r0.f87400c = r1
            r0.f87401d = r3
            r0.f87402e = r4
            r1 = 0
            if (r2 != 0) goto L17
            r0.f87405h = r1
            r0.f87403f = r1
            r0.f87404g = r1
            r0.f87406j = r1
            r0.f87407k = r1
            return
        L17:
            ud.g r3 = r2.f83809g
            r0.f87405h = r3
            xd.a r3 = r2.f83807e
            r0.f87403f = r3
            java.lang.Object r3 = r2.f83808f
            r0.f87404g = r3
            yd.j r3 = r2.f83810h
            r0.f87406j = r3
            ud.n r2 = r2.f83803a
            hd.i$d r2 = r2.b()
            if (r2 != 0) goto L30
            goto L32
        L30:
            hd.i$c r1 = r2.f59204b
        L32:
            r0.f87407k = r1
            return
    }

    public AbstractC7063d(p518zd.AbstractC7063d r3, Bd.n r4) {
            r2 = this;
            xd.c[] r0 = r3.f87401d
            xd.c[] r0 = s(r0, r4)
            xd.c[] r1 = r3.f87402e
            xd.c[] r4 = s(r1, r4)
            java.lang.Class<T> r1 = r3.f87388a
            r2.<init>(r1)
            od.g r1 = r3.f87400c
            r2.f87400c = r1
            r2.f87401d = r0
            r2.f87402e = r4
            ud.g r4 = r3.f87405h
            r2.f87405h = r4
            xd.a r4 = r3.f87403f
            r2.f87403f = r4
            yd.j r4 = r3.f87406j
            r2.f87406j = r4
            java.lang.Object r4 = r3.f87404g
            r2.f87404g = r4
            hd.i$c r3 = r3.f87407k
            r2.f87407k = r3
            return
    }

    public AbstractC7063d(p518zd.AbstractC7063d r10, java.util.Set<java.lang.String> r11) {
            r9 = this;
            java.lang.Class<T> r0 = r10.f87388a
            r9.<init>(r0)
            od.g r0 = r10.f87400c
            r9.f87400c = r0
            xd.c[] r0 = r10.f87401d
            xd.c[] r1 = r10.f87402e
            int r2 = r0.length
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>(r2)
            r4 = 0
            if (r1 != 0) goto L18
            r5 = r4
            goto L1d
        L18:
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>(r2)
        L1d:
            r6 = 0
        L1e:
            if (r6 >= r2) goto L3a
            r7 = r0[r6]
            jd.e r8 = r7.f83792c
            java.lang.String r8 = r8.f61106a
            boolean r8 = r11.contains(r8)
            if (r8 == 0) goto L2d
            goto L37
        L2d:
            r3.add(r7)
            if (r1 == 0) goto L37
            r7 = r1[r6]
            r5.add(r7)
        L37:
            int r6 = r6 + 1
            goto L1e
        L3a:
            int r11 = r3.size()
            xd.c[] r11 = new p478xd.c[r11]
            java.lang.Object[] r11 = r3.toArray(r11)
            xd.c[] r11 = (p478xd.c[]) r11
            r9.f87401d = r11
            if (r5 != 0) goto L4b
            goto L58
        L4b:
            int r11 = r5.size()
            xd.c[] r11 = new p478xd.c[r11]
            java.lang.Object[] r11 = r5.toArray(r11)
            r4 = r11
            xd.c[] r4 = (p478xd.c[]) r4
        L58:
            r9.f87402e = r4
            ud.g r11 = r10.f87405h
            r9.f87405h = r11
            xd.a r11 = r10.f87403f
            r9.f87403f = r11
            yd.j r11 = r10.f87406j
            r9.f87406j = r11
            java.lang.Object r11 = r10.f87404g
            r9.f87404g = r11
            hd.i$c r10 = r10.f87407k
            r9.f87407k = r10
            return
    }

    public AbstractC7063d(p518zd.AbstractC7063d r2, p498yd.j r3, java.lang.Object r4) {
            r1 = this;
            java.lang.Class<T> r0 = r2.f87388a
            r1.<init>(r0)
            od.g r0 = r2.f87400c
            r1.f87400c = r0
            xd.c[] r0 = r2.f87401d
            r1.f87401d = r0
            xd.c[] r0 = r2.f87402e
            r1.f87402e = r0
            ud.g r0 = r2.f87405h
            r1.f87405h = r0
            xd.a r0 = r2.f87403f
            r1.f87403f = r0
            r1.f87406j = r3
            r1.f87404g = r4
            hd.i$c r2 = r2.f87407k
            r1.f87407k = r2
            return
    }

    public static final p478xd.c[] s(p478xd.c[] r4, Bd.n r5) {
            if (r4 == 0) goto L20
            int r0 = r4.length
            if (r0 == 0) goto L20
            if (r5 == 0) goto L20
            Bd.n$b r0 = Bd.n.f1263a
            if (r5 != r0) goto Lc
            goto L20
        Lc:
            int r0 = r4.length
            xd.c[] r1 = new p478xd.c[r0]
            r2 = 0
        L10:
            if (r2 >= r0) goto L1f
            r3 = r4[r2]
            if (r3 == 0) goto L1c
            xd.c r3 = r3.h(r5)
            r1[r2] = r3
        L1c:
            int r2 = r2 + 1
            goto L10
        L1f:
            return r1
        L20:
            return r4
    }

    @Override // p478xd.h
    public final p303od.l<?> a(p303od.w r28, p303od.c r29) throws p303od.i {
            r27 = this;
            r0 = r27
            r1 = r28
            r8 = r29
            od.u r2 = r1.f67407a
            od.a r3 = r2.c()
            r4 = 0
            if (r8 == 0) goto L14
            ud.g r5 = r8.a()
            goto L15
        L14:
            r5 = r4
        L15:
            java.lang.Class<T> r6 = r0.f87388a
            hd.i$d r7 = p518zd.U.k(r1, r8, r6)
            r9 = 1
            hd.i$c r10 = r0.f87407k
            r11 = 0
            if (r7 == 0) goto L9e
            hd.i$c r12 = p164hd.InterfaceC5015i.c.ANY
            hd.i$c r13 = r7.f59204b
            if (r13 == r12) goto L9e
            if (r13 == r12) goto L9f
            if (r13 == r10) goto L9f
            boolean r12 = r6.isEnum()
            od.g r14 = r0.f87400c
            if (r12 == 0) goto L5b
            int[] r12 = p518zd.AbstractC7063d.a.f87408a
            int r15 = r13.ordinal()
            r12 = r12[r15]
            if (r12 == r9) goto L44
            r15 = 2
            if (r12 == r15) goto L44
            r15 = 3
            if (r12 == r15) goto L44
            goto L9f
        L44:
            r2.f(r14)
            java.lang.Class<?> r0 = r14.f67370b
            Bd.i r2 = Bd.i.a(r2, r0)
            java.lang.Boolean r0 = p518zd.C7072m.o(r0, r7, r9, r4)
            zd.m r3 = new zd.m
            r3.<init>(r2, r0)
            od.l r0 = r1.q(r3, r8)
            return r0
        L5b:
            hd.i$c r7 = p164hd.InterfaceC5015i.c.NATURAL
            if (r13 != r7) goto L9f
            boolean r7 = r14.z1()
            if (r7 == 0) goto L6e
            java.lang.Class<java.util.Map> r7 = java.util.Map.class
            boolean r7 = r7.isAssignableFrom(r6)
            if (r7 == 0) goto L6e
            goto L9f
        L6e:
            java.lang.Class<java.util.Map$Entry> r7 = java.util.Map.Entry.class
            boolean r12 = r7.isAssignableFrom(r6)
            if (r12 == 0) goto L9f
            od.g r2 = r14.j1(r7)
            od.g r3 = r2.h1(r11)
            if (r3 != 0) goto L84
            Ad.k r3 = Ad.n.j()
        L84:
            r4 = r3
            od.g r2 = r2.h1(r9)
            if (r2 != 0) goto L8f
            Ad.k r2 = Ad.n.j()
        L8f:
            r5 = r2
            yd.i r2 = new yd.i
            r7 = 0
            od.g r3 = r0.f87400c
            r6 = 0
            r2.<init>(r3, r4, r5, r6, r7, r8)
            od.l r0 = r1.q(r2, r8)
            return r0
        L9e:
            r13 = r4
        L9f:
            yd.j r7 = r0.f87406j
            if (r5 == 0) goto L1a1
            hd.n$a r12 = r3.x(r5)
            if (r12 == 0) goto Lb3
            boolean r14 = r12.f59213c
            if (r14 == 0) goto Lb0
            java.util.Set r12 = java.util.Collections.EMPTY_SET
            goto Lb4
        Lb0:
            java.util.Set<java.lang.String> r12 = r12.f59211a
            goto Lb4
        Lb3:
            r12 = r4
        Lb4:
            ud.v r14 = r3.r(r5)
            if (r14 != 0) goto Le9
            if (r7 == 0) goto Le5
            ud.v r2 = r3.s(r5, r4)
            if (r2 == 0) goto Le5
            boolean r6 = r7.f85229e
            boolean r2 = r2.f76833e
            if (r2 != r6) goto Lca
            r14 = r7
            goto Ldf
        Lca:
            yd.j r14 = new yd.j
            hd.G<?> r6 = r7.f85227c
            od.l<java.lang.Object> r9 = r7.f85228d
            od.g r15 = r7.f85225a
            jd.e r11 = r7.f85226b
            r19 = r2
            r17 = r6
            r18 = r9
            r16 = r11
            r14.<init>(r15, r16, r17, r18, r19)
        Ldf:
            r18 = r4
        Le1:
            r20 = r10
            goto L18b
        Le5:
            r18 = r4
            r14 = r7
            goto Le1
        Le9:
            ud.v r14 = r3.s(r5, r14)
            java.lang.Class<? extends hd.G<?>> r15 = r14.f76830b
            if (r15 != 0) goto Lf5
            r9 = r4
            r17 = r11
            goto L101
        Lf5:
            Ad.n r9 = r1.o()
            r17 = r11
            Ad.m r11 = Ad.n.f464d
            od.g r9 = r9.b(r4, r15, r11)
        L101:
            Ad.n r11 = r1.o()
            r11.getClass()
            java.lang.Class<hd.G> r11 = p164hd.G.class
            od.g[] r9 = Ad.n.h(r11, r9)
            r9 = r9[r17]
            java.lang.Class<?> r11 = r14.f76832d
            java.lang.Class<hd.I> r4 = p164hd.I.class
            r19 = r6
            boolean r6 = r14.f76833e
            r20 = r10
            od.r r10 = r14.f76829a
            if (r15 != r4) goto L170
            java.lang.String r2 = r10.f67400a
            xd.c[] r4 = r0.f87401d
            int r9 = r4.length
            r10 = r17
        L125:
            if (r10 == r9) goto L15d
            r14 = r4[r10]
            jd.e r15 = r14.f83792c
            java.lang.String r15 = r15.f61106a
            boolean r15 = r2.equals(r15)
            if (r15 == 0) goto L158
            if (r10 <= 0) goto L148
            r2 = r17
            r15 = 1
            java.lang.System.arraycopy(r4, r2, r4, r15, r10)
            r4[r2] = r14
            xd.c[] r4 = r0.f87402e
            if (r4 == 0) goto L148
            r9 = r4[r10]
            java.lang.System.arraycopy(r4, r2, r4, r15, r10)
            r4[r2] = r9
        L148:
            yd.k r2 = new yd.k
            r2.<init>(r11, r14)
            od.g r4 = r14.f83794e
            r14 = 0
            yd.j r2 = p498yd.j.a(r4, r14, r2, r6)
            r18 = r14
            r14 = r2
            goto L18b
        L158:
            r14 = 0
            r15 = 1
            int r10 = r10 + 1
            goto L125
        L15d:
            r14 = 0
            java.lang.String r0 = r19.getName()
            java.lang.String r3 = "Invalid Object Id definition for "
            java.lang.String r4 = ": cannot find property with name '"
            java.lang.String r5 = "'"
            java.lang.String r0 = J3.C1344j.e(r3, r0, r4, r2, r5)
            r1.u(r0)
            throw r14
        L170:
            r18 = 0
            r2.e()
            od.n r4 = p303od.n.CAN_OVERRIDE_ACCESS_MODIFIERS
            boolean r2 = r2.g(r4)
            java.lang.Class<? extends hd.G<?>> r4 = r14.f76830b
            java.lang.Object r2 = Bd.g.e(r4, r2)
            hd.G r2 = (p164hd.G) r2
            yd.k r2 = r2.b(r11)
            yd.j r14 = p498yd.j.a(r9, r10, r2, r6)
        L18b:
            java.lang.Object r2 = r3.g(r5)
            if (r2 == 0) goto L19d
            java.lang.Object r3 = r0.f87404g
            if (r3 == 0) goto L19b
            boolean r3 = r2.equals(r3)
            if (r3 != 0) goto L19d
        L19b:
            r4 = r12
            goto L1a9
        L19d:
            r4 = r12
            r2 = r18
            goto L1a9
        L1a1:
            r18 = r4
            r20 = r10
            r14 = r7
            r2 = r18
            r4 = r2
        L1a9:
            if (r14 == 0) goto L1ce
            od.g r3 = r14.f85225a
            od.l r25 = r1.n(r3, r8)
            yd.j r21 = new yd.j
            hd.G<?> r1 = r14.f85227c
            boolean r3 = r14.f85229e
            od.g r5 = r14.f85225a
            jd.e r6 = r14.f85226b
            r24 = r1
            r26 = r3
            r22 = r5
            r23 = r6
            r21.<init>(r22, r23, r24, r25, r26)
            r1 = r21
            if (r1 == r7) goto L1ce
            zd.d r0 = r0.x(r1)
        L1ce:
            if (r4 == 0) goto L1da
            boolean r1 = r4.isEmpty()
            if (r1 != 0) goto L1da
            zd.d r0 = r0.w(r4)
        L1da:
            if (r2 == 0) goto L1e0
            zd.d r0 = r0.v(r2)
        L1e0:
            if (r13 != 0) goto L1e5
            r10 = r20
            goto L1e6
        L1e5:
            r10 = r13
        L1e6:
            hd.i$c r1 = p164hd.InterfaceC5015i.c.ARRAY
            if (r10 != r1) goto L1ee
            zd.d r0 = r0.r()
        L1ee:
            return r0
    }

    @Override // p478xd.l
    public final void b(p303od.w r11) throws p303od.i {
            r10 = this;
            r0 = 0
            xd.c[] r1 = r10.f87402e
            if (r1 != 0) goto L7
            r2 = r0
            goto L8
        L7:
            int r2 = r1.length
        L8:
            xd.c[] r3 = r10.f87401d
            int r4 = r3.length
        Lb:
            if (r0 >= r4) goto Lad
            r5 = r3[r0]
            boolean r6 = r5.f83788L
            if (r6 != 0) goto L28
            od.l<java.lang.Object> r6 = r5.f83800x
            if (r6 == 0) goto L18
            goto L28
        L18:
            zd.u r6 = r11.f67412f
            if (r6 == 0) goto L28
            r5.f(r6)
            if (r0 >= r2) goto L28
            r7 = r1[r0]
            if (r7 == 0) goto L28
            r7.f(r6)
        L28:
            od.l<java.lang.Object> r6 = r5.l
            if (r6 == 0) goto L2e
            goto La9
        L2e:
            od.u r6 = r11.f67407a
            od.a r6 = r6.c()
            r7 = 0
            ud.g r8 = r5.f83797h
            if (r8 == 0) goto L5b
            java.lang.Object r6 = r6.E(r8)
            if (r6 == 0) goto L5b
            Bd.h r6 = r11.b(r6)
            r11.o()
            od.g r8 = r6.a()
            boolean r9 = r8.y1()
            if (r9 == 0) goto L51
            goto L55
        L51:
            od.l r7 = r11.n(r8, r5)
        L55:
            zd.M r9 = new zd.M
            r9.<init>(r6, r8, r7)
            r7 = r9
        L5b:
            if (r7 != 0) goto L9c
            od.g r6 = r5.f83795f
            if (r6 != 0) goto L7e
            od.g r6 = r5.f83794e
            java.lang.Class<?> r7 = r6.f67370b
            int r7 = r7.getModifiers()
            boolean r7 = java.lang.reflect.Modifier.isFinal(r7)
            if (r7 != 0) goto L7e
            boolean r7 = r6.x1()
            if (r7 != 0) goto L7b
            int r7 = r6.i1()
            if (r7 <= 0) goto La9
        L7b:
            r5.f83796g = r6
            goto La9
        L7e:
            od.l r7 = r11.n(r6, r5)
            boolean r8 = r6.x1()
            if (r8 == 0) goto L9c
            od.g r6 = r6.l1()
            java.lang.Object r6 = r6.f67373e
            vd.d r6 = (p440vd.d) r6
            if (r6 == 0) goto L9c
            boolean r8 = r7 instanceof p478xd.g
            if (r8 == 0) goto L9c
            xd.g r7 = (p478xd.g) r7
            xd.g r7 = r7.o(r6)
        L9c:
            if (r0 >= r2) goto La6
            r6 = r1[r0]
            if (r6 == 0) goto La6
            r6.g(r7)
            goto La9
        La6:
            r5.g(r7)
        La9:
            int r0 = r0 + 1
            goto Lb
        Lad:
            xd.a r10 = r10.f87403f
            if (r10 == 0) goto Lc7
            od.l<java.lang.Object> r0 = r10.f83780c
            boolean r1 = r0 instanceof p478xd.h
            if (r1 == 0) goto Lc7
            od.c$a r1 = r10.f83778a
            od.l r11 = r11.q(r0, r1)
            r10.f83780c = r11
            boolean r0 = r11 instanceof p518zd.C7078t
            if (r0 == 0) goto Lc7
            zd.t r11 = (p518zd.C7078t) r11
            r10.f83781d = r11
        Lc7:
            return
    }

    @Override // p303od.l
    public void g(java.lang.Object r3, com.fasterxml.jackson.core.f r4, p303od.w r5, p440vd.d r6) throws java.io.IOException {
            r2 = this;
            yd.j r0 = r2.f87406j
            if (r0 == 0) goto Lb
            r4.h(r3)
            r2.o(r3, r4, r5, r6)
            return
        Lb:
            r4.h(r3)
            com.fasterxml.jackson.core.k r0 = com.fasterxml.jackson.core.k.START_OBJECT
            md.a r0 = r2.q(r6, r3, r0)
            r6.e(r4, r0)
            java.lang.Object r1 = r2.f87404g
            if (r1 != 0) goto L22
            r2.t(r3, r4, r5)
            r6.f(r4, r0)
            return
        L22:
            r2.u(r5)
            r2 = 0
            throw r2
    }

    @Override // p303od.l
    public final boolean i() {
            r0 = this;
            yd.j r0 = r0.f87406j
            if (r0 == 0) goto L6
            r0 = 1
            return r0
        L6:
            r0 = 0
            return r0
    }

    public final void o(java.lang.Object r7, com.fasterxml.jackson.core.f r8, p303od.w r9, p440vd.d r10) throws java.io.IOException {
            r6 = this;
            yd.j r0 = r6.f87406j
            hd.G<?> r1 = r0.f85227c
            yd.t r1 = r9.j(r7, r1)
            java.lang.Object r2 = r1.f85258b
            boolean r3 = r0.f85229e
            od.l<java.lang.Object> r4 = r0.f85228d
            if (r2 == 0) goto L1f
            boolean r5 = r1.f85259c
            if (r5 != 0) goto L16
            if (r3 == 0) goto L1f
        L16:
            r8.getClass()
            java.lang.Object r6 = r1.f85258b
            r4.f(r6, r8, r9)
            return
        L1f:
            if (r2 != 0) goto L29
            hd.G<?> r2 = r1.f85257a
            java.lang.Object r2 = r2.c(r7)
            r1.f85258b = r2
        L29:
            java.lang.Object r2 = r1.f85258b
            if (r3 == 0) goto L31
            r4.f(r2, r8, r9)
            return
        L31:
            com.fasterxml.jackson.core.k r2 = com.fasterxml.jackson.core.k.START_OBJECT
            md.a r2 = r6.q(r10, r7, r2)
            r10.e(r8, r2)
            r3 = 1
            r1.f85259c = r3
            r8.getClass()
            jd.e r0 = r0.f85226b
            if (r0 == 0) goto L4c
            r8.o(r0)
            java.lang.Object r0 = r1.f85258b
            r4.f(r0, r8, r9)
        L4c:
            java.lang.Object r0 = r6.f87404g
            if (r0 != 0) goto L57
            r6.t(r7, r8, r9)
            r10.f(r8, r2)
            return
        L57:
            r6.u(r9)
            r6 = 0
            throw r6
    }

    public final void p(java.lang.Object r7, com.fasterxml.jackson.core.f r8, p303od.w r9, boolean r10) throws java.io.IOException {
            r6 = this;
            yd.j r0 = r6.f87406j
            hd.G<?> r1 = r0.f85227c
            yd.t r1 = r9.j(r7, r1)
            java.lang.Object r2 = r1.f85258b
            boolean r3 = r0.f85229e
            od.l<java.lang.Object> r4 = r0.f85228d
            if (r2 == 0) goto L1a
            boolean r5 = r1.f85259c
            if (r5 != 0) goto L16
            if (r3 == 0) goto L1a
        L16:
            r4.f(r2, r8, r9)
            return
        L1a:
            if (r2 != 0) goto L24
            hd.G<?> r2 = r1.f85257a
            java.lang.Object r2 = r2.c(r7)
            r1.f85258b = r2
        L24:
            java.lang.Object r2 = r1.f85258b
            if (r3 == 0) goto L2c
            r4.f(r2, r8, r9)
            return
        L2c:
            if (r10 == 0) goto L31
            r8.l0(r7)
        L31:
            r2 = 1
            r1.f85259c = r2
            jd.e r0 = r0.f85226b
            if (r0 == 0) goto L40
            r8.o(r0)
            java.lang.Object r0 = r1.f85258b
            r4.f(r0, r8, r9)
        L40:
            java.lang.Object r0 = r6.f87404g
            if (r0 != 0) goto L4d
            r6.t(r7, r8, r9)
            if (r10 == 0) goto L4c
            r8.m()
        L4c:
            return
        L4d:
            r6.u(r9)
            r6 = 0
            throw r6
    }

    public final p264md.a q(p440vd.d r1, java.lang.Object r2, com.fasterxml.jackson.core.k r3) {
            r0 = this;
            ud.g r0 = r0.f87405h
            if (r0 != 0) goto L9
            md.a r0 = r1.d(r2, r3)
            return r0
        L9:
            java.lang.Object r0 = r0.k1(r2)
            if (r0 != 0) goto L11
            java.lang.String r0 = ""
        L11:
            md.a r1 = r1.d(r2, r3)
            r1.f65461c = r0
            return r1
    }

    public abstract p518zd.AbstractC7063d r();

    public final void t(java.lang.Object r6, com.fasterxml.jackson.core.f r7, p303od.w r8) throws java.io.IOException {
            r5 = this;
            java.lang.String r0 = "[anySetter]"
            xd.c[] r1 = r5.f87402e
            if (r1 == 0) goto L9
            r8.getClass()
        L9:
            xd.c[] r1 = r5.f87401d
            r2 = 0
            int r3 = r1.length     // Catch: java.lang.StackOverflowError -> L17 java.lang.Exception -> L19
        Ld:
            if (r2 >= r3) goto L1e
            r4 = r1[r2]     // Catch: java.lang.StackOverflowError -> L17 java.lang.Exception -> L19
            if (r4 == 0) goto L1b
            r4.j(r6, r7, r8)     // Catch: java.lang.StackOverflowError -> L17 java.lang.Exception -> L19
            goto L1b
        L17:
            r5 = move-exception
            goto L26
        L19:
            r5 = move-exception
            goto L40
        L1b:
            int r2 = r2 + 1
            goto Ld
        L1e:
            xd.a r5 = r5.f87403f     // Catch: java.lang.StackOverflowError -> L17 java.lang.Exception -> L19
            if (r5 == 0) goto L25
            r5.a(r6, r7, r8)     // Catch: java.lang.StackOverflowError -> L17 java.lang.Exception -> L19
        L25:
            return
        L26:
            od.i r8 = new od.i
            java.lang.String r3 = "Infinite recursion (StackOverflowError)"
            r8.<init>(r7, r3, r5)
            int r5 = r1.length
            if (r2 != r5) goto L31
            goto L37
        L31:
            r5 = r1[r2]
            jd.e r5 = r5.f83792c
            java.lang.String r0 = r5.f61106a
        L37:
            od.i$a r5 = new od.i$a
            r5.<init>(r6, r0)
            r8.d(r5)
            throw r8
        L40:
            int r7 = r1.length
            if (r2 != r7) goto L44
            goto L4a
        L44:
            r7 = r1[r2]
            jd.e r7 = r7.f83792c
            java.lang.String r0 = r7.f61106a
        L4a:
            p518zd.U.n(r8, r5, r6, r0)
            r5 = 0
            throw r5
    }

    public final void u(p303od.w r2) throws java.io.IOException, com.fasterxml.jackson.core.e {
            r1 = this;
            xd.c[] r0 = r1.f87402e
            if (r0 == 0) goto L7
            r2.getClass()
        L7:
            java.lang.Object r0 = r1.f87404g
            r1.l(r0, r2)
            r1 = 0
            throw r1
    }

    public abstract p518zd.AbstractC7063d v(java.lang.Object r1);

    public abstract p518zd.AbstractC7063d w(java.util.Set<java.lang.String> r1);

    public abstract p518zd.AbstractC7063d x(p498yd.j r1);
}
