package com.airbnb.epoxy;

/* JADX INFO: renamed from: com.airbnb.epoxy.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3229f extends androidx.recyclerview.widget.RecyclerView.f<com.airbnb.epoxy.J> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f37485d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.airbnb.epoxy.o0 f37486e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.airbnb.epoxy.C3231h f37487f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public com.airbnb.epoxy.m0 f37488g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.airbnb.epoxy.AbstractC3229f.a f37489h;

    /* JADX INFO: renamed from: com.airbnb.epoxy.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends androidx.recyclerview.widget.GridLayoutManager.c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ com.airbnb.epoxy.AbstractC3229f f37490e;

        public a(com.airbnb.epoxy.AbstractC3229f r1) {
                r0 = this;
                r0.f37490e = r1
                r0.<init>()
                return
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.c
        public final int f(int r4) {
                r3 = this;
                com.airbnb.epoxy.f r3 = r3.f37490e
                com.airbnb.epoxy.w r0 = r3.y(r4)     // Catch: java.lang.IndexOutOfBoundsException -> L11
                int r1 = r3.f37485d     // Catch: java.lang.IndexOutOfBoundsException -> L11
                int r2 = r3.d()     // Catch: java.lang.IndexOutOfBoundsException -> L11
                int r3 = r0.z(r1, r4, r2)     // Catch: java.lang.IndexOutOfBoundsException -> L11
                return r3
            L11:
                r4 = move-exception
                r3.B(r4)
                r3 = 1
                return r3
        }
    }

    public AbstractC3229f() {
            r2 = this;
            r2.<init>()
            r0 = 1
            r2.f37485d = r0
            com.airbnb.epoxy.o0 r1 = new com.airbnb.epoxy.o0
            r1.<init>()
            r2.f37486e = r1
            com.airbnb.epoxy.h r1 = new com.airbnb.epoxy.h
            r1.<init>()
            r2.f37487f = r1
            com.airbnb.epoxy.m0 r1 = new com.airbnb.epoxy.m0
            r1.<init>()
            r2.f37488g = r1
            com.airbnb.epoxy.f$a r1 = new com.airbnb.epoxy.f$a
            r1.<init>(r2)
            r2.f37489h = r1
            r2.u(r0)
            r1.f33069c = r0
            return
    }

    public final void A(com.airbnb.epoxy.J r11, int r12, java.util.List<java.lang.Object> r13) {
            r10 = this;
            com.airbnb.epoxy.w r0 = r10.y(r12)
            boolean r1 = r10 instanceof com.airbnb.epoxy.C3241s
            r2 = 0
            if (r1 == 0) goto L3b
            long r3 = r10.e(r12)
            boolean r5 = r13.isEmpty()
            if (r5 == 0) goto L14
            goto L3b
        L14:
            java.util.Iterator r5 = r13.iterator()
        L18:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L3b
            java.lang.Object r6 = r5.next()
            com.airbnb.epoxy.n r6 = (com.airbnb.epoxy.C3237n) r6
            com.airbnb.epoxy.w<?> r7 = r6.f37504a
            if (r7 == 0) goto L30
            long r8 = r7.f37592a
            int r6 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
            if (r6 != 0) goto L18
            r2 = r7
            goto L3b
        L30:
            F.u<com.airbnb.epoxy.w<?>> r6 = r6.f37505b
            java.lang.Object r6 = r6.b(r3)
            com.airbnb.epoxy.w r6 = (com.airbnb.epoxy.AbstractC3245w) r6
            if (r6 == 0) goto L18
            r2 = r6
        L3b:
            r11.t(r0, r2, r13, r12)
            boolean r13 = r13.isEmpty()
            if (r13 == 0) goto L90
            com.airbnb.epoxy.m0 r13 = r10.f37488g
            r13.getClass()
            r11.s()
            com.airbnb.epoxy.w r3 = r11.f37401u
            boolean r3 = r3.y()
            if (r3 != 0) goto L55
            goto L90
        L55:
            long r3 = r11.f33219e
            java.lang.Object r13 = r13.b(r3)
            com.airbnb.epoxy.m0$b r13 = (com.airbnb.epoxy.m0.b) r13
            r3 = 2131364696(0x7f0a0b58, float:1.8349236E38)
            r4 = -1
            android.view.View r5 = r11.f33215a
            if (r13 == 0) goto L79
            int r6 = r5.getId()
            int r7 = r5.getId()
            if (r7 != r4) goto L72
            r5.setId(r3)
        L72:
            r5.restoreHierarchyState(r13)
            r5.setId(r6)
            goto L90
        L79:
            com.airbnb.epoxy.m0$b r13 = r11.f37403x
            if (r13 == 0) goto L90
            int r6 = r5.getId()
            int r7 = r5.getId()
            if (r7 != r4) goto L8a
            r5.setId(r3)
        L8a:
            r5.restoreHierarchyState(r13)
            r5.setId(r6)
        L90:
            com.airbnb.epoxy.h r13 = r10.f37487f
            F.u<com.airbnb.epoxy.J> r13 = r13.f37491a
            long r3 = r11.f33219e
            r13.i(r3, r11)
            if (r1 == 0) goto La2
            com.airbnb.epoxy.s r10 = (com.airbnb.epoxy.C3241s) r10
            com.airbnb.epoxy.r r10 = r10.f37535k
            r10.onModelBound(r11, r0, r12, r2)
        La2:
            return
    }

    public void B(java.lang.RuntimeException r1) {
            r0 = this;
            return
    }

    public void C(com.airbnb.epoxy.J r1, com.airbnb.epoxy.AbstractC3245w<?> r2) {
            r0 = this;
            return
    }

    public void D(com.airbnb.epoxy.J r1) {
            r0 = this;
            r1.s()
            com.airbnb.epoxy.w r0 = r1.f37401u
            java.lang.Object r1 = r1.u()
            r0.u(r1)
            return
    }

    public void E(com.airbnb.epoxy.J r1) {
            r0 = this;
            r1.s()
            com.airbnb.epoxy.w r0 = r1.f37401u
            java.lang.Object r1 = r1.u()
            r0.v(r1)
            return
    }

    public void F(android.view.View r1) {
            r0 = this;
            return
    }

    public void G(android.view.View r1) {
            r0 = this;
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public int d() {
            r0 = this;
            java.util.List r0 = r0.x()
            int r0 = r0.size()
            return r0
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final long e(int r1) {
            r0 = this;
            java.util.List r0 = r0.x()
            java.lang.Object r0 = r0.get(r1)
            com.airbnb.epoxy.w r0 = (com.airbnb.epoxy.AbstractC3245w) r0
            long r0 = r0.f37592a
            return r0
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final int f(int r1) {
            r0 = this;
            com.airbnb.epoxy.w r1 = r0.y(r1)
            com.airbnb.epoxy.o0 r0 = r0.f37486e
            r0.f37513a = r1
            int r0 = com.airbnb.epoxy.o0.a(r1)
            return r0
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final void l(androidx.recyclerview.widget.RecyclerView.D r2, int r3) {
            r1 = this;
            com.airbnb.epoxy.J r2 = (com.airbnb.epoxy.J) r2
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            r1.A(r2, r3, r0)
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final /* bridge */ /* synthetic */ void m(androidx.recyclerview.widget.RecyclerView.D r1, int r2, java.util.List r3) {
            r0 = this;
            com.airbnb.epoxy.J r1 = (com.airbnb.epoxy.J) r1
            r0.A(r1, r2, r3)
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final androidx.recyclerview.widget.RecyclerView.D n(android.view.ViewGroup r3, int r4) {
            r2 = this;
            com.airbnb.epoxy.o0 r0 = r2.f37486e
            com.airbnb.epoxy.w<?> r1 = r0.f37513a
            if (r1 == 0) goto Lf
            int r1 = com.airbnb.epoxy.o0.a(r1)
            if (r1 != r4) goto Lf
            com.airbnb.epoxy.w<?> r2 = r0.f37513a
            goto L43
        Lf:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Last model did not match expected view type"
            r0.<init>(r1)
            r2.B(r0)
            java.util.List r2 = r2.x()
            java.util.Iterator r2 = r2.iterator()
        L21:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L35
            java.lang.Object r0 = r2.next()
            com.airbnb.epoxy.w r0 = (com.airbnb.epoxy.AbstractC3245w) r0
            int r1 = com.airbnb.epoxy.o0.a(r0)
            if (r1 != r4) goto L21
            r2 = r0
            goto L43
        L35:
            com.airbnb.epoxy.Q r2 = new com.airbnb.epoxy.Q
            r2.<init>()
            int r0 = r2.f37593b
            if (r0 != 0) goto L41
            r0 = 2131560355(0x7f0d07a3, float:1.874608E38)
        L41:
            if (r4 != r0) goto L51
        L43:
            android.view.View r4 = r2.k(r3)
            com.airbnb.epoxy.J r0 = new com.airbnb.epoxy.J
            boolean r2 = r2.y()
            r0.<init>(r3, r4, r2)
            return r0
        L51:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "Could not find model for view type: "
            java.lang.String r3 = F9.c.a(r4, r3)
            r2.<init>(r3)
            throw r2
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public void o(androidx.recyclerview.widget.RecyclerView r1) {
            r0 = this;
            com.airbnb.epoxy.o0 r0 = r0.f37486e
            r1 = 0
            r0.f37513a = r1
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final boolean p(androidx.recyclerview.widget.RecyclerView.D r1) {
            r0 = this;
            com.airbnb.epoxy.J r1 = (com.airbnb.epoxy.J) r1
            r1.s()
            com.airbnb.epoxy.w r0 = r1.f37401u
            java.lang.Object r1 = r1.u()
            r0.s(r1)
            r0 = 0
            return r0
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public /* bridge */ /* synthetic */ void q(androidx.recyclerview.widget.RecyclerView.D r1) {
            r0 = this;
            com.airbnb.epoxy.J r1 = (com.airbnb.epoxy.J) r1
            r0.D(r1)
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public /* bridge */ /* synthetic */ void r(androidx.recyclerview.widget.RecyclerView.D r1) {
            r0 = this;
            com.airbnb.epoxy.J r1 = (com.airbnb.epoxy.J) r1
            r0.E(r1)
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final void s(androidx.recyclerview.widget.RecyclerView.D r4) {
            r3 = this;
            com.airbnb.epoxy.J r4 = (com.airbnb.epoxy.J) r4
            com.airbnb.epoxy.m0 r0 = r3.f37488g
            r0.m(r4)
            com.airbnb.epoxy.h r0 = r3.f37487f
            F.u<com.airbnb.epoxy.J> r0 = r0.f37491a
            long r1 = r4.f33219e
            r0.j(r1)
            r4.s()
            com.airbnb.epoxy.w r0 = r4.f37401u
            r4.s()
            com.airbnb.epoxy.w r1 = r4.f37401u
            java.lang.Object r2 = r4.u()
            r1.A(r2)
            r1 = 0
            r4.f37401u = r1
            r3.C(r4, r0)
            return
    }

    public com.airbnb.epoxy.C3231h w() {
            r0 = this;
            com.airbnb.epoxy.h r0 = r0.f37487f
            return r0
    }

    public abstract java.util.List<? extends com.airbnb.epoxy.AbstractC3245w<?>> x();

    public com.airbnb.epoxy.AbstractC3245w<?> y(int r1) {
            r0 = this;
            java.util.List r0 = r0.x()
            java.lang.Object r0 = r0.get(r1)
            com.airbnb.epoxy.w r0 = (com.airbnb.epoxy.AbstractC3245w) r0
            return r0
    }

    public boolean z(int r1) {
            r0 = this;
            r0 = 0
            return r0
    }
}
