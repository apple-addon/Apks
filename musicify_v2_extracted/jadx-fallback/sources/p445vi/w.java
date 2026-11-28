package p445vi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class w {

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f77896a = null;

        static {
                vi.s[] r0 = p445vi.s.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                vi.s r1 = p445vi.s.IN     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                vi.s r1 = p445vi.s.INVARIANT     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                vi.s r1 = p445vi.s.OUT     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                vi.w.a.f77896a = r0
                return
        }
    }

    public static final java.lang.String a(java.lang.reflect.Type r2) {
            boolean r0 = r2 instanceof java.lang.Class
            if (r0 == 0) goto L3c
            r0 = r2
            java.lang.Class r0 = (java.lang.Class) r0
            boolean r1 = r0.isArray()
            if (r1 == 0) goto L37
            vi.x r0 = p445vi.x.f77897a
            Fj.i r2 = Fj.p.x(r0, r2)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.Object r1 = Fj.t.G(r2)
            java.lang.Class r1 = (java.lang.Class) r1
            java.lang.String r1 = r1.getName()
            r0.append(r1)
            java.lang.String r1 = "[]"
            int r2 = Fj.t.z(r2)
            java.lang.String r2 = Gj.w.A(r2, r1)
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
        L37:
            java.lang.String r2 = r0.getName()
            return r2
        L3c:
            java.lang.String r2 = r2.toString()
            return r2
    }

    public static final java.lang.reflect.Type b(p445vi.p r3, boolean r4) {
            vi.e r0 = r3.a()
            boolean r1 = r0 instanceof p445vi.q
            if (r1 == 0) goto L10
            vi.v r3 = new vi.v
            vi.q r0 = (p445vi.q) r0
            r3.<init>(r0)
            return r3
        L10:
            boolean r1 = r0 instanceof p445vi.d
            if (r1 == 0) goto L94
            vi.d r0 = (p445vi.d) r0
            if (r4 == 0) goto L1d
            java.lang.Class r4 = p287ni.a.i(r0)
            goto L21
        L1d:
            java.lang.Class r4 = p287ni.a.h(r0)
        L21:
            java.util.List r0 = r3.getArguments()
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto L2c
            goto L7a
        L2c:
            boolean r1 = r4.isArray()
            if (r1 == 0) goto L8f
            java.lang.Class r1 = r4.getComponentType()
            boolean r1 = r1.isPrimitive()
            if (r1 == 0) goto L3d
            goto L7a
        L3d:
            java.lang.Object r0 = p042bi.v.B0(r0)
            vi.r r0 = (p445vi.r) r0
            if (r0 == 0) goto L7b
            r3 = -1
            vi.s r1 = r0.f77888a
            if (r1 != 0) goto L4c
            r1 = r3
            goto L54
        L4c:
            int[] r2 = vi.w.a.f77896a
            int r1 = r1.ordinal()
            r1 = r2[r1]
        L54:
            if (r1 == r3) goto L7a
            r3 = 1
            if (r1 == r3) goto L7a
            r3 = 2
            if (r1 == r3) goto L66
            r3 = 3
            if (r1 != r3) goto L60
            goto L66
        L60:
            ai.n r3 = new ai.n
            r3.<init>()
            throw r3
        L66:
            yi.e0 r3 = r0.f77889b
            kotlin.jvm.internal.l.d(r3)
            r0 = 0
            java.lang.reflect.Type r3 = b(r3, r0)
            boolean r0 = r3 instanceof java.lang.Class
            if (r0 == 0) goto L75
            goto L7a
        L75:
            vi.a r4 = new vi.a
            r4.<init>(r3)
        L7a:
            return r4
        L7b:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "kotlin.Array must have exactly one type argument: "
            r0.<init>(r1)
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            r4.<init>(r3)
            throw r4
        L8f:
            vi.u r3 = c(r0, r4)
            return r3
        L94:
            java.lang.UnsupportedOperationException r4 = new java.lang.UnsupportedOperationException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Unsupported type classifier: "
            r0.<init>(r1)
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            r4.<init>(r3)
            throw r4
    }

    public static final p445vi.u c(java.util.List r4, java.lang.Class r5) {
            java.lang.Class r0 = r5.getDeclaringClass()
            r1 = 10
            if (r0 != 0) goto L32
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = p042bi.p.A(r4, r1)
            r0.<init>(r1)
            java.util.Iterator r4 = r4.iterator()
        L17:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L2b
            java.lang.Object r1 = r4.next()
            vi.r r1 = (p445vi.r) r1
            java.lang.reflect.Type r1 = d(r1)
            r0.add(r1)
            goto L17
        L2b:
            vi.u r4 = new vi.u
            r1 = 0
            r4.<init>(r5, r1, r0)
            return r4
        L32:
            int r2 = r5.getModifiers()
            boolean r2 = java.lang.reflect.Modifier.isStatic(r2)
            if (r2 == 0) goto L65
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.ArrayList r2 = new java.util.ArrayList
            int r1 = p042bi.p.A(r4, r1)
            r2.<init>(r1)
            java.util.Iterator r4 = r4.iterator()
        L4b:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L5f
            java.lang.Object r1 = r4.next()
            vi.r r1 = (p445vi.r) r1
            java.lang.reflect.Type r1 = d(r1)
            r2.add(r1)
            goto L4b
        L5f:
            vi.u r4 = new vi.u
            r4.<init>(r5, r0, r2)
            return r4
        L65:
            java.lang.reflect.TypeVariable[] r2 = r5.getTypeParameters()
            int r2 = r2.length
            int r3 = r4.size()
            java.util.List r3 = r4.subList(r2, r3)
            vi.u r0 = c(r3, r0)
            r3 = 0
            java.util.List r4 = r4.subList(r3, r2)
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.ArrayList r2 = new java.util.ArrayList
            int r1 = p042bi.p.A(r4, r1)
            r2.<init>(r1)
            java.util.Iterator r4 = r4.iterator()
        L8a:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L9e
            java.lang.Object r1 = r4.next()
            vi.r r1 = (p445vi.r) r1
            java.lang.reflect.Type r1 = d(r1)
            r2.add(r1)
            goto L8a
        L9e:
            vi.u r4 = new vi.u
            r4.<init>(r5, r0, r2)
            return r4
    }

    public static final java.lang.reflect.Type d(p445vi.r r4) {
            vi.s r0 = r4.f77888a
            if (r0 != 0) goto L7
            vi.y r4 = p445vi.y.f77898c
            return r4
        L7:
            yi.e0 r4 = r4.f77889b
            kotlin.jvm.internal.l.d(r4)
            int[] r1 = vi.w.a.f77896a
            int r0 = r0.ordinal()
            r0 = r1[r0]
            r1 = 0
            r2 = 1
            if (r0 == r2) goto L33
            r3 = 2
            if (r0 == r3) goto L2e
            r3 = 3
            if (r0 != r3) goto L28
            vi.y r0 = new vi.y
            java.lang.reflect.Type r4 = b(r4, r2)
            r0.<init>(r4, r1)
            return r0
        L28:
            ai.n r4 = new ai.n
            r4.<init>()
            throw r4
        L2e:
            java.lang.reflect.Type r4 = b(r4, r2)
            return r4
        L33:
            vi.y r0 = new vi.y
            java.lang.reflect.Type r4 = b(r4, r2)
            r0.<init>(r1, r4)
            return r0
    }
}
