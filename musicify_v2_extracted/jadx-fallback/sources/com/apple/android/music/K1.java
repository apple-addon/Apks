package com.apple.android.music;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class K1 extends com.airbnb.epoxy.AbstractC3235l implements com.airbnb.epoxy.N<com.airbnb.epoxy.AbstractC3235l.a> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public java.lang.String f38049H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public java.lang.String f38050L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public java.lang.Integer f38051M;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public com.apple.android.music.listennow.ListenNowEpoxyController.C3741q f38052k;
    public com.apple.android.music.listennow.ListenNowEpoxyController.C3742r l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public java.lang.String f38053x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public java.lang.String f38054y;

    public K1() {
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
            com.apple.android.music.listennow.ListenNowEpoxyController$r r0 = r1.l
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
            r0 = 190(0xbe, float:2.66E-43)
            java.lang.String r1 = r2.f38053x
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L53
            r0 = 441(0x1b9, float:6.18E-43)
            java.lang.String r1 = r2.f38054y
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L4b
            r0 = 424(0x1a8, float:5.94E-43)
            java.lang.String r1 = r2.f38049H
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L43
            r0 = 9
            java.lang.String r1 = r2.f38050L
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L3b
            r0 = 131(0x83, float:1.84E-43)
            java.lang.Integer r2 = r2.f38051M
            boolean r2 = r3.j0(r0, r2)
            if (r2 == 0) goto L33
            return
        L33:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute entityType was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L3b:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute actionLabel was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L43:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute subtitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L4b:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L53:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute imageUrl was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(com.airbnb.epoxy.AbstractC3245w r3, androidx.databinding.ViewDataBinding r4) {
            r2 = this;
            boolean r0 = r3 instanceof com.apple.android.music.K1
            if (r0 != 0) goto L8
            r2.K(r4)
            return
        L8:
            com.apple.android.music.K1 r3 = (com.apple.android.music.K1) r3
            java.lang.String r0 = r2.f38053x
            if (r0 == 0) goto L17
            java.lang.String r1 = r3.f38053x
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L22
            goto L1b
        L17:
            java.lang.String r0 = r3.f38053x
            if (r0 == 0) goto L22
        L1b:
            r0 = 190(0xbe, float:2.66E-43)
            java.lang.String r1 = r2.f38053x
            r4.j0(r0, r1)
        L22:
            java.lang.String r0 = r2.f38054y
            if (r0 == 0) goto L2f
            java.lang.String r1 = r3.f38054y
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L3a
            goto L33
        L2f:
            java.lang.String r0 = r3.f38054y
            if (r0 == 0) goto L3a
        L33:
            r0 = 441(0x1b9, float:6.18E-43)
            java.lang.String r1 = r2.f38054y
            r4.j0(r0, r1)
        L3a:
            java.lang.String r0 = r2.f38049H
            if (r0 == 0) goto L47
            java.lang.String r1 = r3.f38049H
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L52
            goto L4b
        L47:
            java.lang.String r0 = r3.f38049H
            if (r0 == 0) goto L52
        L4b:
            r0 = 424(0x1a8, float:5.94E-43)
            java.lang.String r1 = r2.f38049H
            r4.j0(r0, r1)
        L52:
            java.lang.String r0 = r2.f38050L
            if (r0 == 0) goto L5f
            java.lang.String r1 = r3.f38050L
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L6a
            goto L63
        L5f:
            java.lang.String r0 = r3.f38050L
            if (r0 == 0) goto L6a
        L63:
            r0 = 9
            java.lang.String r1 = r2.f38050L
            r4.j0(r0, r1)
        L6a:
            java.lang.Integer r0 = r2.f38051M
            java.lang.Integer r3 = r3.f38051M
            if (r0 == 0) goto L77
            boolean r3 = r0.equals(r3)
            if (r3 != 0) goto L80
            goto L79
        L77:
            if (r3 == 0) goto L80
        L79:
            r3 = 131(0x83, float:1.84E-43)
            java.lang.Integer r2 = r2.f38051M
            r4.j0(r3, r2)
        L80:
            return
    }

    @Override // com.airbnb.epoxy.N
    public final void b(int r2, java.lang.Object r3) {
            r1 = this;
            com.airbnb.epoxy.l$a r3 = (com.airbnb.epoxy.AbstractC3235l.a) r3
            com.apple.android.music.listennow.ListenNowEpoxyController$q r0 = r1.f38052k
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
            if (r5 != r4) goto L5
            goto L93
        L5:
            boolean r1 = r5 instanceof com.apple.android.music.K1
            r2 = 0
            if (r1 != 0) goto Lc
            goto L92
        Lc:
            boolean r1 = super.equals(r5)
            if (r1 != 0) goto L14
            goto L92
        L14:
            com.apple.android.music.K1 r5 = (com.apple.android.music.K1) r5
            com.apple.android.music.listennow.ListenNowEpoxyController$q r1 = r4.f38052k
            if (r1 != 0) goto L1c
            r1 = r0
            goto L1d
        L1c:
            r1 = r2
        L1d:
            com.apple.android.music.listennow.ListenNowEpoxyController$q r3 = r5.f38052k
            if (r3 != 0) goto L23
            r3 = r0
            goto L24
        L23:
            r3 = r2
        L24:
            if (r1 == r3) goto L28
            goto L92
        L28:
            com.apple.android.music.listennow.ListenNowEpoxyController$r r1 = r4.l
            if (r1 != 0) goto L2e
            r1 = r0
            goto L2f
        L2e:
            r1 = r2
        L2f:
            com.apple.android.music.listennow.ListenNowEpoxyController$r r3 = r5.l
            if (r3 != 0) goto L35
            r3 = r0
            goto L36
        L35:
            r3 = r2
        L36:
            if (r1 == r3) goto L39
            goto L92
        L39:
            java.lang.String r1 = r4.f38053x
            if (r1 == 0) goto L46
            java.lang.String r3 = r5.f38053x
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L4b
            goto L92
        L46:
            java.lang.String r1 = r5.f38053x
            if (r1 == 0) goto L4b
            goto L92
        L4b:
            java.lang.String r1 = r4.f38054y
            if (r1 == 0) goto L58
            java.lang.String r3 = r5.f38054y
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L5d
            goto L92
        L58:
            java.lang.String r1 = r5.f38054y
            if (r1 == 0) goto L5d
            goto L92
        L5d:
            java.lang.String r1 = r4.f38049H
            if (r1 == 0) goto L6a
            java.lang.String r3 = r5.f38049H
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L6f
            goto L92
        L6a:
            java.lang.String r1 = r5.f38049H
            if (r1 == 0) goto L6f
            goto L92
        L6f:
            java.lang.String r1 = r4.f38050L
            if (r1 == 0) goto L7c
            java.lang.String r3 = r5.f38050L
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L81
            goto L92
        L7c:
            java.lang.String r1 = r5.f38050L
            if (r1 == 0) goto L81
            goto L92
        L81:
            java.lang.Integer r4 = r4.f38051M
            if (r4 == 0) goto L8e
            java.lang.Integer r5 = r5.f38051M
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L93
            goto L92
        L8e:
            java.lang.Integer r4 = r5.f38051M
            if (r4 == 0) goto L93
        L92:
            return r2
        L93:
            return r0
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
            r4 = this;
            int r0 = super.hashCode()
            int r0 = r0 * 31
            com.apple.android.music.listennow.ListenNowEpoxyController$q r1 = r4.f38052k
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
            com.apple.android.music.listennow.ListenNowEpoxyController$r r1 = r4.l
            if (r1 == 0) goto L17
            goto L18
        L17:
            r2 = r3
        L18:
            int r0 = r0 + r2
            int r0 = r0 * 961
            java.lang.String r1 = r4.f38053x
            if (r1 == 0) goto L24
            int r1 = r1.hashCode()
            goto L25
        L24:
            r1 = r3
        L25:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r1 = r4.f38054y
            if (r1 == 0) goto L31
            int r1 = r1.hashCode()
            goto L32
        L31:
            r1 = r3
        L32:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r1 = r4.f38049H
            if (r1 == 0) goto L3e
            int r1 = r1.hashCode()
            goto L3f
        L3e:
            r1 = r3
        L3f:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r1 = r4.f38050L
            if (r1 == 0) goto L4b
            int r1 = r1.hashCode()
            goto L4c
        L4b:
            r1 = r3
        L4c:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.Integer r4 = r4.f38051M
            if (r4 == 0) goto L57
            int r3 = r4.hashCode()
        L57:
            int r0 = r0 + r3
            return r0
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
            r0 = this;
            r0 = 2131560358(0x7f0d07a6, float:1.8746086E38)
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
            java.lang.String r1 = "ViewListenNowSetUpSocialProfileBlockBindingModel_{imageUrl="
            r0.<init>(r1)
            java.lang.String r1 = r2.f38053x
            r0.append(r1)
            java.lang.String r1 = ", title="
            r0.append(r1)
            java.lang.String r1 = r2.f38054y
            r0.append(r1)
            java.lang.String r1 = ", subtitle="
            r0.append(r1)
            java.lang.String r1 = r2.f38049H
            r0.append(r1)
            java.lang.String r1 = ", actionLabel="
            r0.append(r1)
            java.lang.String r1 = r2.f38050L
            r0.append(r1)
            java.lang.String r1 = ", entityType="
            r0.append(r1)
            java.lang.Integer r1 = r2.f38051M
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
            com.apple.android.music.listennow.ListenNowEpoxyController$r r0 = r1.l
            if (r0 == 0) goto L9
            r0.g(r1, r3, r2)
        L9:
            return
    }
}
