package com.apple.android.music;

/* JADX INFO: renamed from: com.apple.android.music.i1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3608i1 extends com.airbnb.epoxy.AbstractC3235l implements com.airbnb.epoxy.N<com.airbnb.epoxy.AbstractC3235l.a> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public com.apple.android.music.collection.mediaapi.controller.AlbumPageController.l f43282k;
    public A6.m l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public java.lang.Boolean f43283x;

    public C3608i1() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // com.airbnb.epoxy.AbstractC3235l, com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void A(java.lang.Object r1) {
            r0 = this;
            com.airbnb.epoxy.l$a r1 = (com.airbnb.epoxy.AbstractC3235l.a) r1
            r0.M(r1)
            return
    }

    @Override // com.airbnb.epoxy.D
    public final /* bridge */ /* synthetic */ void G(float r1, float r2, int r3, int r4, com.airbnb.epoxy.AbstractC3243u r5) {
            r0 = this;
            com.airbnb.epoxy.l$a r5 = (com.airbnb.epoxy.AbstractC3235l.a) r5
            return
    }

    @Override // com.airbnb.epoxy.D
    public final /* bridge */ /* synthetic */ void H(int r1, com.airbnb.epoxy.AbstractC3243u r2) {
            r0 = this;
            com.airbnb.epoxy.l$a r2 = (com.airbnb.epoxy.AbstractC3235l.a) r2
            return
    }

    @Override // com.airbnb.epoxy.AbstractC3235l, com.airbnb.epoxy.D
    public final /* bridge */ /* synthetic */ void I(com.airbnb.epoxy.AbstractC3243u r1) {
            r0 = this;
            com.airbnb.epoxy.l$a r1 = (com.airbnb.epoxy.AbstractC3235l.a) r1
            r0.M(r1)
            return
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void K(androidx.databinding.ViewDataBinding r3) {
            r2 = this;
            r0 = 92
            r1 = 0
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L53
            r0 = 95
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L4b
            r0 = 0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1 = 336(0x150, float:4.71E-43)
            boolean r0 = r3.j0(r1, r0)
            if (r0 == 0) goto L43
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r1 = 219(0xdb, float:3.07E-43)
            boolean r0 = r3.j0(r1, r0)
            if (r0 == 0) goto L3b
            r0 = 211(0xd3, float:2.96E-43)
            java.lang.Boolean r2 = r2.f43283x
            boolean r2 = r3.j0(r0, r2)
            if (r2 == 0) goto L33
            return
        L33:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute isDarkArtwork was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L3b:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute isEditMode was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L43:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute position was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L4b:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute controller was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L53:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute contentItem was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(com.airbnb.epoxy.AbstractC3245w r2, androidx.databinding.ViewDataBinding r3) {
            r1 = this;
            boolean r0 = r2 instanceof com.apple.android.music.C3608i1
            if (r0 != 0) goto L8
            r1.K(r3)
            return
        L8:
            com.apple.android.music.i1 r2 = (com.apple.android.music.C3608i1) r2
            java.lang.Boolean r0 = r1.f43283x
            java.lang.Boolean r2 = r2.f43283x
            if (r0 == 0) goto L17
            boolean r2 = r0.equals(r2)
            if (r2 != 0) goto L20
            goto L19
        L17:
            if (r2 == 0) goto L20
        L19:
            r2 = 211(0xd3, float:2.96E-43)
            java.lang.Boolean r1 = r1.f43283x
            r3.j0(r2, r1)
        L20:
            return
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void M(com.airbnb.epoxy.AbstractC3235l.a r2) {
            r1 = this;
            super.M(r2)
            A6.m r0 = r1.l
            if (r0 == 0) goto La
            com.apple.android.music.collection.mediaapi.controller.AlbumPageController.b(r1, r2)
        La:
            return
    }

    @Override // com.airbnb.epoxy.N
    public final void b(int r2, java.lang.Object r3) {
            r1 = this;
            com.airbnb.epoxy.l$a r3 = (com.airbnb.epoxy.AbstractC3235l.a) r3
            com.apple.android.music.collection.mediaapi.controller.AlbumPageController$l r0 = r1.f43282k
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
            goto L47
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.C3608i1
            r2 = 0
            if (r1 != 0) goto La
            goto L46
        La:
            boolean r1 = super.equals(r5)
            if (r1 != 0) goto L11
            goto L46
        L11:
            com.apple.android.music.i1 r5 = (com.apple.android.music.C3608i1) r5
            com.apple.android.music.collection.mediaapi.controller.AlbumPageController$l r1 = r4.f43282k
            if (r1 != 0) goto L19
            r1 = r0
            goto L1a
        L19:
            r1 = r2
        L1a:
            com.apple.android.music.collection.mediaapi.controller.AlbumPageController$l r3 = r5.f43282k
            if (r3 != 0) goto L20
            r3 = r0
            goto L21
        L20:
            r3 = r2
        L21:
            if (r1 == r3) goto L24
            goto L46
        L24:
            A6.m r1 = r4.l
            if (r1 != 0) goto L2a
            r1 = r0
            goto L2b
        L2a:
            r1 = r2
        L2b:
            A6.m r3 = r5.l
            if (r3 != 0) goto L31
            r3 = r0
            goto L32
        L31:
            r3 = r2
        L32:
            if (r1 == r3) goto L35
            goto L46
        L35:
            java.lang.Boolean r4 = r4.f43283x
            if (r4 == 0) goto L42
            java.lang.Boolean r5 = r5.f43283x
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L47
            goto L46
        L42:
            java.lang.Boolean r4 = r5.f43283x
            if (r4 == 0) goto L47
        L46:
            return r2
        L47:
            return r0
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
            r4 = this;
            int r0 = super.hashCode()
            int r0 = r0 * 31
            com.apple.android.music.collection.mediaapi.controller.AlbumPageController$l r1 = r4.f43282k
            r2 = 1
            r3 = 0
            if (r1 == 0) goto Le
            r1 = r2
            goto Lf
        Le:
            r1 = r3
        Lf:
            int r0 = r0 + r1
            int r0 = r0 * 31
            A6.m r1 = r4.l
            if (r1 == 0) goto L17
            goto L18
        L17:
            r2 = r3
        L18:
            int r0 = r0 + r2
            r1 = 1742810335(0x67e12cdf, float:2.1267204E24)
            int r0 = r0 * r1
            java.lang.Boolean r4 = r4.f43283x
            if (r4 == 0) goto L25
            int r3 = r4.hashCode()
        L25:
            int r0 = r0 + r3
            return r0
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
            r0 = this;
            r0 = 2131558940(0x7f0d021c, float:1.874321E38)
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
            java.lang.String r1 = "SmallListFItemBindingModel_{contentItem=null, controller=null, position=0, isEditMode=false, isDarkArtwork="
            r0.<init>(r1)
            java.lang.Boolean r1 = r2.f43283x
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
    public final /* bridge */ /* synthetic */ void x(int r1, java.lang.Object r2) {
            r0 = this;
            com.airbnb.epoxy.l$a r2 = (com.airbnb.epoxy.AbstractC3235l.a) r2
            return
    }
}
