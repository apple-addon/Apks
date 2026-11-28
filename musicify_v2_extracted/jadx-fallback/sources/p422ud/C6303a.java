package p422ud;

/* JADX INFO: renamed from: ud.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6303a extends p082de.AbstractC4927f implements p422ud.D {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public static final p422ud.C6303a.C0838a f76734L = null;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public transient java.lang.Boolean f76735H;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p303od.g f76736b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.Class<?> f76737c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Ad.m f76738d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.util.List<p303od.g> f76739e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p303od.a f76740f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Ad.n f76741g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p342qd.f f76742h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final java.lang.Class<?> f76743j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Bd.a f76744k;
    public p422ud.C6303a.C0838a l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public p422ud.j f76745x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public java.util.List<p422ud.C6307e> f76746y;

    /* JADX INFO: renamed from: ud.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0838a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p422ud.C6305c f76747a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.util.List<p422ud.C6305c> f76748b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.util.List<p422ud.h> f76749c;

        public C0838a(p422ud.C6305c r1, java.util.List<p422ud.C6305c> r2, java.util.List<p422ud.h> r3) {
                r0 = this;
                r0.<init>()
                r0.f76747a = r1
                r0.f76748b = r2
                r0.f76749c = r3
                return
        }
    }

    static {
            ud.a$a r0 = new ud.a$a
            r1 = 0
            java.util.List r2 = java.util.Collections.EMPTY_LIST
            r0.<init>(r1, r2, r2)
            p422ud.C6303a.f76734L = r0
            return
    }

    public C6303a(java.lang.Class<?> r3) {
            r2 = this;
            r0 = 0
            r1 = 27
            r2.<init>(r0, r1)
            r0 = 0
            r2.f76736b = r0
            r2.f76737c = r3
            java.util.List r3 = java.util.Collections.EMPTY_LIST
            r2.f76739e = r3
            r2.f76743j = r0
            ud.m$c r3 = p422ud.m.f76787a
            r2.f76744k = r3
            Ad.m r3 = Ad.m.f439g
            r2.f76738d = r3
            r2.f76740f = r0
            r2.f76742h = r0
            r2.f76741g = r0
            return
    }

    public C6303a(p303od.g r3, java.lang.Class r4, java.util.List r5, java.lang.Class r6, Bd.a r7, Ad.m r8, p303od.a r9, p342qd.f r10, Ad.n r11) {
            r2 = this;
            r0 = 0
            r1 = 27
            r2.<init>(r0, r1)
            r2.f76736b = r3
            r2.f76737c = r4
            r2.f76739e = r5
            r2.f76743j = r6
            r2.f76744k = r7
            r2.f76738d = r8
            r2.f76740f = r9
            r2.f76742h = r10
            r2.f76741g = r11
            return
    }

    @Override // p422ud.D
    public final p303od.g J(java.lang.reflect.Type r3) {
            r2 = this;
            r0 = 0
            Ad.n r1 = r2.f76741g
            Ad.m r2 = r2.f76738d
            od.g r2 = r1.b(r0, r3, r2)
            return r2
    }

    @Override // p082de.AbstractC4927f
    public final <A extends java.lang.annotation.Annotation> A P0(java.lang.Class<A> r1) {
            r0 = this;
            Bd.a r0 = r0.f76744k
            java.lang.annotation.Annotation r0 = r0.a(r1)
            return r0
    }

    @Override // p082de.AbstractC4927f
    public final java.lang.Class<?> T0() {
            r0 = this;
            java.lang.Class<?> r0 = r0.f76737c
            return r0
    }

    @Override // p082de.AbstractC4927f
    public final p303od.g V0() {
            r0 = this;
            od.g r0 = r0.f76736b
            return r0
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r4 != r3) goto L4
            return r0
        L4:
            java.lang.Class<ud.a> r1 = p422ud.C6303a.class
            boolean r1 = Bd.g.k(r1, r4)
            r2 = 0
            if (r1 != 0) goto Le
            return r2
        Le:
            ud.a r4 = (p422ud.C6303a) r4
            java.lang.Class<?> r4 = r4.f76737c
            java.lang.Class<?> r3 = r3.f76737c
            if (r4 != r3) goto L17
            return r0
        L17:
            return r2
    }

    @Override // p082de.AbstractC4927f
    public final java.lang.String getName() {
            r0 = this;
            java.lang.Class<?> r0 = r0.f76737c
            java.lang.String r0 = r0.getName()
            return r0
    }

    public final p422ud.C6303a.C0838a h1() {
            r19 = this;
            r0 = r19
            ud.a$a r1 = r0.l
            if (r1 != 0) goto L20c
            od.g r1 = r0.f76736b
            if (r1 != 0) goto Le
            ud.a$a r1 = p422ud.C6303a.f76734L
            goto L20a
        Le:
            ud.d r2 = new ud.d
            od.a r3 = r0.f76740f
            r2.<init>(r3, r0)
            java.lang.Class<?> r1 = r1.f67370b
            boolean r3 = r1.isEnum()
            r5 = 0
            if (r3 != 0) goto L51
            Bd.g$a[] r3 = Bd.g.i(r1)
            int r6 = r3.length
            r8 = r5
            r9 = r8
            r7 = 0
        L26:
            if (r7 >= r6) goto L53
            r10 = r3[r7]
            java.lang.reflect.Constructor<?> r11 = r10.f1248a
            boolean r11 = r11.isSynthetic()
            if (r11 == 0) goto L33
            goto L4e
        L33:
            int r11 = r10.f1250c
            if (r11 >= 0) goto L40
            java.lang.reflect.Constructor<?> r11 = r10.f1248a
            java.lang.Class[] r11 = r11.getParameterTypes()
            int r11 = r11.length
            r10.f1250c = r11
        L40:
            if (r11 != 0) goto L44
            r8 = r10
            goto L4e
        L44:
            if (r9 != 0) goto L4b
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
        L4b:
            r9.add(r10)
        L4e:
            int r7 = r7 + 1
            goto L26
        L51:
            r8 = r5
            r9 = r8
        L53:
            java.lang.Class<?> r3 = r0.f76743j
            if (r9 != 0) goto L61
            java.util.List r6 = java.util.Collections.EMPTY_LIST
            if (r8 != 0) goto L5f
            r17 = r1
            goto L115
        L5f:
            r7 = 0
            goto L78
        L61:
            int r6 = r9.size()
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>(r6)
            r10 = 0
        L6b:
            if (r10 >= r6) goto L73
            r7.add(r5)
            int r10 = r10 + 1
            goto L6b
        L73:
            r18 = r7
            r7 = r6
            r6 = r18
        L78:
            if (r3 == 0) goto Lee
            Bd.g$a[] r10 = Bd.g.i(r3)
            int r11 = r10.length
            r13 = r5
            r12 = 0
        L81:
            if (r12 >= r11) goto Lee
            r14 = r10[r12]
            int r15 = r14.f1250c
            java.lang.reflect.Constructor<?> r4 = r14.f1248a
            if (r15 >= 0) goto L92
            java.lang.Class[] r15 = r4.getParameterTypes()
            int r15 = r15.length
            r14.f1250c = r15
        L92:
            if (r15 != 0) goto La3
            if (r8 == 0) goto La0
            ud.c r4 = r2.g(r8, r14)
            r2.f76760e = r4
            r17 = r1
            r8 = r5
            goto Le8
        La0:
            r17 = r1
            goto Le8
        La3:
            if (r9 == 0) goto La0
            if (r13 != 0) goto Lc5
            ud.t[] r13 = new p422ud.t[r7]
            r15 = 0
        Laa:
            if (r15 >= r7) goto Lc5
            ud.t r5 = new ud.t
            java.lang.Object r16 = r9.get(r15)
            r17 = r1
            r1 = r16
            Bd.g$a r1 = (Bd.g.a) r1
            java.lang.reflect.Constructor<?> r1 = r1.f1248a
            r5.<init>(r1)
            r13[r15] = r5
            int r15 = r15 + 1
            r1 = r17
            r5 = 0
            goto Laa
        Lc5:
            r17 = r1
            ud.t r1 = new ud.t
            r1.<init>(r4)
            r4 = 0
        Lcd:
            if (r4 >= r7) goto Le8
            r5 = r13[r4]
            boolean r5 = r1.equals(r5)
            if (r5 == 0) goto Le5
            java.lang.Object r1 = r9.get(r4)
            Bd.g$a r1 = (Bd.g.a) r1
            ud.c r1 = r2.i(r1, r14)
            r6.set(r4, r1)
            goto Le8
        Le5:
            int r4 = r4 + 1
            goto Lcd
        Le8:
            int r12 = r12 + 1
            r1 = r17
            r5 = 0
            goto L81
        Lee:
            r17 = r1
            r1 = 0
            if (r8 == 0) goto Lf9
            ud.c r4 = r2.g(r8, r1)
            r2.f76760e = r4
        Lf9:
            r4 = 0
        Lfa:
            if (r4 >= r7) goto L115
            java.lang.Object r5 = r6.get(r4)
            ud.c r5 = (p422ud.C6305c) r5
            if (r5 != 0) goto L111
            java.lang.Object r5 = r9.get(r4)
            Bd.g$a r5 = (Bd.g.a) r5
            ud.c r5 = r2.i(r5, r1)
            r6.set(r4, r5)
        L111:
            int r4 = r4 + 1
            r1 = 0
            goto Lfa
        L115:
            java.lang.reflect.Method[] r1 = Bd.g.h(r17)
            int r4 = r1.length
            r5 = 0
            r7 = 0
        L11c:
            if (r7 >= r4) goto L138
            r8 = r1[r7]
            int r9 = r8.getModifiers()
            boolean r9 = java.lang.reflect.Modifier.isStatic(r9)
            if (r9 != 0) goto L12b
            goto L135
        L12b:
            if (r5 != 0) goto L132
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
        L132:
            r5.add(r8)
        L135:
            int r7 = r7 + 1
            goto L11c
        L138:
            if (r5 != 0) goto L13e
            java.util.List r1 = java.util.Collections.EMPTY_LIST
            goto L1c1
        L13e:
            int r1 = r5.size()
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>(r1)
            r7 = 0
        L148:
            if (r7 >= r1) goto L151
            r8 = 0
            r4.add(r8)
            int r7 = r7 + 1
            goto L148
        L151:
            if (r3 == 0) goto L1a4
            java.lang.reflect.Method[] r3 = r3.getDeclaredMethods()
            int r7 = r3.length
            r8 = 0
            r9 = 0
        L15a:
            if (r9 >= r7) goto L1a4
            r10 = r3[r9]
            int r11 = r10.getModifiers()
            boolean r11 = java.lang.reflect.Modifier.isStatic(r11)
            if (r11 != 0) goto L169
            goto L1a1
        L169:
            if (r8 != 0) goto L180
            ud.t[] r8 = new p422ud.t[r1]
            r11 = 0
        L16e:
            if (r11 >= r1) goto L180
            ud.t r12 = new ud.t
            java.lang.Object r13 = r5.get(r11)
            java.lang.reflect.Method r13 = (java.lang.reflect.Method) r13
            r12.<init>(r13)
            r8[r11] = r12
            int r11 = r11 + 1
            goto L16e
        L180:
            ud.t r11 = new ud.t
            r11.<init>(r10)
            r12 = 0
        L186:
            if (r12 >= r1) goto L1a1
            r13 = r8[r12]
            boolean r13 = r11.equals(r13)
            if (r13 == 0) goto L19e
            java.lang.Object r11 = r5.get(r12)
            java.lang.reflect.Method r11 = (java.lang.reflect.Method) r11
            ud.h r10 = r2.h(r11, r10)
            r4.set(r12, r10)
            goto L1a1
        L19e:
            int r12 = r12 + 1
            goto L186
        L1a1:
            int r9 = r9 + 1
            goto L15a
        L1a4:
            r3 = 0
        L1a5:
            if (r3 >= r1) goto L1c0
            java.lang.Object r7 = r4.get(r3)
            ud.h r7 = (p422ud.h) r7
            if (r7 != 0) goto L1bd
            java.lang.Object r7 = r5.get(r3)
            java.lang.reflect.Method r7 = (java.lang.reflect.Method) r7
            r8 = 0
            ud.h r7 = r2.h(r7, r8)
            r4.set(r3, r7)
        L1bd:
            int r3 = r3 + 1
            goto L1a5
        L1c0:
            r1 = r4
        L1c1:
            od.a r3 = r2.f76815a
            if (r3 == 0) goto L202
            ud.c r4 = r2.f76760e
            if (r4 == 0) goto L1d2
            boolean r4 = r3.V(r4)
            if (r4 == 0) goto L1d2
            r8 = 0
            r2.f76760e = r8
        L1d2:
            int r4 = r6.size()
        L1d6:
            int r4 = r4 + (-1)
            if (r4 < 0) goto L1ea
            java.lang.Object r5 = r6.get(r4)
            ud.g r5 = (p422ud.g) r5
            boolean r5 = r3.V(r5)
            if (r5 == 0) goto L1d6
            r6.remove(r4)
            goto L1d6
        L1ea:
            int r4 = r1.size()
        L1ee:
            int r4 = r4 + (-1)
            if (r4 < 0) goto L202
            java.lang.Object r5 = r1.get(r4)
            ud.g r5 = (p422ud.g) r5
            boolean r5 = r3.V(r5)
            if (r5 == 0) goto L1ee
            r1.remove(r4)
            goto L1ee
        L202:
            ud.a$a r3 = new ud.a$a
            ud.c r2 = r2.f76760e
            r3.<init>(r2, r6, r1)
            r1 = r3
        L20a:
            r0.l = r1
        L20c:
            return r1
    }

    public final int hashCode() {
            r0 = this;
            java.lang.Class<?> r0 = r0.f76737c
            java.lang.String r0 = r0.getName()
            int r0 = r0.hashCode()
            return r0
    }

    public final java.util.List i1() {
            r6 = this;
            java.util.List<ud.e> r0 = r6.f76746y
            if (r0 != 0) goto L55
            od.g r0 = r6.f76736b
            if (r0 != 0) goto Lb
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            goto L50
        Lb:
            ud.f r1 = new ud.f
            qd.f r2 = r6.f76742h
            od.a r3 = r6.f76740f
            Ad.n r4 = r6.f76741g
            r1.<init>(r3, r4, r2)
            java.util.Map r0 = r1.e(r6, r0)
            if (r0 != 0) goto L1f
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            goto L50
        L1f:
            java.util.ArrayList r1 = new java.util.ArrayList
            int r2 = r0.size()
            r1.<init>(r2)
            java.util.Collection r0 = r0.values()
            java.util.Iterator r0 = r0.iterator()
        L30:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L4f
            java.lang.Object r2 = r0.next()
            ud.f$a r2 = (p422ud.C6308f.a) r2
            ud.e r3 = new ud.e
            ud.m r4 = r2.f76769c
            L4.h r4 = r4.b()
            ud.D r5 = r2.f76767a
            java.lang.reflect.Field r2 = r2.f76768b
            r3.<init>(r5, r2, r4)
            r1.add(r3)
            goto L30
        L4f:
            r0 = r1
        L50:
            r6.f76746y = r0
            java.util.List r0 = (java.util.List) r0
            return r0
        L55:
            java.util.List r0 = (java.util.List) r0
            return r0
    }

    public final p422ud.j j1() {
            r8 = this;
            ud.j r0 = r8.f76745x
            if (r0 != 0) goto Lb5
            od.g r0 = r8.f76736b
            if (r0 != 0) goto Lf
            ud.j r0 = new ud.j
            r0.<init>()
            goto Lb3
        Lf:
            ud.i r1 = new ud.i
            od.a r2 = r8.f76740f
            qd.f r3 = r8.f76742h
            r1.<init>(r2, r3)
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
            java.lang.Class<?> r3 = r8.f76743j
            java.lang.Class<?> r0 = r0.f67370b
            r1.e(r8, r0, r2, r3)
            java.util.List<od.g> r0 = r8.f76739e
            java.util.Iterator r0 = r0.iterator()
        L2a:
            boolean r3 = r0.hasNext()
            r4 = 0
            qd.f r5 = r1.f76778d
            if (r3 == 0) goto L56
            java.lang.Object r3 = r0.next()
            od.g r3 = (p303od.g) r3
            if (r5 != 0) goto L3c
            goto L45
        L3c:
            java.lang.Class<?> r6 = r3.f67370b
            qd.g r5 = (p342qd.g) r5
            ud.C r5 = r5.f74286d
            r5.getClass()
        L45:
            ud.D$a r5 = new ud.D$a
            Ad.m r6 = r3.k1()
            Ad.n r7 = r8.f76741g
            r5.<init>(r7, r6)
            java.lang.Class<?> r3 = r3.f67370b
            r1.e(r5, r3, r2, r4)
            goto L2a
        L56:
            if (r5 == 0) goto L5f
            qd.g r5 = (p342qd.g) r5
            ud.C r0 = r5.f74286d
            r0.getClass()
        L5f:
            boolean r0 = r2.isEmpty()
            if (r0 == 0) goto L6b
            ud.j r0 = new ud.j
            r0.<init>()
            goto Lb3
        L6b:
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            int r1 = r2.size()
            r0.<init>(r1)
            java.util.Set r1 = r2.entrySet()
            java.util.Iterator r1 = r1.iterator()
        L7c:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto Lab
            java.lang.Object r2 = r1.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r3 = r2.getValue()
            ud.i$a r3 = (ud.i.a) r3
            java.lang.reflect.Method r5 = r3.f76780b
            if (r5 != 0) goto L94
            r6 = r4
            goto La1
        L94:
            ud.h r6 = new ud.h
            ud.D r7 = r3.f76779a
            ud.m r3 = r3.f76781c
            L4.h r3 = r3.b()
            r6.<init>(r7, r5, r3, r4)
        La1:
            if (r6 == 0) goto L7c
            java.lang.Object r2 = r2.getKey()
            r0.put(r2, r6)
            goto L7c
        Lab:
            ud.j r1 = new ud.j
            r1.<init>()
            r1.f76782a = r0
            r0 = r1
        Lb3:
            r8.f76745x = r0
        Lb5:
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "[AnnotedClass "
            r0.<init>(r1)
            java.lang.Class<?> r2 = r2.f76737c
            java.lang.String r2 = r2.getName()
            r0.append(r2)
            java.lang.String r2 = "]"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
