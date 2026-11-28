package com.airbnb.epoxy;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class A extends com.airbnb.epoxy.D<com.airbnb.epoxy.Y> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final java.util.ArrayList f37362k;
    public final boolean l;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements com.airbnb.epoxy.A.b {
        @Override // com.airbnb.epoxy.A.b
        public final void a(com.airbnb.epoxy.AbstractC3245w r1, com.airbnb.epoxy.J r2, int r3) {
                r0 = this;
                java.lang.Object r0 = r2.u()
                r1.u(r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        void a(com.airbnb.epoxy.AbstractC3245w r1, com.airbnb.epoxy.J r2, int r3);
    }

    public A() {
            r2 = this;
            r2.<init>()
            r0 = 0
            r2.l = r0
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r2.f37362k = r1
            r2.l = r0
            return
    }

    public A(java.util.ArrayList r4) {
            r3 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>(r4)
            r3.<init>()
            r4 = 0
            r3.l = r4
            boolean r1 = r0.isEmpty()
            if (r1 != 0) goto L40
            r3.f37362k = r0
            r3.t()
            r1 = 2131559401(0x7f0d03e9, float:1.8744145E38)
            r3.f37593b = r1
            java.lang.Object r1 = r0.get(r4)
            com.airbnb.epoxy.w r1 = (com.airbnb.epoxy.AbstractC3245w) r1
            long r1 = r1.f37592a
            r3.o(r1)
            java.util.Iterator r0 = r0.iterator()
        L2a:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L3d
            java.lang.Object r1 = r0.next()
            com.airbnb.epoxy.w r1 = (com.airbnb.epoxy.AbstractC3245w) r1
            boolean r1 = r1.y()
            if (r1 == 0) goto L2a
            r4 = 1
        L3d:
            r3.l = r4
            return
        L40:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "Models cannot be empty"
            r3.<init>(r4)
            throw r3
    }

    public static void J(com.airbnb.epoxy.J r0, com.airbnb.epoxy.AbstractC3245w r1) {
            r1.getClass()
            android.view.View r0 = r0.f33215a
            r1 = 0
            r0.setVisibility(r1)
            return
    }

    public static void M(com.airbnb.epoxy.Y r4) {
            com.airbnb.epoxy.A r0 = r4.f37445f
            if (r0 == 0) goto L1d
            java.util.ArrayList<com.airbnb.epoxy.J> r0 = r4.f37441b
            int r1 = r0.size()
            r2 = 0
        Lb:
            if (r2 >= r1) goto L19
            int r3 = r0.size()
            int r3 = r3 + (-1)
            r4.c(r3)
            int r2 = r2 + 1
            goto Lb
        L19:
            r0 = 0
            r4.f37445f = r0
            return
        L1d:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r0 = "Group is not bound"
            r4.<init>(r0)
            throw r4
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void A(java.lang.Object r1) {
            r0 = this;
            com.airbnb.epoxy.Y r1 = (com.airbnb.epoxy.Y) r1
            M(r1)
            return
    }

    @Override // com.airbnb.epoxy.D
    public final void C(com.airbnb.epoxy.AbstractC3243u r2) {
            r1 = this;
            com.airbnb.epoxy.Y r2 = (com.airbnb.epoxy.Y) r2
            com.airbnb.epoxy.x r0 = new com.airbnb.epoxy.x
            r0.<init>()
            r1.K(r2, r0)
            return
    }

    @Override // com.airbnb.epoxy.D
    public final com.airbnb.epoxy.AbstractC3243u D(android.view.ViewGroup r1) {
            r0 = this;
            com.airbnb.epoxy.Y r0 = new com.airbnb.epoxy.Y
            r0.<init>(r1)
            return r0
    }

    @Override // com.airbnb.epoxy.D
    public final /* bridge */ /* synthetic */ void E(com.airbnb.epoxy.AbstractC3243u r1) {
            r0 = this;
            com.airbnb.epoxy.Y r1 = (com.airbnb.epoxy.Y) r1
            r0.L(r1)
            return
    }

    @Override // com.airbnb.epoxy.D
    public final void F(com.airbnb.epoxy.AbstractC3243u r2) {
            r1 = this;
            com.airbnb.epoxy.Y r2 = (com.airbnb.epoxy.Y) r2
            com.airbnb.epoxy.B r0 = new com.airbnb.epoxy.B
            r0.<init>()
            r1.K(r2, r0)
            return
    }

    @Override // com.airbnb.epoxy.D
    public final /* bridge */ /* synthetic */ void I(com.airbnb.epoxy.AbstractC3243u r1) {
            r0 = this;
            com.airbnb.epoxy.Y r1 = (com.airbnb.epoxy.Y) r1
            M(r1)
            return
    }

    public final void K(com.airbnb.epoxy.Y r17, com.airbnb.epoxy.A.b r18) {
            r16 = this;
            r0 = r16
            r1 = r17
            r1.getClass()
            com.airbnb.epoxy.A r2 = r1.f37445f
            java.util.ArrayList r3 = r0.f37362k
            java.util.ArrayList<com.airbnb.epoxy.J> r4 = r1.f37441b
            if (r2 != r0) goto L11
            goto L12d
        L11:
            if (r2 == 0) goto L33
            java.util.ArrayList r6 = r2.f37362k
            int r7 = r6.size()
            int r8 = r3.size()
            if (r7 <= r8) goto L33
            int r6 = r6.size()
            int r6 = r6 + (-1)
            int r7 = r3.size()
            if (r7 > r6) goto L33
        L2b:
            r1.c(r6)
            if (r6 == r7) goto L33
            int r6 = r6 + (-1)
            goto L2b
        L33:
            r1.f37445f = r0
            int r0 = r3.size()
            java.lang.Object r6 = r1.f37444e
            java.lang.String r7 = "stubs"
            r8 = 0
            if (r6 == 0) goto L149
            java.util.Collection r6 = (java.util.Collection) r6
            boolean r6 = r6.isEmpty()
            if (r6 != 0) goto L7c
            java.lang.Object r6 = r1.f37444e
            if (r6 == 0) goto L78
            int r6 = r6.size()
            if (r6 >= r0) goto L7c
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "Insufficient view stubs for EpoxyModelGroup. "
            java.lang.String r4 = " models were provided but only "
            java.lang.StringBuilder r0 = J3.C1334e.c(r0, r3, r4)
            java.lang.Object r1 = r1.f37444e
            if (r1 != 0) goto L64
            kotlin.jvm.internal.l.m(r7)
            throw r8
        L64:
            int r1 = r1.size()
            r0.append(r1)
            java.lang.String r1 = " view stubs exist."
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r2.<init>(r0)
            throw r2
        L78:
            kotlin.jvm.internal.l.m(r7)
            throw r8
        L7c:
            r4.ensureCapacity(r0)
            r6 = 0
        L80:
            if (r6 >= r0) goto L12d
            java.lang.Object r9 = r3.get(r6)
            com.airbnb.epoxy.w r9 = (com.airbnb.epoxy.AbstractC3245w) r9
            if (r2 == 0) goto L95
            java.util.ArrayList r10 = r2.f37362k
            if (r10 == 0) goto L95
            java.lang.Object r10 = p042bi.v.e0(r6, r10)
            com.airbnb.epoxy.w r10 = (com.airbnb.epoxy.AbstractC3245w) r10
            goto L96
        L95:
            r10 = r8
        L96:
            java.lang.Object r11 = r1.f37444e
            if (r11 == 0) goto L129
            java.lang.Object r11 = p042bi.v.e0(r6, r11)
            com.airbnb.epoxy.n0 r11 = (com.airbnb.epoxy.n0) r11
            java.lang.String r12 = "childContainer"
            if (r11 == 0) goto La7
            android.view.ViewGroup r13 = r11.f37506a
            goto Lab
        La7:
            android.view.ViewGroup r13 = r1.f37443d
            if (r13 == 0) goto L125
        Lab:
            if (r10 == 0) goto Lbb
            int r10 = com.airbnb.epoxy.o0.a(r10)
            int r14 = com.airbnb.epoxy.o0.a(r9)
            if (r10 != r14) goto Lb8
            goto L121
        Lb8:
            r1.c(r6)
        Lbb:
            java.lang.String r10 = "model"
            kotlin.jvm.internal.l.f(r9, r10)
            int r10 = com.airbnb.epoxy.o0.a(r9)
            androidx.recyclerview.widget.RecyclerView$t r14 = r1.f37442c
            androidx.recyclerview.widget.RecyclerView$D r14 = r14.b(r10)
            boolean r15 = r14 instanceof com.airbnb.epoxy.J
            if (r15 == 0) goto Ld1
            com.airbnb.epoxy.J r14 = (com.airbnb.epoxy.J) r14
            goto Ld2
        Ld1:
            r14 = r8
        Ld2:
            if (r14 != 0) goto Lef
            com.airbnb.epoxy.P r14 = com.airbnb.epoxy.Y.f37439g
            r14.getClass()
            android.view.ViewGroup r15 = r1.f37440a
            java.lang.String r5 = "modelGroupParent"
            kotlin.jvm.internal.l.g(r15, r5)
            r14.f37435d = r9
            r14.f37436e = r15
            androidx.recyclerview.widget.RecyclerView$D r5 = r14.c(r13, r10)
            com.airbnb.epoxy.J r5 = (com.airbnb.epoxy.J) r5
            r14.f37435d = r8
            r14.f37436e = r8
            r14 = r5
        Lef:
            android.view.View r5 = r14.f33215a
            if (r11 != 0) goto Lff
            android.view.ViewGroup r9 = r1.f37443d
            if (r9 == 0) goto Lfb
            r9.addView(r5, r6)
            goto L11e
        Lfb:
            kotlin.jvm.internal.l.m(r12)
            throw r8
        Lff:
            java.lang.String r9 = "holder.itemView"
            kotlin.jvm.internal.l.f(r5, r9)
            r11.a()
            android.view.ViewStub r9 = r11.f37507b
            int r10 = r9.getInflatedId()
            r12 = -1
            if (r10 == r12) goto L113
            r5.setId(r10)
        L113:
            android.view.ViewGroup$LayoutParams r9 = r9.getLayoutParams()
            android.view.ViewGroup r10 = r11.f37506a
            int r11 = r11.f37508c
            r10.addView(r5, r11, r9)
        L11e:
            r4.add(r6, r14)
        L121:
            int r6 = r6 + 1
            goto L80
        L125:
            kotlin.jvm.internal.l.m(r12)
            throw r8
        L129:
            kotlin.jvm.internal.l.m(r7)
            throw r8
        L12d:
            int r0 = r3.size()
            r5 = 0
        L132:
            if (r5 >= r0) goto L148
            java.lang.Object r1 = r3.get(r5)
            com.airbnb.epoxy.w r1 = (com.airbnb.epoxy.AbstractC3245w) r1
            java.lang.Object r2 = r4.get(r5)
            com.airbnb.epoxy.J r2 = (com.airbnb.epoxy.J) r2
            r6 = r18
            r6.a(r1, r2, r5)
            int r5 = r5 + 1
            goto L132
        L148:
            return
        L149:
            kotlin.jvm.internal.l.m(r7)
            throw r8
    }

    public final void L(com.airbnb.epoxy.Y r2) {
            r1 = this;
            com.airbnb.epoxy.A$a r0 = new com.airbnb.epoxy.A$a
            r0.<init>()
            r1.K(r2, r0)
            return
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            if (r1 != r2) goto L4
            r1 = 1
            return r1
        L4:
            boolean r0 = r2 instanceof com.airbnb.epoxy.A
            if (r0 != 0) goto L9
            goto Lf
        L9:
            boolean r0 = super.equals(r2)
            if (r0 != 0) goto L11
        Lf:
            r1 = 0
            return r1
        L11:
            com.airbnb.epoxy.A r2 = (com.airbnb.epoxy.A) r2
            java.util.ArrayList r1 = r1.f37362k
            java.util.ArrayList r2 = r2.f37362k
            boolean r1 = r1.equals(r2)
            return r1
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final void f(com.airbnb.epoxy.AbstractC3243u r2, com.airbnb.epoxy.AbstractC3245w r3) {
            r1 = this;
            com.airbnb.epoxy.Y r2 = (com.airbnb.epoxy.Y) r2
            boolean r0 = r3 instanceof com.airbnb.epoxy.A
            if (r0 != 0) goto Lf
            com.airbnb.epoxy.x r3 = new com.airbnb.epoxy.x
            r3.<init>()
            r1.K(r2, r3)
            return
        Lf:
            com.airbnb.epoxy.A r3 = (com.airbnb.epoxy.A) r3
            com.airbnb.epoxy.z r0 = new com.airbnb.epoxy.z
            r0.<init>(r3)
            r1.K(r2, r0)
            return
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final void g(com.airbnb.epoxy.AbstractC3243u r1, java.util.List r2) {
            r0 = this;
            com.airbnb.epoxy.Y r1 = (com.airbnb.epoxy.Y) r1
            com.airbnb.epoxy.y r2 = new com.airbnb.epoxy.y
            r2.<init>()
            r0.K(r1, r2)
            return
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final void h(com.airbnb.epoxy.AbstractC3245w r2, java.lang.Object r3) {
            r1 = this;
            com.airbnb.epoxy.Y r3 = (com.airbnb.epoxy.Y) r3
            boolean r0 = r2 instanceof com.airbnb.epoxy.A
            if (r0 != 0) goto Lf
            com.airbnb.epoxy.x r2 = new com.airbnb.epoxy.x
            r2.<init>()
            r1.K(r3, r2)
            return
        Lf:
            com.airbnb.epoxy.A r2 = (com.airbnb.epoxy.A) r2
            com.airbnb.epoxy.z r0 = new com.airbnb.epoxy.z
            r0.<init>(r2)
            r1.K(r3, r0)
            return
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
            r1 = this;
            int r0 = super.hashCode()
            int r0 = r0 * 31
            java.util.ArrayList r1 = r1.f37362k
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            return r1
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final void i(java.lang.Object r2) {
            r1 = this;
            com.airbnb.epoxy.Y r2 = (com.airbnb.epoxy.Y) r2
            com.airbnb.epoxy.x r0 = new com.airbnb.epoxy.x
            r0.<init>()
            r1.K(r2, r0)
            return
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final void j(java.util.List r1, java.lang.Object r2) {
            r0 = this;
            com.airbnb.epoxy.Y r2 = (com.airbnb.epoxy.Y) r2
            com.airbnb.epoxy.y r1 = new com.airbnb.epoxy.y
            r1.<init>()
            r0.K(r2, r1)
            return
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
            r1 = this;
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "You should set a layout with layout(...) instead of using this."
            r1.<init>(r0)
            throw r1
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public int m(int r2, int r3, int r4) {
            r1 = this;
            java.util.ArrayList r1 = r1.f37362k
            r0 = 0
            java.lang.Object r1 = r1.get(r0)
            com.airbnb.epoxy.w r1 = (com.airbnb.epoxy.AbstractC3245w) r1
            int r1 = r1.z(r2, r3, r4)
            return r1
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void u(java.lang.Object r1) {
            r0 = this;
            com.airbnb.epoxy.Y r1 = (com.airbnb.epoxy.Y) r1
            r0.L(r1)
            return
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final void v(java.lang.Object r2) {
            r1 = this;
            com.airbnb.epoxy.Y r2 = (com.airbnb.epoxy.Y) r2
            com.airbnb.epoxy.B r0 = new com.airbnb.epoxy.B
            r0.<init>()
            r1.K(r2, r0)
            return
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final boolean y() {
            r0 = this;
            boolean r0 = r0.l
            return r0
    }
}
