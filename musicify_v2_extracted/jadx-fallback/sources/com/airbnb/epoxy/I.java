package com.airbnb.epoxy;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class I extends androidx.recyclerview.widget.p.d {
    @Override // androidx.recyclerview.widget.p.d
    public final boolean a(androidx.recyclerview.widget.RecyclerView r2, androidx.recyclerview.widget.RecyclerView.D r3, androidx.recyclerview.widget.RecyclerView.D r4) {
            r1 = this;
            java.lang.String r0 = "recyclerView"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r2 = "current"
            kotlin.jvm.internal.l.g(r3, r2)
            java.lang.String r2 = "target"
            kotlin.jvm.internal.l.g(r4, r2)
            com.airbnb.epoxy.J r3 = (com.airbnb.epoxy.J) r3
            com.airbnb.epoxy.J r4 = (com.airbnb.epoxy.J) r4
            com.airbnb.epoxy.C r1 = (com.airbnb.epoxy.C) r1
            r4.s()
            com.airbnb.epoxy.w r2 = r4.f37401u
            boolean r1 = r1.y(r2)
            return r1
    }

    @Override // androidx.recyclerview.widget.p.d
    public final androidx.recyclerview.widget.RecyclerView.D b(androidx.recyclerview.widget.RecyclerView.D r2, java.util.ArrayList r3, int r4, int r5) {
            r1 = this;
            java.lang.String r0 = "selected"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "dropTargets"
            kotlin.jvm.internal.l.g(r3, r0)
            com.airbnb.epoxy.J r2 = (com.airbnb.epoxy.J) r2
            androidx.recyclerview.widget.RecyclerView$D r1 = super.b(r2, r3, r4, r5)
            boolean r2 = r1 instanceof com.airbnb.epoxy.J
            if (r2 == 0) goto L17
            com.airbnb.epoxy.J r1 = (com.airbnb.epoxy.J) r1
            return r1
        L17:
            r1 = 0
            return r1
    }

    @Override // androidx.recyclerview.widget.p.d
    public final void c(androidx.recyclerview.widget.RecyclerView r2, androidx.recyclerview.widget.RecyclerView.D r3) {
            r1 = this;
            java.lang.String r0 = "recyclerView"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "viewHolder"
            kotlin.jvm.internal.l.g(r3, r0)
            com.airbnb.epoxy.J r3 = (com.airbnb.epoxy.J) r3
            r1.u(r2, r3)
            return
    }

    @Override // androidx.recyclerview.widget.p.d
    public final void f(androidx.recyclerview.widget.RecyclerView.D r1) {
            r0 = this;
            java.lang.String r0 = "viewHolder"
            kotlin.jvm.internal.l.g(r1, r0)
            com.airbnb.epoxy.J r1 = (com.airbnb.epoxy.J) r1
            return
    }

    @Override // androidx.recyclerview.widget.p.d
    public final int g(androidx.recyclerview.widget.RecyclerView r3, androidx.recyclerview.widget.RecyclerView.D r4) {
            r2 = this;
            java.lang.String r0 = "recyclerView"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "viewHolder"
            kotlin.jvm.internal.l.g(r4, r0)
            com.airbnb.epoxy.J r4 = (com.airbnb.epoxy.J) r4
            com.airbnb.epoxy.C r2 = (com.airbnb.epoxy.C) r2
            r4.s()
            com.airbnb.epoxy.w r0 = r4.f37401u
            com.airbnb.epoxy.J r1 = r2.f37365f
            if (r1 != 0) goto L25
            com.airbnb.epoxy.J r1 = r2.f37366g
            if (r1 != 0) goto L25
            r1 = 2131362663(0x7f0a0367, float:1.8345113E38)
            java.lang.Object r3 = r3.getTag(r1)
            if (r3 == 0) goto L25
            goto L33
        L25:
            boolean r3 = r2.y(r0)
            if (r3 == 0) goto L33
            r4.c()
            int r2 = r2.z()
            return r2
        L33:
            r2 = 0
            return r2
    }

    @Override // androidx.recyclerview.widget.p.d
    public final float i(androidx.recyclerview.widget.RecyclerView.D r2) {
            r1 = this;
            java.lang.String r0 = "viewHolder"
            kotlin.jvm.internal.l.g(r2, r0)
            com.airbnb.epoxy.J r2 = (com.airbnb.epoxy.J) r2
            float r1 = r1.v(r2)
            return r1
    }

    @Override // androidx.recyclerview.widget.p.d
    public final void o(android.graphics.Canvas r2, androidx.recyclerview.widget.RecyclerView r3, androidx.recyclerview.widget.RecyclerView.D r4, float r5, float r6, int r7, boolean r8) {
            r1 = this;
            java.lang.String r0 = "c"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "viewHolder"
            kotlin.jvm.internal.l.g(r4, r0)
            com.airbnb.epoxy.J r4 = (com.airbnb.epoxy.J) r4
            r1.w(r2, r3, r4, r5, r6, r7, r8)
            return
    }

    @Override // androidx.recyclerview.widget.p.d
    public final void p(android.graphics.Canvas r1, androidx.recyclerview.widget.RecyclerView r2, androidx.recyclerview.widget.RecyclerView.D r3, float r4, int r5, boolean r6) {
            r0 = this;
            java.lang.String r0 = "c"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "viewHolder"
            kotlin.jvm.internal.l.g(r3, r0)
            boolean r0 = r3 instanceof com.airbnb.epoxy.J
            if (r0 == 0) goto L11
            com.airbnb.epoxy.J r3 = (com.airbnb.epoxy.J) r3
            goto L12
        L11:
            r3 = 0
        L12:
            java.lang.String r0 = "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.ViewHolder"
            kotlin.jvm.internal.l.e(r3, r0)
            return
    }

    @Override // androidx.recyclerview.widget.p.d
    public final boolean q(androidx.recyclerview.widget.RecyclerView r3, androidx.recyclerview.widget.RecyclerView.D r4, androidx.recyclerview.widget.RecyclerView.D r5) {
            r2 = this;
            java.lang.String r0 = "recyclerView"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r3 = "viewHolder"
            kotlin.jvm.internal.l.g(r4, r3)
            com.airbnb.epoxy.J r4 = (com.airbnb.epoxy.J) r4
            com.airbnb.epoxy.J r5 = (com.airbnb.epoxy.J) r5
            com.airbnb.epoxy.C r2 = (com.airbnb.epoxy.C) r2
            com.airbnb.epoxy.r r3 = r2.f37363d
            if (r3 == 0) goto L49
            int r0 = r4.c()
            int r5 = r5.c()
            r3.moveModel(r0, r5)
            r4.s()
            com.airbnb.epoxy.w r3 = r4.f37401u
            boolean r1 = r2.y(r3)
            if (r1 == 0) goto L31
            android.view.View r4 = r4.f33215a
            r2.C(r0, r5, r4, r3)
            r2 = 1
            return r2
        L31:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "A model was dragged that is not a valid target: "
            r4.<init>(r5)
            java.lang.Class r3 = r3.getClass()
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            r2.<init>(r3)
            throw r2
        L49:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "A controller must be provided in the constructor if dragging is enabled"
            r2.<init>(r3)
            throw r2
    }

    @Override // androidx.recyclerview.widget.p.d
    public final void r(androidx.recyclerview.widget.RecyclerView r2, androidx.recyclerview.widget.RecyclerView.D r3, int r4, androidx.recyclerview.widget.RecyclerView.D r5, int r6, int r7, int r8) {
            r1 = this;
            java.lang.String r0 = "recyclerView"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "viewHolder"
            kotlin.jvm.internal.l.g(r3, r0)
            com.airbnb.epoxy.J r3 = (com.airbnb.epoxy.J) r3
            com.airbnb.epoxy.J r5 = (com.airbnb.epoxy.J) r5
            super.r(r2, r3, r4, r5, r6, r7, r8)
            return
    }

    @Override // androidx.recyclerview.widget.p.d
    public final void s(androidx.recyclerview.widget.RecyclerView.D r6, int r7) {
            r5 = this;
            com.airbnb.epoxy.J r6 = (com.airbnb.epoxy.J) r6
            com.airbnb.epoxy.C r5 = (com.airbnb.epoxy.C) r5
            if (r6 == 0) goto L52
            r6.s()
            com.airbnb.epoxy.w r0 = r6.f37401u
            boolean r1 = r5.y(r0)
            if (r1 == 0) goto L3a
            android.view.View r1 = r6.f33215a
            android.view.ViewParent r2 = r1.getParent()
            androidx.recyclerview.widget.RecyclerView r2 = (androidx.recyclerview.widget.RecyclerView) r2
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            r4 = 2131362663(0x7f0a0367, float:1.8345113E38)
            r2.setTag(r4, r3)
            r2 = 1
            if (r7 != r2) goto L2e
            r5.f37366g = r6
            int r6 = r6.c()
            r5.G(r0, r1, r6)
            return
        L2e:
            r0 = 2
            if (r7 != r0) goto L74
            r5.f37365f = r6
            r6.c()
            r5.B()
            return
        L3a:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "A model was selected that is not a valid target: "
            r6.<init>(r7)
            java.lang.Class r7 = r0.getClass()
            r6.append(r7)
            java.lang.String r6 = r6.toString()
            r5.<init>(r6)
            throw r5
        L52:
            com.airbnb.epoxy.J r6 = r5.f37365f
            r7 = 0
            if (r6 == 0) goto L64
            r6.s()
            com.airbnb.epoxy.J r6 = r5.f37365f
            android.view.View r6 = r6.f33215a
            r5.A()
            r5.f37365f = r7
            return
        L64:
            com.airbnb.epoxy.J r6 = r5.f37366g
            if (r6 == 0) goto L74
            r6.s()
            com.airbnb.epoxy.J r6 = r5.f37366g
            android.view.View r6 = r6.f33215a
            r5.F()
            r5.f37366g = r7
        L74:
            return
    }

    @Override // androidx.recyclerview.widget.p.d
    public final void t(androidx.recyclerview.widget.RecyclerView.D r4, int r5) {
            r3 = this;
            java.lang.String r0 = "viewHolder"
            kotlin.jvm.internal.l.g(r4, r0)
            com.airbnb.epoxy.J r4 = (com.airbnb.epoxy.J) r4
            com.airbnb.epoxy.C r3 = (com.airbnb.epoxy.C) r3
            r4.s()
            com.airbnb.epoxy.w r0 = r4.f37401u
            int r1 = r4.c()
            boolean r2 = r3.y(r0)
            if (r2 == 0) goto L1e
            android.view.View r4 = r4.f33215a
            r3.D(r1, r5, r4, r0)
            return
        L1e:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "A model was swiped that is not a valid target: "
            r4.<init>(r5)
            java.lang.Class r5 = r0.getClass()
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            r3.<init>(r4)
            throw r3
    }

    public void u(androidx.recyclerview.widget.RecyclerView r2, com.airbnb.epoxy.J r3) {
            r1 = this;
            java.lang.String r0 = "recyclerView"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "viewHolder"
            kotlin.jvm.internal.l.g(r3, r0)
            super.c(r2, r3)
            return
    }

    public float v(com.airbnb.epoxy.J r1) {
            r0 = this;
            java.lang.String r0 = "viewHolder"
            kotlin.jvm.internal.l.g(r1, r0)
            r0 = 1056964608(0x3f000000, float:0.5)
            return r0
    }

    public void w(android.graphics.Canvas r2, androidx.recyclerview.widget.RecyclerView r3, com.airbnb.epoxy.J r4, float r5, float r6, int r7, boolean r8) {
            r1 = this;
            java.lang.String r0 = "c"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "viewHolder"
            kotlin.jvm.internal.l.g(r4, r0)
            super.o(r2, r3, r4, r5, r6, r7, r8)
            return
    }
}
