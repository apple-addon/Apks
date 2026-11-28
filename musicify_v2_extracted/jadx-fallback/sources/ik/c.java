package ik;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends p082de.AbstractC4927f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f59922b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.Object f59923c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.Object f59924d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.lang.Object f59925e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.lang.Object f59926f;

    public c(java.util.Map<p445vi.d<?>, ? extends ik.a> r1, java.util.Map<p445vi.d<?>, ? extends java.util.Map<p445vi.d<?>, ? extends p044bk.c<?>>> r2, java.util.Map<p445vi.d<?>, ? extends p308oi.l<?, ? extends p044bk.j<?>>> r3, java.util.Map<p445vi.d<?>, ? extends java.util.Map<java.lang.String, ? extends p044bk.c<?>>> r4, java.util.Map<p445vi.d<?>, ? extends p308oi.l<? super java.lang.String, ? extends p044bk.b<?>>> r5, boolean r6) {
            r0 = this;
            java.lang.String r6 = "class2ContextualFactory"
            kotlin.jvm.internal.l.g(r1, r6)
            java.lang.String r6 = "polyBase2Serializers"
            kotlin.jvm.internal.l.g(r2, r6)
            java.lang.String r6 = "polyBase2DefaultSerializerProvider"
            kotlin.jvm.internal.l.g(r3, r6)
            java.lang.String r6 = "polyBase2NamedSerializers"
            kotlin.jvm.internal.l.g(r4, r6)
            java.lang.String r6 = "polyBase2DefaultDeserializerProvider"
            kotlin.jvm.internal.l.g(r5, r6)
            r6 = 20
            r0.<init>(r6)
            r0.f59922b = r1
            r0.f59923c = r2
            r0.f59924d = r3
            r0.f59925e = r4
            r0.f59926f = r5
            return
    }

    @Override // p082de.AbstractC4927f
    public final <T> p044bk.c<T> Q0(p445vi.d<T> r2, java.util.List<? extends p044bk.c<?>> r3) {
            r1 = this;
            java.lang.String r0 = "kClass"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "typeArgumentsSerializers"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.Object r1 = r1.f59922b
            java.lang.Object r1 = r1.get(r2)
            ik.a r1 = (ik.a) r1
            r2 = 0
            if (r1 == 0) goto L1a
            bk.c r1 = r1.a(r3)
            goto L1b
        L1a:
            r1 = r2
        L1b:
            if (r1 == 0) goto L1e
            return r1
        L1e:
            return r2
    }

    @Override // p082de.AbstractC4927f
    public final p044bk.b R0(java.lang.String r3, p445vi.d r4) {
            r2 = this;
            java.lang.String r0 = "baseClass"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.Object r0 = r2.f59925e
            java.lang.Object r0 = r0.get(r4)
            java.util.Map r0 = (java.util.Map) r0
            r1 = 0
            if (r0 == 0) goto L17
            java.lang.Object r0 = r0.get(r3)
            bk.c r0 = (p044bk.c) r0
            goto L18
        L17:
            r0 = r1
        L18:
            if (r0 == 0) goto L1b
            goto L1c
        L1b:
            r0 = r1
        L1c:
            if (r0 == 0) goto L1f
            return r0
        L1f:
            java.lang.Object r2 = r2.f59926f
            java.lang.Object r2 = r2.get(r4)
            r4 = 1
            boolean r4 = kotlin.jvm.internal.J.e(r4, r2)
            if (r4 == 0) goto L2f
            oi.l r2 = (p308oi.l) r2
            goto L30
        L2f:
            r2 = r1
        L30:
            if (r2 == 0) goto L39
            java.lang.Object r2 = r2.invoke(r3)
            bk.b r2 = (p044bk.b) r2
            return r2
        L39:
            return r1
    }

    @Override // p082de.AbstractC4927f
    public final <T> p044bk.j<T> S0(p445vi.d<? super T> r5, T r6) {
            r4 = this;
            java.lang.String r0 = "baseClass"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r6, r0)
            boolean r0 = r5.c(r6)
            r1 = 0
            if (r0 != 0) goto L12
            goto L4f
        L12:
            java.lang.Object r0 = r4.f59923c
            java.lang.Object r0 = r0.get(r5)
            java.util.Map r0 = (java.util.Map) r0
            if (r0 == 0) goto L2d
            java.lang.Class r2 = r6.getClass()
            kotlin.jvm.internal.H r3 = kotlin.jvm.internal.G.f62970a
            vi.d r2 = r3.b(r2)
            java.lang.Object r0 = r0.get(r2)
            bk.c r0 = (p044bk.c) r0
            goto L2e
        L2d:
            r0 = r1
        L2e:
            if (r0 == 0) goto L31
            goto L32
        L31:
            r0 = r1
        L32:
            if (r0 == 0) goto L35
            return r0
        L35:
            java.lang.Object r4 = r4.f59924d
            java.lang.Object r4 = r4.get(r5)
            r5 = 1
            boolean r5 = kotlin.jvm.internal.J.e(r5, r4)
            if (r5 == 0) goto L45
            oi.l r4 = (p308oi.l) r4
            goto L46
        L45:
            r4 = r1
        L46:
            if (r4 == 0) goto L4f
            java.lang.Object r4 = r4.invoke(r6)
            bk.j r4 = (p044bk.j) r4
            return r4
        L4f:
            return r1
    }
}
