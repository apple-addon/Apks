package com.airbnb.epoxy;

/* JADX INFO: renamed from: com.airbnb.epoxy.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3241s extends com.airbnb.epoxy.AbstractC3229f {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final com.airbnb.epoxy.C3241s.a f37532n = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final com.airbnb.epoxy.a0 f37533i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final com.airbnb.epoxy.C3228e f37534j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final com.airbnb.epoxy.r f37535k;
    public int l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final java.util.ArrayList f37536m;

    /* JADX INFO: renamed from: com.airbnb.epoxy.s$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends androidx.recyclerview.widget.m.e<com.airbnb.epoxy.AbstractC3245w<?>> {
        @Override // androidx.recyclerview.widget.m.e
        public final boolean a(com.airbnb.epoxy.AbstractC3245w<?> r1, com.airbnb.epoxy.AbstractC3245w<?> r2) {
                r0 = this;
                com.airbnb.epoxy.w r1 = (com.airbnb.epoxy.AbstractC3245w) r1
                com.airbnb.epoxy.w r2 = (com.airbnb.epoxy.AbstractC3245w) r2
                boolean r0 = r1.equals(r2)
                return r0
        }

        @Override // androidx.recyclerview.widget.m.e
        public final boolean b(com.airbnb.epoxy.AbstractC3245w<?> r3, com.airbnb.epoxy.AbstractC3245w<?> r4) {
                r2 = this;
                com.airbnb.epoxy.w r3 = (com.airbnb.epoxy.AbstractC3245w) r3
                com.airbnb.epoxy.w r4 = (com.airbnb.epoxy.AbstractC3245w) r4
                long r2 = r3.f37592a
                long r0 = r4.f37592a
                int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
                if (r2 != 0) goto Le
                r2 = 1
                return r2
            Le:
                r2 = 0
                return r2
        }

        @Override // androidx.recyclerview.widget.m.e
        public final java.lang.Object c(com.airbnb.epoxy.AbstractC3245w<?> r1, com.airbnb.epoxy.AbstractC3245w<?> r2) {
                r0 = this;
                com.airbnb.epoxy.w r1 = (com.airbnb.epoxy.AbstractC3245w) r1
                com.airbnb.epoxy.w r2 = (com.airbnb.epoxy.AbstractC3245w) r2
                com.airbnb.epoxy.n r0 = new com.airbnb.epoxy.n
                r0.<init>(r1)
                return r0
        }
    }

    static {
            com.airbnb.epoxy.s$a r0 = new com.airbnb.epoxy.s$a
            r0.<init>()
            com.airbnb.epoxy.C3241s.f37532n = r0
            return
    }

    public C3241s(com.airbnb.epoxy.r r3, android.os.Handler r4) {
            r2 = this;
            r2.<init>()
            com.airbnb.epoxy.a0 r0 = new com.airbnb.epoxy.a0
            r0.<init>()
            r2.f37533i = r0
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r2.f37536m = r1
            r2.f37535k = r3
            com.airbnb.epoxy.e r3 = new com.airbnb.epoxy.e
            com.airbnb.epoxy.s$a r1 = com.airbnb.epoxy.C3241s.f37532n
            r3.<init>(r4, r2, r1)
            r2.f37534j = r3
            r2.t(r0)
            return
    }

    @Override // com.airbnb.epoxy.AbstractC3229f
    public final void B(java.lang.RuntimeException r1) {
            r0 = this;
            com.airbnb.epoxy.r r0 = r0.f37535k
            r0.onExceptionSwallowed(r1)
            return
    }

    @Override // com.airbnb.epoxy.AbstractC3229f
    public final void C(com.airbnb.epoxy.J r1, com.airbnb.epoxy.AbstractC3245w<?> r2) {
            r0 = this;
            com.airbnb.epoxy.r r0 = r0.f37535k
            r0.onModelUnbound(r1, r2)
            return
    }

    @Override // com.airbnb.epoxy.AbstractC3229f
    public final void D(com.airbnb.epoxy.J r2) {
            r1 = this;
            super.D(r2)
            r2.s()
            com.airbnb.epoxy.w r0 = r2.f37401u
            com.airbnb.epoxy.r r1 = r1.f37535k
            r1.onViewAttachedToWindow(r2, r0)
            return
    }

    @Override // com.airbnb.epoxy.AbstractC3229f
    public final void E(com.airbnb.epoxy.J r2) {
            r1 = this;
            super.E(r2)
            r2.s()
            com.airbnb.epoxy.w r0 = r2.f37401u
            com.airbnb.epoxy.r r1 = r1.f37535k
            r1.onViewDetachedFromWindow(r2, r0)
            return
    }

    @Override // com.airbnb.epoxy.AbstractC3229f
    public final void F(android.view.View r1) {
            r0 = this;
            com.airbnb.epoxy.r r0 = r0.f37535k
            r0.setupStickyHeaderView(r1)
            return
    }

    @Override // com.airbnb.epoxy.AbstractC3229f
    public final void G(android.view.View r1) {
            r0 = this;
            com.airbnb.epoxy.r r0 = r0.f37535k
            r0.teardownStickyHeaderView(r1)
            return
    }

    public final com.airbnb.epoxy.AbstractC3245w H() {
            r1 = this;
            com.airbnb.epoxy.e r1 = r1.f37534j
            java.util.List<? extends com.airbnb.epoxy.w<?>> r1 = r1.f37479f
            r0 = 0
            java.lang.Object r1 = r1.get(r0)
            com.airbnb.epoxy.w r1 = (com.airbnb.epoxy.AbstractC3245w) r1
            return r1
    }

    public final int I(com.airbnb.epoxy.AbstractC3245w<?> r7) {
            r6 = this;
            com.airbnb.epoxy.e r0 = r6.f37534j
            java.util.List<? extends com.airbnb.epoxy.w<?>> r0 = r0.f37479f
            int r0 = r0.size()
            r1 = 0
        L9:
            if (r1 >= r0) goto L21
            com.airbnb.epoxy.e r2 = r6.f37534j
            java.util.List<? extends com.airbnb.epoxy.w<?>> r2 = r2.f37479f
            java.lang.Object r2 = r2.get(r1)
            com.airbnb.epoxy.w r2 = (com.airbnb.epoxy.AbstractC3245w) r2
            long r2 = r2.f37592a
            long r4 = r7.f37592a
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 != 0) goto L1e
            return r1
        L1e:
            int r1 = r1 + 1
            goto L9
        L21:
            r6 = -1
            return r6
    }

    @Override // com.airbnb.epoxy.AbstractC3229f, androidx.recyclerview.widget.RecyclerView.f
    public final int d() {
            r0 = this;
            int r0 = r0.l
            return r0
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final void k(androidx.recyclerview.widget.RecyclerView r1) {
            r0 = this;
            com.airbnb.epoxy.r r0 = r0.f37535k
            r0.onAttachedToRecyclerViewInternal(r1)
            return
    }

    @Override // com.airbnb.epoxy.AbstractC3229f, androidx.recyclerview.widget.RecyclerView.f
    public final void o(androidx.recyclerview.widget.RecyclerView r1) {
            r0 = this;
            super.o(r1)
            com.airbnb.epoxy.r r0 = r0.f37535k
            r0.onDetachedFromRecyclerViewInternal(r1)
            return
    }

    @Override // com.airbnb.epoxy.AbstractC3229f, androidx.recyclerview.widget.RecyclerView.f
    public final /* bridge */ /* synthetic */ void q(androidx.recyclerview.widget.RecyclerView.D r1) {
            r0 = this;
            com.airbnb.epoxy.J r1 = (com.airbnb.epoxy.J) r1
            r0.D(r1)
            return
    }

    @Override // com.airbnb.epoxy.AbstractC3229f, androidx.recyclerview.widget.RecyclerView.f
    public final /* bridge */ /* synthetic */ void r(androidx.recyclerview.widget.RecyclerView.D r1) {
            r0 = this;
            com.airbnb.epoxy.J r1 = (com.airbnb.epoxy.J) r1
            r0.E(r1)
            return
    }

    @Override // com.airbnb.epoxy.AbstractC3229f
    public final com.airbnb.epoxy.C3231h w() {
            r0 = this;
            com.airbnb.epoxy.h r0 = r0.f37487f
            return r0
    }

    @Override // com.airbnb.epoxy.AbstractC3229f
    public final java.util.List<? extends com.airbnb.epoxy.AbstractC3245w<?>> x() {
            r0 = this;
            com.airbnb.epoxy.e r0 = r0.f37534j
            java.util.List<? extends com.airbnb.epoxy.w<?>> r0 = r0.f37479f
            return r0
    }

    @Override // com.airbnb.epoxy.AbstractC3229f
    public final boolean z(int r1) {
            r0 = this;
            com.airbnb.epoxy.r r0 = r0.f37535k
            boolean r0 = r0.isStickyHeader(r1)
            return r0
    }
}
