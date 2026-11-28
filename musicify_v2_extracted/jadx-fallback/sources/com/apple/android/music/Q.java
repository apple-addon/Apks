package com.apple.android.music;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Q extends com.airbnb.epoxy.AbstractC3235l implements com.airbnb.epoxy.N<com.airbnb.epoxy.AbstractC3235l.a> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public java.lang.Boolean f38156H;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public G8.w f38157k;
    public J3.B l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public java.lang.String f38158x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f38159y;

    public Q() {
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
            r0 = 441(0x1b9, float:6.18E-43)
            java.lang.String r1 = r2.f38158x
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L33
            int r0 = r2.f38159y
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1 = 406(0x196, float:5.69E-43)
            boolean r0 = r3.j0(r1, r0)
            if (r0 == 0) goto L2b
            r0 = 211(0xd3, float:2.96E-43)
            java.lang.Boolean r2 = r2.f38156H
            boolean r2 = r3.j0(r0, r2)
            if (r2 == 0) goto L23
            return
        L23:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute isDarkArtwork was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L2b:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute softKeyboardHeight was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L33:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(com.airbnb.epoxy.AbstractC3245w r3, androidx.databinding.ViewDataBinding r4) {
            r2 = this;
            boolean r0 = r3 instanceof com.apple.android.music.Q
            if (r0 != 0) goto L8
            r2.K(r4)
            return
        L8:
            com.apple.android.music.Q r3 = (com.apple.android.music.Q) r3
            java.lang.String r0 = r2.f38158x
            if (r0 == 0) goto L17
            java.lang.String r1 = r3.f38158x
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L22
            goto L1b
        L17:
            java.lang.String r0 = r3.f38158x
            if (r0 == 0) goto L22
        L1b:
            r0 = 441(0x1b9, float:6.18E-43)
            java.lang.String r1 = r2.f38158x
            r4.j0(r0, r1)
        L22:
            int r0 = r2.f38159y
            int r1 = r3.f38159y
            if (r0 == r1) goto L31
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1 = 406(0x196, float:5.69E-43)
            r4.j0(r1, r0)
        L31:
            java.lang.Boolean r0 = r2.f38156H
            java.lang.Boolean r3 = r3.f38156H
            if (r0 == 0) goto L3e
            boolean r3 = r0.equals(r3)
            if (r3 != 0) goto L47
            goto L40
        L3e:
            if (r3 == 0) goto L47
        L40:
            r3 = 211(0xd3, float:2.96E-43)
            java.lang.Boolean r2 = r2.f38156H
            r4.j0(r3, r2)
        L47:
            return
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void M(com.airbnb.epoxy.AbstractC3235l.a r2) {
            r1 = this;
            super.M(r2)
            J3.B r0 = r1.l
            if (r0 == 0) goto La
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController.O(r1, r2)
        La:
            return
    }

    @Override // com.airbnb.epoxy.N
    public final void b(int r2, java.lang.Object r3) {
            r1 = this;
            com.airbnb.epoxy.l$a r3 = (com.airbnb.epoxy.AbstractC3235l.a) r3
            G8.w r0 = r1.f38157k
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
            goto L63
        L5:
            boolean r1 = r5 instanceof com.apple.android.music.Q
            r2 = 0
            if (r1 != 0) goto Lc
            goto L62
        Lc:
            boolean r1 = super.equals(r5)
            if (r1 != 0) goto L14
            goto L62
        L14:
            com.apple.android.music.Q r5 = (com.apple.android.music.Q) r5
            G8.w r1 = r4.f38157k
            if (r1 != 0) goto L1c
            r1 = r0
            goto L1d
        L1c:
            r1 = r2
        L1d:
            G8.w r3 = r5.f38157k
            if (r3 != 0) goto L23
            r3 = r0
            goto L24
        L23:
            r3 = r2
        L24:
            if (r1 == r3) goto L27
            goto L62
        L27:
            J3.B r1 = r4.l
            if (r1 != 0) goto L2d
            r1 = r0
            goto L2e
        L2d:
            r1 = r2
        L2e:
            J3.B r3 = r5.l
            if (r3 != 0) goto L34
            r3 = r0
            goto L35
        L34:
            r3 = r2
        L35:
            if (r1 == r3) goto L38
            goto L62
        L38:
            java.lang.String r1 = r4.f38158x
            if (r1 == 0) goto L45
            java.lang.String r3 = r5.f38158x
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L4a
            goto L62
        L45:
            java.lang.String r1 = r5.f38158x
            if (r1 == 0) goto L4a
            goto L62
        L4a:
            int r1 = r4.f38159y
            int r3 = r5.f38159y
            if (r1 == r3) goto L51
            goto L62
        L51:
            java.lang.Boolean r4 = r4.f38156H
            if (r4 == 0) goto L5e
            java.lang.Boolean r5 = r5.f38156H
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L63
            goto L62
        L5e:
            java.lang.Boolean r4 = r5.f38156H
            if (r4 == 0) goto L63
        L62:
            return r2
        L63:
            return r0
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
            r4 = this;
            int r0 = super.hashCode()
            int r0 = r0 * 31
            G8.w r1 = r4.f38157k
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
            J3.B r1 = r4.l
            if (r1 == 0) goto L17
            goto L18
        L17:
            r2 = r3
        L18:
            int r0 = r0 + r2
            int r0 = r0 * 29791
            java.lang.String r1 = r4.f38158x
            if (r1 == 0) goto L24
            int r1 = r1.hashCode()
            goto L25
        L24:
            r1 = r3
        L25:
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r4.f38159y
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.Boolean r4 = r4.f38156H
            if (r4 == 0) goto L35
            int r3 = r4.hashCode()
        L35:
            int r0 = r0 + r3
            return r0
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
            r0 = this;
            r0 = 2131558883(0x7f0d01e3, float:1.8743094E38)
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
            java.lang.String r1 = "ContainerNoSearchResultsBindingModel_{title="
            r0.<init>(r1)
            java.lang.String r1 = r2.f38158x
            r0.append(r1)
            java.lang.String r1 = ", softKeyboardHeight="
            r0.append(r1)
            int r1 = r2.f38159y
            r0.append(r1)
            java.lang.String r1 = ", isDarkArtwork="
            r0.append(r1)
            java.lang.Boolean r1 = r2.f38156H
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
