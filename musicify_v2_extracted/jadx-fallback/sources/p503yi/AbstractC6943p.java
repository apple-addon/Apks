package p503yi;

/* JADX INFO: renamed from: yi.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC6943p<R> implements p445vi.c<R>, p503yi.g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final yi.j0.a<java.util.List<java.lang.annotation.Annotation>> f85775a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final yi.j0.a<java.util.ArrayList<p445vi.k>> f85776b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final yi.j0.a<p503yi.e0> f85777c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final yi.j0.a<java.util.List<p503yi.f0>> f85778d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final yi.j0.a<java.lang.Object[]> f85779e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.lang.Object f85780f;

    /* JADX INFO: renamed from: yi.p$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements java.util.Comparator {
        @Override // java.util.Comparator
        public final int compare(T r1, T r2) {
                r0 = this;
                vi.k r1 = (p445vi.k) r1
                java.lang.String r0 = r1.getName()
                vi.k r2 = (p445vi.k) r2
                java.lang.String r1 = r2.getName()
                int r0 = com.apple.android.music.library3.librarypin.o.g(r0, r1)
                return r0
        }
    }

    public AbstractC6943p() {
            r3 = this;
            r3.<init>()
            Ri.j r0 = new Ri.j
            r1 = 3
            r0.<init>(r3, r1)
            r1 = 0
            yi.j0$a r0 = p503yi.j0.a(r1, r0)
            r3.f85775a = r0
            com.apple.android.music.library3.p0 r0 = new com.apple.android.music.library3.p0
            r2 = 2
            r0.<init>(r3, r2)
            yi.j0$a r0 = p503yi.j0.a(r1, r0)
            r3.f85776b = r0
            Ri.l r0 = new Ri.l
            r2 = 3
            r0.<init>(r3, r2)
            yi.j0$a r0 = p503yi.j0.a(r1, r0)
            r3.f85777c = r0
            Ri.m r0 = new Ri.m
            r2 = 2
            r0.<init>(r3, r2)
            yi.j0$a r0 = p503yi.j0.a(r1, r0)
            r3.f85778d = r0
            yi.m r0 = new yi.m
            r0.<init>(r3)
            yi.j0$a r0 = p503yi.j0.a(r1, r0)
            r3.f85779e = r0
            ai.m r0 = p020ai.m.PUBLICATION
            Bi.j r1 = new Bi.j
            r2 = 2
            r1.<init>(r3, r2)
            ai.k r0 = p020ai.l.a(r0, r1)
            r3.f85780f = r0
            return
    }

    public static java.lang.Object m(p445vi.p r3) {
            vi.d r3 = Gj.p.g(r3)
            java.lang.Class r3 = p287ni.a.h(r3)
            boolean r0 = r3.isArray()
            if (r0 == 0) goto L1d
            java.lang.Class r3 = r3.getComponentType()
            r0 = 0
            java.lang.Object r3 = java.lang.reflect.Array.newInstance(r3, r0)
            java.lang.String r0 = "run(...)"
            kotlin.jvm.internal.l.f(r3, r0)
            return r3
        L1d:
            yi.h0 r0 = new yi.h0
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Cannot instantiate the default empty array of type "
            r1.<init>(r2)
            java.lang.String r3 = r3.getSimpleName()
            r1.append(r3)
            java.lang.String r3 = ", because it is not an array type"
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            r0.<init>(r3)
            throw r0
    }

    @Override // p445vi.c
    public final R call(java.lang.Object... r2) {
            r1 = this;
            java.lang.String r0 = "args"
            kotlin.jvm.internal.l.g(r2, r0)
            zi.h r1 = r1.n()     // Catch: java.lang.IllegalAccessException -> Le
            java.lang.Object r1 = r1.call(r2)     // Catch: java.lang.IllegalAccessException -> Le
            return r1
        Le:
            r1 = move-exception
            wi.a r2 = new wi.a
            r2.<init>(r1)
            throw r2
    }

    @Override // p445vi.c
    public final R callBy(java.util.Map<p445vi.k, ? extends java.lang.Object> r19) {
            r18 = this;
            r0 = r18
            r1 = r19
            java.lang.String r2 = "args"
            kotlin.jvm.internal.l.g(r1, r2)
            boolean r2 = r0.t()
            java.lang.String r3 = "This callable does not support a default call: "
            r4 = 0
            java.lang.String r5 = "No argument provided for a required parameter: "
            r6 = 0
            if (r2 == 0) goto Lb6
            java.util.List r2 = r0.getParameters()
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.ArrayList r7 = new java.util.ArrayList
            r8 = 10
            int r8 = p042bi.p.A(r2, r8)
            r7.<init>(r8)
            java.util.Iterator r2 = r2.iterator()
        L2a:
            boolean r8 = r2.hasNext()
            if (r8 == 0) goto L88
            java.lang.Object r8 = r2.next()
            vi.k r8 = (p445vi.k) r8
            boolean r9 = r1.containsKey(r8)
            if (r9 == 0) goto L5c
            java.lang.Object r9 = r1.get(r8)
            if (r9 == 0) goto L43
            goto L72
        L43:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Annotation argument value cannot be null ("
            r1.<init>(r2)
            r1.append(r8)
            r2 = 41
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L5c:
            boolean r9 = r8.l()
            if (r9 == 0) goto L64
            r9 = r6
            goto L72
        L64:
            boolean r9 = r8.d()
            if (r9 == 0) goto L76
            yi.e0 r8 = r8.getType()
            java.lang.Object r9 = m(r8)
        L72:
            r7.add(r9)
            goto L2a
        L76:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r5)
            r1.append(r8)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L88:
            zi.h r1 = r0.p()
            if (r1 == 0) goto La0
            java.lang.Object[] r0 = new java.lang.Object[r4]     // Catch: java.lang.IllegalAccessException -> L99
            java.lang.Object[] r0 = r7.toArray(r0)     // Catch: java.lang.IllegalAccessException -> L99
            java.lang.Object r0 = r1.call(r0)     // Catch: java.lang.IllegalAccessException -> L99
            return r0
        L99:
            r0 = move-exception
            wi.a r1 = new wi.a
            r1.<init>(r0)
            throw r1
        La0:
            yi.h0 r1 = new yi.h0
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r3)
            Ei.b r0 = r0.r()
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1.<init>(r0)
            throw r1
        Lb6:
            java.util.List r2 = r0.getParameters()
            boolean r7 = r2.isEmpty()
            if (r7 == 0) goto Ldd
            zi.h r1 = r0.n()     // Catch: java.lang.IllegalAccessException -> Ld6
            boolean r0 = r0.isSuspend()     // Catch: java.lang.IllegalAccessException -> Ld6
            if (r0 == 0) goto Lcf
            kotlin.coroutines.Continuation[] r0 = new kotlin.coroutines.Continuation[]{r6}     // Catch: java.lang.IllegalAccessException -> Ld6
            goto Ld1
        Lcf:
            kotlin.coroutines.Continuation[] r0 = new kotlin.coroutines.Continuation[r4]     // Catch: java.lang.IllegalAccessException -> Ld6
        Ld1:
            java.lang.Object r0 = r1.call(r0)     // Catch: java.lang.IllegalAccessException -> Ld6
            return r0
        Ld6:
            r0 = move-exception
            wi.a r1 = new wi.a
            r1.<init>(r0)
            throw r1
        Ldd:
            int r7 = r2.size()
            boolean r8 = r0.isSuspend()
            int r8 = r8 + r7
            yi.j0$a<java.lang.Object[]> r7 = r0.f85779e
            java.lang.Object r7 = r7.invoke()
            java.lang.Object[] r7 = (java.lang.Object[]) r7
            java.lang.Object r7 = r7.clone()
            java.lang.Object[] r7 = (java.lang.Object[]) r7
            boolean r9 = r0.isSuspend()
            if (r9 == 0) goto L100
            int r9 = r2.size()
            r7[r9] = r6
        L100:
            java.lang.Object r6 = r0.f85780f
            java.lang.Object r6 = r6.getValue()
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            java.util.Iterator r2 = r2.iterator()
            r9 = r4
        L111:
            boolean r10 = r2.hasNext()
            if (r10 == 0) goto L1a8
            java.lang.Object r10 = r2.next()
            vi.k r10 = (p445vi.k) r10
            if (r6 == 0) goto L124
            int r12 = r0.s(r10)
            goto L125
        L124:
            r12 = 1
        L125:
            boolean r13 = r1.containsKey(r10)
            if (r13 == 0) goto L136
            int r11 = r10.getIndex()
            java.lang.Object r13 = r1.get(r10)
            r7[r11] = r13
            goto L18b
        L136:
            boolean r13 = r10.l()
            if (r13 == 0) goto L185
            java.lang.String r4 = "null cannot be cast to non-null type kotlin.Int"
            if (r6 == 0) goto L167
            int r13 = r9 + r12
            r14 = r9
        L143:
            if (r14 >= r13) goto L164
            int r15 = r14 / 32
            int r15 = r15 + r8
            r16 = 1
            r11 = r7[r15]
            kotlin.jvm.internal.l.e(r11, r4)
            java.lang.Integer r11 = (java.lang.Integer) r11
            int r11 = r11.intValue()
            int r17 = r14 % 32
            int r17 = r16 << r17
            r11 = r11 | r17
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)
            r7[r15] = r11
            int r14 = r14 + 1
            goto L143
        L164:
            r16 = 1
            goto L182
        L167:
            r16 = 1
            int r11 = r9 / 32
            int r11 = r11 + r8
            r13 = r7[r11]
            kotlin.jvm.internal.l.e(r13, r4)
            java.lang.Integer r13 = (java.lang.Integer) r13
            int r4 = r13.intValue()
            int r13 = r9 % 32
            int r13 = r16 << r13
            r4 = r4 | r13
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r7[r11] = r4
        L182:
            r4 = r16
            goto L18b
        L185:
            boolean r11 = r10.d()
            if (r11 == 0) goto L196
        L18b:
            vi.k$a r10 = r10.getKind()
            vi.k$a r11 = vi.k.a.VALUE
            if (r10 != r11) goto L111
            int r9 = r9 + r12
            goto L111
        L196:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r5)
            r1.append(r10)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L1a8:
            if (r4 != 0) goto L1c3
            zi.h r0 = r0.n()     // Catch: java.lang.IllegalAccessException -> L1bc
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r7, r8)     // Catch: java.lang.IllegalAccessException -> L1bc
            java.lang.String r2 = "copyOf(...)"
            kotlin.jvm.internal.l.f(r1, r2)     // Catch: java.lang.IllegalAccessException -> L1bc
            java.lang.Object r0 = r0.call(r1)     // Catch: java.lang.IllegalAccessException -> L1bc
            return r0
        L1bc:
            r0 = move-exception
            wi.a r1 = new wi.a
            r1.<init>(r0)
            throw r1
        L1c3:
            zi.h r1 = r0.p()
            if (r1 == 0) goto L1d5
            java.lang.Object r0 = r1.call(r7)     // Catch: java.lang.IllegalAccessException -> L1ce
            return r0
        L1ce:
            r0 = move-exception
            wi.a r1 = new wi.a
            r1.<init>(r0)
            throw r1
        L1d5:
            yi.h0 r1 = new yi.h0
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r3)
            Ei.b r0 = r0.r()
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1.<init>(r0)
            throw r1
    }

    @Override // p445vi.b
    public final java.util.List<java.lang.annotation.Annotation> getAnnotations() {
            r1 = this;
            yi.j0$a<java.util.List<java.lang.annotation.Annotation>> r1 = r1.f85775a
            java.lang.Object r1 = r1.invoke()
            java.lang.String r0 = "invoke(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            java.util.List r1 = (java.util.List) r1
            return r1
    }

    @Override // p445vi.c
    public final java.util.List<p445vi.k> getParameters() {
            r1 = this;
            yi.j0$a<java.util.ArrayList<vi.k>> r1 = r1.f85776b
            java.lang.Object r1 = r1.invoke()
            java.lang.String r0 = "invoke(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            java.util.List r1 = (java.util.List) r1
            return r1
    }

    @Override // p445vi.c
    public final p445vi.p getReturnType() {
            r1 = this;
            yi.j0$a<yi.e0> r1 = r1.f85777c
            java.lang.Object r1 = r1.invoke()
            java.lang.String r0 = "invoke(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            vi.p r1 = (p445vi.p) r1
            return r1
    }

    @Override // p445vi.c
    public final java.util.List<p445vi.q> getTypeParameters() {
            r1 = this;
            yi.j0$a<java.util.List<yi.f0>> r1 = r1.f85778d
            java.lang.Object r1 = r1.invoke()
            java.lang.String r0 = "invoke(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            java.util.List r1 = (java.util.List) r1
            return r1
    }

    @Override // p445vi.c
    public final p445vi.t getVisibility() {
            r1 = this;
            Ei.b r1 = r1.r()
            Ei.r r1 = r1.getVisibility()
            java.lang.String r0 = "getVisibility(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            dj.c r0 = p503yi.p0.f85781a
            Ei.q$h r0 = Ei.C1084q.f3456e
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L1a
            vi.t r1 = p445vi.t.PUBLIC
            return r1
        L1a:
            Ei.q$f r0 = Ei.C1084q.f3454c
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L25
            vi.t r1 = p445vi.t.PROTECTED
            return r1
        L25:
            Ei.q$g r0 = Ei.C1084q.f3455d
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L30
            vi.t r1 = p445vi.t.INTERNAL
            return r1
        L30:
            Ei.q$d r0 = Ei.C1084q.f3452a
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L43
            Ei.q$e r0 = Ei.C1084q.f3453b
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L41
            goto L43
        L41:
            r1 = 0
            return r1
        L43:
            vi.t r1 = p445vi.t.PRIVATE
            return r1
    }

    @Override // p445vi.c
    public final boolean isAbstract() {
            r1 = this;
            Ei.b r1 = r1.r()
            Ei.B r1 = r1.p()
            Ei.B r0 = Ei.B.ABSTRACT
            if (r1 != r0) goto Le
            r1 = 1
            return r1
        Le:
            r1 = 0
            return r1
    }

    @Override // p445vi.c
    public final boolean isFinal() {
            r1 = this;
            Ei.b r1 = r1.r()
            Ei.B r1 = r1.p()
            Ei.B r0 = Ei.B.FINAL
            if (r1 != r0) goto Le
            r1 = 1
            return r1
        Le:
            r1 = 0
            return r1
    }

    @Override // p445vi.c
    public final boolean isOpen() {
            r1 = this;
            Ei.b r1 = r1.r()
            Ei.B r1 = r1.p()
            Ei.B r0 = Ei.B.OPEN
            if (r1 != r0) goto Le
            r1 = 1
            return r1
        Le:
            r1 = 0
            return r1
    }

    public abstract p523zi.h<?> n();

    public abstract p503yi.E o();

    public abstract p523zi.h<?> p();

    public abstract Ei.InterfaceC1069b r();

    public final int s(p445vi.k r1) {
            r0 = this;
            java.lang.Object r0 = r0.f85780f
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L30
            yi.e0 r0 = r1.getType()
            boolean r0 = p503yi.p0.h(r0)
            if (r0 == 0) goto L2e
            yi.e0 r0 = r1.getType()
            uj.z r0 = r0.f85726a
            uj.H r0 = p426uj.i0.a(r0)
            java.util.ArrayList r0 = Fd.d.i(r0)
            kotlin.jvm.internal.l.d(r0)
            int r0 = r0.size()
            return r0
        L2e:
            r0 = 1
            return r0
        L30:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Check if parametersNeedMFVCFlattening is true before"
            r0.<init>(r1)
            throw r0
    }

    public final boolean t() {
            r2 = this;
            java.lang.String r0 = r2.getName()
            java.lang.String r1 = "<init>"
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 == 0) goto L1c
            yi.E r2 = r2.o()
            java.lang.Class r2 = r2.g()
            boolean r2 = r2.isAnnotation()
            if (r2 == 0) goto L1c
            r2 = 1
            return r2
        L1c:
            r2 = 0
            return r2
    }

    public abstract boolean u();
}
