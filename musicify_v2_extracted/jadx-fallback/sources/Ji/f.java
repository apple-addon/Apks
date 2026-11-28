package Ji;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f implements Wi.u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Class<?> f9412a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Xi.a f9413b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static Ji.f a(java.lang.Class r14) {
                java.lang.String r0 = "klass"
                kotlin.jvm.internal.l.g(r14, r0)
                Xi.b r0 = new Xi.b
                r0.<init>()
                r1 = 0
                r0.f26443a = r1
                r0.f26444b = r1
                r2 = 0
                r0.f26445c = r2
                r0.f26446d = r1
                r0.f26447e = r1
                r0.f26448f = r1
                r0.f26449g = r1
                r0.f26450h = r1
                java.lang.annotation.Annotation[] r3 = r14.getDeclaredAnnotations()
                kotlin.jvm.internal.b r3 = D1.c.s(r3)
            L24:
                boolean r4 = r3.hasNext()
                if (r4 == 0) goto L82
                java.lang.Object r4 = r3.next()
                java.lang.annotation.Annotation r4 = (java.lang.annotation.Annotation) r4
                kotlin.jvm.internal.l.d(r4)
                vi.d r5 = p287ni.a.f(r4)
                java.lang.Class r5 = p287ni.a.h(r5)
                dj.b r6 = Ki.C1633f.a(r5)
                dj.c r7 = r6.a()
                dj.c r8 = Ni.B.f13453a
                boolean r8 = r7.equals(r8)
                if (r8 == 0) goto L51
                Xi.b$b r6 = new Xi.b$b
                r6.<init>(r0)
                goto L7c
            L51:
                dj.c r8 = Ni.B.f13466o
                boolean r7 = r7.equals(r8)
                if (r7 == 0) goto L5f
                Xi.b$c r6 = new Xi.b$c
                r6.<init>(r0)
                goto L7c
            L5f:
                boolean r7 = Xi.b.f26441i
                if (r7 == 0) goto L64
                goto L7b
            L64:
                Xi.a$a r7 = r0.f26449g
                if (r7 == 0) goto L69
                goto L7b
            L69:
                java.util.HashMap r7 = Xi.b.f26442j
                java.lang.Object r6 = r7.get(r6)
                Xi.a$a r6 = (Xi.a.EnumC0281a) r6
                if (r6 == 0) goto L7b
                r0.f26449g = r6
                Xi.b$d r6 = new Xi.b$d
                r6.<init>(r0)
                goto L7c
            L7b:
                r6 = r1
            L7c:
                if (r6 == 0) goto L24
                Ji.c.c(r6, r4, r5)
                goto L24
            L82:
                Ji.f r3 = new Ji.f
                cj.e r4 = p065cj.e.f37353g
                Xi.a$a r5 = r0.f26449g
                if (r5 == 0) goto Ld6
                int[] r5 = r0.f26443a
                if (r5 != 0) goto L8f
                goto Ld6
            L8f:
                cj.e r8 = new cj.e
                int[] r5 = r0.f26443a
                int r6 = r0.f26445c
                r6 = r6 & 8
                if (r6 == 0) goto L9a
                r2 = 1
            L9a:
                r8.<init>(r5, r2)
                boolean r2 = r8.b(r4)
                if (r2 != 0) goto Laa
                java.lang.String[] r2 = r0.f26446d
                r0.f26448f = r2
                r0.f26446d = r1
                goto Lbd
            Laa:
                Xi.a$a r2 = r0.f26449g
                Xi.a$a r4 = Xi.a.EnumC0281a.CLASS
                if (r2 == r4) goto Lb8
                Xi.a$a r4 = Xi.a.EnumC0281a.FILE_FACADE
                if (r2 == r4) goto Lb8
                Xi.a$a r4 = Xi.a.EnumC0281a.MULTIFILE_CLASS_PART
                if (r2 != r4) goto Lbd
            Lb8:
                java.lang.String[] r2 = r0.f26446d
                if (r2 != 0) goto Lbd
                goto Ld6
            Lbd:
                java.lang.String[] r2 = r0.f26450h
                if (r2 == 0) goto Lc4
                p065cj.a.a(r2)
            Lc4:
                Xi.a r6 = new Xi.a
                Xi.a$a r7 = r0.f26449g
                java.lang.String[] r9 = r0.f26446d
                java.lang.String[] r10 = r0.f26448f
                java.lang.String[] r11 = r0.f26447e
                java.lang.String r12 = r0.f26444b
                int r13 = r0.f26445c
                r6.<init>(r7, r8, r9, r10, r11, r12, r13)
                goto Ld7
            Ld6:
                r6 = r1
            Ld7:
                if (r6 != 0) goto Lda
                return r1
            Lda:
                r3.<init>(r14, r6)
                return r3
        }
    }

    public f() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public f(java.lang.Class r1, Xi.a r2) {
            r0 = this;
            r0.<init>()
            r0.f9412a = r1
            r0.f9413b = r2
            return
    }

    @Override // Wi.u
    public final void a(Wi.u.c r2) {
            r1 = this;
            java.lang.String r0 = "klass"
            java.lang.Class<?> r1 = r1.f9412a
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.annotation.Annotation[] r1 = r1.getDeclaredAnnotations()
            kotlin.jvm.internal.b r1 = D1.c.s(r1)
        Lf:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L22
            java.lang.Object r0 = r1.next()
            java.lang.annotation.Annotation r0 = (java.lang.annotation.Annotation) r0
            kotlin.jvm.internal.l.d(r0)
            Ji.c.b(r2, r0)
            goto Lf
        L22:
            r2.a()
            return
    }

    @Override // Wi.u
    public final Xi.a b() {
            r0 = this;
            Xi.a r0 = r0.f9413b
            return r0
    }

    @Override // Wi.u
    public final void c(Wi.C2673d r17) {
            r16 = this;
            r0 = r17
            r1 = r16
            java.lang.Class<?> r1 = r1.f9412a
            java.lang.String r2 = "klass"
            kotlin.jvm.internal.l.g(r1, r2)
            java.lang.reflect.Method[] r2 = r1.getDeclaredMethods()
            kotlin.jvm.internal.b r2 = D1.c.s(r2)
        L13:
            boolean r3 = r2.hasNext()
            java.lang.String r5 = "toString(...)"
            java.lang.String r6 = "("
            if (r3 == 0) goto Lce
            java.lang.Object r3 = r2.next()
            java.lang.reflect.Method r3 = (java.lang.reflect.Method) r3
            java.lang.String r7 = r3.getName()
            dj.f r7 = p087dj.f.o(r7)
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>(r6)
            java.lang.Class[] r6 = r3.getParameterTypes()
            kotlin.jvm.internal.b r6 = D1.c.s(r6)
        L38:
            boolean r9 = r6.hasNext()
            if (r9 == 0) goto L4f
            java.lang.Object r9 = r6.next()
            java.lang.Class r9 = (java.lang.Class) r9
            kotlin.jvm.internal.l.d(r9)
            java.lang.String r9 = Ki.C1633f.b(r9)
            r8.append(r9)
            goto L38
        L4f:
            java.lang.String r6 = ")"
            r8.append(r6)
            java.lang.Class r6 = r3.getReturnType()
            java.lang.String r9 = "getReturnType(...)"
            kotlin.jvm.internal.l.f(r6, r9)
            java.lang.String r6 = Ki.C1633f.b(r6)
            r8.append(r6)
            java.lang.String r6 = r8.toString()
            kotlin.jvm.internal.l.f(r6, r5)
            Wi.d$a r5 = r0.a(r7, r6)
            java.lang.annotation.Annotation[] r6 = r3.getDeclaredAnnotations()
            kotlin.jvm.internal.b r6 = D1.c.s(r6)
        L77:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L8a
            java.lang.Object r7 = r6.next()
            java.lang.annotation.Annotation r7 = (java.lang.annotation.Annotation) r7
            kotlin.jvm.internal.l.d(r7)
            Ji.c.b(r5, r7)
            goto L77
        L8a:
            java.lang.annotation.Annotation[][] r3 = r3.getParameterAnnotations()
            java.lang.String r6 = "getParameterAnnotations(...)"
            kotlin.jvm.internal.l.f(r3, r6)
            java.lang.annotation.Annotation[][] r3 = (java.lang.annotation.Annotation[][]) r3
            int r6 = r3.length
            r4 = 0
        L97:
            if (r4 >= r6) goto Lc9
            r7 = r3[r4]
            kotlin.jvm.internal.b r7 = D1.c.s(r7)
        L9f:
            boolean r8 = r7.hasNext()
            if (r8 == 0) goto Lc6
            java.lang.Object r8 = r7.next()
            java.lang.annotation.Annotation r8 = (java.lang.annotation.Annotation) r8
            vi.d r9 = p287ni.a.f(r8)
            java.lang.Class r9 = p287ni.a.h(r9)
            dj.b r10 = Ki.C1633f.a(r9)
            Ji.b r11 = new Ji.b
            r11.<init>(r8)
            Wi.k r10 = r5.c(r4, r10, r11)
            if (r10 == 0) goto L9f
            Ji.c.c(r10, r8, r9)
            goto L9f
        Lc6:
            int r4 = r4 + 1
            goto L97
        Lc9:
            r5.a()
            goto L13
        Lce:
            java.lang.reflect.Constructor[] r2 = r1.getDeclaredConstructors()
            kotlin.jvm.internal.b r2 = D1.c.s(r2)
        Ld6:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L183
            java.lang.Object r3 = r2.next()
            java.lang.reflect.Constructor r3 = (java.lang.reflect.Constructor) r3
            dj.f r7 = p087dj.h.f56913e
            kotlin.jvm.internal.l.d(r3)
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>(r6)
            java.lang.Class[] r9 = r3.getParameterTypes()
            kotlin.jvm.internal.b r9 = D1.c.s(r9)
        Lf4:
            boolean r10 = r9.hasNext()
            if (r10 == 0) goto L10b
            java.lang.Object r10 = r9.next()
            java.lang.Class r10 = (java.lang.Class) r10
            kotlin.jvm.internal.l.d(r10)
            java.lang.String r10 = Ki.C1633f.b(r10)
            r8.append(r10)
            goto Lf4
        L10b:
            java.lang.String r9 = ")V"
            r8.append(r9)
            java.lang.String r8 = r8.toString()
            kotlin.jvm.internal.l.f(r8, r5)
            Wi.d$a r7 = r0.a(r7, r8)
            java.lang.annotation.Annotation[] r8 = r3.getDeclaredAnnotations()
            kotlin.jvm.internal.b r8 = D1.c.s(r8)
        L123:
            boolean r9 = r8.hasNext()
            if (r9 == 0) goto L136
            java.lang.Object r9 = r8.next()
            java.lang.annotation.Annotation r9 = (java.lang.annotation.Annotation) r9
            kotlin.jvm.internal.l.d(r9)
            Ji.c.b(r7, r9)
            goto L123
        L136:
            java.lang.annotation.Annotation[][] r8 = r3.getParameterAnnotations()
            kotlin.jvm.internal.l.d(r8)
            int r9 = r8.length
            if (r9 != 0) goto L141
            goto L17e
        L141:
            java.lang.Class[] r3 = r3.getParameterTypes()
            int r3 = r3.length
            int r9 = r8.length
            int r3 = r3 - r9
            int r9 = r8.length
            r10 = 0
        L14a:
            if (r10 >= r9) goto L17e
            r11 = r8[r10]
            kotlin.jvm.internal.b r11 = D1.c.s(r11)
        L152:
            boolean r12 = r11.hasNext()
            if (r12 == 0) goto L17b
            java.lang.Object r12 = r11.next()
            java.lang.annotation.Annotation r12 = (java.lang.annotation.Annotation) r12
            vi.d r13 = p287ni.a.f(r12)
            java.lang.Class r13 = p287ni.a.h(r13)
            int r14 = r10 + r3
            dj.b r15 = Ki.C1633f.a(r13)
            Ji.b r4 = new Ji.b
            r4.<init>(r12)
            Wi.k r4 = r7.c(r14, r15, r4)
            if (r4 == 0) goto L152
            Ji.c.c(r4, r12, r13)
            goto L152
        L17b:
            int r10 = r10 + 1
            goto L14a
        L17e:
            r7.a()
            goto Ld6
        L183:
            java.lang.reflect.Field[] r1 = r1.getDeclaredFields()
            kotlin.jvm.internal.b r1 = D1.c.s(r1)
        L18b:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L219
            java.lang.Object r2 = r1.next()
            java.lang.reflect.Field r2 = (java.lang.reflect.Field) r2
            java.lang.String r3 = r2.getName()
            dj.f r3 = p087dj.f.o(r3)
            java.lang.Class r4 = r2.getType()
            java.lang.String r5 = "getType(...)"
            kotlin.jvm.internal.l.f(r4, r5)
            java.lang.String r4 = Ki.C1633f.b(r4)
            java.lang.String r5 = "desc"
            kotlin.jvm.internal.l.g(r4, r5)
            java.lang.String r3 = r3.e()
            java.lang.String r5 = "asString(...)"
            kotlin.jvm.internal.l.f(r3, r5)
            Wi.x r5 = new Wi.x
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            r6.append(r3)
            r3 = 35
            r6.append(r3)
            r6.append(r4)
            java.lang.String r3 = r6.toString()
            r5.<init>(r3)
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.lang.annotation.Annotation[] r2 = r2.getDeclaredAnnotations()
            kotlin.jvm.internal.b r2 = D1.c.s(r2)
        L1e0:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L20c
            java.lang.Object r4 = r2.next()
            java.lang.annotation.Annotation r4 = (java.lang.annotation.Annotation) r4
            kotlin.jvm.internal.l.d(r4)
            vi.d r6 = p287ni.a.f(r4)
            java.lang.Class r6 = p287ni.a.h(r6)
            dj.b r7 = Ki.C1633f.a(r6)
            Ji.b r8 = new Ji.b
            r8.<init>(r4)
            Wi.e<java.lang.Object, java.lang.Object> r9 = r0.f25085a
            Wi.k r7 = r9.q(r7, r8, r3)
            if (r7 == 0) goto L1e0
            Ji.c.c(r7, r4, r6)
            goto L1e0
        L20c:
            boolean r2 = r3.isEmpty()
            if (r2 != 0) goto L18b
            java.util.HashMap<Wi.x, java.util.List<java.lang.Object>> r2 = r0.f25086b
            r2.put(r5, r3)
            goto L18b
        L219:
            return
    }

    @Override // Wi.u
    public final p087dj.b e() {
            r0 = this;
            java.lang.Class<?> r0 = r0.f9412a
            dj.b r0 = Ki.C1633f.a(r0)
            return r0
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof Ji.f
            if (r0 == 0) goto L12
            Ji.f r2 = (Ji.f) r2
            java.lang.Class<?> r2 = r2.f9412a
            java.lang.Class<?> r1 = r1.f9412a
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            if (r1 == 0) goto L12
            r1 = 1
            return r1
        L12:
            r1 = 0
            return r1
    }

    @Override // Wi.u
    public final java.lang.String getLocation() {
            r2 = this;
            java.lang.Class<?> r2 = r2.f9412a
            java.lang.String r2 = r2.getName()
            r0 = 46
            r1 = 47
            java.lang.String r2 = Gj.w.C(r2, r0, r1)
            java.lang.String r0 = ".class"
            java.lang.String r2 = r2.concat(r0)
            return r2
    }

    public final int hashCode() {
            r0 = this;
            java.lang.Class<?> r0 = r0.f9412a
            int r0 = r0.hashCode()
            return r0
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.Class<Ji.f> r1 = Ji.f.class
            java.lang.String r2 = ": "
            J3.I.b(r1, r0, r2)
            java.lang.Class<?> r3 = r3.f9412a
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }
}
