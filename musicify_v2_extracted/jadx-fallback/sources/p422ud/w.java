package p422ud;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p303od.u f76834a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f76835b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f76836c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p303od.g f76837d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p422ud.C6303a f76838e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p422ud.F<?> f76839f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p303od.a f76840g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f76841h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final java.lang.String f76842i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f76843j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public java.util.LinkedHashMap<java.lang.String, p422ud.x> f76844k;
    public java.util.LinkedList<p422ud.x> l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public java.util.LinkedList<p422ud.g> f76845m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public java.util.LinkedList<p422ud.h> f76846n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public java.util.LinkedList<p422ud.g> f76847o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public java.util.LinkedList<p422ud.g> f76848p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public java.util.HashSet<java.lang.String> f76849q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public java.util.LinkedHashMap<java.lang.Object, p422ud.g> f76850r;

    public w(p303od.g r9, p303od.u r10, p422ud.C6303a r11) {
            r8 = this;
            r8.<init>()
            r8.f76834a = r10
            od.n r0 = p303od.n.USE_STD_BEAN_NAMING
            boolean r0 = r10.g(r0)
            r8.f76836c = r0
            r0 = 1
            r8.f76835b = r0
            r8.f76837d = r9
            r8.f76838e = r11
            java.lang.String r1 = "set"
            r8.f76842i = r1
            od.n r1 = p303od.n.USE_ANNOTATIONS
            boolean r1 = r10.g(r1)
            if (r1 == 0) goto L29
            r8.f76841h = r0
            od.a r0 = r10.c()
            r8.f76840g = r0
            goto L30
        L29:
            r0 = 0
            r8.f76841h = r0
            ud.u$a r0 = p422ud.u.f76827a
            r8.f76840g = r0
        L30:
            java.lang.Class<?> r9 = r9.f67370b
            qd.d r9 = r10.f74290h
            r9.getClass()
            ud.F$a r9 = ud.F.a.f76728f
            int r0 = p342qd.g.l
            int r1 = r10.f74282a
            r1 = r1 & r0
            if (r1 == r0) goto L105
            od.n r0 = p303od.n.AUTO_DETECT_FIELDS
            boolean r0 = r10.g(r0)
            if (r0 != 0) goto L67
            hd.e$b r0 = p164hd.InterfaceC5011e.b.NONE
            hd.e$b r1 = p164hd.InterfaceC5011e.b.DEFAULT
            if (r0 != r1) goto L53
            r9.getClass()
            hd.e$b r0 = r9.f76733e
        L53:
            r6 = r0
            hd.e$b r0 = r9.f76733e
            if (r0 != r6) goto L59
            goto L67
        L59:
            ud.F$a r1 = new ud.F$a
            hd.e$b r2 = r9.f76729a
            hd.e$b r3 = r9.f76730b
            hd.e$b r4 = r9.f76731c
            hd.e$b r5 = r9.f76732d
            r1.<init>(r2, r3, r4, r5, r6)
            goto L68
        L67:
            r1 = r9
        L68:
            od.n r0 = p303od.n.AUTO_DETECT_GETTERS
            boolean r0 = r10.g(r0)
            if (r0 != 0) goto L8f
            hd.e$b r0 = p164hd.InterfaceC5011e.b.NONE
            hd.e$b r2 = p164hd.InterfaceC5011e.b.DEFAULT
            if (r0 != r2) goto L7b
            r1.getClass()
            hd.e$b r0 = r9.f76729a
        L7b:
            r3 = r0
            hd.e$b r0 = r1.f76729a
            if (r0 != r3) goto L81
            goto L8f
        L81:
            ud.F$a r2 = new ud.F$a
            hd.e$b r4 = r1.f76730b
            hd.e$b r5 = r1.f76731c
            hd.e$b r6 = r1.f76732d
            hd.e$b r7 = r1.f76733e
            r2.<init>(r3, r4, r5, r6, r7)
            r1 = r2
        L8f:
            od.n r0 = p303od.n.AUTO_DETECT_IS_GETTERS
            boolean r0 = r10.g(r0)
            if (r0 != 0) goto Lb6
            hd.e$b r0 = p164hd.InterfaceC5011e.b.NONE
            hd.e$b r2 = p164hd.InterfaceC5011e.b.DEFAULT
            if (r0 != r2) goto La2
            r1.getClass()
            hd.e$b r0 = r9.f76730b
        La2:
            r4 = r0
            hd.e$b r0 = r1.f76730b
            if (r0 != r4) goto La8
            goto Lb6
        La8:
            ud.F$a r2 = new ud.F$a
            hd.e$b r3 = r1.f76729a
            hd.e$b r5 = r1.f76731c
            hd.e$b r6 = r1.f76732d
            hd.e$b r7 = r1.f76733e
            r2.<init>(r3, r4, r5, r6, r7)
            r1 = r2
        Lb6:
            od.n r0 = p303od.n.AUTO_DETECT_SETTERS
            boolean r0 = r10.g(r0)
            if (r0 != 0) goto Ldd
            hd.e$b r0 = p164hd.InterfaceC5011e.b.NONE
            hd.e$b r2 = p164hd.InterfaceC5011e.b.DEFAULT
            if (r0 != r2) goto Lc9
            r1.getClass()
            hd.e$b r0 = r9.f76731c
        Lc9:
            r5 = r0
            hd.e$b r0 = r1.f76731c
            if (r0 != r5) goto Lcf
            goto Ldd
        Lcf:
            ud.F$a r2 = new ud.F$a
            hd.e$b r3 = r1.f76729a
            hd.e$b r4 = r1.f76730b
            hd.e$b r6 = r1.f76732d
            hd.e$b r7 = r1.f76733e
            r2.<init>(r3, r4, r5, r6, r7)
            r1 = r2
        Ldd:
            od.n r0 = p303od.n.AUTO_DETECT_CREATORS
            boolean r0 = r10.g(r0)
            if (r0 != 0) goto Lf5
            hd.e$b r0 = p164hd.InterfaceC5011e.b.NONE
            hd.e$b r2 = p164hd.InterfaceC5011e.b.DEFAULT
            if (r0 != r2) goto Lf0
            r1.getClass()
            hd.e$b r0 = r9.f76732d
        Lf0:
            r6 = r0
            hd.e$b r9 = r1.f76732d
            if (r9 != r6) goto Lf7
        Lf5:
            r9 = r1
            goto L105
        Lf7:
            ud.F$a r2 = new ud.F$a
            hd.e$b r3 = r1.f76729a
            hd.e$b r4 = r1.f76730b
            hd.e$b r5 = r1.f76731c
            hd.e$b r7 = r1.f76733e
            r2.<init>(r3, r4, r5, r6, r7)
            r9 = r2
        L105:
            od.a r10 = r10.c()
            ud.F r9 = r10.b(r11, r9)
            r8.f76839f = r9
            return
    }

    public static void e(p422ud.x r4, java.util.LinkedList r5) {
            if (r5 == 0) goto L24
            od.r r0 = r4.f76856f
            java.lang.String r0 = r0.f67400a
            int r1 = r5.size()
            r2 = 0
        Lb:
            if (r2 >= r1) goto L24
            java.lang.Object r3 = r5.get(r2)
            ud.x r3 = (p422ud.x) r3
            od.r r3 = r3.f76856f
            java.lang.String r3 = r3.f67400a
            boolean r3 = r3.equals(r0)
            if (r3 == 0) goto L21
            r5.set(r2, r4)
            return
        L21:
            int r2 = r2 + 1
            goto Lb
        L24:
            return
    }

    public final void a(java.util.LinkedHashMap r14, p422ud.k r15) {
            r13 = this;
            od.a r3 = r13.f76840g
            java.lang.String r4 = r3.i(r15)
            if (r4 != 0) goto La
            java.lang.String r4 = ""
        La:
            od.r r5 = r3.n(r15)
            if (r5 == 0) goto L18
            boolean r6 = r5.c()
            if (r6 != 0) goto L18
            r6 = 1
            goto L19
        L18:
            r6 = 0
        L19:
            od.u r8 = r13.f76834a
            if (r6 != 0) goto L35
            boolean r5 = r4.isEmpty()
            if (r5 == 0) goto L24
            goto L37
        L24:
            ud.l r5 = r15.f76783d
            hd.g$a r3 = r3.d(r8, r5)
            if (r3 == 0) goto L37
            hd.g$a r5 = p164hd.InterfaceC5013g.a.DISABLED
            if (r3 != r5) goto L31
            goto L37
        L31:
            od.r r5 = p303od.r.a(r4)
        L35:
            r11 = r5
            goto L38
        L37:
            return
        L38:
            if (r6 == 0) goto L5a
            boolean r3 = r4.isEmpty()
            if (r3 == 0) goto L5a
            java.lang.String r3 = r11.f67400a
            java.lang.Object r4 = r14.get(r3)
            ud.x r4 = (p422ud.x) r4
            if (r4 != 0) goto L58
            ud.x r7 = new ud.x
            boolean r10 = r13.f76835b
            od.a r9 = r13.f76840g
            r12 = r11
            r7.<init>(r8, r9, r10, r11, r12)
            r14.put(r3, r7)
            r4 = r7
        L58:
            r8 = r4
            goto L5f
        L5a:
            ud.x r4 = r13.d(r14, r4)
            goto L58
        L5f:
            ud.x$e r1 = new ud.x$e
            ud.x$e<ud.k> r3 = r8.f76858h
            r5 = r6
            r6 = 1
            r7 = 0
            r2 = r15
            r4 = r11
            r1.<init>(r2, r3, r4, r5, r6, r7)
            r8.f76858h = r1
            java.util.LinkedList<ud.x> r0 = r13.l
            r0.add(r8)
            return
    }

    public final void b(java.lang.String r2) {
            r1 = this;
            boolean r0 = r1.f76835b
            if (r0 != 0) goto L14
            java.util.HashSet<java.lang.String> r0 = r1.f76849q
            if (r0 != 0) goto Lf
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            r1.f76849q = r0
        Lf:
            java.util.HashSet<java.lang.String> r1 = r1.f76849q
            r1.add(r2)
        L14:
            return
    }

    public final void c(p164hd.InterfaceC5008b.a r3, p422ud.g r4) {
            r2 = this;
            if (r3 != 0) goto L3
            goto L52
        L3:
            java.util.LinkedHashMap<java.lang.Object, ud.g> r0 = r2.f76850r
            if (r0 != 0) goto Le
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            r2.f76850r = r0
        Le:
            java.util.LinkedHashMap<java.lang.Object, ud.g> r2 = r2.f76850r
            java.lang.Object r3 = r3.f59195a
            java.lang.Object r2 = r2.put(r3, r4)
            ud.g r2 = (p422ud.g) r2
            if (r2 == 0) goto L52
            java.lang.Class r2 = r2.getClass()
            java.lang.Class r4 = r4.getClass()
            if (r2 == r4) goto L25
            goto L52
        L25:
            java.lang.Class r2 = r3.getClass()
            java.lang.String r2 = r2.getName()
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Duplicate injectable value with id '"
            r0.<init>(r1)
            java.lang.String r3 = java.lang.String.valueOf(r3)
            r0.append(r3)
            java.lang.String r3 = "' (of type "
            r0.append(r3)
            r0.append(r2)
            java.lang.String r2 = ")"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            r4.<init>(r2)
            throw r4
        L52:
            return
    }

    public final p422ud.x d(java.util.LinkedHashMap r8, java.lang.String r9) {
            r7 = this;
            java.lang.Object r0 = r8.get(r9)
            ud.x r0 = (p422ud.x) r0
            if (r0 != 0) goto L1c
            ud.x r1 = new ud.x
            od.r r5 = p303od.r.a(r9)
            od.u r2 = r7.f76834a
            od.a r3 = r7.f76840g
            boolean r4 = r7.f76835b
            r6 = r5
            r1.<init>(r2, r3, r4, r5, r6)
            r8.put(r9, r1)
            return r1
        L1c:
            return r0
    }

    public final void f() {
            r22 = this;
            r0 = r22
            r1 = 1
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
            od.u r3 = r0.f76834a
            boolean r4 = r0.f76835b
            if (r4 != 0) goto L18
            od.n r6 = p303od.n.ALLOW_FINAL_FIELDS_AS_MUTATORS
            boolean r6 = r3.g(r6)
            if (r6 != 0) goto L18
            r6 = r1
            goto L19
        L18:
            r6 = 0
        L19:
            od.n r7 = p303od.n.PROPAGATE_TRANSIENT_MARKER
            boolean r7 = r3.g(r7)
            ud.a r8 = r0.f76838e
            java.util.List r9 = r8.i1()
            java.util.Iterator r9 = r9.iterator()
        L29:
            boolean r10 = r9.hasNext()
            r11 = 0
            ud.F<?> r12 = r0.f76839f
            od.a r13 = r0.f76840g
            if (r10 == 0) goto Lfc
            java.lang.Object r10 = r9.next()
            r15 = r10
            ud.e r15 = (p422ud.C6307e) r15
            java.lang.String r10 = r13.i(r15)
            java.lang.Boolean r14 = java.lang.Boolean.TRUE
            java.lang.Boolean r5 = r13.S(r15)
            boolean r5 = r14.equals(r5)
            if (r5 == 0) goto L5c
            java.util.LinkedList<ud.g> r5 = r0.f76848p
            if (r5 != 0) goto L56
            java.util.LinkedList r5 = new java.util.LinkedList
            r5.<init>()
            r0.f76848p = r5
        L56:
            java.util.LinkedList<ud.g> r5 = r0.f76848p
            r5.add(r15)
            goto L29
        L5c:
            java.lang.Boolean r5 = r13.R(r15)
            boolean r5 = r14.equals(r5)
            if (r5 == 0) goto L77
            java.util.LinkedList<ud.g> r5 = r0.f76847o
            if (r5 != 0) goto L71
            java.util.LinkedList r5 = new java.util.LinkedList
            r5.<init>()
            r0.f76847o = r5
        L71:
            java.util.LinkedList<ud.g> r5 = r0.f76847o
            r5.add(r15)
            goto L29
        L77:
            if (r10 != 0) goto L7f
            java.lang.reflect.Field r5 = r15.f76761d
            java.lang.String r10 = r5.getName()
        L7f:
            if (r4 == 0) goto L86
            od.r r5 = r13.o(r15)
            goto L8a
        L86:
            od.r r5 = r13.n(r15)
        L8a:
            if (r5 == 0) goto L8e
            r14 = r1
            goto L8f
        L8e:
            r14 = 0
        L8f:
            if (r14 == 0) goto La0
            boolean r16 = r5.c()
            if (r16 == 0) goto La0
            od.r r5 = p303od.r.b(r10, r11)
            r18 = 0
        L9d:
            r17 = r5
            goto La3
        La0:
            r18 = r14
            goto L9d
        La3:
            if (r17 == 0) goto La7
            r5 = r1
            goto La8
        La7:
            r5 = 0
        La8:
            if (r5 != 0) goto Lb7
            ud.F$a r12 = (ud.F.a) r12
            r12.getClass()
            java.lang.reflect.Field r5 = r15.f76761d
            hd.e$b r11 = r12.f76733e
            boolean r5 = r11.a(r5)
        Lb7:
            boolean r11 = r13.V(r15)
            java.lang.reflect.Field r12 = r15.f76761d
            int r12 = r12.getModifiers()
            boolean r12 = java.lang.reflect.Modifier.isTransient(r12)
            if (r12 == 0) goto Ld3
            if (r14 != 0) goto Ld3
            if (r7 == 0) goto Ld0
            r20 = r1
        Lcd:
            r19 = 0
            goto Ld7
        Ld0:
            r20 = r11
            goto Lcd
        Ld3:
            r19 = r5
            r20 = r11
        Ld7:
            if (r6 == 0) goto Leb
            if (r17 != 0) goto Leb
            if (r20 != 0) goto Leb
            java.lang.reflect.Field r5 = r15.f76761d
            int r5 = r5.getModifiers()
            boolean r5 = java.lang.reflect.Modifier.isFinal(r5)
            if (r5 == 0) goto Leb
            goto L29
        Leb:
            ud.x r5 = r0.d(r2, r10)
            ud.x$e r14 = new ud.x$e
            ud.x$e<ud.e> r10 = r5.f76857g
            r16 = r10
            r14.<init>(r15, r16, r17, r18, r19, r20)
            r5.f76857g = r14
            goto L29
        Lfc:
            ud.j r5 = r8.j1()
            java.util.Iterator r5 = r5.iterator()
        L104:
            boolean r6 = r5.hasNext()
            r7 = 2
            if (r6 == 0) goto L2cb
            java.lang.Object r6 = r5.next()
            r15 = r6
            ud.h r15 = (p422ud.h) r15
            java.lang.Class[] r6 = r15.r1()
            int r6 = r6.length
            java.lang.reflect.Method r9 = r15.f76772e
            boolean r10 = r0.f76836c
            if (r6 != 0) goto L1f0
            java.lang.Class r6 = r9.getReturnType()
            java.lang.Class r7 = java.lang.Void.TYPE
            if (r6 == r7) goto L1ec
            java.lang.Class<java.lang.Void> r7 = java.lang.Void.class
            if (r6 == r7) goto L1ec
            java.lang.Boolean r6 = java.lang.Boolean.TRUE
            java.lang.Boolean r7 = r13.P(r15)
            boolean r7 = r6.equals(r7)
            if (r7 == 0) goto L147
            java.util.LinkedList<ud.g> r6 = r0.f76845m
            if (r6 != 0) goto L140
            java.util.LinkedList r6 = new java.util.LinkedList
            r6.<init>()
            r0.f76845m = r6
        L140:
            java.util.LinkedList<ud.g> r6 = r0.f76845m
            r6.add(r15)
            goto L1ec
        L147:
            java.lang.Boolean r7 = r13.S(r15)
            boolean r6 = r6.equals(r7)
            if (r6 == 0) goto L163
            java.util.LinkedList<ud.g> r6 = r0.f76848p
            if (r6 != 0) goto L15c
            java.util.LinkedList r6 = new java.util.LinkedList
            r6.<init>()
            r0.f76848p = r6
        L15c:
            java.util.LinkedList<ud.g> r6 = r0.f76848p
            r6.add(r15)
            goto L1ec
        L163:
            od.r r6 = r13.o(r15)
            if (r6 == 0) goto L16b
            r7 = r1
            goto L16c
        L16b:
            r7 = 0
        L16c:
            if (r7 != 0) goto L1a9
            java.lang.String r14 = r13.i(r15)
            if (r14 != 0) goto L17c
            java.lang.String r14 = r9.getName()
            java.lang.String r14 = Bd.e.d(r15, r14, r10)
        L17c:
            if (r14 != 0) goto L19c
            java.lang.String r14 = r9.getName()
            java.lang.String r14 = Bd.e.c(r15, r14, r10)
            if (r14 != 0) goto L189
            goto L1ec
        L189:
            r10 = r12
            ud.F$a r10 = (ud.F.a) r10
            r10.getClass()
            hd.e$b r10 = r10.f76730b
            boolean r9 = r10.a(r9)
        L195:
            r17 = r6
            r18 = r7
            r19 = r9
            goto L1d9
        L19c:
            r10 = r12
            ud.F$a r10 = (ud.F.a) r10
            r10.getClass()
            hd.e$b r10 = r10.f76729a
            boolean r9 = r10.a(r9)
            goto L195
        L1a9:
            java.lang.String r14 = r13.i(r15)
            if (r14 != 0) goto L1c1
            java.lang.String r14 = r9.getName()
            java.lang.String r16 = Bd.e.c(r15, r14, r10)
            if (r16 != 0) goto L1bf
            java.lang.String r10 = Bd.e.d(r15, r14, r10)
            r14 = r10
            goto L1c1
        L1bf:
            r14 = r16
        L1c1:
            if (r14 != 0) goto L1c8
            java.lang.String r9 = r9.getName()
            r14 = r9
        L1c8:
            boolean r9 = r6.c()
            if (r9 == 0) goto L1d3
            od.r r6 = p303od.r.b(r14, r11)
            r7 = 0
        L1d3:
            r19 = r1
            r17 = r6
            r18 = r7
        L1d9:
            boolean r20 = r13.V(r15)
            ud.x r6 = r0.d(r2, r14)
            ud.x$e r14 = new ud.x$e
            ud.x$e<ud.h> r7 = r6.f76859j
            r16 = r7
            r14.<init>(r15, r16, r17, r18, r19, r20)
            r6.f76859j = r14
        L1ec:
            r21 = r1
            goto L2c7
        L1f0:
            if (r6 != r1) goto L2a5
            if (r13 != 0) goto L1f6
            r6 = r11
            goto L1fa
        L1f6:
            od.r r6 = r13.n(r15)
        L1fa:
            if (r6 == 0) goto L1fe
            r7 = r1
            goto L1ff
        L1fe:
            r7 = 0
        L1ff:
            java.lang.String r14 = r0.f76842i
            if (r7 != 0) goto L24b
            if (r13 != 0) goto L208
            r16 = r11
            goto L20c
        L208:
            java.lang.String r16 = r13.i(r15)
        L20c:
            r21 = r1
            if (r16 != 0) goto L232
            java.lang.String r1 = r9.getName()
            boolean r16 = r1.startsWith(r14)
            if (r16 == 0) goto L230
            if (r10 == 0) goto L227
            int r10 = r14.length()
            java.lang.String r1 = Bd.e.e(r10, r1)
        L224:
            r16 = r1
            goto L232
        L227:
            int r10 = r14.length()
            java.lang.String r1 = Bd.e.b(r10, r1)
            goto L224
        L230:
            r16 = r11
        L232:
            if (r16 != 0) goto L236
            goto L2c7
        L236:
            r1 = r12
            ud.F$a r1 = (ud.F.a) r1
            r1.getClass()
            hd.e$b r1 = r1.f76731c
            boolean r1 = r1.a(r9)
            r19 = r1
            r1 = r16
        L246:
            r17 = r6
            r18 = r7
            goto L28a
        L24b:
            r21 = r1
            if (r13 != 0) goto L251
            r1 = r11
            goto L255
        L251:
            java.lang.String r1 = r13.i(r15)
        L255:
            if (r1 != 0) goto L276
            java.lang.String r1 = r9.getName()
            boolean r16 = r1.startsWith(r14)
            if (r16 == 0) goto L275
            if (r10 == 0) goto L26c
            int r10 = r14.length()
            java.lang.String r1 = Bd.e.e(r10, r1)
            goto L276
        L26c:
            int r10 = r14.length()
            java.lang.String r1 = Bd.e.b(r10, r1)
            goto L276
        L275:
            r1 = r11
        L276:
            if (r1 != 0) goto L27c
            java.lang.String r1 = r9.getName()
        L27c:
            boolean r9 = r6.c()
            if (r9 == 0) goto L287
            od.r r6 = p303od.r.b(r1, r11)
            r7 = 0
        L287:
            r19 = r21
            goto L246
        L28a:
            if (r13 != 0) goto L28f
            r20 = 0
            goto L295
        L28f:
            boolean r6 = r13.V(r15)
            r20 = r6
        L295:
            ud.x r1 = r0.d(r2, r1)
            ud.x$e r14 = new ud.x$e
            ud.x$e<ud.h> r6 = r1.f76860k
            r16 = r6
            r14.<init>(r15, r16, r17, r18, r19, r20)
            r1.f76860k = r14
            goto L2c7
        L2a5:
            r21 = r1
            if (r6 != r7) goto L2c7
            if (r13 == 0) goto L2c7
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            java.lang.Boolean r6 = r13.R(r15)
            boolean r1 = r1.equals(r6)
            if (r1 == 0) goto L2c7
            java.util.LinkedList<ud.h> r1 = r0.f76846n
            if (r1 != 0) goto L2c2
            java.util.LinkedList r1 = new java.util.LinkedList
            r1.<init>()
            r0.f76846n = r1
        L2c2:
            java.util.LinkedList<ud.h> r1 = r0.f76846n
            r1.add(r15)
        L2c7:
            r1 = r21
            goto L104
        L2cb:
            r21 = r1
            java.lang.Boolean r1 = r8.f76735H
            if (r1 != 0) goto L2f7
            java.lang.annotation.Annotation[] r1 = Bd.g.f1245a
            java.lang.Class<?> r1 = r8.f76737c
            int r5 = r1.getModifiers()
            boolean r5 = java.lang.reflect.Modifier.isStatic(r5)
            if (r5 != 0) goto L2f0
            boolean r5 = Bd.g.n(r1)
            if (r5 == 0) goto L2e7
            r1 = r11
            goto L2eb
        L2e7:
            java.lang.Class r1 = r1.getEnclosingClass()
        L2eb:
            if (r1 == 0) goto L2f0
            r1 = r21
            goto L2f1
        L2f0:
            r1 = 0
        L2f1:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r8.f76735H = r1
        L2f7:
            boolean r1 = r1.booleanValue()
            if (r1 != 0) goto L36a
            boolean r1 = r0.f76841h
            if (r1 != 0) goto L302
            goto L36a
        L302:
            ud.a$a r1 = r8.h1()
            java.util.List<ud.c> r1 = r1.f76748b
            java.util.Iterator r1 = r1.iterator()
        L30c:
            boolean r5 = r1.hasNext()
            if (r5 == 0) goto L337
            java.lang.Object r5 = r1.next()
            ud.c r5 = (p422ud.C6305c) r5
            java.util.LinkedList<ud.x> r6 = r0.l
            if (r6 != 0) goto L323
            java.util.LinkedList r6 = new java.util.LinkedList
            r6.<init>()
            r0.l = r6
        L323:
            java.lang.reflect.Constructor<?> r6 = r5.f76755e
            java.lang.Class[] r6 = r6.getParameterTypes()
            int r6 = r6.length
            r9 = 0
        L32b:
            if (r9 >= r6) goto L30c
            ud.k r10 = r5.o1(r9)
            r0.a(r2, r10)
            int r9 = r9 + 1
            goto L32b
        L337:
            ud.a$a r1 = r8.h1()
            java.util.List<ud.h> r1 = r1.f76749c
            java.util.Iterator r1 = r1.iterator()
        L341:
            boolean r5 = r1.hasNext()
            if (r5 == 0) goto L36a
            java.lang.Object r5 = r1.next()
            ud.h r5 = (p422ud.h) r5
            java.util.LinkedList<ud.x> r6 = r0.l
            if (r6 != 0) goto L358
            java.util.LinkedList r6 = new java.util.LinkedList
            r6.<init>()
            r0.l = r6
        L358:
            java.lang.Class[] r6 = r5.r1()
            int r6 = r6.length
            r9 = 0
        L35e:
            if (r9 >= r6) goto L341
            ud.k r10 = r5.o1(r9)
            r0.a(r2, r10)
            int r9 = r9 + 1
            goto L35e
        L36a:
            java.util.List r1 = r8.i1()
            java.util.Iterator r1 = r1.iterator()
        L372:
            boolean r5 = r1.hasNext()
            if (r5 == 0) goto L386
            java.lang.Object r5 = r1.next()
            ud.e r5 = (p422ud.C6307e) r5
            hd.b$a r6 = r13.j(r5)
            r0.c(r6, r5)
            goto L372
        L386:
            ud.j r1 = r8.j1()
            java.util.Iterator r1 = r1.iterator()
        L38e:
            boolean r5 = r1.hasNext()
            if (r5 == 0) goto L3b0
            java.lang.Object r5 = r1.next()
            ud.h r5 = (p422ud.h) r5
            java.lang.Class[] r6 = r5.r1()
            int r6 = r6.length
            r9 = r21
            if (r6 == r9) goto L3a6
            r21 = r9
            goto L38e
        L3a6:
            hd.b$a r6 = r13.j(r5)
            r0.c(r6, r5)
            r21 = 1
            goto L38e
        L3b0:
            java.util.Collection r1 = r2.values()
            java.util.Iterator r1 = r1.iterator()
        L3b8:
            boolean r5 = r1.hasNext()
            if (r5 == 0) goto L455
            java.lang.Object r5 = r1.next()
            ud.x r5 = (p422ud.x) r5
            ud.x$e<ud.e> r6 = r5.f76857g
            boolean r6 = p422ud.x.C(r6)
            if (r6 != 0) goto L3e9
            ud.x$e<ud.h> r6 = r5.f76859j
            boolean r6 = p422ud.x.C(r6)
            if (r6 != 0) goto L3e9
            ud.x$e<ud.h> r6 = r5.f76860k
            boolean r6 = p422ud.x.C(r6)
            if (r6 != 0) goto L3e9
            ud.x$e<ud.k> r6 = r5.f76858h
            boolean r6 = p422ud.x.C(r6)
            if (r6 == 0) goto L3e5
            goto L3e9
        L3e5:
            r1.remove()
            goto L3b8
        L3e9:
            ud.x$e<ud.e> r6 = r5.f76857g
            boolean r6 = p422ud.x.B(r6)
            if (r6 != 0) goto L409
            ud.x$e<ud.h> r6 = r5.f76859j
            boolean r6 = p422ud.x.B(r6)
            if (r6 != 0) goto L409
            ud.x$e<ud.h> r6 = r5.f76860k
            boolean r6 = p422ud.x.B(r6)
            if (r6 != 0) goto L409
            ud.x$e<ud.k> r6 = r5.f76858h
            boolean r6 = p422ud.x.B(r6)
            if (r6 == 0) goto L3b8
        L409:
            boolean r6 = r5.x()
            if (r6 != 0) goto L41a
            r1.remove()
            java.lang.String r5 = r5.t()
            r0.b(r5)
            goto L3b8
        L41a:
            ud.x$e<ud.e> r6 = r5.f76857g
            if (r6 != 0) goto L41f
            goto L423
        L41f:
            ud.x$e r6 = r6.d()
        L423:
            r5.f76857g = r6
            ud.x$e<ud.h> r6 = r5.f76859j
            if (r6 != 0) goto L42a
            goto L42e
        L42a:
            ud.x$e r6 = r6.d()
        L42e:
            r5.f76859j = r6
            ud.x$e<ud.h> r6 = r5.f76860k
            if (r6 != 0) goto L435
            goto L439
        L435:
            ud.x$e r6 = r6.d()
        L439:
            r5.f76860k = r6
            ud.x$e<ud.k> r6 = r5.f76858h
            if (r6 != 0) goto L440
            goto L444
        L440:
            ud.x$e r6 = r6.d()
        L444:
            r5.f76858h = r6
            boolean r6 = r5.a()
            if (r6 != 0) goto L3b8
            java.lang.String r5 = r5.t()
            r0.b(r5)
            goto L3b8
        L455:
            od.n r1 = p303od.n.INFER_PROPERTY_MUTATORS
            boolean r1 = r3.g(r1)
            java.util.Collection r5 = r2.values()
            java.util.Iterator r5 = r5.iterator()
        L463:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L557
            java.lang.Object r6 = r5.next()
            ud.x r6 = (p422ud.x) r6
            hd.s$a r9 = hd.s.a.AUTO
            boolean r10 = r6.f76852b
            od.a r12 = r6.f76854d
            if (r12 != 0) goto L47a
        L477:
            r14 = r11
            goto L4f4
        L47a:
            if (r10 == 0) goto L4b9
            ud.x$e<ud.h> r14 = r6.f76859j
            if (r14 == 0) goto L48c
            ud.g r14 = r14.f76866a
            hd.s$a r14 = r12.t(r14)
            if (r14 == 0) goto L48c
            if (r14 == r9) goto L48c
            goto L4f4
        L48c:
            ud.x$e<ud.e> r14 = r6.f76857g
            if (r14 == 0) goto L49b
            ud.g r14 = r14.f76866a
            hd.s$a r14 = r12.t(r14)
            if (r14 == 0) goto L49b
            if (r14 == r9) goto L49b
            goto L4f4
        L49b:
            ud.x$e<ud.k> r14 = r6.f76858h
            if (r14 == 0) goto L4aa
            ud.g r14 = r14.f76866a
            hd.s$a r14 = r12.t(r14)
            if (r14 == 0) goto L4aa
            if (r14 == r9) goto L4aa
            goto L4f4
        L4aa:
            ud.x$e<ud.h> r14 = r6.f76860k
            if (r14 == 0) goto L477
            ud.g r14 = r14.f76866a
            hd.s$a r14 = r12.t(r14)
            if (r14 == 0) goto L477
            if (r14 == r9) goto L477
            goto L4f4
        L4b9:
            ud.x$e<ud.k> r14 = r6.f76858h
            if (r14 == 0) goto L4c8
            ud.g r14 = r14.f76866a
            hd.s$a r14 = r12.t(r14)
            if (r14 == 0) goto L4c8
            if (r14 == r9) goto L4c8
            goto L4f4
        L4c8:
            ud.x$e<ud.h> r14 = r6.f76860k
            if (r14 == 0) goto L4d7
            ud.g r14 = r14.f76866a
            hd.s$a r14 = r12.t(r14)
            if (r14 == 0) goto L4d7
            if (r14 == r9) goto L4d7
            goto L4f4
        L4d7:
            ud.x$e<ud.e> r14 = r6.f76857g
            if (r14 == 0) goto L4e6
            ud.g r14 = r14.f76866a
            hd.s$a r14 = r12.t(r14)
            if (r14 == 0) goto L4e6
            if (r14 == r9) goto L4e6
            goto L4f4
        L4e6:
            ud.x$e<ud.h> r14 = r6.f76859j
            if (r14 == 0) goto L477
            ud.g r14 = r14.f76866a
            hd.s$a r14 = r12.t(r14)
            if (r14 == 0) goto L477
            if (r14 == r9) goto L477
        L4f4:
            if (r14 != 0) goto L4f7
            goto L4f8
        L4f7:
            r9 = r14
        L4f8:
            int[] r12 = ud.x.a.f76862a
            int r14 = r9.ordinal()
            r12 = r12[r14]
            r14 = 1
            if (r12 == r14) goto L542
            if (r12 == r7) goto L54a
            r14 = 3
            if (r12 == r14) goto L53b
            ud.x$e<ud.h> r10 = r6.f76859j
            if (r10 != 0) goto L50d
            goto L511
        L50d:
            ud.x$e r10 = r10.e()
        L511:
            r6.f76859j = r10
            ud.x$e<ud.k> r10 = r6.f76858h
            if (r10 != 0) goto L518
            goto L51c
        L518:
            ud.x$e r10 = r10.e()
        L51c:
            r6.f76858h = r10
            if (r1 == 0) goto L524
            ud.x$e<ud.h> r10 = r6.f76859j
            if (r10 != 0) goto L54a
        L524:
            ud.x$e<ud.e> r10 = r6.f76857g
            if (r10 != 0) goto L529
            goto L52d
        L529:
            ud.x$e r10 = r10.e()
        L52d:
            r6.f76857g = r10
            ud.x$e<ud.h> r10 = r6.f76860k
            if (r10 != 0) goto L534
            goto L538
        L534:
            ud.x$e r10 = r10.e()
        L538:
            r6.f76860k = r10
            goto L54a
        L53b:
            r6.f76859j = r11
            if (r10 == 0) goto L54a
            r6.f76857g = r11
            goto L54a
        L542:
            r6.f76860k = r11
            r6.f76858h = r11
            if (r10 != 0) goto L54a
            r6.f76857g = r11
        L54a:
            hd.s$a r10 = hd.s.a.READ_ONLY
            if (r9 != r10) goto L463
            java.lang.String r6 = r6.t()
            r0.b(r6)
            goto L463
        L557:
            java.util.Set r1 = r2.entrySet()
            java.util.Iterator r1 = r1.iterator()
            r5 = r11
        L560:
            boolean r6 = r1.hasNext()
            if (r6 == 0) goto L5dc
            java.lang.Object r6 = r1.next()
            java.util.Map$Entry r6 = (java.util.Map.Entry) r6
            java.lang.Object r6 = r6.getValue()
            ud.x r6 = (p422ud.x) r6
            ud.x$e<ud.e> r7 = r6.f76857g
            java.util.Set r7 = p422ud.x.F(r7, r11)
            ud.x$e<ud.h> r9 = r6.f76859j
            java.util.Set r7 = p422ud.x.F(r9, r7)
            ud.x$e<ud.h> r9 = r6.f76860k
            java.util.Set r7 = p422ud.x.F(r9, r7)
            ud.x$e<ud.k> r9 = r6.f76858h
            java.util.Set r7 = p422ud.x.F(r9, r7)
            if (r7 != 0) goto L58e
            java.util.Set r7 = java.util.Collections.EMPTY_SET
        L58e:
            boolean r9 = r7.isEmpty()
            if (r9 == 0) goto L595
            goto L560
        L595:
            r1.remove()
            if (r5 != 0) goto L59f
            java.util.LinkedList r5 = new java.util.LinkedList
            r5.<init>()
        L59f:
            int r9 = r7.size()
            r14 = 1
            if (r9 != r14) goto L5b9
            java.util.Iterator r7 = r7.iterator()
            java.lang.Object r7 = r7.next()
            od.r r7 = (p303od.r) r7
            ud.x r9 = new ud.x
            r9.<init>(r6, r7)
            r5.add(r9)
            goto L560
        L5b9:
            java.util.HashMap r9 = new java.util.HashMap
            r9.<init>()
            ud.x$e<ud.e> r10 = r6.f76857g
            java.util.Set r7 = (java.util.Set) r7
            r6.E(r7, r9, r10)
            ud.x$e<ud.h> r10 = r6.f76859j
            r6.E(r7, r9, r10)
            ud.x$e<ud.h> r10 = r6.f76860k
            r6.E(r7, r9, r10)
            ud.x$e<ud.k> r10 = r6.f76858h
            r6.E(r7, r9, r10)
            java.util.Collection r6 = r9.values()
            r5.addAll(r6)
            goto L560
        L5dc:
            if (r5 == 0) goto L60e
            java.util.Iterator r1 = r5.iterator()
        L5e2:
            boolean r5 = r1.hasNext()
            if (r5 == 0) goto L60e
            java.lang.Object r5 = r1.next()
            ud.x r5 = (p422ud.x) r5
            java.lang.String r6 = r5.t()
            java.lang.Object r7 = r2.get(r6)
            ud.x r7 = (p422ud.x) r7
            if (r7 != 0) goto L5fe
            r2.put(r6, r5)
            goto L601
        L5fe:
            r7.J(r5)
        L601:
            java.util.LinkedList<ud.x> r7 = r0.l
            e(r5, r7)
            java.util.HashSet<java.lang.String> r5 = r0.f76849q
            if (r5 == 0) goto L5e2
            r5.remove(r6)
            goto L5e2
        L60e:
            java.util.Collection r1 = r2.values()
            java.util.Iterator r1 = r1.iterator()
        L616:
            boolean r5 = r1.hasNext()
            if (r5 == 0) goto L6a9
            java.lang.Object r5 = r1.next()
            ud.x r5 = (p422ud.x) r5
            if (r4 == 0) goto L65b
            ud.x$e<ud.h> r6 = r5.f76859j
            if (r6 == 0) goto L640
            ud.x$e<ud.e> r7 = r5.f76857g
            ud.x$e<ud.k> r9 = r5.f76858h
            ud.x$e<ud.h> r10 = r5.f76860k
            ud.x$e[] r6 = new ud.x.e[]{r6, r7, r9, r10}
            r7 = 0
            L4.h r6 = p422ud.x.I(r7, r6)
            ud.x$e<ud.h> r9 = r5.f76859j
            ud.x$e r6 = p422ud.x.D(r9, r6)
            r5.f76859j = r6
            goto L616
        L640:
            r7 = 0
            ud.x$e<ud.e> r6 = r5.f76857g
            if (r6 == 0) goto L616
            ud.x$e<ud.k> r9 = r5.f76858h
            ud.x$e<ud.h> r10 = r5.f76860k
            ud.x$e[] r6 = new ud.x.e[]{r6, r9, r10}
            L4.h r6 = p422ud.x.I(r7, r6)
            ud.x$e<ud.e> r7 = r5.f76857g
            ud.x$e r6 = p422ud.x.D(r7, r6)
            r5.f76857g = r6
            r7 = 0
            goto L616
        L65b:
            ud.x$e<ud.k> r6 = r5.f76858h
            if (r6 == 0) goto L677
            ud.x$e<ud.h> r7 = r5.f76860k
            ud.x$e<ud.e> r9 = r5.f76857g
            ud.x$e<ud.h> r10 = r5.f76859j
            ud.x$e[] r6 = new ud.x.e[]{r6, r7, r9, r10}
            r7 = 0
            L4.h r6 = p422ud.x.I(r7, r6)
            ud.x$e<ud.k> r9 = r5.f76858h
            ud.x$e r6 = p422ud.x.D(r9, r6)
            r5.f76858h = r6
            goto L616
        L677:
            r7 = 0
            ud.x$e<ud.h> r6 = r5.f76860k
            if (r6 == 0) goto L691
            ud.x$e<ud.e> r9 = r5.f76857g
            ud.x$e<ud.h> r10 = r5.f76859j
            ud.x$e[] r6 = new ud.x.e[]{r6, r9, r10}
            L4.h r6 = p422ud.x.I(r7, r6)
            ud.x$e<ud.h> r9 = r5.f76860k
            ud.x$e r6 = p422ud.x.D(r9, r6)
            r5.f76860k = r6
            goto L616
        L691:
            ud.x$e<ud.e> r6 = r5.f76857g
            if (r6 == 0) goto L616
            ud.x$e<ud.h> r9 = r5.f76859j
            ud.x$e[] r6 = new ud.x.e[]{r6, r9}
            L4.h r6 = p422ud.x.I(r7, r6)
            ud.x$e<ud.e> r9 = r5.f76857g
            ud.x$e r6 = p422ud.x.D(r9, r6)
            r5.f76857g = r6
            goto L616
        L6a9:
            r7 = 0
            java.lang.Object r1 = r13.p(r8)
            if (r1 != 0) goto L6b7
            qd.a r1 = r3.f74283b
            r1.getClass()
        L6b5:
            r1 = r11
            goto L6da
        L6b7:
            boolean r5 = r1 instanceof p303od.s
            if (r5 == 0) goto L6be
            od.s r1 = (p303od.s) r1
            goto L6da
        L6be:
            java.lang.Class r1 = (java.lang.Class) r1
            java.lang.Class<od.s> r5 = p303od.s.class
            if (r1 != r5) goto L6c5
            goto L6b5
        L6c5:
            boolean r5 = r5.isAssignableFrom(r1)
            if (r5 == 0) goto L90b
            r3.e()
            od.n r5 = p303od.n.CAN_OVERRIDE_ACCESS_MODIFIERS
            boolean r5 = r3.g(r5)
            java.lang.Object r1 = Bd.g.e(r1, r5)
            od.s r1 = (p303od.s) r1
        L6da:
            if (r1 == 0) goto L7bd
            java.util.Collection r5 = r2.values()
            int r6 = r2.size()
            ud.x[] r6 = new p422ud.x[r6]
            java.lang.Object[] r5 = r5.toArray(r6)
            ud.x[] r5 = (p422ud.x[]) r5
            r2.clear()
            int r6 = r5.length
            r9 = r7
        L6f1:
            if (r9 >= r6) goto L7bd
            r10 = r5[r9]
            od.r r12 = r10.f76855e
            ud.x$e<ud.e> r14 = r10.f76857g
            boolean r14 = p422ud.x.z(r14)
            if (r14 != 0) goto L717
            ud.x$e<ud.h> r14 = r10.f76859j
            boolean r14 = p422ud.x.z(r14)
            if (r14 != 0) goto L717
            ud.x$e<ud.h> r14 = r10.f76860k
            boolean r14 = p422ud.x.z(r14)
            if (r14 != 0) goto L717
            ud.x$e<ud.k> r14 = r10.f76858h
            boolean r14 = p422ud.x.z(r14)
            if (r14 == 0) goto L71f
        L717:
            od.n r14 = p303od.n.ALLOW_EXPLICIT_PROPERTY_RENAMING
            boolean r14 = r3.g(r14)
            if (r14 == 0) goto L775
        L71f:
            if (r4 == 0) goto L73d
            ud.x$e<ud.h> r14 = r10.f76859j
            if (r14 == 0) goto L72f
            r10.r()
            java.lang.String r14 = r12.f67400a
            java.lang.String r14 = r1.c(r14)
            goto L776
        L72f:
            ud.x$e<ud.e> r14 = r10.f76857g
            if (r14 == 0) goto L775
            r10.q()
            java.lang.String r14 = r12.f67400a
            java.lang.String r14 = r1.b(r14)
            goto L776
        L73d:
            ud.x$e<ud.h> r14 = r10.f76860k
            if (r14 == 0) goto L74b
            r10.v()
            java.lang.String r14 = r12.f67400a
            java.lang.String r14 = r1.d(r14)
            goto L776
        L74b:
            ud.x$e<ud.k> r14 = r10.f76858h
            if (r14 == 0) goto L759
            r10.p()
            java.lang.String r14 = r12.f67400a
            java.lang.String r14 = r1.a(r14)
            goto L776
        L759:
            ud.x$e<ud.e> r14 = r10.f76857g
            if (r14 == 0) goto L767
            r10.q()
            java.lang.String r14 = r12.f67400a
            java.lang.String r14 = r1.b(r14)
            goto L776
        L767:
            ud.x$e<ud.h> r14 = r10.f76859j
            if (r14 == 0) goto L775
            r10.r()
            java.lang.String r14 = r12.f67400a
            java.lang.String r14 = r1.c(r14)
            goto L776
        L775:
            r14 = r11
        L776:
            if (r14 == 0) goto L7a0
            java.lang.String r15 = r12.f67400a
            boolean r15 = r15.equals(r14)
            if (r15 != 0) goto L7a0
            od.r r12 = r10.f76855e
            r12.getClass()
            java.lang.String r15 = r12.f67400a
            boolean r15 = r14.equals(r15)
            if (r15 == 0) goto L78f
            r15 = r12
            goto L796
        L78f:
            od.r r15 = new od.r
            java.lang.String r7 = r12.f67401b
            r15.<init>(r14, r7)
        L796:
            if (r15 != r12) goto L799
            goto L7a2
        L799:
            ud.x r7 = new ud.x
            r7.<init>(r10, r15)
            r10 = r7
            goto L7a2
        L7a0:
            java.lang.String r14 = r12.f67400a
        L7a2:
            java.lang.Object r7 = r2.get(r14)
            ud.x r7 = (p422ud.x) r7
            if (r7 != 0) goto L7ae
            r2.put(r14, r10)
            goto L7b1
        L7ae:
            r7.J(r10)
        L7b1:
            java.util.LinkedList<ud.x> r7 = r0.l
            e(r10, r7)
            r21 = 1
            int r9 = r9 + 1
            r7 = 0
            goto L6f1
        L7bd:
            java.util.Collection r1 = r2.values()
            java.util.Iterator r1 = r1.iterator()
        L7c5:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L7fe
            java.lang.Object r4 = r1.next()
            ud.x r4 = (p422ud.x) r4
            ud.x$e<ud.e> r5 = r4.f76857g
            if (r5 != 0) goto L7d6
            goto L7da
        L7d6:
            ud.x$e r5 = r5.b()
        L7da:
            r4.f76857g = r5
            ud.x$e<ud.h> r5 = r4.f76859j
            if (r5 != 0) goto L7e1
            goto L7e5
        L7e1:
            ud.x$e r5 = r5.b()
        L7e5:
            r4.f76859j = r5
            ud.x$e<ud.h> r5 = r4.f76860k
            if (r5 != 0) goto L7ec
            goto L7f0
        L7ec:
            ud.x$e r5 = r5.b()
        L7f0:
            r4.f76860k = r5
            ud.x$e<ud.k> r5 = r4.f76858h
            if (r5 != 0) goto L7f7
            goto L7fb
        L7f7:
            ud.x$e r5 = r5.b()
        L7fb:
            r4.f76858h = r5
            goto L7c5
        L7fe:
            od.n r1 = p303od.n.USE_WRAPPER_NAME_AS_PROPERTY_NAME
            boolean r1 = r3.g(r1)
            if (r1 == 0) goto L824
            java.util.Set r1 = r2.entrySet()
            java.util.Iterator r1 = r1.iterator()
        L80e:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L824
            java.lang.Object r4 = r1.next()
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            java.lang.Object r4 = r4.getValue()
            ud.x r4 = (p422ud.x) r4
            r4.L()
            goto L80e
        L824:
            java.lang.Boolean r1 = r13.G(r8)
            if (r1 != 0) goto L831
            od.n r1 = p303od.n.SORT_PROPERTIES_ALPHABETICALLY
            boolean r1 = r3.g(r1)
            goto L835
        L831:
            boolean r1 = r1.booleanValue()
        L835:
            java.lang.String[] r3 = r13.F(r8)
            if (r1 != 0) goto L843
            java.util.LinkedList<ud.x> r4 = r0.l
            if (r4 != 0) goto L843
            if (r3 != 0) goto L843
            goto L905
        L843:
            int r4 = r2.size()
            if (r1 == 0) goto L84f
            java.util.TreeMap r5 = new java.util.TreeMap
            r5.<init>()
            goto L856
        L84f:
            java.util.LinkedHashMap r5 = new java.util.LinkedHashMap
            int r6 = r4 + r4
            r5.<init>(r6)
        L856:
            java.util.Collection r6 = r2.values()
            java.util.Iterator r6 = r6.iterator()
        L85e:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L872
            java.lang.Object r7 = r6.next()
            ud.x r7 = (p422ud.x) r7
            java.lang.String r8 = r7.t()
            r5.put(r8, r7)
            goto L85e
        L872:
            java.util.LinkedHashMap r6 = new java.util.LinkedHashMap
            int r4 = r4 + r4
            r6.<init>(r4)
            if (r3 == 0) goto L8b5
            int r4 = r3.length
            r7 = 0
        L87c:
            if (r7 >= r4) goto L8b5
            r8 = r3[r7]
            java.lang.Object r9 = r5.get(r8)
            ud.x r9 = (p422ud.x) r9
            if (r9 != 0) goto L8ab
            java.util.Collection r10 = r2.values()
            java.util.Iterator r10 = r10.iterator()
        L890:
            boolean r11 = r10.hasNext()
            if (r11 == 0) goto L8ab
            java.lang.Object r11 = r10.next()
            ud.x r11 = (p422ud.x) r11
            od.r r12 = r11.f76856f
            java.lang.String r12 = r12.f67400a
            boolean r12 = r8.equals(r12)
            if (r12 == 0) goto L890
            java.lang.String r8 = r11.t()
            r9 = r11
        L8ab:
            if (r9 == 0) goto L8b0
            r6.put(r8, r9)
        L8b0:
            r21 = 1
            int r7 = r7 + 1
            goto L87c
        L8b5:
            java.util.LinkedList<ud.x> r3 = r0.l
            if (r3 == 0) goto L8fc
            if (r1 == 0) goto L8de
            java.util.TreeMap r1 = new java.util.TreeMap
            r1.<init>()
            java.util.LinkedList<ud.x> r3 = r0.l
            java.util.Iterator r3 = r3.iterator()
        L8c6:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L8da
            java.lang.Object r4 = r3.next()
            ud.x r4 = (p422ud.x) r4
            java.lang.String r7 = r4.t()
            r1.put(r7, r4)
            goto L8c6
        L8da:
            java.util.Collection r3 = r1.values()
        L8de:
            java.util.Iterator r1 = r3.iterator()
        L8e2:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L8fc
            java.lang.Object r3 = r1.next()
            ud.x r3 = (p422ud.x) r3
            java.lang.String r4 = r3.t()
            boolean r7 = r5.containsKey(r4)
            if (r7 == 0) goto L8e2
            r6.put(r4, r3)
            goto L8e2
        L8fc:
            r6.putAll(r5)
            r2.clear()
            r2.putAll(r6)
        L905:
            r0.f76844k = r2
            r14 = 1
            r0.f76843j = r14
            return
        L90b:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "AnnotationIntrospector returned Class "
            r2.<init>(r3)
            java.lang.String r1 = r1.getName()
            r2.append(r1)
            java.lang.String r1 = "; expected Class<PropertyNamingStrategy>"
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            r0.<init>(r1)
            throw r0
    }

    public final void g(java.lang.String r3, java.lang.Object... r4) {
            r2 = this;
            int r0 = r4.length
            if (r0 <= 0) goto L7
            java.lang.String r3 = java.lang.String.format(r3, r4)
        L7:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Problem with definition of "
            r0.<init>(r1)
            ud.a r2 = r2.f76838e
            r0.append(r2)
            java.lang.String r2 = ": "
            r0.append(r2)
            r0.append(r3)
            java.lang.String r2 = r0.toString()
            r4.<init>(r2)
            throw r4
    }
}
