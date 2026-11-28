package p503yi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a0<V> extends p503yi.AbstractC6943p<V> implements p445vi.l<V> {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final java.lang.Object f85704y = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p503yi.E f85705g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final java.lang.String f85706h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final java.lang.String f85707j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final java.lang.Object f85708k;
    public final java.lang.Object l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final yi.j0.a<Ei.U> f85709x;

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a<PropertyType, ReturnType> extends p503yi.AbstractC6943p<ReturnType> implements p445vi.g<ReturnType>, vi.l.a<PropertyType> {
        public a() {
                r0 = this;
                r0.<init>()
                return
        }

        @Override // p445vi.g
        public final boolean isExternal() {
                r0 = this;
                Ei.T r0 = r0.v()
                boolean r0 = r0.isExternal()
                return r0
        }

        @Override // p445vi.g
        public final boolean isInfix() {
                r0 = this;
                Ei.T r0 = r0.v()
                boolean r0 = r0.isInfix()
                return r0
        }

        @Override // p445vi.g
        public final boolean isInline() {
                r0 = this;
                Ei.T r0 = r0.v()
                boolean r0 = r0.isInline()
                return r0
        }

        @Override // p445vi.g
        public final boolean isOperator() {
                r0 = this;
                Ei.T r0 = r0.v()
                boolean r0 = r0.isOperator()
                return r0
        }

        @Override // p445vi.c
        public final boolean isSuspend() {
                r0 = this;
                Ei.T r0 = r0.v()
                boolean r0 = r0.isSuspend()
                return r0
        }

        @Override // p503yi.AbstractC6943p
        public final p503yi.E o() {
                r0 = this;
                yi.a0 r0 = r0.w()
                yi.E r0 = r0.f85705g
                return r0
        }

        @Override // p503yi.AbstractC6943p
        public final p523zi.h<?> p() {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // p503yi.AbstractC6943p
        public final boolean u() {
                r0 = this;
                yi.a0 r0 = r0.w()
                boolean r0 = r0.u()
                return r0
        }

        public abstract Ei.T v();

        public abstract p503yi.a0<PropertyType> w();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b<V> extends yi.a0.a<V, V> implements vi.l.b<V> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final /* synthetic */ p445vi.l<java.lang.Object>[] f85710j = null;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final yi.j0.a f85711g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final java.lang.Object f85712h;

        static {
                kotlin.jvm.internal.x r0 = new kotlin.jvm.internal.x
                java.lang.Class<yi.a0$b> r1 = yi.a0.b.class
                java.lang.String r2 = "descriptor"
                java.lang.String r3 = "getDescriptor()Lorg/jetbrains/kotlin/descriptors/PropertyGetterDescriptor;"
                r4 = 0
                r0.<init>(r1, r2, r3, r4)
                kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
                vi.n r0 = r1.g(r0)
                r1 = 1
                vi.l[] r1 = new p445vi.l[r1]
                r1[r4] = r0
                yi.a0.b.f85710j = r1
                return
        }

        public b() {
                r3 = this;
                r3.<init>()
                sj.d r0 = new sj.d
                r1 = 1
                r0.<init>(r3, r1)
                r1 = 0
                yi.j0$a r0 = p503yi.j0.a(r1, r0)
                r3.f85711g = r0
                ai.m r0 = p020ai.m.PUBLICATION
                Ni.y r1 = new Ni.y
                r2 = 2
                r1.<init>(r3, r2)
                ai.k r0 = p020ai.l.a(r0, r1)
                r3.f85712h = r0
                return
        }

        public final boolean equals(java.lang.Object r2) {
                r1 = this;
                boolean r0 = r2 instanceof yi.a0.b
                if (r0 == 0) goto L16
                yi.a0 r1 = r1.w()
                yi.a0$b r2 = (yi.a0.b) r2
                yi.a0 r2 = r2.w()
                boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
                if (r1 == 0) goto L16
                r1 = 1
                return r1
            L16:
                r1 = 0
                return r1
        }

        @Override // p445vi.c
        public final java.lang.String getName() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "<get-"
                r0.<init>(r1)
                yi.a0 r2 = r2.w()
                java.lang.String r2 = r2.f85706h
                r1 = 62
                java.lang.String r2 = H.C1151a.f(r0, r2, r1)
                return r2
        }

        public final int hashCode() {
                r0 = this;
                yi.a0 r0 = r0.w()
                int r0 = r0.hashCode()
                return r0
        }

        @Override // p503yi.AbstractC6943p
        public final p523zi.h<?> n() {
                r0 = this;
                java.lang.Object r0 = r0.f85712h
                java.lang.Object r0 = r0.getValue()
                zi.h r0 = (p523zi.h) r0
                return r0
        }

        @Override // p503yi.AbstractC6943p
        public final Ei.InterfaceC1069b r() {
                r2 = this;
                vi.l<java.lang.Object>[] r0 = yi.a0.b.f85710j
                r1 = 0
                r0 = r0[r1]
                yi.j0$a r2 = r2.f85711g
                java.lang.Object r2 = r2.invoke()
                java.lang.String r0 = "getValue(...)"
                kotlin.jvm.internal.l.f(r2, r0)
                Ei.V r2 = (Ei.V) r2
                return r2
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "getter of "
                r0.<init>(r1)
                yi.a0 r2 = r2.w()
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }

        @Override // yi.a0.a
        public final Ei.T v() {
                r2 = this;
                vi.l<java.lang.Object>[] r0 = yi.a0.b.f85710j
                r1 = 0
                r0 = r0[r1]
                yi.j0$a r2 = r2.f85711g
                java.lang.Object r2 = r2.invoke()
                java.lang.String r0 = "getValue(...)"
                kotlin.jvm.internal.l.f(r2, r0)
                Ei.V r2 = (Ei.V) r2
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class c<V> extends yi.a0.a<V, kotlin.Unit> implements vi.h.a<V> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final /* synthetic */ p445vi.l<java.lang.Object>[] f85713j = null;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final yi.j0.a f85714g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final java.lang.Object f85715h;

        static {
                kotlin.jvm.internal.x r0 = new kotlin.jvm.internal.x
                java.lang.Class<yi.a0$c> r1 = yi.a0.c.class
                java.lang.String r2 = "descriptor"
                java.lang.String r3 = "getDescriptor()Lorg/jetbrains/kotlin/descriptors/PropertySetterDescriptor;"
                r4 = 0
                r0.<init>(r1, r2, r3, r4)
                kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
                vi.n r0 = r1.g(r0)
                r1 = 1
                vi.l[] r1 = new p445vi.l[r1]
                r1[r4] = r0
                yi.a0.c.f85713j = r1
                return
        }

        public c() {
                r3 = this;
                r3.<init>()
                sj.e r0 = new sj.e
                r1 = 1
                r0.<init>(r3, r1)
                r1 = 0
                yi.j0$a r0 = p503yi.j0.a(r1, r0)
                r3.f85714g = r0
                ai.m r0 = p020ai.m.PUBLICATION
                sj.f r1 = new sj.f
                r2 = 1
                r1.<init>(r3, r2)
                ai.k r0 = p020ai.l.a(r0, r1)
                r3.f85715h = r0
                return
        }

        public final boolean equals(java.lang.Object r2) {
                r1 = this;
                boolean r0 = r2 instanceof yi.a0.c
                if (r0 == 0) goto L16
                yi.a0 r1 = r1.w()
                yi.a0$c r2 = (yi.a0.c) r2
                yi.a0 r2 = r2.w()
                boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
                if (r1 == 0) goto L16
                r1 = 1
                return r1
            L16:
                r1 = 0
                return r1
        }

        @Override // p445vi.c
        public final java.lang.String getName() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "<set-"
                r0.<init>(r1)
                yi.a0 r2 = r2.w()
                java.lang.String r2 = r2.f85706h
                r1 = 62
                java.lang.String r2 = H.C1151a.f(r0, r2, r1)
                return r2
        }

        public final int hashCode() {
                r0 = this;
                yi.a0 r0 = r0.w()
                int r0 = r0.hashCode()
                return r0
        }

        @Override // p503yi.AbstractC6943p
        public final p523zi.h<?> n() {
                r0 = this;
                java.lang.Object r0 = r0.f85715h
                java.lang.Object r0 = r0.getValue()
                zi.h r0 = (p523zi.h) r0
                return r0
        }

        @Override // p503yi.AbstractC6943p
        public final Ei.InterfaceC1069b r() {
                r2 = this;
                vi.l<java.lang.Object>[] r0 = yi.a0.c.f85713j
                r1 = 0
                r0 = r0[r1]
                yi.j0$a r2 = r2.f85714g
                java.lang.Object r2 = r2.invoke()
                java.lang.String r0 = "getValue(...)"
                kotlin.jvm.internal.l.f(r2, r0)
                Ei.W r2 = (Ei.W) r2
                return r2
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "setter of "
                r0.<init>(r1)
                yi.a0 r2 = r2.w()
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }

        @Override // yi.a0.a
        public final Ei.T v() {
                r2 = this;
                vi.l<java.lang.Object>[] r0 = yi.a0.c.f85713j
                r1 = 0
                r0 = r0[r1]
                yi.j0$a r2 = r2.f85714g
                java.lang.Object r2 = r2.invoke()
                java.lang.String r0 = "getValue(...)"
                kotlin.jvm.internal.l.f(r2, r0)
                Ei.W r2 = (Ei.W) r2
                return r2
        }
    }

    static {
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            p503yi.a0.f85704y = r0
            return
    }

    public a0(p503yi.E r8, Hi.T r9) {
            r7 = this;
            java.lang.String r0 = "container"
            kotlin.jvm.internal.l.g(r8, r0)
            java.lang.String r0 = "descriptor"
            kotlin.jvm.internal.l.g(r9, r0)
            dj.f r0 = r9.getName()
            java.lang.String r3 = r0.e()
            java.lang.String r0 = "asString(...)"
            kotlin.jvm.internal.l.f(r3, r0)
            yi.l r0 = p503yi.n0.b(r9)
            java.lang.String r4 = r0.a()
            java.lang.Object r6 = kotlin.jvm.internal.AbstractC5259c.NO_RECEIVER
            r1 = r7
            r2 = r8
            r5 = r9
            r1.<init>(r2, r3, r4, r5, r6)
            return
    }

    public a0(p503yi.E r1, java.lang.String r2, java.lang.String r3, Hi.T r4, java.lang.Object r5) {
            r0 = this;
            r0.<init>()
            r0.f85705g = r1
            r0.f85706h = r2
            r0.f85707j = r3
            r0.f85708k = r5
            ai.m r1 = p020ai.m.PUBLICATION
            nj.r r2 = new nj.r
            r3 = 2
            r2.<init>(r0, r3)
            ai.k r1 = p020ai.l.a(r1, r2)
            r0.l = r1
            Di.o r1 = new Di.o
            r2 = 2
            r1.<init>(r0, r2)
            yi.j0$a r1 = p503yi.j0.a(r4, r1)
            r0.f85709x = r1
            return
    }

    public a0(p503yi.E r8, java.lang.String r9, java.lang.String r10, java.lang.Object r11) {
            r7 = this;
            java.lang.String r0 = "container"
            kotlin.jvm.internal.l.g(r8, r0)
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r9, r0)
            java.lang.String r0 = "signature"
            kotlin.jvm.internal.l.g(r10, r0)
            r5 = 0
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r10
            r6 = r11
            r1.<init>(r2, r3, r4, r5, r6)
            return
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            yi.a0 r4 = p503yi.p0.c(r4)
            r0 = 0
            if (r4 != 0) goto L8
            return r0
        L8:
            yi.E r1 = r3.f85705g
            yi.E r2 = r4.f85705g
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            if (r1 == 0) goto L32
            java.lang.String r1 = r3.f85706h
            java.lang.String r2 = r4.f85706h
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            if (r1 == 0) goto L32
            java.lang.String r1 = r3.f85707j
            java.lang.String r2 = r4.f85707j
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            if (r1 == 0) goto L32
            java.lang.Object r3 = r3.f85708k
            java.lang.Object r4 = r4.f85708k
            boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
            if (r3 == 0) goto L32
            r3 = 1
            return r3
        L32:
            return r0
    }

    @Override // p445vi.c
    public final java.lang.String getName() {
            r0 = this;
            java.lang.String r0 = r0.f85706h
            return r0
    }

    public final int hashCode() {
            r3 = this;
            yi.E r0 = r3.f85705g
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            java.lang.String r2 = r3.f85706h
            int r0 = J3.C.a(r0, r1, r2)
            java.lang.String r3 = r3.f85707j
            int r3 = r3.hashCode()
            int r3 = r3 + r0
            return r3
    }

    @Override // p445vi.l
    public final boolean isConst() {
            r0 = this;
            Ei.U r0 = r0.x()
            boolean r0 = r0.isConst()
            return r0
    }

    @Override // p445vi.l
    public final boolean isLateinit() {
            r0 = this;
            Ei.U r0 = r0.x()
            boolean r0 = r0.x0()
            return r0
    }

    @Override // p445vi.c
    public final boolean isSuspend() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // p503yi.AbstractC6943p
    public final p523zi.h<?> n() {
            r0 = this;
            yi.a0$b r0 = r0.y()
            zi.h r0 = r0.n()
            return r0
    }

    @Override // p503yi.AbstractC6943p
    public final p503yi.E o() {
            r0 = this;
            yi.E r0 = r0.f85705g
            return r0
    }

    @Override // p503yi.AbstractC6943p
    public final p523zi.h<?> p() {
            r0 = this;
            yi.a0$b r0 = r0.y()
            r0.getClass()
            r0 = 0
            return r0
    }

    @Override // p503yi.AbstractC6943p
    public final /* bridge */ /* synthetic */ Ei.InterfaceC1069b r() {
            r0 = this;
            Ei.U r0 = r0.x()
            return r0
    }

    public final java.lang.String toString() {
            r1 = this;
            fj.q r0 = p503yi.m0.f85768a
            Ei.U r1 = r1.x()
            java.lang.String r1 = p503yi.m0.c(r1)
            return r1
    }

    @Override // p503yi.AbstractC6943p
    public final boolean u() {
            r1 = this;
            java.lang.Object r1 = r1.f85708k
            java.lang.Object r0 = kotlin.jvm.internal.AbstractC5259c.NO_RECEIVER
            if (r1 == r0) goto L8
            r1 = 1
            return r1
        L8:
            r1 = 0
            return r1
    }

    public final java.lang.reflect.Member v() {
            r6 = this;
            r0 = 1
            Ei.U r1 = r6.x()
            boolean r1 = r1.C()
            r2 = 0
            if (r1 != 0) goto Ld
            return r2
        Ld:
            dj.b r1 = p503yi.n0.f85771a
            Ei.U r1 = r6.x()
            yi.l r1 = p503yi.n0.b(r1)
            boolean r3 = r1 instanceof p503yi.AbstractC6939l.c
            if (r3 == 0) goto L48
            yi.l$c r1 = (p503yi.AbstractC6939l.c) r1
            bj.a$c r3 = r1.f85760c
            int r4 = r3.f36298b
            r5 = 16
            r4 = r4 & r5
            if (r4 != r5) goto L48
            bj.a$b r3 = r3.f36303g
            int r4 = r3.f36288b
            r5 = r4 & 1
            if (r5 != r0) goto L47
            r0 = 2
            r4 = r4 & r0
            if (r4 != r0) goto L47
            int r0 = r3.f36289c
            aj.c r1 = r1.f85761d
            java.lang.String r0 = r1.c(r0)
            int r2 = r3.f36290d
            java.lang.String r1 = r1.c(r2)
            yi.E r6 = r6.f85705g
            java.lang.reflect.Method r6 = r6.m(r0, r1)
            return r6
        L47:
            return r2
        L48:
            java.lang.Object r6 = r6.l
            java.lang.Object r6 = r6.getValue()
            java.lang.reflect.Field r6 = (java.lang.reflect.Field) r6
            return r6
    }

    public final java.lang.Object w(java.lang.reflect.Member r7, java.lang.Object r8) {
            r6 = this;
            java.lang.String r0 = "delegate field/method "
            java.lang.String r1 = "delegate method "
            java.lang.String r2 = "'"
            java.lang.Object r3 = p503yi.a0.f85704y     // Catch: java.lang.IllegalAccessException -> Lf7
            if (r8 == r3) goto Lb
            goto L15
        Lb:
            Ei.U r4 = r6.x()     // Catch: java.lang.IllegalAccessException -> Lf7
            Ei.X r4 = r4.O()     // Catch: java.lang.IllegalAccessException -> Lf7
            if (r4 == 0) goto Le0
        L15:
            boolean r2 = r6.u()     // Catch: java.lang.IllegalAccessException -> Lf7
            if (r2 == 0) goto L26
            Ei.U r2 = r6.x()     // Catch: java.lang.IllegalAccessException -> Lf7
            java.lang.Object r4 = r6.f85708k     // Catch: java.lang.IllegalAccessException -> Lf7
            java.lang.Object r2 = Fd.d.c(r4, r2)     // Catch: java.lang.IllegalAccessException -> Lf7
            goto L27
        L26:
            r2 = r8
        L27:
            r4 = 0
            if (r2 == r3) goto L2b
            goto L2c
        L2b:
            r2 = r4
        L2c:
            boolean r5 = r6.u()     // Catch: java.lang.IllegalAccessException -> Lf7
            if (r5 == 0) goto L33
            goto L34
        L33:
            r8 = r4
        L34:
            if (r8 == r3) goto L37
            goto L38
        L37:
            r8 = r4
        L38:
            boolean r3 = r7 instanceof java.lang.reflect.AccessibleObject     // Catch: java.lang.IllegalAccessException -> Lf7
            if (r3 == 0) goto L40
            r3 = r7
            java.lang.reflect.AccessibleObject r3 = (java.lang.reflect.AccessibleObject) r3     // Catch: java.lang.IllegalAccessException -> Lf7
            goto L41
        L40:
            r3 = r4
        L41:
            if (r3 == 0) goto L4a
            boolean r6 = p483xi.a.a(r6)     // Catch: java.lang.IllegalAccessException -> Lf7
            r3.setAccessible(r6)     // Catch: java.lang.IllegalAccessException -> Lf7
        L4a:
            if (r7 != 0) goto L4d
            return r4
        L4d:
            boolean r6 = r7 instanceof java.lang.reflect.Field     // Catch: java.lang.IllegalAccessException -> Lf7
            if (r6 == 0) goto L58
            java.lang.reflect.Field r7 = (java.lang.reflect.Field) r7     // Catch: java.lang.IllegalAccessException -> Lf7
            java.lang.Object r6 = r7.get(r2)     // Catch: java.lang.IllegalAccessException -> Lf7
            return r6
        L58:
            boolean r6 = r7 instanceof java.lang.reflect.Method     // Catch: java.lang.IllegalAccessException -> Lf7
            if (r6 == 0) goto Lc9
            r6 = r7
            java.lang.reflect.Method r6 = (java.lang.reflect.Method) r6     // Catch: java.lang.IllegalAccessException -> Lf7
            java.lang.Class[] r6 = r6.getParameterTypes()     // Catch: java.lang.IllegalAccessException -> Lf7
            int r6 = r6.length     // Catch: java.lang.IllegalAccessException -> Lf7
            r0 = 0
            if (r6 == 0) goto Lc0
            java.lang.String r3 = "get(...)"
            r5 = 1
            if (r6 == r5) goto La3
            r0 = 2
            if (r6 != r0) goto L8c
            r6 = r7
            java.lang.reflect.Method r6 = (java.lang.reflect.Method) r6     // Catch: java.lang.IllegalAccessException -> Lf7
            if (r8 != 0) goto L83
            java.lang.reflect.Method r7 = (java.lang.reflect.Method) r7     // Catch: java.lang.IllegalAccessException -> Lf7
            java.lang.Class[] r7 = r7.getParameterTypes()     // Catch: java.lang.IllegalAccessException -> Lf7
            r7 = r7[r5]     // Catch: java.lang.IllegalAccessException -> Lf7
            kotlin.jvm.internal.l.f(r7, r3)     // Catch: java.lang.IllegalAccessException -> Lf7
            java.lang.Object r8 = p503yi.p0.e(r7)     // Catch: java.lang.IllegalAccessException -> Lf7
        L83:
            java.lang.Object[] r7 = new java.lang.Object[]{r2, r8}     // Catch: java.lang.IllegalAccessException -> Lf7
            java.lang.Object r6 = r6.invoke(r4, r7)     // Catch: java.lang.IllegalAccessException -> Lf7
            return r6
        L8c:
            java.lang.AssertionError r6 = new java.lang.AssertionError     // Catch: java.lang.IllegalAccessException -> Lf7
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.IllegalAccessException -> Lf7
            r8.<init>(r1)     // Catch: java.lang.IllegalAccessException -> Lf7
            r8.append(r7)     // Catch: java.lang.IllegalAccessException -> Lf7
            java.lang.String r7 = " should take 0, 1, or 2 parameters"
            r8.append(r7)     // Catch: java.lang.IllegalAccessException -> Lf7
            java.lang.String r7 = r8.toString()     // Catch: java.lang.IllegalAccessException -> Lf7
            r6.<init>(r7)     // Catch: java.lang.IllegalAccessException -> Lf7
            throw r6     // Catch: java.lang.IllegalAccessException -> Lf7
        La3:
            r6 = r7
            java.lang.reflect.Method r6 = (java.lang.reflect.Method) r6     // Catch: java.lang.IllegalAccessException -> Lf7
            if (r2 != 0) goto Lb7
            java.lang.reflect.Method r7 = (java.lang.reflect.Method) r7     // Catch: java.lang.IllegalAccessException -> Lf7
            java.lang.Class[] r7 = r7.getParameterTypes()     // Catch: java.lang.IllegalAccessException -> Lf7
            r7 = r7[r0]     // Catch: java.lang.IllegalAccessException -> Lf7
            kotlin.jvm.internal.l.f(r7, r3)     // Catch: java.lang.IllegalAccessException -> Lf7
            java.lang.Object r2 = p503yi.p0.e(r7)     // Catch: java.lang.IllegalAccessException -> Lf7
        Lb7:
            java.lang.Object[] r7 = new java.lang.Object[]{r2}     // Catch: java.lang.IllegalAccessException -> Lf7
            java.lang.Object r6 = r6.invoke(r4, r7)     // Catch: java.lang.IllegalAccessException -> Lf7
            return r6
        Lc0:
            java.lang.reflect.Method r7 = (java.lang.reflect.Method) r7     // Catch: java.lang.IllegalAccessException -> Lf7
            java.lang.Object[] r6 = new java.lang.Object[r0]     // Catch: java.lang.IllegalAccessException -> Lf7
            java.lang.Object r6 = r7.invoke(r4, r6)     // Catch: java.lang.IllegalAccessException -> Lf7
            return r6
        Lc9:
            java.lang.AssertionError r6 = new java.lang.AssertionError     // Catch: java.lang.IllegalAccessException -> Lf7
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.IllegalAccessException -> Lf7
            r8.<init>(r0)     // Catch: java.lang.IllegalAccessException -> Lf7
            r8.append(r7)     // Catch: java.lang.IllegalAccessException -> Lf7
            java.lang.String r7 = " neither field nor method"
            r8.append(r7)     // Catch: java.lang.IllegalAccessException -> Lf7
            java.lang.String r7 = r8.toString()     // Catch: java.lang.IllegalAccessException -> Lf7
            r6.<init>(r7)     // Catch: java.lang.IllegalAccessException -> Lf7
            throw r6     // Catch: java.lang.IllegalAccessException -> Lf7
        Le0:
            java.lang.RuntimeException r7 = new java.lang.RuntimeException     // Catch: java.lang.IllegalAccessException -> Lf7
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.IllegalAccessException -> Lf7
            r8.<init>(r2)     // Catch: java.lang.IllegalAccessException -> Lf7
            r8.append(r6)     // Catch: java.lang.IllegalAccessException -> Lf7
            java.lang.String r6 = "' is not an extension property and thus getExtensionDelegate() is not going to work, use getDelegate() instead"
            r8.append(r6)     // Catch: java.lang.IllegalAccessException -> Lf7
            java.lang.String r6 = r8.toString()     // Catch: java.lang.IllegalAccessException -> Lf7
            r7.<init>(r6)     // Catch: java.lang.IllegalAccessException -> Lf7
            throw r7     // Catch: java.lang.IllegalAccessException -> Lf7
        Lf7:
            r6 = move-exception
            wi.b r7 = new wi.b
            java.lang.String r8 = "Cannot obtain the delegate of a non-accessible property. Use \"isAccessible = true\" to make the property accessible"
            r7.<init>(r8, r6)
            throw r7
    }

    public final Ei.U x() {
            r1 = this;
            yi.j0$a<Ei.U> r1 = r1.f85709x
            java.lang.Object r1 = r1.invoke()
            java.lang.String r0 = "invoke(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            Ei.U r1 = (Ei.U) r1
            return r1
    }

    public abstract yi.a0.b<V> y();
}
