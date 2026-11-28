package com.apple.android.music;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Y extends com.airbnb.epoxy.AbstractC3235l implements com.airbnb.epoxy.N<com.airbnb.epoxy.AbstractC3235l.a> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public J4.W2 f38255k;
    public Cg.a l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f38256x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public java.lang.String f38257y;

    public Y() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // com.airbnb.epoxy.AbstractC3235l, com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final void A(java.lang.Object r1) {
            r0 = this;
            com.airbnb.epoxy.l$a r1 = (com.airbnb.epoxy.AbstractC3235l.a) r1
            super.M(r1)
            return
    }

    @Override // com.airbnb.epoxy.D
    public final /* bridge */ /* synthetic */ void G(float r1, float r2, int r3, int r4, com.airbnb.epoxy.AbstractC3243u r5) {
            r0 = this;
            com.airbnb.epoxy.l$a r5 = (com.airbnb.epoxy.AbstractC3235l.a) r5
            return
    }

    @Override // com.airbnb.epoxy.D
    public final void H(int r2, com.airbnb.epoxy.AbstractC3243u r3) {
            r1 = this;
            com.airbnb.epoxy.l$a r3 = (com.airbnb.epoxy.AbstractC3235l.a) r3
            Cg.a r0 = r1.l
            if (r0 == 0) goto L9
            r0.g(r1, r3, r2)
        L9:
            return
    }

    @Override // com.airbnb.epoxy.AbstractC3235l, com.airbnb.epoxy.D
    public final void I(com.airbnb.epoxy.AbstractC3243u r1) {
            r0 = this;
            com.airbnb.epoxy.l$a r1 = (com.airbnb.epoxy.AbstractC3235l.a) r1
            super.M(r1)
            return
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void K(androidx.databinding.ViewDataBinding r3) {
            r2 = this;
            int r0 = r2.f38256x
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1 = 336(0x150, float:4.71E-43)
            boolean r0 = r3.j0(r1, r0)
            if (r0 == 0) goto L21
            r0 = 441(0x1b9, float:6.18E-43)
            java.lang.String r2 = r2.f38257y
            boolean r2 = r3.j0(r0, r2)
            if (r2 == 0) goto L19
            return
        L19:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L21:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute position was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(com.airbnb.epoxy.AbstractC3245w r3, androidx.databinding.ViewDataBinding r4) {
            r2 = this;
            boolean r0 = r3 instanceof com.apple.android.music.Y
            if (r0 != 0) goto L8
            r2.K(r4)
            return
        L8:
            com.apple.android.music.Y r3 = (com.apple.android.music.Y) r3
            int r0 = r2.f38256x
            int r1 = r3.f38256x
            if (r0 == r1) goto L19
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1 = 336(0x150, float:4.71E-43)
            r4.j0(r1, r0)
        L19:
            java.lang.String r0 = r2.f38257y
            java.lang.String r3 = r3.f38257y
            if (r0 == 0) goto L26
            boolean r3 = r0.equals(r3)
            if (r3 != 0) goto L2f
            goto L28
        L26:
            if (r3 == 0) goto L2f
        L28:
            r3 = 441(0x1b9, float:6.18E-43)
            java.lang.String r2 = r2.f38257y
            r4.j0(r3, r2)
        L2f:
            return
    }

    @Override // com.airbnb.epoxy.N
    public final void b(int r2, java.lang.Object r3) {
            r1 = this;
            com.airbnb.epoxy.l$a r3 = (com.airbnb.epoxy.AbstractC3235l.a) r3
            J4.W2 r0 = r1.f38255k
            if (r0 == 0) goto L9
            r0.onModelBound(r1, r3, r2)
        L9:
            java.lang.String r3 = "The model was changed during the bind call."
            r1.B(r2, r3)
            return
    }

    @Override // com.airbnb.epoxy.N
    public final void c(int r1, java.lang.Object r2) {
            r0 = this;
            com.airbnb.epoxy.l$a r2 = (com.airbnb.epoxy.AbstractC3235l.a) r2
            java.lang.String r2 = "The model was changed between being added to the controller and being bound."
            r0.B(r1, r2)
            return
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final void d(com.airbnb.epoxy.r r1) {
            r0 = this;
            r1.addInternal(r0)
            r0.e(r1)
            return
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r5 != r4) goto L4
            goto L4e
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.Y
            r2 = 0
            if (r1 != 0) goto La
            goto L4d
        La:
            boolean r1 = super.equals(r5)
            if (r1 != 0) goto L11
            goto L4d
        L11:
            com.apple.android.music.Y r5 = (com.apple.android.music.Y) r5
            J4.W2 r1 = r4.f38255k
            if (r1 != 0) goto L19
            r1 = r0
            goto L1a
        L19:
            r1 = r2
        L1a:
            J4.W2 r3 = r5.f38255k
            if (r3 != 0) goto L20
            r3 = r0
            goto L21
        L20:
            r3 = r2
        L21:
            if (r1 == r3) goto L24
            goto L4d
        L24:
            Cg.a r1 = r4.l
            if (r1 != 0) goto L2a
            r1 = r0
            goto L2b
        L2a:
            r1 = r2
        L2b:
            Cg.a r3 = r5.l
            if (r3 != 0) goto L31
            r3 = r0
            goto L32
        L31:
            r3 = r2
        L32:
            if (r1 == r3) goto L35
            goto L4d
        L35:
            int r1 = r4.f38256x
            int r3 = r5.f38256x
            if (r1 == r3) goto L3c
            goto L4d
        L3c:
            java.lang.String r4 = r4.f38257y
            if (r4 == 0) goto L49
            java.lang.String r5 = r5.f38257y
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L4e
            goto L4d
        L49:
            java.lang.String r4 = r5.f38257y
            if (r4 == 0) goto L4e
        L4d:
            return r2
        L4e:
            return r0
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
            r4 = this;
            int r0 = super.hashCode()
            int r0 = r0 * 31
            J4.W2 r1 = r4.f38255k
            r2 = 1
            r3 = 0
            if (r1 == 0) goto Le
            r1 = r2
            goto Lf
        Le:
            r1 = r3
        Lf:
            int r0 = r0 + r1
            int r0 = r0 * 961
            Cg.a r1 = r4.l
            if (r1 == 0) goto L17
            goto L18
        L17:
            r2 = r3
        L18:
            int r0 = r0 + r2
            int r0 = r0 * 961
            int r1 = r4.f38256x
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r4 = r4.f38257y
            if (r4 == 0) goto L28
            int r3 = r4.hashCode()
        L28:
            int r0 = r0 + r3
            return r0
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
            r0 = this;
            r0 = 2131558941(0x7f0d021d, float:1.8743212E38)
            return r0
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final com.airbnb.epoxy.AbstractC3245w o(long r1) {
            r0 = this;
            super.o(r1)
            return r0
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "EpoxyLinkBlockMultiroomBindingModel_{position="
            r0.<init>(r1)
            int r1 = r2.f38256x
            r0.append(r1)
            java.lang.String r1 = ", title="
            r0.append(r1)
            java.lang.String r1 = r2.f38257y
            r0.append(r1)
            java.lang.String r1 = "}"
            r0.append(r1)
            java.lang.String r2 = super.toString()
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void w(float r1, float r2, int r3, int r4, java.lang.Object r5) {
            r0 = this;
            com.airbnb.epoxy.l$a r5 = (com.airbnb.epoxy.AbstractC3235l.a) r5
            return
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final void x(int r2, java.lang.Object r3) {
            r1 = this;
            com.airbnb.epoxy.l$a r3 = (com.airbnb.epoxy.AbstractC3235l.a) r3
            Cg.a r0 = r1.l
            if (r0 == 0) goto L9
            r0.g(r1, r3, r2)
        L9:
            return
    }
}
