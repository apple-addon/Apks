package com.airbnb.epoxy;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Y extends com.airbnb.epoxy.AbstractC3243u {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final com.airbnb.epoxy.P f37439g = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.view.ViewGroup f37440a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.ArrayList<com.airbnb.epoxy.J> f37441b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.recyclerview.widget.RecyclerView.t f37442c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public android.view.ViewGroup f37443d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public java.lang.Object f37444e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.airbnb.epoxy.A f37445f;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static androidx.recyclerview.widget.RecyclerView.t a(android.view.ViewParent r1) {
                r0 = 0
            L1:
                if (r0 != 0) goto L20
                boolean r0 = r1 instanceof androidx.recyclerview.widget.RecyclerView
                if (r0 == 0) goto Lf
                r0 = r1
                androidx.recyclerview.widget.RecyclerView r0 = (androidx.recyclerview.widget.RecyclerView) r0
                androidx.recyclerview.widget.RecyclerView$t r0 = r0.getRecycledViewPool()
                goto L1
            Lf:
                android.view.ViewParent r0 = r1.getParent()
                if (r0 == 0) goto L1a
                androidx.recyclerview.widget.RecyclerView$t r0 = a(r0)
                goto L1
            L1a:
                com.airbnb.epoxy.V r0 = new com.airbnb.epoxy.V
                r0.<init>()
                goto L1
            L20:
                return r0
        }
    }

    static {
            com.airbnb.epoxy.P r0 = new com.airbnb.epoxy.P
            r0.<init>()
            com.airbnb.epoxy.Y.f37439g = r0
            return
    }

    public Y(android.view.ViewGroup r3) {
            r2 = this;
            java.lang.String r0 = "modelGroupParent"
            kotlin.jvm.internal.l.g(r3, r0)
            r2.<init>()
            r2.f37440a = r3
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 4
            r0.<init>(r1)
            r2.f37441b = r0
            androidx.recyclerview.widget.RecyclerView$t r3 = com.airbnb.epoxy.Y.a.a(r3)
            r2.f37442c = r3
            return
    }

    public static void b(android.view.ViewGroup r4, java.util.ArrayList r5) {
            int r0 = r4.getChildCount()
            r1 = 0
        L5:
            if (r1 >= r0) goto L26
            android.view.View r2 = r4.getChildAt(r1)
            boolean r3 = r2 instanceof android.view.ViewGroup
            if (r3 == 0) goto L15
            android.view.ViewGroup r2 = (android.view.ViewGroup) r2
            b(r2, r5)
            goto L23
        L15:
            boolean r3 = r2 instanceof android.view.ViewStub
            if (r3 == 0) goto L23
            com.airbnb.epoxy.n0 r3 = new com.airbnb.epoxy.n0
            android.view.ViewStub r2 = (android.view.ViewStub) r2
            r3.<init>(r4, r2, r1)
            r5.add(r3)
        L23:
            int r1 = r1 + 1
            goto L5
        L26:
            return
    }

    @Override // com.airbnb.epoxy.AbstractC3243u
    public final void a(android.view.View r4) {
            r3 = this;
            java.lang.String r0 = "itemView"
            kotlin.jvm.internal.l.g(r4, r0)
            boolean r0 = r4 instanceof android.view.ViewGroup
            if (r0 == 0) goto L4e
            android.view.ViewGroup r4 = (android.view.ViewGroup) r4
            r0 = 2131362659(0x7f0a0363, float:1.8345105E38)
            android.view.View r0 = r4.findViewById(r0)
            boolean r1 = r0 instanceof android.view.ViewGroup
            r2 = 0
            if (r1 == 0) goto L1a
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            goto L1b
        L1a:
            r0 = r2
        L1b:
            if (r0 != 0) goto L1e
            goto L1f
        L1e:
            r4 = r0
        L1f:
            r3.f37443d = r4
            int r4 = r4.getChildCount()
            if (r4 == 0) goto L49
            android.view.ViewGroup r4 = r3.f37443d
            if (r4 == 0) goto L43
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 4
            r0.<init>(r1)
            b(r4, r0)
            boolean r4 = r0.isEmpty()
            if (r4 != 0) goto L3b
            goto L4b
        L3b:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "No view stubs found. If viewgroup is not empty it must contain ViewStubs."
            r3.<init>(r4)
            throw r3
        L43:
            java.lang.String r3 = "childContainer"
            kotlin.jvm.internal.l.m(r3)
            throw r2
        L49:
            bi.x r0 = p042bi.x.f36258a
        L4b:
            r3.f37444e = r0
            return
        L4e:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "The layout provided to EpoxyModelGroup must be a ViewGroup"
            r3.<init>(r4)
            throw r3
    }

    public final void c(int r5) {
            r4 = this;
            java.lang.Object r0 = r4.f37444e
            java.lang.String r1 = "stubs"
            r2 = 0
            if (r0 == 0) goto L58
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L2a
            java.lang.Object r0 = r4.f37444e
            if (r0 == 0) goto L26
            java.lang.Object r0 = r0.get(r5)
            com.airbnb.epoxy.n0 r0 = (com.airbnb.epoxy.n0) r0
            r0.a()
            android.view.ViewGroup r1 = r0.f37506a
            android.view.ViewStub r3 = r0.f37507b
            int r0 = r0.f37508c
            r1.addView(r3, r0)
            goto L31
        L26:
            kotlin.jvm.internal.l.m(r1)
            throw r2
        L2a:
            android.view.ViewGroup r0 = r4.f37443d
            if (r0 == 0) goto L52
            r0.removeViewAt(r5)
        L31:
            java.util.ArrayList<com.airbnb.epoxy.J> r0 = r4.f37441b
            java.lang.Object r5 = r0.remove(r5)
            java.lang.String r0 = "viewHolders.removeAt(modelPosition)"
            kotlin.jvm.internal.l.f(r5, r0)
            com.airbnb.epoxy.J r5 = (com.airbnb.epoxy.J) r5
            r5.s()
            com.airbnb.epoxy.w r0 = r5.f37401u
            java.lang.Object r1 = r5.u()
            r0.A(r1)
            r5.f37401u = r2
            androidx.recyclerview.widget.RecyclerView$t r4 = r4.f37442c
            r4.d(r5)
            return
        L52:
            java.lang.String r4 = "childContainer"
            kotlin.jvm.internal.l.m(r4)
            throw r2
        L58:
            kotlin.jvm.internal.l.m(r1)
            throw r2
    }
}
