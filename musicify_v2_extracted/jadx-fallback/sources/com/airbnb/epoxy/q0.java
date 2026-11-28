package com.airbnb.epoxy;

import com.airbnb.epoxy.AbstractC3245w;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class q0<T extends com.airbnb.epoxy.AbstractC3245w<?>, V> implements android.view.View.OnClickListener, android.view.View.OnLongClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.airbnb.epoxy.e0<T, V> f37522a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.airbnb.epoxy.f0<T, V> f37523b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final com.airbnb.epoxy.AbstractC3245w<?> f37524a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f37525b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.lang.Object f37526c;

        public a(com.airbnb.epoxy.AbstractC3245w r2, java.lang.Object r3, int r4) {
                r1 = this;
                java.lang.String r0 = "model"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.f37524a = r2
                r1.f37525b = r4
                r1.f37526c = r3
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.l<android.view.View, Fj.i<? extends android.view.View>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.airbnb.epoxy.q0<T, V> f37527a;

        public b(com.airbnb.epoxy.q0<T, V> r1) {
                r0 = this;
                r0.f37527a = r1
                r1 = 1
                r0.<init>(r1)
                return
        }

        @Override // p308oi.l
        public final Fj.i<? extends android.view.View> invoke(android.view.View r3) {
                r2 = this;
                android.view.View r3 = (android.view.View) r3
                java.lang.String r0 = "it"
                kotlin.jvm.internal.l.g(r3, r0)
                android.view.View[] r0 = new android.view.View[]{r3}
                Fj.i r0 = p042bi.n.L(r0)
                boolean r1 = r3 instanceof android.view.ViewGroup
                if (r1 == 0) goto L1a
                com.airbnb.epoxy.q0<T extends com.airbnb.epoxy.w<?>, V> r2 = r2.f37527a
                Fj.i r2 = r2.a(r3)
                goto L1c
            L1a:
                Fj.d r2 = Fj.d.f4468a
            L1c:
                Fj.f r2 = Fj.t.J(r0, r2)
                return r2
        }
    }

    public q0(com.airbnb.epoxy.e0<T, V> r1) {
            r0 = this;
            r0.<init>()
            if (r1 == 0) goto Lb
            r0.f37522a = r1
            r1 = 0
            r0.f37523b = r1
            return
        Lb:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Click listener cannot be null"
            r0.<init>(r1)
            throw r0
    }

    public q0(com.airbnb.epoxy.f0<T, V> r1) {
            r0 = this;
            r0.<init>()
            r0.f37523b = r1
            r1 = 0
            r0.f37522a = r1
            return
    }

    public final Fj.i<android.view.View> a(android.view.View r4) {
            r3 = this;
            boolean r0 = r4 instanceof android.view.ViewGroup
            if (r0 == 0) goto L22
            r0 = r4
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            java.lang.String r1 = "<this>"
            kotlin.jvm.internal.l.g(r0, r1)
            com.airbnb.epoxy.r0 r1 = new com.airbnb.epoxy.r0
            r1.<init>(r3, r0)
            com.airbnb.epoxy.q0$b r0 = new com.airbnb.epoxy.q0$b
            r0.<init>(r3)
            Fj.f r3 = new Fj.f
            Fj.s r2 = Fj.s.f4504a
            r3.<init>(r1, r0, r2)
            Fj.f r3 = Fj.t.K(r3, r4)
            return r3
        L22:
            android.view.View[] r3 = new android.view.View[]{r4}
            Fj.i r3 = p042bi.n.L(r3)
            return r3
    }

    public final com.airbnb.epoxy.q0.a b(android.view.View r8) {
            r7 = this;
            androidx.recyclerview.widget.RecyclerView r0 = com.airbnb.epoxy.U.a(r8)
            r1 = 0
            if (r0 != 0) goto L8
            goto L1b
        L8:
            android.view.View r2 = r0.F(r8)
            if (r2 != 0) goto L10
            r0 = r1
            goto L14
        L10:
            androidx.recyclerview.widget.RecyclerView$D r0 = r0.N(r2)
        L14:
            if (r0 != 0) goto L17
            goto L1b
        L17:
            boolean r2 = r0 instanceof com.airbnb.epoxy.J
            if (r2 != 0) goto L1d
        L1b:
            r0 = r1
            goto L1f
        L1d:
            com.airbnb.epoxy.J r0 = (com.airbnb.epoxy.J) r0
        L1f:
            if (r0 == 0) goto L7c
            int r2 = r0.c()
            r3 = -1
            if (r2 != r3) goto L29
            return r1
        L29:
            java.lang.Object r3 = r0.u()
            java.lang.String r4 = "epoxyHolder.objectToBind()"
            kotlin.jvm.internal.l.f(r3, r4)
            boolean r4 = r3 instanceof com.airbnb.epoxy.Y
            if (r4 == 0) goto L63
            com.airbnb.epoxy.Y r3 = (com.airbnb.epoxy.Y) r3
            java.util.ArrayList<com.airbnb.epoxy.J> r3 = r3.f37441b
            java.util.Iterator r3 = r3.iterator()
        L3e:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L5d
            java.lang.Object r4 = r3.next()
            r5 = r4
            com.airbnb.epoxy.J r5 = (com.airbnb.epoxy.J) r5
            android.view.View r5 = r5.f33215a
            java.lang.String r6 = "it.itemView"
            kotlin.jvm.internal.l.f(r5, r6)
            Fj.i r5 = r7.a(r5)
            boolean r5 = Fj.t.y(r5, r8)
            if (r5 == 0) goto L3e
            r1 = r4
        L5d:
            com.airbnb.epoxy.J r1 = (com.airbnb.epoxy.J) r1
            if (r1 != 0) goto L62
            goto L63
        L62:
            r0 = r1
        L63:
            com.airbnb.epoxy.q0$a r7 = new com.airbnb.epoxy.q0$a
            r0.s()
            com.airbnb.epoxy.w r8 = r0.f37401u
            java.lang.String r1 = "holderToUse.model"
            kotlin.jvm.internal.l.f(r8, r1)
            java.lang.Object r0 = r0.u()
            java.lang.String r1 = "holderToUse.objectToBind()"
            kotlin.jvm.internal.l.f(r0, r1)
            r7.<init>(r8, r0, r2)
            return r7
        L7c:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "Could not find RecyclerView holder for clicked view"
            r7.<init>(r8)
            throw r7
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.airbnb.epoxy.q0
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.airbnb.epoxy.e0<T extends com.airbnb.epoxy.w<?>, V> r1 = r4.f37522a
            if (r1 == 0) goto L1a
            r3 = r5
            com.airbnb.epoxy.q0 r3 = (com.airbnb.epoxy.q0) r3
            com.airbnb.epoxy.e0<T extends com.airbnb.epoxy.w<?>, V> r3 = r3.f37522a
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            goto L21
        L1a:
            r1 = r5
            com.airbnb.epoxy.q0 r1 = (com.airbnb.epoxy.q0) r1
            com.airbnb.epoxy.e0<T extends com.airbnb.epoxy.w<?>, V> r1 = r1.f37522a
            if (r1 == 0) goto L22
        L21:
            return r2
        L22:
            com.airbnb.epoxy.f0<T extends com.airbnb.epoxy.w<?>, V> r4 = r4.f37523b
            if (r4 == 0) goto L2f
            com.airbnb.epoxy.q0 r5 = (com.airbnb.epoxy.q0) r5
            com.airbnb.epoxy.f0<T extends com.airbnb.epoxy.w<?>, V> r5 = r5.f37523b
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            return r4
        L2f:
            com.airbnb.epoxy.q0 r5 = (com.airbnb.epoxy.q0) r5
            com.airbnb.epoxy.f0<T extends com.airbnb.epoxy.w<?>, V> r4 = r5.f37523b
            if (r4 != 0) goto L36
            return r0
        L36:
            return r2
    }

    public final int hashCode() {
            r2 = this;
            r0 = 0
            com.airbnb.epoxy.e0<T extends com.airbnb.epoxy.w<?>, V> r1 = r2.f37522a
            if (r1 == 0) goto La
            int r1 = r1.hashCode()
            goto Lb
        La:
            r1 = r0
        Lb:
            int r1 = r1 * 31
            com.airbnb.epoxy.f0<T extends com.airbnb.epoxy.w<?>, V> r2 = r2.f37523b
            if (r2 == 0) goto L15
            int r0 = r2.hashCode()
        L15:
            int r1 = r1 + r0
            return r1
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(android.view.View r4) {
            r3 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r4, r0)
            com.airbnb.epoxy.q0$a r0 = r3.b(r4)
            if (r0 != 0) goto Lc
            goto L24
        Lc:
            com.airbnb.epoxy.e0<T extends com.airbnb.epoxy.w<?>, V> r3 = r3.f37522a
            if (r3 == 0) goto L21
            com.airbnb.epoxy.w<?> r1 = r0.f37524a
            java.lang.String r2 = "null cannot be cast to non-null type T of com.airbnb.epoxy.WrappedEpoxyModelClickListener"
            kotlin.jvm.internal.l.e(r1, r2)
            java.lang.Object r2 = r0.f37526c
            int r0 = r0.f37525b
            r3.i(r1, r2, r4, r0)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            goto L22
        L21:
            r3 = 0
        L22:
            if (r3 == 0) goto L25
        L24:
            return
        L25:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "Original click listener is null"
            r3.<init>(r4)
            throw r3
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(android.view.View r4) {
            r3 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r4, r0)
            com.airbnb.epoxy.q0$a r0 = r3.b(r4)
            if (r0 != 0) goto Ld
            r3 = 0
            return r3
        Ld:
            com.airbnb.epoxy.f0<T extends com.airbnb.epoxy.w<?>, V> r3 = r3.f37523b
            if (r3 == 0) goto L21
            com.airbnb.epoxy.w<?> r1 = r0.f37524a
            java.lang.String r2 = "null cannot be cast to non-null type T of com.airbnb.epoxy.WrappedEpoxyModelClickListener"
            kotlin.jvm.internal.l.e(r1, r2)
            java.lang.Object r2 = r0.f37526c
            int r0 = r0.f37525b
            boolean r3 = r3.a(r1, r2, r4, r0)
            return r3
        L21:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "Original long click listener is null"
            r3.<init>(r4)
            throw r3
    }
}
