package p523zi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements p523zi.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Class<?> f87532a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.ArrayList f87533b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p523zi.a.EnumC0925a f87534c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.List<java.lang.reflect.Method> f87535d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.util.ArrayList f87536e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.util.ArrayList f87537f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final java.util.ArrayList f87538g;

    /* JADX INFO: renamed from: zi.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final enum EnumC0925a extends java.lang.Enum<p523zi.a.EnumC0925a> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ p523zi.a.EnumC0925a[] $VALUES = null;
        public static final p523zi.a.EnumC0925a CALL_BY_NAME = null;
        public static final p523zi.a.EnumC0925a POSITIONAL_CALL = null;

        static {
                zi.a$a r0 = new zi.a$a
                java.lang.String r1 = "CALL_BY_NAME"
                r2 = 0
                r0.<init>(r1, r2)
                p523zi.a.EnumC0925a.CALL_BY_NAME = r0
                zi.a$a r1 = new zi.a$a
                java.lang.String r2 = "POSITIONAL_CALL"
                r3 = 1
                r1.<init>(r2, r3)
                p523zi.a.EnumC0925a.POSITIONAL_CALL = r1
                zi.a$a[] r0 = new p523zi.a.EnumC0925a[]{r0, r1}
                p523zi.a.EnumC0925a.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                p523zi.a.EnumC0925a.$ENTRIES = r0
                return
        }

        public EnumC0925a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static p523zi.a.EnumC0925a valueOf(java.lang.String r1) {
                java.lang.Class<zi.a$a> r0 = p523zi.a.EnumC0925a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                zi.a$a r1 = (p523zi.a.EnumC0925a) r1
                return r1
        }

        public static p523zi.a.EnumC0925a[] values() {
                zi.a$a[] r0 = p523zi.a.EnumC0925a.$VALUES
                java.lang.Object r0 = r0.clone()
                zi.a$a[] r0 = (p523zi.a.EnumC0925a[]) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum b extends java.lang.Enum<zi.a.b> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ zi.a.b[] $VALUES = null;
        public static final zi.a.b JAVA = null;
        public static final zi.a.b KOTLIN = null;

        static {
                zi.a$b r0 = new zi.a$b
                java.lang.String r1 = "JAVA"
                r2 = 0
                r0.<init>(r1, r2)
                zi.a.b.JAVA = r0
                zi.a$b r1 = new zi.a$b
                java.lang.String r2 = "KOTLIN"
                r3 = 1
                r1.<init>(r2, r3)
                zi.a.b.KOTLIN = r1
                zi.a$b[] r0 = new zi.a.b[]{r0, r1}
                zi.a.b.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                zi.a.b.$ENTRIES = r0
                return
        }

        public b() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static zi.a.b valueOf(java.lang.String r1) {
                java.lang.Class<zi.a$b> r0 = zi.a.b.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                zi.a$b r1 = (zi.a.b) r1
                return r1
        }

        public static zi.a.b[] values() {
                zi.a$b[] r0 = zi.a.b.$VALUES
                java.lang.Object r0 = r0.clone()
                zi.a$b[] r0 = (zi.a.b[]) r0
                return r0
        }
    }

    public /* synthetic */ a(java.lang.Class r8, java.util.ArrayList r9, p523zi.a.EnumC0925a r10, zi.a.b r11) {
            r7 = this;
            java.util.ArrayList r5 = new java.util.ArrayList
            r0 = 10
            int r0 = p042bi.p.A(r9, r0)
            r5.<init>(r0)
            java.util.Iterator r6 = r9.iterator()
        Lf:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L26
            java.lang.Object r0 = r6.next()
            java.lang.String r0 = (java.lang.String) r0
            r1 = 0
            java.lang.Class[] r1 = new java.lang.Class[r1]
            java.lang.reflect.Method r0 = r8.getDeclaredMethod(r0, r1)
            r5.add(r0)
            goto Lf
        L26:
            r0 = r7
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r0.<init>(r1, r2, r3, r4, r5)
            return
    }

    public a(java.lang.Class r2, java.util.ArrayList r3, p523zi.a.EnumC0925a r4, zi.a.b r5, java.util.List r6) {
            r1 = this;
            java.lang.String r0 = "jClass"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "callMode"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "origin"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "methods"
            kotlin.jvm.internal.l.g(r6, r0)
            r1.<init>()
            r1.f87532a = r2
            r1.f87533b = r3
            r1.f87534c = r4
            r1.f87535d = r6
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.ArrayList r2 = new java.util.ArrayList
            r3 = 10
            int r4 = p042bi.p.A(r6, r3)
            r2.<init>(r4)
            java.util.Iterator r4 = r6.iterator()
        L30:
            boolean r6 = r4.hasNext()
            if (r6 == 0) goto L44
            java.lang.Object r6 = r4.next()
            java.lang.reflect.Method r6 = (java.lang.reflect.Method) r6
            java.lang.reflect.Type r6 = r6.getGenericReturnType()
            r2.add(r6)
            goto L30
        L44:
            r1.f87536e = r2
            java.util.List<java.lang.reflect.Method> r2 = r1.f87535d
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.ArrayList r4 = new java.util.ArrayList
            int r6 = p042bi.p.A(r2, r3)
            r4.<init>(r6)
            java.util.Iterator r2 = r2.iterator()
        L57:
            boolean r6 = r2.hasNext()
            if (r6 == 0) goto L7c
            java.lang.Object r6 = r2.next()
            java.lang.reflect.Method r6 = (java.lang.reflect.Method) r6
            java.lang.Class r6 = r6.getReturnType()
            kotlin.jvm.internal.l.d(r6)
            java.util.List<vi.d<? extends java.lang.Object>> r0 = Ki.C1633f.f11240a
            java.util.Map<java.lang.Class<? extends java.lang.Object>, java.lang.Class<? extends java.lang.Object>> r0 = Ki.C1633f.f11242c
            java.lang.Object r0 = r0.get(r6)
            java.lang.Class r0 = (java.lang.Class) r0
            if (r0 != 0) goto L77
            goto L78
        L77:
            r6 = r0
        L78:
            r4.add(r6)
            goto L57
        L7c:
            r1.f87537f = r4
            java.util.List<java.lang.reflect.Method> r2 = r1.f87535d
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.ArrayList r4 = new java.util.ArrayList
            int r3 = p042bi.p.A(r2, r3)
            r4.<init>(r3)
            java.util.Iterator r2 = r2.iterator()
        L8f:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto La3
            java.lang.Object r3 = r2.next()
            java.lang.reflect.Method r3 = (java.lang.reflect.Method) r3
            java.lang.Object r3 = r3.getDefaultValue()
            r4.add(r3)
            goto L8f
        La3:
            r1.f87538g = r4
            zi.a$a r2 = r1.f87534c
            zi.a$a r3 = p523zi.a.EnumC0925a.POSITIONAL_CALL
            if (r2 != r3) goto Lc6
            zi.a$b r2 = zi.a.b.JAVA
            if (r5 != r2) goto Lc6
            java.util.ArrayList r1 = r1.f87533b
            java.lang.String r2 = "value"
            java.util.ArrayList r1 = p042bi.v.q0(r1, r2)
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto Lbe
            goto Lc6
        Lbe:
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r2 = "Positional call of a Java annotation constructor is allowed only if there are no parameters or one parameter named \"value\". This restriction exists because Java annotations (in contrast to Kotlin)do not impose any order on their arguments. Use KCallable#callBy instead."
            r1.<init>(r2)
            throw r1
        Lc6:
            return
    }

    @Override // p523zi.h
    public final /* bridge */ /* synthetic */ java.lang.reflect.Member a() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // p523zi.h
    public final java.util.List<java.lang.reflect.Type> b() {
            r0 = this;
            java.util.ArrayList r0 = r0.f87536e
            return r0
    }

    @Override // p523zi.h
    public final boolean c() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // p523zi.h
    public final java.lang.Object call(java.lang.Object[] r18) {
            r17 = this;
            r0 = r17
            r1 = r18
            java.lang.String r2 = "args"
            kotlin.jvm.internal.l.g(r1, r2)
            zi.h.a.a(r17, r18)
            java.util.ArrayList r2 = new java.util.ArrayList
            int r3 = r1.length
            r2.<init>(r3)
            int r3 = r1.length
            r4 = 0
            r5 = r4
            r6 = r5
        L16:
            java.util.ArrayList r7 = r0.f87533b
            if (r5 >= r3) goto L136
            r8 = r1[r5]
            int r9 = r6 + 1
            java.util.ArrayList r10 = r0.f87537f
            if (r8 != 0) goto L2f
            zi.a$a r11 = r0.f87534c
            zi.a$a r12 = p523zi.a.EnumC0925a.CALL_BY_NAME
            if (r11 != r12) goto L2f
            java.util.ArrayList r8 = r0.f87538g
            java.lang.Object r8 = r8.get(r6)
            goto L81
        L2f:
            java.lang.Object r11 = r10.get(r6)
            java.lang.Class r11 = (java.lang.Class) r11
            boolean r12 = r8 instanceof java.lang.Class
            if (r12 == 0) goto L3b
        L39:
            r8 = 0
            goto L81
        L3b:
            boolean r12 = r8 instanceof p445vi.d
            if (r12 == 0) goto L46
            vi.d r8 = (p445vi.d) r8
            java.lang.Class r8 = p287ni.a.h(r8)
            goto L7b
        L46:
            boolean r12 = r8 instanceof java.lang.Object[]
            if (r12 == 0) goto L7b
            r12 = r8
            java.lang.Object[] r12 = (java.lang.Object[]) r12
            boolean r14 = r12 instanceof java.lang.Class[]
            if (r14 == 0) goto L52
            goto L39
        L52:
            boolean r14 = r12 instanceof p445vi.d[]
            if (r14 == 0) goto L7a
            java.lang.String r12 = "null cannot be cast to non-null type kotlin.Array<kotlin.reflect.KClass<*>>"
            kotlin.jvm.internal.l.e(r8, r12)
            vi.d[] r8 = (p445vi.d[]) r8
            java.util.ArrayList r12 = new java.util.ArrayList
            int r14 = r8.length
            r12.<init>(r14)
            int r14 = r8.length
            r15 = r4
        L65:
            if (r15 >= r14) goto L73
            r16 = r8[r15]
            java.lang.Class r13 = p287ni.a.h(r16)
            r12.add(r13)
            int r15 = r15 + 1
            goto L65
        L73:
            java.lang.Class[] r8 = new java.lang.Class[r4]
            java.lang.Object[] r8 = r12.toArray(r8)
            goto L7b
        L7a:
            r8 = r12
        L7b:
            boolean r11 = r11.isInstance(r8)
            if (r11 == 0) goto L39
        L81:
            if (r8 != 0) goto L12e
            java.lang.Object r0 = r7.get(r6)
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r1 = r10.get(r6)
            java.lang.Class r1 = (java.lang.Class) r1
            java.lang.Class<java.lang.Class> r2 = java.lang.Class.class
            boolean r3 = kotlin.jvm.internal.l.c(r1, r2)
            if (r3 == 0) goto La0
            kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<vi.d> r2 = p445vi.d.class
            vi.d r1 = r1.b(r2)
            goto Lbd
        La0:
            boolean r3 = r1.isArray()
            if (r3 == 0) goto Lb9
            java.lang.Class r3 = r1.getComponentType()
            boolean r2 = kotlin.jvm.internal.l.c(r3, r2)
            if (r2 == 0) goto Lb9
            kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<vi.d[]> r2 = p445vi.d[].class
            vi.d r1 = r1.b(r2)
            goto Lbd
        Lb9:
            vi.d r1 = p287ni.a.k(r1)
        Lbd:
            java.lang.String r2 = r1.h()
            kotlin.jvm.internal.H r3 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<java.lang.Object[]> r4 = java.lang.Object[].class
            vi.d r3 = r3.b(r4)
            java.lang.String r3 = r3.h()
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 == 0) goto L106
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = r1.h()
            r2.append(r3)
            r3 = 60
            r2.append(r3)
            java.lang.Class r1 = p287ni.a.h(r1)
            java.lang.Class r1 = r1.getComponentType()
            java.lang.String r3 = "getComponentType(...)"
            kotlin.jvm.internal.l.f(r1, r3)
            vi.d r1 = p287ni.a.k(r1)
            java.lang.String r1 = r1.h()
            r2.append(r1)
            r1 = 62
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            goto L10a
        L106:
            java.lang.String r1 = r1.h()
        L10a:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Argument #"
            r3.<init>(r4)
            r3.append(r6)
            r4 = 32
            r3.append(r4)
            r3.append(r0)
            java.lang.String r0 = " is not of the required type "
            r3.append(r0)
            r3.append(r1)
            java.lang.String r0 = r3.toString()
            r2.<init>(r0)
            throw r2
        L12e:
            r2.add(r8)
            int r5 = r5 + 1
            r6 = r9
            goto L16
        L136:
            java.util.ArrayList r1 = p042bi.v.U0(r7, r2)
            java.util.Map r1 = p042bi.H.y(r1)
            java.util.List<java.lang.reflect.Method> r2 = r0.f87535d
            java.lang.Class<?> r0 = r0.f87532a
            java.lang.Object r0 = p523zi.f.a(r0, r1, r2)
            return r0
    }

    @Override // p523zi.h
    public final java.lang.reflect.Type getReturnType() {
            r0 = this;
            java.lang.Class<?> r0 = r0.f87532a
            return r0
    }
}
