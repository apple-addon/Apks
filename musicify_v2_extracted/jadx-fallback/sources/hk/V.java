package hk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class V extends p082de.AbstractC4927f implements gk.p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final hk.C5033o f59316b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final gk.AbstractC5005c f59317c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final hk.a0 f59318d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final gk.p[] f59319e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ik.c f59320f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final gk.i f59321g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f59322h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public java.lang.String f59323j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public java.lang.String f59324k;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f59325a = null;

        static {
                hk.a0[] r0 = hk.a0.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                hk.a0 r1 = hk.a0.LIST     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                hk.a0 r1 = hk.a0.MAP     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                hk.a0 r1 = hk.a0.POLY_OBJ     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                hk.V.a.f59325a = r0
                return
        }
    }

    public V(hk.C5033o r2, gk.AbstractC5005c r3, hk.a0 r4, gk.p[] r5) {
            r1 = this;
            java.lang.String r0 = "composer"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "json"
            kotlin.jvm.internal.l.g(r3, r0)
            r0 = 16
            r1.<init>(r0)
            r1.f59316b = r2
            r1.f59317c = r3
            r1.f59318d = r4
            r1.f59319e = r5
            ik.c r2 = r3.f58901b
            r1.f59320f = r2
            gk.i r2 = r3.f58900a
            r1.f59321g = r2
            int r2 = r4.ordinal()
            if (r5 == 0) goto L2d
            r3 = r5[r2]
            if (r3 != 0) goto L2b
            if (r3 == r1) goto L2d
        L2b:
            r5[r2] = r1
        L2d:
            return
    }

    @Override // p082de.AbstractC4927f, ek.d
    public final void D0(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r2, r0)
            hk.o r1 = r1.f59316b
            r1.j(r2)
            return
    }

    @Override // gk.p
    public final void E(gk.l r2) {
            r1 = this;
            java.lang.String r0 = "element"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = r1.f59323j
            if (r0 == 0) goto L15
            boolean r0 = r2 instanceof gk.y
            if (r0 == 0) goto Le
            goto L15
        Le:
            java.lang.String r1 = r1.f59324k
            hk.S.d(r2, r1)
            r1 = 0
            throw r1
        L15:
            gk.n r0 = gk.n.f58932a
            r1.P(r0, r2)
            return
    }

    @Override // p082de.AbstractC4927f, ek.d
    public final void G(p088dk.e r2, int r3) {
            r1 = this;
            java.lang.String r0 = "enumDescriptor"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r2 = r2.e(r3)
            r1.D0(r2)
            return
    }

    @Override // p082de.AbstractC4927f, ek.d
    public final ek.d H(p088dk.e r6) {
            r5 = this;
            java.lang.String r0 = "descriptor"
            kotlin.jvm.internal.l.g(r6, r0)
            boolean r0 = hk.W.a(r6)
            hk.a0 r1 = r5.f59318d
            r2 = 0
            gk.c r3 = r5.f59317c
            hk.o r4 = r5.f59316b
            if (r0 == 0) goto L26
            boolean r6 = r4 instanceof hk.C5035q
            if (r6 == 0) goto L17
            goto L20
        L17:
            hk.H r6 = r4.f59365a
            boolean r5 = r5.f59322h
            hk.q r4 = new hk.q
            r4.<init>(r6, r5)
        L20:
            hk.V r5 = new hk.V
            r5.<init>(r4, r3, r1, r2)
            return r5
        L26:
            boolean r0 = r6.isInline()
            if (r0 == 0) goto L48
            fk.F r0 = gk.m.f58931a
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L48
            boolean r6 = r4 instanceof hk.C5034p
            if (r6 == 0) goto L39
            goto L42
        L39:
            hk.H r6 = r4.f59365a
            boolean r5 = r5.f59322h
            hk.p r4 = new hk.p
            r4.<init>(r6, r5)
        L42:
            hk.V r5 = new hk.V
            r5.<init>(r4, r3, r1, r2)
            return r5
        L48:
            java.lang.String r0 = r5.f59323j
            if (r0 == 0) goto L52
            java.lang.String r6 = r6.h()
            r5.f59324k = r6
        L52:
            return r5
    }

    @Override // p082de.AbstractC4927f
    public final void M0(p088dk.e r8, int r9) {
            r7 = this;
            java.lang.String r0 = "descriptor"
            kotlin.jvm.internal.l.g(r8, r0)
            int[] r0 = hk.V.a.f59325a
            hk.a0 r1 = r7.f59318d
            int r1 = r1.ordinal()
            r0 = r0[r1]
            r1 = 44
            r2 = 1
            hk.o r3 = r7.f59316b
            if (r0 == r2) goto L6e
            r4 = 58
            r5 = 0
            r6 = 2
            if (r0 == r6) goto L50
            r6 = 3
            if (r0 == r6) goto L41
            boolean r0 = r3.f59366b
            if (r0 != 0) goto L26
            r3.e(r1)
        L26:
            r3.b()
            java.lang.String r0 = "json"
            gk.c r1 = r7.f59317c
            kotlin.jvm.internal.l.g(r1, r0)
            hk.B.d(r8, r1)
            java.lang.String r8 = r8.e(r9)
            r7.D0(r8)
            r3.e(r4)
            r3.k()
            return
        L41:
            if (r9 != 0) goto L45
            r7.f59322h = r2
        L45:
            if (r9 != r2) goto L4f
            r3.e(r1)
            r3.k()
            r7.f59322h = r5
        L4f:
            return
        L50:
            boolean r8 = r3.f59366b
            if (r8 != 0) goto L68
            int r9 = r9 % r6
            if (r9 != 0) goto L5e
            r3.e(r1)
            r3.b()
            goto L65
        L5e:
            r3.e(r4)
            r3.k()
            r2 = r5
        L65:
            r7.f59322h = r2
            return
        L68:
            r7.f59322h = r2
            r3.b()
            return
        L6e:
            boolean r7 = r3.f59366b
            if (r7 != 0) goto L75
            r3.e(r1)
        L75:
            r3.b()
            return
    }

    @Override // ek.d
    public final <T> void P(p044bk.j<? super T> r5, T r6) {
            r4 = this;
            java.lang.String r0 = "serializer"
            kotlin.jvm.internal.l.g(r5, r0)
            gk.c r0 = r4.f59317c
            gk.i r1 = r0.f58900a
            boolean r2 = r5 instanceof fk.AbstractC4957b
            if (r2 == 0) goto L14
            gk.a r1 = r1.f58930j
            gk.a r3 = gk.EnumC5003a.NONE
            if (r1 == r3) goto L4e
            goto L3f
        L14:
            gk.a r1 = r1.f58930j
            int[] r3 = hk.S.a.f59301a
            int r1 = r1.ordinal()
            r1 = r3[r1]
            r3 = 1
            if (r1 == r3) goto L4e
            r3 = 2
            if (r1 == r3) goto L4e
            r3 = 3
            if (r1 != r3) goto L48
            dk.e r1 = r5.getDescriptor()
            dk.i r1 = r1.getKind()
            dk.j$a r3 = dk.j.a.f56976a
            boolean r3 = kotlin.jvm.internal.l.c(r1, r3)
            if (r3 != 0) goto L3f
            dk.j$d r3 = dk.j.d.f56979a
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 == 0) goto L4e
        L3f:
            dk.e r1 = r5.getDescriptor()
            java.lang.String r0 = hk.S.c(r1, r0)
            goto L4f
        L48:
            ai.n r4 = new ai.n
            r4.<init>()
            throw r4
        L4e:
            r0 = 0
        L4f:
            if (r2 == 0) goto L8d
            r1 = r5
            fk.b r1 = (fk.AbstractC4957b) r1
            if (r6 == 0) goto L6c
            bk.j r1 = D0.n.e(r1, r4, r6)
            if (r0 == 0) goto L6a
            hk.S.a(r5, r1, r0)
            dk.e r5 = r1.getDescriptor()
            dk.i r5 = r5.getKind()
            hk.S.b(r5)
        L6a:
            r5 = r1
            goto L8d
        L6c:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "Value for serializer "
            r4.<init>(r5)
            dk.e r5 = r1.getDescriptor()
            r4.append(r5)
            java.lang.String r5 = " should always be non-null. Please report issue to the kotlinx.serialization tracker."
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r4 = r4.toString()
            r5.<init>(r4)
            throw r5
        L8d:
            if (r0 == 0) goto L9b
            dk.e r1 = r5.getDescriptor()
            java.lang.String r1 = r1.h()
            r4.f59323j = r0
            r4.f59324k = r1
        L9b:
            r5.serialize(r4, r6)
            return
    }

    @Override // p082de.AbstractC4927f, ek.d
    public final void T(long r2) {
            r1 = this;
            boolean r0 = r1.f59322h
            if (r0 == 0) goto Lc
            java.lang.String r2 = java.lang.String.valueOf(r2)
            r1.D0(r2)
            return
        Lc:
            hk.o r1 = r1.f59316b
            r1.g(r2)
            return
    }

    @Override // p082de.AbstractC4927f, ek.b
    public final <T> void Z(p088dk.e r2, int r3, p044bk.j<? super T> r4, T r5) {
            r1 = this;
            java.lang.String r0 = "descriptor"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "serializer"
            kotlin.jvm.internal.l.g(r4, r0)
            if (r5 != 0) goto L14
            gk.i r0 = r1.f59321g
            boolean r0 = r0.f58925e
            if (r0 == 0) goto L13
            goto L14
        L13:
            return
        L14:
            super.Z(r2, r3, r4, r5)
            return
    }

    @Override // ek.c, ek.a, ek.d
    public final p082de.AbstractC4927f a() {
            r0 = this;
            ik.c r0 = r0.f59320f
            return r0
    }

    @Override // p082de.AbstractC4927f, ek.d
    public final void b0() {
            r1 = this;
            hk.o r1 = r1.f59316b
            java.lang.String r0 = "null"
            r1.h(r0)
            return
    }

    @Override // p082de.AbstractC4927f, ek.a, ek.b
    public final void c(p088dk.e r2) {
            r1 = this;
            java.lang.String r0 = "descriptor"
            kotlin.jvm.internal.l.g(r2, r0)
            hk.a0 r2 = r1.f59318d
            char r0 = r2.end
            if (r0 == 0) goto L18
            hk.o r1 = r1.f59316b
            r1.l()
            r1.c()
            char r2 = r2.end
            r1.e(r2)
        L18:
            return
    }

    @Override // p082de.AbstractC4927f, ek.d
    /* JADX INFO: renamed from: e */
    public final ek.b mo562e(p088dk.e r6) {
            r5 = this;
            java.lang.String r0 = "descriptor"
            kotlin.jvm.internal.l.g(r6, r0)
            gk.c r0 = r5.f59317c
            hk.a0 r1 = hk.b0.b(r6, r0)
            char r2 = r1.begin
            hk.o r3 = r5.f59316b
            if (r2 == 0) goto L17
            r3.e(r2)
            r3.a()
        L17:
            java.lang.String r2 = r5.f59323j
            if (r2 == 0) goto L39
            java.lang.String r4 = r5.f59324k
            if (r4 != 0) goto L23
            java.lang.String r4 = r6.h()
        L23:
            r3.b()
            r5.D0(r2)
            r6 = 58
            r3.e(r6)
            r3.k()
            r5.D0(r4)
            r6 = 0
            r5.f59323j = r6
            r5.f59324k = r6
        L39:
            hk.a0 r6 = r5.f59318d
            if (r6 != r1) goto L3e
            return r5
        L3e:
            gk.p[] r5 = r5.f59319e
            if (r5 == 0) goto L4b
            int r6 = r1.ordinal()
            r6 = r5[r6]
            if (r6 == 0) goto L4b
            return r6
        L4b:
            hk.V r6 = new hk.V
            r6.<init>(r3, r0, r1, r5)
            return r6
    }

    @Override // p082de.AbstractC4927f, ek.d
    public final void f0(short r2) {
            r1 = this;
            boolean r0 = r1.f59322h
            if (r0 == 0) goto Lc
            java.lang.String r2 = java.lang.String.valueOf(r2)
            r1.D0(r2)
            return
        Lc:
            hk.o r1 = r1.f59316b
            r1.i(r2)
            return
    }

    @Override // gk.p
    public final gk.AbstractC5005c g() {
            r0 = this;
            gk.c r0 = r0.f59317c
            return r0
    }

    @Override // p082de.AbstractC4927f, ek.d
    public final void h0(boolean r2) {
            r1 = this;
            boolean r0 = r1.f59322h
            if (r0 == 0) goto Lc
            java.lang.String r2 = java.lang.String.valueOf(r2)
            r1.D0(r2)
            return
        Lc:
            hk.o r1 = r1.f59316b
            hk.H r1 = r1.f59365a
            java.lang.String r2 = java.lang.String.valueOf(r2)
            r1.b(r2)
            return
    }

    @Override // p082de.AbstractC4927f, ek.d
    public final void k0(float r3) {
            r2 = this;
            boolean r0 = r2.f59322h
            hk.o r1 = r2.f59316b
            if (r0 == 0) goto Le
            java.lang.String r0 = java.lang.String.valueOf(r3)
            r2.D0(r0)
            goto L17
        Le:
            hk.H r2 = r1.f59365a
            java.lang.String r0 = java.lang.String.valueOf(r3)
            r2.b(r0)
        L17:
            boolean r2 = java.lang.Float.isInfinite(r3)
            if (r2 != 0) goto L24
            boolean r2 = java.lang.Float.isNaN(r3)
            if (r2 != 0) goto L24
            return
        L24:
            java.lang.Float r2 = java.lang.Float.valueOf(r3)
            hk.H r3 = r1.f59365a
            java.lang.String r3 = r3.toString()
            hk.w r2 = O1.q.b(r3, r2)
            throw r2
    }

    @Override // p082de.AbstractC4927f, ek.d
    public final void l0(char r1) {
            r0 = this;
            java.lang.String r1 = java.lang.String.valueOf(r1)
            r0.D0(r1)
            return
    }

    @Override // p082de.AbstractC4927f, ek.d
    public final void r(double r3) {
            r2 = this;
            boolean r0 = r2.f59322h
            hk.o r1 = r2.f59316b
            if (r0 == 0) goto Le
            java.lang.String r0 = java.lang.String.valueOf(r3)
            r2.D0(r0)
            goto L17
        Le:
            hk.H r2 = r1.f59365a
            java.lang.String r0 = java.lang.String.valueOf(r3)
            r2.b(r0)
        L17:
            boolean r2 = java.lang.Double.isInfinite(r3)
            if (r2 != 0) goto L24
            boolean r2 = java.lang.Double.isNaN(r3)
            if (r2 != 0) goto L24
            return
        L24:
            java.lang.Double r2 = java.lang.Double.valueOf(r3)
            hk.H r3 = r1.f59365a
            java.lang.String r3 = r3.toString()
            hk.w r2 = O1.q.b(r3, r2)
            throw r2
    }

    @Override // ek.b
    public final boolean u0(p088dk.e r2) {
            r1 = this;
            java.lang.String r0 = "descriptor"
            kotlin.jvm.internal.l.g(r2, r0)
            gk.i r1 = r1.f59321g
            boolean r1 = r1.f58921a
            return r1
    }

    @Override // p082de.AbstractC4927f, ek.d
    public final void w(byte r2) {
            r1 = this;
            boolean r0 = r1.f59322h
            if (r0 == 0) goto Lc
            java.lang.String r2 = java.lang.String.valueOf(r2)
            r1.D0(r2)
            return
        Lc:
            hk.o r1 = r1.f59316b
            r1.d(r2)
            return
    }

    @Override // p082de.AbstractC4927f, ek.d
    public final void x0(int r2) {
            r1 = this;
            boolean r0 = r1.f59322h
            if (r0 == 0) goto Lc
            java.lang.String r2 = java.lang.String.valueOf(r2)
            r1.D0(r2)
            return
        Lc:
            hk.o r1 = r1.f59316b
            r1.f(r2)
            return
    }
}
