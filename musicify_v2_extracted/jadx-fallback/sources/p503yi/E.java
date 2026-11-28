package p503yi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class E implements kotlin.jvm.internal.InterfaceC5260d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Gj.n f85647a = null;

    /* JADX INFO: compiled from: MusicApp */
    public abstract class a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ p445vi.l<java.lang.Object>[] f85648b = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final yi.j0.a f85649a;

        static {
                kotlin.jvm.internal.x r0 = new kotlin.jvm.internal.x
                java.lang.Class<yi.E$a> r1 = yi.E.a.class
                java.lang.String r2 = "moduleData"
                java.lang.String r3 = "getModuleData()Lorg/jetbrains/kotlin/descriptors/runtime/components/RuntimeModuleData;"
                r4 = 0
                r0.<init>(r1, r2, r3, r4)
                kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
                vi.n r0 = r1.g(r0)
                r1 = 1
                vi.l[] r1 = new p445vi.l[r1]
                r1[r4] = r0
                yi.E.a.f85648b = r1
                return
        }

        public a(p503yi.E r3) {
                r2 = this;
                r2.<init>()
                vj.k r0 = new vj.k
                r1 = 1
                r0.<init>(r3, r1)
                r3 = 0
                yi.j0$a r3 = p503yi.j0.a(r3, r0)
                r2.f85649a = r3
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.ArrayList f85650a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.Class<?> f85651b;

        public b(java.lang.Class r1, java.util.ArrayList r2) {
                r0 = this;
                r0.<init>()
                r0.f85650a = r2
                r0.f85651b = r1
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum c extends java.lang.Enum<yi.E.c> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ yi.E.c[] $VALUES = null;
        public static final yi.E.c DECLARED = null;
        public static final yi.E.c INHERITED = null;

        static {
                yi.E$c r0 = new yi.E$c
                java.lang.String r1 = "DECLARED"
                r2 = 0
                r0.<init>(r1, r2)
                yi.E.c.DECLARED = r0
                yi.E$c r1 = new yi.E$c
                java.lang.String r2 = "INHERITED"
                r3 = 1
                r1.<init>(r2, r3)
                yi.E.c.INHERITED = r1
                yi.E$c[] r0 = new yi.E.c[]{r0, r1}
                yi.E.c.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                yi.E.c.$ENTRIES = r0
                return
        }

        public c() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static yi.E.c valueOf(java.lang.String r1) {
                java.lang.Class<yi.E$c> r0 = yi.E.c.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                yi.E$c r1 = (yi.E.c) r1
                return r1
        }

        public static yi.E.c[] values() {
                yi.E$c[] r0 = yi.E.c.$VALUES
                java.lang.Object r0 = r0.clone()
                yi.E$c[] r0 = (yi.E.c[]) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends L4.h {
        @Override // L4.h, Ei.InterfaceC1080m
        public final java.lang.Object n(Hi.C1216o r2, java.lang.Object r3) {
                r1 = this;
                kotlin.Unit r3 = (kotlin.Unit) r3
                java.lang.String r1 = "data"
                kotlin.jvm.internal.l.g(r3, r1)
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                java.lang.String r0 = "No constructors should appear here: "
                r3.<init>(r0)
                r3.append(r2)
                java.lang.String r2 = r3.toString()
                r1.<init>(r2)
                throw r1
        }
    }

    static {
            Gj.n r0 = new Gj.n
            java.lang.String r1 = "<v#(\\d+)>"
            r0.<init>(r1)
            p503yi.E.f85647a = r0
            return
    }

    public E() {
            r0 = this;
            r0.<init>()
            return
    }

    public static void j(java.util.ArrayList r4, java.util.ArrayList r5, boolean r6) {
            java.lang.Object r0 = p042bi.v.m0(r5)
            java.lang.Class<kotlin.jvm.internal.g> r1 = kotlin.jvm.internal.C5263g.class
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            r2 = 0
            if (r0 == 0) goto L17
            int r0 = r5.size()
            int r0 = r0 + (-1)
            java.util.List r5 = r5.subList(r2, r0)
        L17:
            r0 = r5
            java.util.Collection r0 = (java.util.Collection) r0
            r4.addAll(r0)
            int r5 = r5.size()
            int r5 = r5 + 31
            int r5 = r5 / 32
        L25:
            if (r2 >= r5) goto L34
            java.lang.Class r0 = java.lang.Integer.TYPE
            java.lang.String r3 = "TYPE"
            kotlin.jvm.internal.l.f(r0, r3)
            r4.add(r0)
            int r2 = r2 + 1
            goto L25
        L34:
            if (r6 == 0) goto L37
            goto L39
        L37:
            java.lang.Class<java.lang.Object> r1 = java.lang.Object.class
        L39:
            r4.add(r1)
            return
    }

    public static java.lang.reflect.Method u(java.lang.Class r5, java.lang.String r6, java.lang.Class[] r7, java.lang.Class r8, boolean r9) {
            r0 = 0
            if (r9 == 0) goto L5
            r7[r0] = r5
        L5:
            java.lang.reflect.Method r1 = y(r5, r6, r7, r8)
            if (r1 == 0) goto Lc
            return r1
        Lc:
            java.lang.Class r1 = r5.getSuperclass()
            if (r1 == 0) goto L19
            java.lang.reflect.Method r1 = u(r1, r6, r7, r8, r9)
            if (r1 == 0) goto L19
            return r1
        L19:
            java.lang.Class[] r5 = r5.getInterfaces()
            kotlin.jvm.internal.b r5 = D1.c.s(r5)
        L21:
            boolean r1 = r5.hasNext()
            if (r1 == 0) goto L56
            java.lang.Object r1 = r5.next()
            java.lang.Class r1 = (java.lang.Class) r1
            kotlin.jvm.internal.l.d(r1)
            java.lang.reflect.Method r2 = u(r1, r6, r7, r8, r9)
            if (r2 == 0) goto L37
            return r2
        L37:
            if (r9 == 0) goto L21
            java.lang.ClassLoader r2 = Ki.C1633f.d(r1)
            java.lang.String r3 = r1.getName()
            java.lang.String r4 = "$DefaultImpls"
            java.lang.String r3 = r3.concat(r4)
            java.lang.Class r2 = Ji.e.i(r2, r3)
            if (r2 == 0) goto L21
            r7[r0] = r1
            java.lang.reflect.Method r1 = y(r2, r6, r7, r8)
            if (r1 == 0) goto L21
            return r1
        L56:
            r5 = 0
            return r5
    }

    public static java.lang.reflect.Constructor x(java.lang.Class r1, java.util.ArrayList r2) {
            r0 = 0
            java.lang.Class[] r0 = new java.lang.Class[r0]     // Catch: java.lang.NoSuchMethodException -> L15
            java.lang.Object[] r2 = r2.toArray(r0)     // Catch: java.lang.NoSuchMethodException -> L15
            java.lang.Class[] r2 = (java.lang.Class[]) r2     // Catch: java.lang.NoSuchMethodException -> L15
            int r0 = r2.length     // Catch: java.lang.NoSuchMethodException -> L15
            java.lang.Object[] r2 = java.util.Arrays.copyOf(r2, r0)     // Catch: java.lang.NoSuchMethodException -> L15
            java.lang.Class[] r2 = (java.lang.Class[]) r2     // Catch: java.lang.NoSuchMethodException -> L15
            java.lang.reflect.Constructor r1 = r1.getDeclaredConstructor(r2)     // Catch: java.lang.NoSuchMethodException -> L15
            return r1
        L15:
            r1 = 0
            return r1
    }

    public static java.lang.reflect.Method y(java.lang.Class r4, java.lang.String r5, java.lang.Class[] r6, java.lang.Class r7) {
            int r0 = r6.length     // Catch: java.lang.NoSuchMethodException -> L47
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r6, r0)     // Catch: java.lang.NoSuchMethodException -> L47
            java.lang.Class[] r0 = (java.lang.Class[]) r0     // Catch: java.lang.NoSuchMethodException -> L47
            java.lang.reflect.Method r0 = r4.getDeclaredMethod(r5, r0)     // Catch: java.lang.NoSuchMethodException -> L47
            java.lang.Class r1 = r0.getReturnType()     // Catch: java.lang.NoSuchMethodException -> L47
            boolean r1 = kotlin.jvm.internal.l.c(r1, r7)     // Catch: java.lang.NoSuchMethodException -> L47
            if (r1 == 0) goto L16
            return r0
        L16:
            java.lang.reflect.Method[] r4 = r4.getDeclaredMethods()     // Catch: java.lang.NoSuchMethodException -> L47
            java.lang.String r0 = "getDeclaredMethods(...)"
            kotlin.jvm.internal.l.f(r4, r0)     // Catch: java.lang.NoSuchMethodException -> L47
            int r0 = r4.length     // Catch: java.lang.NoSuchMethodException -> L47
            r1 = 0
        L21:
            if (r1 >= r0) goto L47
            r2 = r4[r1]     // Catch: java.lang.NoSuchMethodException -> L47
            java.lang.String r3 = r2.getName()     // Catch: java.lang.NoSuchMethodException -> L47
            boolean r3 = kotlin.jvm.internal.l.c(r3, r5)     // Catch: java.lang.NoSuchMethodException -> L47
            if (r3 == 0) goto L44
            java.lang.Class r3 = r2.getReturnType()     // Catch: java.lang.NoSuchMethodException -> L47
            boolean r3 = kotlin.jvm.internal.l.c(r3, r7)     // Catch: java.lang.NoSuchMethodException -> L47
            if (r3 == 0) goto L44
            java.lang.Class[] r3 = r2.getParameterTypes()     // Catch: java.lang.NoSuchMethodException -> L47
            boolean r3 = java.util.Arrays.equals(r3, r6)     // Catch: java.lang.NoSuchMethodException -> L47
            if (r3 == 0) goto L44
            return r2
        L44:
            int r1 = r1 + 1
            goto L21
        L47:
            r4 = 0
            return r4
    }

    public final java.lang.reflect.Method k(java.lang.String r4, java.lang.String r5, boolean r6) {
            r3 = this;
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "desc"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "<init>"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L14
            r3 = 0
            return r3
        L14:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            if (r6 == 0) goto L22
            java.lang.Class r1 = r3.g()
            r0.add(r1)
        L22:
            r1 = 1
            yi.E$b r5 = r3.v(r5, r1)
            java.util.ArrayList r1 = r5.f85650a
            r2 = 0
            j(r0, r1, r2)
            java.lang.Class r3 = r3.s()
            java.lang.String r1 = "$default"
            java.lang.String r4 = r4.concat(r1)
            java.lang.Class[] r1 = new java.lang.Class[r2]
            java.lang.Object[] r0 = r0.toArray(r1)
            java.lang.Class[] r0 = (java.lang.Class[]) r0
            java.lang.Class<?> r5 = r5.f85651b
            kotlin.jvm.internal.l.d(r5)
            java.lang.reflect.Method r3 = u(r3, r4, r0, r5, r6)
            return r3
    }

    public final java.lang.reflect.Method m(java.lang.String r4, java.lang.String r5) {
            r3 = this;
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "desc"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "<init>"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L13
            goto L46
        L13:
            r0 = 1
            yi.E$b r5 = r3.v(r5, r0)
            java.util.ArrayList r0 = r5.f85650a
            r1 = 0
            java.lang.Class[] r2 = new java.lang.Class[r1]
            java.lang.Object[] r0 = r0.toArray(r2)
            java.lang.Class[] r0 = (java.lang.Class[]) r0
            java.lang.Class<?> r5 = r5.f85651b
            kotlin.jvm.internal.l.d(r5)
            java.lang.Class r2 = r3.s()
            java.lang.reflect.Method r2 = u(r2, r4, r0, r5, r1)
            if (r2 == 0) goto L33
            return r2
        L33:
            java.lang.Class r3 = r3.s()
            boolean r3 = r3.isInterface()
            if (r3 == 0) goto L46
            java.lang.Class<java.lang.Object> r3 = java.lang.Object.class
            java.lang.reflect.Method r3 = u(r3, r4, r0, r5, r1)
            if (r3 == 0) goto L46
            return r3
        L46:
            r3 = 0
            return r3
    }

    public abstract java.util.Collection<Ei.InterfaceC1077j> n();

    public abstract java.util.Collection<Ei.InterfaceC1088v> o(p087dj.f r1);

    public abstract Ei.U p(int r1);

    public final java.util.Collection<p503yi.AbstractC6943p<?>> r(p288nj.l r8, yi.E.c r9) {
            r7 = this;
            java.lang.String r0 = "scope"
            kotlin.jvm.internal.l.g(r8, r0)
            java.lang.String r0 = "belonginess"
            kotlin.jvm.internal.l.g(r9, r0)
            yi.E$d r0 = new yi.E$d
            r0.<init>(r7)
            r7 = 0
            r1 = 3
            java.util.Collection r8 = nj.o.a.a(r8, r7, r1)
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r8 = r8.iterator()
        L20:
            boolean r2 = r8.hasNext()
            if (r2 == 0) goto L66
            java.lang.Object r2 = r8.next()
            Ei.k r2 = (Ei.InterfaceC1078k) r2
            boolean r3 = r2 instanceof Ei.InterfaceC1069b
            if (r3 == 0) goto L5f
            r3 = r2
            Ei.b r3 = (Ei.InterfaceC1069b) r3
            Ei.r r4 = r3.getVisibility()
            Ei.q$k r5 = Ei.C1084q.f3459h
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L5f
            Ei.b$a r3 = r3.getKind()
            r3.getClass()
            Ei.b$a r4 = Ei.InterfaceC1069b.a.FAKE_OVERRIDE
            r5 = 0
            r6 = 1
            if (r3 == r4) goto L4e
            r3 = r6
            goto L4f
        L4e:
            r3 = r5
        L4f:
            yi.E$c r4 = yi.E.c.DECLARED
            if (r9 != r4) goto L54
            r5 = r6
        L54:
            if (r3 != r5) goto L5f
            kotlin.Unit r3 = kotlin.Unit.f62964a
            java.lang.Object r2 = r2.D0(r0, r3)
            yi.p r2 = (p503yi.AbstractC6943p) r2
            goto L60
        L5f:
            r2 = r7
        L60:
            if (r2 == 0) goto L20
            r1.add(r2)
            goto L20
        L66:
            java.util.List r7 = p042bi.v.M0(r1)
            java.util.Collection r7 = (java.util.Collection) r7
            return r7
    }

    public java.lang.Class<?> s() {
            r2 = this;
            java.lang.Class r0 = r2.g()
            java.util.List<vi.d<? extends java.lang.Object>> r1 = Ki.C1633f.f11240a
            java.lang.String r1 = "<this>"
            kotlin.jvm.internal.l.g(r0, r1)
            java.util.Map<java.lang.Class<? extends java.lang.Object>, java.lang.Class<? extends java.lang.Object>> r1 = Ki.C1633f.f11242c
            java.lang.Object r0 = r1.get(r0)
            java.lang.Class r0 = (java.lang.Class) r0
            if (r0 != 0) goto L1a
            java.lang.Class r2 = r2.g()
            return r2
        L1a:
            return r0
    }

    public abstract java.util.Collection<Ei.U> t(p087dj.f r1);

    public final yi.E.b v(java.lang.String r7, boolean r8) {
            r6 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1 = 1
            r2 = r1
        L7:
            char r3 = r7.charAt(r2)
            r4 = 41
            if (r3 == r4) goto L4b
            r3 = r2
        L10:
            char r4 = r7.charAt(r3)
            r5 = 91
            if (r4 != r5) goto L1b
            int r3 = r3 + 1
            goto L10
        L1b:
            char r4 = r7.charAt(r3)
            java.lang.String r5 = "VZCBSIFJD"
            boolean r5 = Gj.A.G(r5, r4)
            if (r5 == 0) goto L2a
            int r3 = r3 + 1
            goto L36
        L2a:
            r3 = 76
            if (r4 != r3) goto L3f
            r3 = 4
            r4 = 59
            int r3 = Gj.A.N(r7, r4, r2, r3)
            int r3 = r3 + r1
        L36:
            java.lang.Class r2 = r6.w(r2, r3, r7)
            r0.add(r2)
            r2 = r3
            goto L7
        L3f:
            yi.h0 r6 = new yi.h0
            java.lang.String r8 = "Unknown type prefix in the method signature: "
            java.lang.String r7 = r8.concat(r7)
            r6.<init>(r7)
            throw r6
        L4b:
            if (r8 == 0) goto L57
            int r2 = r2 + r1
            int r8 = r7.length()
            java.lang.Class r6 = r6.w(r2, r8, r7)
            goto L58
        L57:
            r6 = 0
        L58:
            yi.E$b r7 = new yi.E$b
            r7.<init>(r6, r0)
            return r7
    }

    public final java.lang.Class w(int r3, int r4, java.lang.String r5) {
            r2 = this;
            char r0 = r5.charAt(r3)
            r1 = 70
            if (r0 == r1) goto L8e
            r1 = 76
            if (r0 == r1) goto L67
            r1 = 83
            if (r0 == r1) goto L64
            r1 = 86
            if (r0 == r1) goto L5c
            r1 = 73
            if (r0 == r1) goto L59
            r1 = 74
            if (r0 == r1) goto L56
            r1 = 90
            if (r0 == r1) goto L53
            r1 = 91
            if (r0 == r1) goto L3c
            switch(r0) {
                case 66: goto L39;
                case 67: goto L36;
                case 68: goto L33;
                default: goto L27;
            }
        L27:
            yi.h0 r2 = new yi.h0
            java.lang.String r3 = "Unknown type prefix in the method signature: "
            java.lang.String r3 = r3.concat(r5)
            r2.<init>(r3)
            throw r2
        L33:
            java.lang.Class r2 = java.lang.Double.TYPE
            return r2
        L36:
            java.lang.Class r2 = java.lang.Character.TYPE
            return r2
        L39:
            java.lang.Class r2 = java.lang.Byte.TYPE
            return r2
        L3c:
            int r3 = r3 + 1
            java.lang.Class r2 = r2.w(r3, r4, r5)
            dj.c r3 = p503yi.p0.f85781a
            java.lang.String r3 = "<this>"
            kotlin.jvm.internal.l.g(r2, r3)
            r3 = 0
            java.lang.Object r2 = java.lang.reflect.Array.newInstance(r2, r3)
            java.lang.Class r2 = r2.getClass()
            return r2
        L53:
            java.lang.Class r2 = java.lang.Boolean.TYPE
            return r2
        L56:
            java.lang.Class r2 = java.lang.Long.TYPE
            return r2
        L59:
            java.lang.Class r2 = java.lang.Integer.TYPE
            return r2
        L5c:
            java.lang.Class r2 = java.lang.Void.TYPE
            java.lang.String r3 = "TYPE"
            kotlin.jvm.internal.l.f(r2, r3)
            return r2
        L64:
            java.lang.Class r2 = java.lang.Short.TYPE
            return r2
        L67:
            java.lang.Class r2 = r2.g()
            java.lang.ClassLoader r2 = Ki.C1633f.d(r2)
            int r3 = r3 + 1
            int r4 = r4 + (-1)
            java.lang.String r3 = r5.substring(r3, r4)
            java.lang.String r4 = "substring(...)"
            kotlin.jvm.internal.l.f(r3, r4)
            r4 = 47
            r5 = 46
            java.lang.String r3 = Gj.w.C(r3, r4, r5)
            java.lang.Class r2 = r2.loadClass(r3)
            java.lang.String r3 = "loadClass(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            return r2
        L8e:
            java.lang.Class r2 = java.lang.Float.TYPE
            return r2
    }
}
