package p503yi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p087dj.c f85781a = null;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f85782a = null;

        static {
                Bi.p[] r0 = Bi.p.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                Bi.p r1 = Bi.p.BOOLEAN     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                Bi.p r1 = Bi.p.CHAR     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                Bi.p r1 = Bi.p.BYTE     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                Bi.p r1 = Bi.p.SHORT     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                Bi.p r1 = Bi.p.INT     // Catch: java.lang.NoSuchFieldError -> L34
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L34
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L34
            L34:
                Bi.p r1 = Bi.p.FLOAT     // Catch: java.lang.NoSuchFieldError -> L3d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3d
                r2 = 6
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L3d
            L3d:
                Bi.p r1 = Bi.p.LONG     // Catch: java.lang.NoSuchFieldError -> L46
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L46
                r2 = 7
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L46
            L46:
                Bi.p r1 = Bi.p.DOUBLE     // Catch: java.lang.NoSuchFieldError -> L50
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L50
                r2 = 8
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L50
            L50:
                yi.p0.a.f85782a = r0
                return
        }
    }

    static {
            dj.c r0 = new dj.c
            java.lang.String r1 = "kotlin.jvm.JvmStatic"
            r0.<init>(r1)
            p503yi.p0.f85781a = r0
            return
    }

    public static final p503yi.AbstractC6943p a(p445vi.c r1) {
            boolean r0 = r1 instanceof p503yi.AbstractC6943p
            if (r0 == 0) goto L8
            r0 = r1
            yi.p r0 = (p503yi.AbstractC6943p) r0
            goto L9
        L8:
            r0 = 0
        L9:
            if (r0 != 0) goto L17
            yi.H r0 = b(r1)
            if (r0 == 0) goto L12
            return r0
        L12:
            yi.a0 r1 = c(r1)
            return r1
        L17:
            return r0
    }

    public static final p503yi.H b(java.lang.Object r2) {
            boolean r0 = r2 instanceof p503yi.H
            r1 = 0
            if (r0 == 0) goto L9
            r0 = r2
            yi.H r0 = (p503yi.H) r0
            goto La
        L9:
            r0 = r1
        La:
            if (r0 != 0) goto L24
            boolean r0 = r2 instanceof kotlin.jvm.internal.C5266j
            if (r0 == 0) goto L13
            kotlin.jvm.internal.j r2 = (kotlin.jvm.internal.C5266j) r2
            goto L14
        L13:
            r2 = r1
        L14:
            if (r2 == 0) goto L1b
            vi.c r2 = r2.compute()
            goto L1c
        L1b:
            r2 = r1
        L1c:
            boolean r0 = r2 instanceof p503yi.H
            if (r0 == 0) goto L23
            yi.H r2 = (p503yi.H) r2
            return r2
        L23:
            return r1
        L24:
            return r0
    }

    public static final p503yi.a0<?> c(java.lang.Object r2) {
            boolean r0 = r2 instanceof p503yi.a0
            r1 = 0
            if (r0 == 0) goto L9
            r0 = r2
            yi.a0 r0 = (p503yi.a0) r0
            goto La
        L9:
            r0 = r1
        La:
            if (r0 != 0) goto L24
            boolean r0 = r2 instanceof kotlin.jvm.internal.A
            if (r0 == 0) goto L13
            kotlin.jvm.internal.A r2 = (kotlin.jvm.internal.A) r2
            goto L14
        L13:
            r2 = r1
        L14:
            if (r2 == 0) goto L1b
            vi.c r2 = r2.compute()
            goto L1c
        L1b:
            r2 = r1
        L1c:
            boolean r0 = r2 instanceof p503yi.a0
            if (r0 == 0) goto L23
            yi.a0 r2 = (p503yi.a0) r2
            return r2
        L23:
            return r1
        L24:
            return r0
    }

    public static final java.util.ArrayList d(Fi.a r7) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r7, r0)
            Fi.g r7 = r7.getAnnotations()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r7 = r7.iterator()
        L12:
            boolean r1 = r7.hasNext()
            if (r1 == 0) goto L4d
            java.lang.Object r1 = r7.next()
            Fi.b r1 = (Fi.b) r1
            Ei.b0 r2 = r1.h()
            boolean r3 = r2 instanceof Ji.b
            if (r3 == 0) goto L2b
            Ji.b r2 = (Ji.b) r2
            java.lang.annotation.Annotation r1 = r2.f9409b
            goto L47
        L2b:
            boolean r3 = r2 instanceof Ji.k.a
            if (r3 == 0) goto L43
            Ji.k$a r2 = (Ji.k.a) r2
            Ki.x r1 = r2.f9421b
            boolean r2 = r1 instanceof Ki.C1634g
            r3 = 0
            if (r2 == 0) goto L3b
            Ki.g r1 = (Ki.C1634g) r1
            goto L3c
        L3b:
            r1 = r3
        L3c:
            if (r1 == 0) goto L41
            java.lang.annotation.Annotation r1 = r1.f11244a
            goto L47
        L41:
            r1 = r3
            goto L47
        L43:
            java.lang.annotation.Annotation r1 = j(r1)
        L47:
            if (r1 == 0) goto L12
            r0.add(r1)
            goto L12
        L4d:
            boolean r7 = r0.isEmpty()
            if (r7 == 0) goto L55
            goto Lce
        L55:
            java.util.Iterator r7 = r0.iterator()
        L59:
            boolean r1 = r7.hasNext()
            if (r1 == 0) goto Lce
            java.lang.Object r1 = r7.next()
            java.lang.annotation.Annotation r1 = (java.lang.annotation.Annotation) r1
            vi.d r1 = p287ni.a.f(r1)
            java.lang.Class r1 = p287ni.a.h(r1)
            java.lang.String r1 = r1.getSimpleName()
            java.lang.String r2 = "Container"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L59
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            java.util.Iterator r0 = r0.iterator()
        L82:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto Lcd
            java.lang.Object r1 = r0.next()
            java.lang.annotation.Annotation r1 = (java.lang.annotation.Annotation) r1
            vi.d r3 = p287ni.a.f(r1)
            java.lang.Class r3 = p287ni.a.h(r3)
            java.lang.String r4 = r3.getSimpleName()
            boolean r4 = r4.equals(r2)
            if (r4 == 0) goto Lc3
            java.lang.Class<kotlin.jvm.internal.I> r4 = kotlin.jvm.internal.I.class
            java.lang.annotation.Annotation r4 = r3.getAnnotation(r4)
            if (r4 == 0) goto Lc3
            r4 = 0
            java.lang.Class[] r5 = new java.lang.Class[r4]
            java.lang.String r6 = "value"
            java.lang.reflect.Method r3 = r3.getDeclaredMethod(r6, r5)
            java.lang.Object[] r4 = new java.lang.Object[r4]
            java.lang.Object r1 = r3.invoke(r1, r4)
            java.lang.String r3 = "null cannot be cast to non-null type kotlin.Array<out kotlin.Annotation>"
            kotlin.jvm.internal.l.e(r1, r3)
            java.lang.annotation.Annotation[] r1 = (java.lang.annotation.Annotation[]) r1
            java.util.List r1 = p242la.C5335f0.d(r1)
            goto Lc7
        Lc3:
            java.util.List r1 = Bd.c.l(r1)
        Lc7:
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            p042bi.s.D(r1, r7)
            goto L82
        Lcd:
            return r7
        Lce:
            return r0
    }

    public static final java.lang.Object e(java.lang.reflect.Type r3) {
            java.lang.String r0 = "type"
            kotlin.jvm.internal.l.g(r3, r0)
            boolean r0 = r3 instanceof java.lang.Class
            if (r0 == 0) goto La2
            r0 = r3
            java.lang.Class r0 = (java.lang.Class) r0
            boolean r1 = r0.isPrimitive()
            if (r1 == 0) goto La2
            java.lang.Class r1 = java.lang.Boolean.TYPE
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L1d
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
            return r3
        L1d:
            java.lang.Class r1 = java.lang.Character.TYPE
            boolean r1 = r0.equals(r1)
            r2 = 0
            if (r1 == 0) goto L2b
            java.lang.Character r3 = java.lang.Character.valueOf(r2)
            return r3
        L2b:
            java.lang.Class r1 = java.lang.Byte.TYPE
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L38
            java.lang.Byte r3 = java.lang.Byte.valueOf(r2)
            return r3
        L38:
            java.lang.Class r1 = java.lang.Short.TYPE
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L45
            java.lang.Short r3 = java.lang.Short.valueOf(r2)
            return r3
        L45:
            java.lang.Class r1 = java.lang.Integer.TYPE
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L52
            java.lang.Integer r3 = java.lang.Integer.valueOf(r2)
            return r3
        L52:
            java.lang.Class r1 = java.lang.Float.TYPE
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L60
            r3 = 0
            java.lang.Float r3 = java.lang.Float.valueOf(r3)
            return r3
        L60:
            java.lang.Class r1 = java.lang.Long.TYPE
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L6f
            r0 = 0
            java.lang.Long r3 = java.lang.Long.valueOf(r0)
            return r3
        L6f:
            java.lang.Class r1 = java.lang.Double.TYPE
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L7e
            r0 = 0
            java.lang.Double r3 = java.lang.Double.valueOf(r0)
            return r3
        L7e:
            java.lang.Class r1 = java.lang.Void.TYPE
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L8e
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r0 = "Parameter with void type is illegal"
            r3.<init>(r0)
            throw r3
        L8e:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Unknown primitive: "
            r1.<init>(r2)
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            r0.<init>(r3)
            throw r0
        La2:
            r3 = 0
            return r3
    }

    public static final Ei.InterfaceC1068a f(java.lang.Class r12, ej.h.d r13, p021aj.c r14, p021aj.g r15, p021aj.a r16, p308oi.p r17) {
            r0 = r17
            java.lang.String r1 = "moduleAnchor"
            kotlin.jvm.internal.l.g(r12, r1)
            java.lang.String r1 = "proto"
            kotlin.jvm.internal.l.g(r13, r1)
            java.lang.String r1 = "nameResolver"
            kotlin.jvm.internal.l.g(r14, r1)
            java.lang.String r1 = "metadataVersion"
            r8 = r16
            kotlin.jvm.internal.l.g(r8, r1)
            java.lang.String r1 = "createDescriptor"
            kotlin.jvm.internal.l.g(r0, r1)
            Ji.j r12 = p503yi.i0.a(r12)
            boolean r1 = r13 instanceof Yi.h
            if (r1 == 0) goto L2c
            r1 = r13
            Yi.h r1 = (Yi.h) r1
            java.util.List<Yi.r> r1 = r1.f27176j
        L2a:
            r11 = r1
            goto L36
        L2c:
            boolean r1 = r13 instanceof Yi.m
            if (r1 == 0) goto L54
            r1 = r13
            Yi.m r1 = (Yi.m) r1
            java.util.List<Yi.r> r1 = r1.f27240j
            goto L2a
        L36:
            qj.n r2 = new qj.n
            qj.l r3 = r12.f9418a
            aj.h r7 = p021aj.h.f29181b
            kotlin.jvm.internal.l.d(r11)
            r9 = 0
            r10 = 0
            Ei.D r5 = r3.f74442b
            r4 = r14
            r6 = r15
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11)
            qj.E r12 = new qj.E
            r12.<init>(r2)
            java.lang.Object r12 = r0.invoke(r12, r13)
            Ei.a r12 = (Ei.InterfaceC1068a) r12
            return r12
        L54:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            java.lang.String r0 = "Unsupported message: "
            r14.<init>(r0)
            r14.append(r13)
            java.lang.String r13 = r14.toString()
            java.lang.String r13 = r13.toString()
            r12.<init>(r13)
            throw r12
    }

    public static final Ei.X g(Ei.InterfaceC1069b r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            Ei.X r0 = r1.L()
            if (r0 == 0) goto L1b
            Ei.k r1 = r1.d()
            java.lang.String r0 = "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor"
            kotlin.jvm.internal.l.e(r1, r0)
            Ei.e r1 = (Ei.InterfaceC1072e) r1
            Ei.X r1 = r1.H0()
            return r1
        L1b:
            r1 = 0
            return r1
    }

    public static final boolean h(p445vi.p r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            boolean r0 = r2 instanceof p503yi.e0
            if (r0 == 0) goto Lc
            yi.e0 r2 = (p503yi.e0) r2
            goto Ld
        Lc:
            r2 = 0
        Ld:
            r0 = 0
            if (r2 == 0) goto L1c
            uj.z r2 = r2.f85726a
            if (r2 == 0) goto L1c
            boolean r2 = p151gj.j.h(r2)
            r1 = 1
            if (r2 != r1) goto L1c
            return r1
        L1c:
            return r0
    }

    public static final java.lang.Class<?> i(java.lang.ClassLoader r4, p087dj.b r5, int r6) {
            java.lang.String r0 = Di.c.f2901a
            dj.c r0 = r5.a()
            dj.d r0 = r0.f56897a
            dj.b r0 = Di.c.f(r0)
            if (r0 != 0) goto Lf
            goto L10
        Lf:
            r5 = r0
        L10:
            dj.c r0 = r5.f56893a
            dj.d r0 = r0.f56897a
            java.lang.String r0 = r0.f56900a
            dj.c r5 = r5.f56894b
            dj.d r5 = r5.f56897a
            java.lang.String r5 = r5.f56900a
            java.lang.String r1 = "kotlin"
            boolean r1 = kotlin.jvm.internal.l.c(r0, r1)
            if (r1 == 0) goto L99
            int r1 = r5.hashCode()
            switch(r1) {
                case -901856463: goto L8d;
                case -763279523: goto L81;
                case -755911549: goto L75;
                case -74930671: goto L69;
                case 22374632: goto L5d;
                case 63537721: goto L51;
                case 601811914: goto L45;
                case 948852093: goto L39;
                case 2104330525: goto L2d;
                default: goto L2b;
            }
        L2b:
            goto L99
        L2d:
            java.lang.String r1 = "LongArray"
            boolean r1 = r5.equals(r1)
            if (r1 != 0) goto L36
            goto L99
        L36:
            java.lang.Class<long[]> r4 = long[].class
            return r4
        L39:
            java.lang.String r1 = "FloatArray"
            boolean r1 = r5.equals(r1)
            if (r1 != 0) goto L42
            goto L99
        L42:
            java.lang.Class<float[]> r4 = float[].class
            return r4
        L45:
            java.lang.String r1 = "IntArray"
            boolean r1 = r5.equals(r1)
            if (r1 != 0) goto L4e
            goto L99
        L4e:
            java.lang.Class<int[]> r4 = int[].class
            return r4
        L51:
            java.lang.String r1 = "Array"
            boolean r1 = r5.equals(r1)
            if (r1 != 0) goto L5a
            goto L99
        L5a:
            java.lang.Class<java.lang.Object[]> r4 = java.lang.Object[].class
            return r4
        L5d:
            java.lang.String r1 = "DoubleArray"
            boolean r1 = r5.equals(r1)
            if (r1 != 0) goto L66
            goto L99
        L66:
            java.lang.Class<double[]> r4 = double[].class
            return r4
        L69:
            java.lang.String r1 = "ByteArray"
            boolean r1 = r5.equals(r1)
            if (r1 != 0) goto L72
            goto L99
        L72:
            java.lang.Class<byte[]> r4 = byte[].class
            return r4
        L75:
            java.lang.String r1 = "CharArray"
            boolean r1 = r5.equals(r1)
            if (r1 != 0) goto L7e
            goto L99
        L7e:
            java.lang.Class<char[]> r4 = char[].class
            return r4
        L81:
            java.lang.String r1 = "ShortArray"
            boolean r1 = r5.equals(r1)
            if (r1 != 0) goto L8a
            goto L99
        L8a:
            java.lang.Class<short[]> r4 = short[].class
            return r4
        L8d:
            java.lang.String r1 = "BooleanArray"
            boolean r1 = r5.equals(r1)
            if (r1 != 0) goto L96
            goto L99
        L96:
            java.lang.Class<boolean[]> r4 = boolean[].class
            return r4
        L99:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            if (r6 <= 0) goto Lb0
            r2 = 0
        La1:
            if (r2 >= r6) goto Lab
            java.lang.String r3 = "["
            r1.append(r3)
            int r2 = r2 + 1
            goto La1
        Lab:
            java.lang.String r2 = "L"
            r1.append(r2)
        Lb0:
            int r2 = r0.length()
            if (r2 <= 0) goto Lbf
            java.lang.String r2 = "."
            java.lang.String r0 = r0.concat(r2)
            r1.append(r0)
        Lbf:
            r0 = 36
            r2 = 46
            java.lang.String r5 = Gj.w.C(r5, r2, r0)
            r1.append(r5)
            if (r6 <= 0) goto Ld1
            java.lang.String r5 = ";"
            r1.append(r5)
        Ld1:
            java.lang.String r5 = r1.toString()
            java.lang.Class r4 = Ji.e.i(r4, r5)
            return r4
    }

    public static final java.lang.annotation.Annotation j(Fi.b r7) {
            Ei.e r0 = p232kj.d.d(r7)
            r1 = 0
            if (r0 == 0) goto Lc
            java.lang.Class r0 = k(r0)
            goto Ld
        Lc:
            r0 = r1
        Ld:
            if (r0 == 0) goto L10
            goto L11
        L10:
            r0 = r1
        L11:
            if (r0 != 0) goto L14
            return r1
        L14:
            java.util.Map r7 = r7.a()
            java.util.Set r7 = r7.entrySet()
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r7 = r7.iterator()
        L27:
            boolean r3 = r7.hasNext()
            if (r3 == 0) goto L5f
            java.lang.Object r3 = r7.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r4 = r3.getKey()
            dj.f r4 = (p087dj.f) r4
            java.lang.Object r3 = r3.getValue()
            ij.g r3 = (p190ij.g) r3
            java.lang.ClassLoader r5 = r0.getClassLoader()
            java.lang.String r6 = "getClassLoader(...)"
            kotlin.jvm.internal.l.f(r5, r6)
            java.lang.Object r3 = l(r3, r5)
            if (r3 == 0) goto L58
            java.lang.String r4 = r4.e()
            kotlin.Pair r5 = new kotlin.Pair
            r5.<init>(r4, r3)
            goto L59
        L58:
            r5 = r1
        L59:
            if (r5 == 0) goto L27
            r2.add(r5)
            goto L27
        L5f:
            java.util.Map r7 = p042bi.H.y(r2)
            java.util.Set r1 = r7.keySet()
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.ArrayList r2 = new java.util.ArrayList
            r3 = 10
            int r3 = p042bi.p.A(r1, r3)
            r2.<init>(r3)
            java.util.Iterator r1 = r1.iterator()
        L78:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L8f
            java.lang.Object r3 = r1.next()
            java.lang.String r3 = (java.lang.String) r3
            r4 = 0
            java.lang.Class[] r4 = new java.lang.Class[r4]
            java.lang.reflect.Method r3 = r0.getDeclaredMethod(r3, r4)
            r2.add(r3)
            goto L78
        L8f:
            java.lang.Object r7 = p523zi.f.a(r0, r7, r2)
            java.lang.annotation.Annotation r7 = (java.lang.annotation.Annotation) r7
            return r7
    }

    public static final java.lang.Class<?> k(Ei.InterfaceC1072e r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            Ei.b0 r0 = r2.h()
            java.lang.String r1 = "getSource(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            boolean r1 = r0 instanceof Wi.w
            if (r1 == 0) goto L1b
            Wi.w r0 = (Wi.w) r0
            Wi.u r2 = r0.f25151b
            Ji.f r2 = (Ji.f) r2
            java.lang.Class<?> r2 = r2.f9412a
            return r2
        L1b:
            boolean r1 = r0 instanceof Ji.k.a
            if (r1 == 0) goto L2d
            Ji.k$a r0 = (Ji.k.a) r0
            Ki.x r2 = r0.f9421b
            java.lang.String r0 = "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.runtime.structure.ReflectJavaClass"
            kotlin.jvm.internal.l.e(r2, r0)
            Ki.t r2 = (Ki.t) r2
            java.lang.Class<?> r2 = r2.f11260a
            return r2
        L2d:
            dj.b r0 = p232kj.d.f(r2)
            if (r0 != 0) goto L35
            r2 = 0
            return r2
        L35:
            java.lang.Class r2 = r2.getClass()
            java.lang.ClassLoader r2 = Ki.C1633f.d(r2)
            r1 = 0
            java.lang.Class r2 = i(r2, r0, r1)
            return r2
    }

    public static final java.lang.Object l(p190ij.g<?> r6, java.lang.ClassLoader r7) {
            boolean r0 = r6 instanceof p190ij.C5078a
            if (r0 == 0) goto Lf
            ij.a r6 = (p190ij.C5078a) r6
            T r6 = r6.f59905a
            Fi.b r6 = (Fi.b) r6
            java.lang.annotation.Annotation r6 = j(r6)
            return r6
        Lf:
            boolean r0 = r6 instanceof p190ij.C5079b
            r1 = 0
            r2 = 0
            if (r0 == 0) goto L23a
            ij.b r6 = (p190ij.C5079b) r6
            boolean r0 = r6 instanceof p190ij.y
            if (r0 == 0) goto L1f
            r0 = r6
            ij.y r0 = (p190ij.y) r0
            goto L20
        L1f:
            r0 = r2
        L20:
            if (r0 == 0) goto L299
            uj.z r0 = r0.f59916c
            if (r0 != 0) goto L28
            goto L299
        L28:
            T r3 = r6.f59905a
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.ArrayList r4 = new java.util.ArrayList
            r5 = 10
            int r5 = p042bi.p.A(r3, r5)
            r4.<init>(r5)
            java.util.Iterator r3 = r3.iterator()
        L3b:
            boolean r5 = r3.hasNext()
            if (r5 == 0) goto L4f
            java.lang.Object r5 = r3.next()
            ij.g r5 = (p190ij.g) r5
            java.lang.Object r5 = l(r5, r7)
            r4.add(r5)
            goto L3b
        L4f:
            dj.f r3 = Bi.m.f1460e
            uj.Y r3 = r0.n0()
            Ei.h r3 = r3.d()
            if (r3 != 0) goto L5d
            r3 = r2
            goto L61
        L5d:
            Bi.p r3 = Bi.m.s(r3)
        L61:
            if (r3 != 0) goto L65
            r3 = -1
            goto L6d
        L65:
            int[] r5 = yi.p0.a.f85782a
            int r3 = r3.ordinal()
            r3 = r5[r3]
        L6d:
            T r6 = r6.f59905a
            switch(r3) {
                case -1: goto L170;
                case 0: goto L72;
                case 1: goto L151;
                case 2: goto L132;
                case 3: goto L113;
                case 4: goto Lf4;
                case 5: goto Ld5;
                case 6: goto Lb6;
                case 7: goto L97;
                case 8: goto L78;
                default: goto L72;
            }
        L72:
            ai.n r6 = new ai.n
            r6.<init>()
            throw r6
        L78:
            java.util.List r6 = (java.util.List) r6
            int r6 = r6.size()
            double[] r7 = new double[r6]
        L80:
            if (r1 >= r6) goto L96
            java.lang.Object r0 = r4.get(r1)
            java.lang.String r2 = "null cannot be cast to non-null type kotlin.Double"
            kotlin.jvm.internal.l.e(r0, r2)
            java.lang.Double r0 = (java.lang.Double) r0
            double r2 = r0.doubleValue()
            r7[r1] = r2
            int r1 = r1 + 1
            goto L80
        L96:
            return r7
        L97:
            java.util.List r6 = (java.util.List) r6
            int r6 = r6.size()
            long[] r7 = new long[r6]
        L9f:
            if (r1 >= r6) goto Lb5
            java.lang.Object r0 = r4.get(r1)
            java.lang.String r2 = "null cannot be cast to non-null type kotlin.Long"
            kotlin.jvm.internal.l.e(r0, r2)
            java.lang.Long r0 = (java.lang.Long) r0
            long r2 = r0.longValue()
            r7[r1] = r2
            int r1 = r1 + 1
            goto L9f
        Lb5:
            return r7
        Lb6:
            java.util.List r6 = (java.util.List) r6
            int r6 = r6.size()
            float[] r7 = new float[r6]
        Lbe:
            if (r1 >= r6) goto Ld4
            java.lang.Object r0 = r4.get(r1)
            java.lang.String r2 = "null cannot be cast to non-null type kotlin.Float"
            kotlin.jvm.internal.l.e(r0, r2)
            java.lang.Float r0 = (java.lang.Float) r0
            float r0 = r0.floatValue()
            r7[r1] = r0
            int r1 = r1 + 1
            goto Lbe
        Ld4:
            return r7
        Ld5:
            java.util.List r6 = (java.util.List) r6
            int r6 = r6.size()
            int[] r7 = new int[r6]
        Ldd:
            if (r1 >= r6) goto Lf3
            java.lang.Object r0 = r4.get(r1)
            java.lang.String r2 = "null cannot be cast to non-null type kotlin.Int"
            kotlin.jvm.internal.l.e(r0, r2)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r7[r1] = r0
            int r1 = r1 + 1
            goto Ldd
        Lf3:
            return r7
        Lf4:
            java.util.List r6 = (java.util.List) r6
            int r6 = r6.size()
            short[] r7 = new short[r6]
        Lfc:
            if (r1 >= r6) goto L112
            java.lang.Object r0 = r4.get(r1)
            java.lang.String r2 = "null cannot be cast to non-null type kotlin.Short"
            kotlin.jvm.internal.l.e(r0, r2)
            java.lang.Short r0 = (java.lang.Short) r0
            short r0 = r0.shortValue()
            r7[r1] = r0
            int r1 = r1 + 1
            goto Lfc
        L112:
            return r7
        L113:
            java.util.List r6 = (java.util.List) r6
            int r6 = r6.size()
            byte[] r7 = new byte[r6]
        L11b:
            if (r1 >= r6) goto L131
            java.lang.Object r0 = r4.get(r1)
            java.lang.String r2 = "null cannot be cast to non-null type kotlin.Byte"
            kotlin.jvm.internal.l.e(r0, r2)
            java.lang.Byte r0 = (java.lang.Byte) r0
            byte r0 = r0.byteValue()
            r7[r1] = r0
            int r1 = r1 + 1
            goto L11b
        L131:
            return r7
        L132:
            java.util.List r6 = (java.util.List) r6
            int r6 = r6.size()
            char[] r7 = new char[r6]
        L13a:
            if (r1 >= r6) goto L150
            java.lang.Object r0 = r4.get(r1)
            java.lang.String r2 = "null cannot be cast to non-null type kotlin.Char"
            kotlin.jvm.internal.l.e(r0, r2)
            java.lang.Character r0 = (java.lang.Character) r0
            char r0 = r0.charValue()
            r7[r1] = r0
            int r1 = r1 + 1
            goto L13a
        L150:
            return r7
        L151:
            java.util.List r6 = (java.util.List) r6
            int r6 = r6.size()
            boolean[] r7 = new boolean[r6]
        L159:
            if (r1 >= r6) goto L16f
            java.lang.Object r0 = r4.get(r1)
            java.lang.String r2 = "null cannot be cast to non-null type kotlin.Boolean"
            kotlin.jvm.internal.l.e(r0, r2)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r7[r1] = r0
            int r1 = r1 + 1
            goto L159
        L16f:
            return r7
        L170:
            boolean r3 = Bi.m.z(r0)
            if (r3 == 0) goto L222
            java.util.List r0 = r0.y()
            java.lang.Object r0 = p042bi.v.z0(r0)
            uj.d0 r0 = (p426uj.d0) r0
            uj.z r0 = r0.getType()
            java.lang.String r3 = "getType(...)"
            kotlin.jvm.internal.l.f(r0, r3)
            uj.Y r3 = r0.n0()
            Ei.h r3 = r3.d()
            boolean r5 = r3 instanceof Ei.InterfaceC1072e
            if (r5 == 0) goto L198
            Ei.e r3 = (Ei.InterfaceC1072e) r3
            goto L199
        L198:
            r3 = r2
        L199:
            if (r3 == 0) goto L20a
            boolean r0 = Bi.m.I(r0)
            if (r0 == 0) goto L1ba
            java.util.List r6 = (java.util.List) r6
            int r6 = r6.size()
            java.lang.String[] r7 = new java.lang.String[r6]
        L1a9:
            if (r1 >= r6) goto L1b9
            java.lang.Object r0 = r4.get(r1)
            java.lang.String r2 = "null cannot be cast to non-null type kotlin.String"
            kotlin.jvm.internal.l.e(r0, r2)
            r7[r1] = r0
            int r1 = r1 + 1
            goto L1a9
        L1b9:
            return r7
        L1ba:
            dj.d r0 = Bi.s.a.f1509Q
            boolean r0 = Bi.m.b(r3, r0)
            if (r0 == 0) goto L1db
            java.util.List r6 = (java.util.List) r6
            int r6 = r6.size()
            java.lang.Class[] r7 = new java.lang.Class[r6]
        L1ca:
            if (r1 >= r6) goto L1da
            java.lang.Object r0 = r4.get(r1)
            java.lang.String r2 = "null cannot be cast to non-null type java.lang.Class<*>"
            kotlin.jvm.internal.l.e(r0, r2)
            r7[r1] = r0
            int r1 = r1 + 1
            goto L1ca
        L1da:
            return r7
        L1db:
            dj.b r0 = p232kj.d.f(r3)
            if (r0 == 0) goto L299
            java.lang.Class r7 = i(r7, r0, r1)
            if (r7 != 0) goto L1e9
            goto L299
        L1e9:
            java.util.List r6 = (java.util.List) r6
            int r6 = r6.size()
            java.lang.Object r6 = java.lang.reflect.Array.newInstance(r7, r6)
            java.lang.String r7 = "null cannot be cast to non-null type kotlin.Array<in kotlin.Any?>"
            kotlin.jvm.internal.l.e(r6, r7)
            java.lang.Object[] r6 = (java.lang.Object[]) r6
            int r7 = r4.size()
        L1fe:
            if (r1 >= r7) goto L209
            java.lang.Object r0 = r4.get(r1)
            r6[r1] = r0
            int r1 = r1 + 1
            goto L1fe
        L209:
            return r6
        L20a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r1 = "Not a class type: "
            r7.<init>(r1)
            r7.append(r0)
            java.lang.String r7 = r7.toString()
            java.lang.String r7 = r7.toString()
            r6.<init>(r7)
            throw r6
        L222:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "Not an array type: "
            r6.<init>(r7)
            r6.append(r0)
            java.lang.String r6 = r6.toString()
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r6 = r6.toString()
            r7.<init>(r6)
            throw r7
        L23a:
            boolean r0 = r6 instanceof p190ij.j
            if (r0 == 0) goto L25f
            ij.j r6 = (p190ij.j) r6
            T r6 = r6.f59905a
            kotlin.Pair r6 = (kotlin.Pair) r6
            java.lang.Object r0 = r6.component1()
            dj.b r0 = (p087dj.b) r0
            java.lang.Object r6 = r6.component2()
            dj.f r6 = (p087dj.f) r6
            java.lang.Class r7 = i(r7, r0, r1)
            if (r7 == 0) goto L299
            java.lang.String r6 = r6.e()
            java.lang.Enum r6 = java.lang.Enum.valueOf(r7, r6)
            return r6
        L25f:
            boolean r0 = r6 instanceof p190ij.t
            if (r0 == 0) goto L2a0
            ij.t r6 = (p190ij.t) r6
            T r6 = r6.f59905a
            ij.t$a r6 = (ij.t.a) r6
            boolean r0 = r6 instanceof ij.t.a.b
            if (r0 == 0) goto L27a
            ij.t$a$b r6 = (ij.t.a.b) r6
            ij.f r6 = r6.f59915a
            dj.b r0 = r6.f59903a
            int r6 = r6.f59904b
            java.lang.Class r6 = i(r7, r0, r6)
            return r6
        L27a:
            boolean r7 = r6 instanceof ij.t.a.C0711a
            if (r7 == 0) goto L29a
            ij.t$a$a r6 = (ij.t.a.C0711a) r6
            uj.z r6 = r6.f59914a
            uj.Y r6 = r6.n0()
            Ei.h r6 = r6.d()
            boolean r7 = r6 instanceof Ei.InterfaceC1072e
            if (r7 == 0) goto L291
            Ei.e r6 = (Ei.InterfaceC1072e) r6
            goto L292
        L291:
            r6 = r2
        L292:
            if (r6 == 0) goto L299
            java.lang.Class r6 = k(r6)
            return r6
        L299:
            return r2
        L29a:
            ai.n r6 = new ai.n
            r6.<init>()
            throw r6
        L2a0:
            boolean r7 = r6 instanceof p190ij.k
            if (r7 != 0) goto L2ae
            boolean r7 = r6 instanceof p190ij.v
            if (r7 == 0) goto L2a9
            return r2
        L2a9:
            java.lang.Object r6 = r6.b()
            return r6
        L2ae:
            return r2
    }
}
