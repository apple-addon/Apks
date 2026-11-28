package com.airbnb.epoxy;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class J extends androidx.recyclerview.widget.RecyclerView.D {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public com.airbnb.epoxy.AbstractC3245w f37401u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public java.util.List<java.lang.Object> f37402v;
    public com.airbnb.epoxy.AbstractC3243u w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final com.airbnb.epoxy.m0.b f37403x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public android.view.ViewGroup f37404y;

    public J(android.view.ViewGroup r2, android.view.View r3, boolean r4) {
            r1 = this;
            r1.<init>(r3)
            r1.f37404y = r2
            if (r4 == 0) goto L25
            com.airbnb.epoxy.m0$b r2 = new com.airbnb.epoxy.m0$b
            r2.<init>()
            r1.f37403x = r2
            int r1 = r3.getId()
            int r4 = r3.getId()
            r0 = -1
            if (r4 != r0) goto L1f
            r4 = 2131364696(0x7f0a0b58, float:1.8349236E38)
            r3.setId(r4)
        L1f:
            r3.saveHierarchyState(r2)
            r3.setId(r1)
        L25:
            return
    }

    public final void s() {
            r1 = this;
            com.airbnb.epoxy.w r1 = r1.f37401u
            if (r1 == 0) goto L5
            return
        L5:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "This holder is not currently bound."
            r1.<init>(r0)
            throw r1
    }

    public final void t(com.airbnb.epoxy.AbstractC3245w r3, com.airbnb.epoxy.AbstractC3245w<?> r4, java.util.List<java.lang.Object> r5, int r6) {
            r2 = this;
            r2.f37402v = r5
            com.airbnb.epoxy.u r0 = r2.w
            if (r0 != 0) goto L1a
            boolean r0 = r3 instanceof com.airbnb.epoxy.D
            if (r0 == 0) goto L1a
            r0 = r3
            com.airbnb.epoxy.D r0 = (com.airbnb.epoxy.D) r0
            android.view.ViewGroup r1 = r2.f37404y
            com.airbnb.epoxy.u r0 = r0.D(r1)
            r2.w = r0
            android.view.View r1 = r2.f33215a
            r0.a(r1)
        L1a:
            r0 = 0
            r2.f37404y = r0
            boolean r0 = r3 instanceof com.airbnb.epoxy.N
            if (r0 == 0) goto L2b
            r0 = r3
            com.airbnb.epoxy.N r0 = (com.airbnb.epoxy.N) r0
            java.lang.Object r1 = r2.u()
            r0.c(r6, r1)
        L2b:
            r3.getClass()
            if (r4 == 0) goto L38
            java.lang.Object r5 = r2.u()
            r3.h(r4, r5)
            goto L4d
        L38:
            boolean r4 = r5.isEmpty()
            if (r4 == 0) goto L46
            java.lang.Object r4 = r2.u()
            r3.i(r4)
            goto L4d
        L46:
            java.lang.Object r4 = r2.u()
            r3.j(r5, r4)
        L4d:
            boolean r4 = r3 instanceof com.airbnb.epoxy.N
            if (r4 == 0) goto L5b
            r4 = r3
            com.airbnb.epoxy.N r4 = (com.airbnb.epoxy.N) r4
            java.lang.Object r5 = r2.u()
            r4.b(r6, r5)
        L5b:
            r2.f37401u = r3
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.D
    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "EpoxyViewHolder{epoxyModel="
            r0.<init>(r1)
            com.airbnb.epoxy.w r1 = r2.f37401u
            r0.append(r1)
            java.lang.String r1 = ", view="
            r0.append(r1)
            android.view.View r1 = r2.f33215a
            r0.append(r1)
            java.lang.String r1 = ", super="
            r0.append(r1)
            java.lang.String r2 = super.toString()
            r1 = 125(0x7d, float:1.75E-43)
            java.lang.String r2 = H.C1151a.f(r0, r2, r1)
            return r2
    }

    public final java.lang.Object u() {
            r1 = this;
            com.airbnb.epoxy.u r0 = r1.w
            if (r0 == 0) goto L5
            return r0
        L5:
            android.view.View r1 = r1.f33215a
            return r1
    }

    public final void v(int r2) {
            r1 = this;
            r1.s()
            com.airbnb.epoxy.w r0 = r1.f37401u
            java.lang.Object r1 = r1.u()
            r0.x(r2, r1)
            return
    }
}
