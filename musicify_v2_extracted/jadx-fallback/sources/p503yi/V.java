package p503yi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class V implements p445vi.k {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ p445vi.l<java.lang.Object>[] f85685e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p503yi.AbstractC6943p<?> f85686a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f85687b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final vi.k.a f85688c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final yi.j0.a f85689d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements java.lang.reflect.Type {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.reflect.Type[] f85690a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f85691b;

        public a(java.lang.reflect.Type[] r2) {
                r1 = this;
                java.lang.String r0 = "types"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.f85690a = r2
                int r2 = java.util.Arrays.hashCode(r2)
                r1.f85691b = r2
                return
        }

        public final boolean equals(java.lang.Object r2) {
                r1 = this;
                boolean r0 = r2 instanceof yi.V.a
                if (r0 == 0) goto L12
                yi.V$a r2 = (yi.V.a) r2
                java.lang.reflect.Type[] r2 = r2.f85690a
                java.lang.reflect.Type[] r1 = r1.f85690a
                boolean r1 = java.util.Arrays.equals(r1, r2)
                if (r1 == 0) goto L12
                r1 = 1
                return r1
            L12:
                r1 = 0
                return r1
        }

        @Override // java.lang.reflect.Type
        public final java.lang.String getTypeName() {
                r6 = this;
                java.lang.String r3 = "]"
                r4 = 0
                java.lang.reflect.Type[] r0 = r6.f85690a
                java.lang.String r1 = ", "
                java.lang.String r2 = "["
                r5 = 56
                java.lang.String r6 = p042bi.n.b0(r0, r1, r2, r3, r4, r5)
                return r6
        }

        public final int hashCode() {
                r0 = this;
                int r0 = r0.f85691b
                return r0
        }

        public final java.lang.String toString() {
                r0 = this;
                java.lang.String r0 = r0.getTypeName()
                return r0
        }
    }

    static {
            kotlin.jvm.internal.x r0 = new kotlin.jvm.internal.x
            java.lang.Class<yi.V> r1 = p503yi.V.class
            java.lang.String r2 = "descriptor"
            java.lang.String r3 = "getDescriptor()Lorg/jetbrains/kotlin/descriptors/ParameterDescriptor;"
            r4 = 0
            r0.<init>(r1, r2, r3, r4)
            kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
            vi.n r0 = r2.g(r0)
            java.lang.String r3 = "annotations"
            java.lang.String r5 = "getAnnotations()Ljava/util/List;"
            vi.n r1 = H4.a.c(r1, r3, r5, r4, r2)
            r2 = 2
            vi.l[] r2 = new p445vi.l[r2]
            r2[r4] = r0
            r0 = 1
            r2[r0] = r1
            p503yi.V.f85685e = r2
            return
    }

    public V(p503yi.AbstractC6943p<?> r2, int r3, vi.k.a r4, p308oi.a<? extends Ei.Q> r5) {
            r1 = this;
            java.lang.String r0 = "kind"
            kotlin.jvm.internal.l.g(r4, r0)
            r1.<init>()
            r1.f85686a = r2
            r1.f85687b = r3
            r1.f85688c = r4
            r2 = 0
            yi.j0$a r3 = p503yi.j0.a(r2, r5)
            r1.f85689d = r3
            nj.e r3 = new nj.e
            r4 = 1
            r3.<init>(r1, r4)
            p503yi.j0.a(r2, r3)
            return
    }

    @Override // p445vi.k
    public final boolean d() {
            r1 = this;
            Ei.Q r1 = r1.g()
            boolean r0 = r1 instanceof Ei.n0
            if (r0 == 0) goto L12
            Ei.n0 r1 = (Ei.n0) r1
            uj.z r1 = r1.t0()
            if (r1 == 0) goto L12
            r1 = 1
            return r1
        L12:
            r1 = 0
            return r1
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof p503yi.V
            if (r0 == 0) goto L18
            yi.V r3 = (p503yi.V) r3
            yi.p<?> r0 = r3.f85686a
            yi.p<?> r1 = r2.f85686a
            boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
            if (r0 == 0) goto L18
            int r3 = r3.f85687b
            int r2 = r2.f85687b
            if (r2 != r3) goto L18
            r2 = 1
            return r2
        L18:
            r2 = 0
            return r2
    }

    public final Ei.Q g() {
            r2 = this;
            vi.l<java.lang.Object>[] r0 = p503yi.V.f85685e
            r1 = 0
            r0 = r0[r1]
            yi.j0$a r2 = r2.f85689d
            java.lang.Object r2 = r2.invoke()
            java.lang.String r0 = "getValue(...)"
            kotlin.jvm.internal.l.f(r2, r0)
            Ei.Q r2 = (Ei.Q) r2
            return r2
    }

    @Override // p445vi.k
    public final int getIndex() {
            r0 = this;
            int r0 = r0.f85687b
            return r0
    }

    @Override // p445vi.k
    public final vi.k.a getKind() {
            r0 = this;
            vi.k$a r0 = r0.f85688c
            return r0
    }

    @Override // p445vi.k
    public final java.lang.String getName() {
            r2 = this;
            Ei.Q r2 = r2.g()
            boolean r0 = r2 instanceof Ei.n0
            r1 = 0
            if (r0 == 0) goto Lc
            Ei.n0 r2 = (Ei.n0) r2
            goto Ld
        Lc:
            r2 = r1
        Ld:
            if (r2 != 0) goto L10
            goto L28
        L10:
            Ei.a r0 = r2.d()
            boolean r0 = r0.e0()
            if (r0 == 0) goto L1b
            goto L28
        L1b:
            dj.f r2 = r2.getName()
            java.lang.String r0 = "getName(...)"
            kotlin.jvm.internal.l.f(r2, r0)
            boolean r0 = r2.f56906b
            if (r0 == 0) goto L29
        L28:
            return r1
        L29:
            java.lang.String r2 = r2.e()
            return r2
    }

    @Override // p445vi.k
    public final p503yi.e0 getType() {
            r4 = this;
            yi.e0 r0 = new yi.e0
            Ei.Q r1 = r4.g()
            uj.z r1 = r1.getType()
            java.lang.String r2 = "getType(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            Fi.j r2 = new Fi.j
            r3 = 2
            r2.<init>(r4, r3)
            r0.<init>(r1, r2)
            return r0
    }

    public final int hashCode() {
            r1 = this;
            yi.p<?> r0 = r1.f85686a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            int r1 = r1.f85687b
            int r1 = java.lang.Integer.hashCode(r1)
            int r1 = r1 + r0
            return r1
    }

    @Override // p445vi.k
    public final boolean l() {
            r1 = this;
            Ei.Q r1 = r1.g()
            boolean r0 = r1 instanceof Ei.n0
            if (r0 == 0) goto Lb
            Ei.n0 r1 = (Ei.n0) r1
            goto Lc
        Lb:
            r1 = 0
        Lc:
            if (r1 == 0) goto L13
            boolean r1 = p232kj.d.a(r1)
            return r1
        L13:
            r1 = 0
            return r1
    }

    public final java.lang.String toString() {
            r3 = this;
            fj.q r0 = p503yi.m0.f85768a
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            int[] r1 = yi.m0.a.f85769a
            vi.k$a r2 = r3.f85688c
            int r2 = r2.ordinal()
            r1 = r1[r2]
            r2 = 1
            if (r1 == r2) goto L46
            r2 = 2
            if (r1 == r2) goto L40
            r2 = 3
            if (r1 != r2) goto L3a
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "parameter #"
            r1.<init>(r2)
            int r2 = r3.f85687b
            r1.append(r2)
            r2 = 32
            r1.append(r2)
            java.lang.String r2 = r3.getName()
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.append(r1)
            goto L4b
        L3a:
            ai.n r3 = new ai.n
            r3.<init>()
            throw r3
        L40:
            java.lang.String r1 = "instance parameter"
            r0.append(r1)
            goto L4b
        L46:
            java.lang.String r1 = "extension receiver parameter"
            r0.append(r1)
        L4b:
            java.lang.String r1 = " of "
            r0.append(r1)
            yi.p<?> r3 = r3.f85686a
            Ei.b r3 = r3.r()
            boolean r1 = r3 instanceof Ei.U
            if (r1 == 0) goto L61
            Ei.U r3 = (Ei.U) r3
            java.lang.String r3 = p503yi.m0.c(r3)
            goto L6b
        L61:
            boolean r1 = r3 instanceof Ei.InterfaceC1088v
            if (r1 == 0) goto L73
            Ei.v r3 = (Ei.InterfaceC1088v) r3
            java.lang.String r3 = p503yi.m0.b(r3)
        L6b:
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
        L73:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Illegal callable: "
            r1.<init>(r2)
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            java.lang.String r3 = r3.toString()
            r0.<init>(r3)
            throw r0
    }
}
