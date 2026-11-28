package com.apple.android.music;

/* JADX INFO: renamed from: com.apple.android.music.x0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C4193x0 extends com.airbnb.epoxy.AbstractC3235l implements com.airbnb.epoxy.N<com.airbnb.epoxy.AbstractC3235l.a> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public java.lang.String f51681H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public java.lang.String f51682L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public java.lang.String f51683M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public java.lang.Float f51684Q;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public com.airbnb.epoxy.b0<com.apple.android.music.C4193x0, com.airbnb.epoxy.AbstractC3235l.a> f51685k;
    public com.airbnb.epoxy.g0<com.apple.android.music.C4193x0, com.airbnb.epoxy.AbstractC3235l.a> l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public G8.w f51686x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public java.lang.String f51687y;

    public C4193x0() {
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
    public final void H(int r2, com.airbnb.epoxy.AbstractC3243u r3) {
            r1 = this;
            com.airbnb.epoxy.l$a r3 = (com.airbnb.epoxy.AbstractC3235l.a) r3
            G8.w r0 = r1.f51686x
            if (r0 == 0) goto L9
            r0.g(r1, r3, r2)
        L9:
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
            r0 = 318(0x13e, float:4.46E-43)
            java.lang.String r1 = r2.f51687y
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L53
            r0 = 341(0x155, float:4.78E-43)
            java.lang.String r1 = r2.f51681H
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L4b
            r0 = 26
            java.lang.String r1 = r2.f51682L
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L43
            r0 = 342(0x156, float:4.79E-43)
            java.lang.String r1 = r2.f51683M
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L3b
            r0 = 50
            java.lang.Float r2 = r2.f51684Q
            boolean r2 = r3.j0(r0, r2)
            if (r2 == 0) goto L33
            return
        L33:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute bottomMarginOverride was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L3b:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute profileUserName was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L43:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute artworkBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L4b:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute profileImageUrl was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L53:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute pageTitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(com.airbnb.epoxy.AbstractC3245w r3, androidx.databinding.ViewDataBinding r4) {
            r2 = this;
            boolean r0 = r3 instanceof com.apple.android.music.C4193x0
            if (r0 != 0) goto L8
            r2.K(r4)
            return
        L8:
            com.apple.android.music.x0 r3 = (com.apple.android.music.C4193x0) r3
            java.lang.String r0 = r2.f51687y
            if (r0 == 0) goto L17
            java.lang.String r1 = r3.f51687y
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L22
            goto L1b
        L17:
            java.lang.String r0 = r3.f51687y
            if (r0 == 0) goto L22
        L1b:
            r0 = 318(0x13e, float:4.46E-43)
            java.lang.String r1 = r2.f51687y
            r4.j0(r0, r1)
        L22:
            java.lang.String r0 = r2.f51681H
            if (r0 == 0) goto L2f
            java.lang.String r1 = r3.f51681H
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L3a
            goto L33
        L2f:
            java.lang.String r0 = r3.f51681H
            if (r0 == 0) goto L3a
        L33:
            r0 = 341(0x155, float:4.78E-43)
            java.lang.String r1 = r2.f51681H
            r4.j0(r0, r1)
        L3a:
            java.lang.String r0 = r2.f51682L
            if (r0 == 0) goto L47
            java.lang.String r1 = r3.f51682L
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L52
            goto L4b
        L47:
            java.lang.String r0 = r3.f51682L
            if (r0 == 0) goto L52
        L4b:
            r0 = 26
            java.lang.String r1 = r2.f51682L
            r4.j0(r0, r1)
        L52:
            java.lang.String r0 = r2.f51683M
            if (r0 == 0) goto L5f
            java.lang.String r1 = r3.f51683M
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L6a
            goto L63
        L5f:
            java.lang.String r0 = r3.f51683M
            if (r0 == 0) goto L6a
        L63:
            r0 = 342(0x156, float:4.79E-43)
            java.lang.String r1 = r2.f51683M
            r4.j0(r0, r1)
        L6a:
            java.lang.Float r0 = r2.f51684Q
            java.lang.Float r3 = r3.f51684Q
            if (r0 == 0) goto L77
            boolean r3 = r0.equals(r3)
            if (r3 != 0) goto L80
            goto L79
        L77:
            if (r3 == 0) goto L80
        L79:
            r3 = 50
            java.lang.Float r2 = r2.f51684Q
            r4.j0(r3, r2)
        L80:
            return
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void M(com.airbnb.epoxy.AbstractC3235l.a r2) {
            r1 = this;
            super.M(r2)
            com.airbnb.epoxy.g0<com.apple.android.music.x0, com.airbnb.epoxy.l$a> r0 = r1.l
            if (r0 == 0) goto La
            r0.d(r1, r2)
        La:
            return
    }

    @Override // com.airbnb.epoxy.N
    public final void b(int r2, java.lang.Object r3) {
            r1 = this;
            com.airbnb.epoxy.l$a r3 = (com.airbnb.epoxy.AbstractC3235l.a) r3
            com.airbnb.epoxy.b0<com.apple.android.music.x0, com.airbnb.epoxy.l$a> r0 = r1.f51685k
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
            goto La5
        L5:
            boolean r1 = r5 instanceof com.apple.android.music.C4193x0
            r2 = 0
            if (r1 != 0) goto Lc
            goto La4
        Lc:
            boolean r1 = super.equals(r5)
            if (r1 != 0) goto L14
            goto La4
        L14:
            com.apple.android.music.x0 r5 = (com.apple.android.music.C4193x0) r5
            com.airbnb.epoxy.b0<com.apple.android.music.x0, com.airbnb.epoxy.l$a> r1 = r4.f51685k
            if (r1 != 0) goto L1c
            r1 = r0
            goto L1d
        L1c:
            r1 = r2
        L1d:
            com.airbnb.epoxy.b0<com.apple.android.music.x0, com.airbnb.epoxy.l$a> r3 = r5.f51685k
            if (r3 != 0) goto L23
            r3 = r0
            goto L24
        L23:
            r3 = r2
        L24:
            if (r1 == r3) goto L28
            goto La4
        L28:
            com.airbnb.epoxy.g0<com.apple.android.music.x0, com.airbnb.epoxy.l$a> r1 = r4.l
            if (r1 != 0) goto L2e
            r1 = r0
            goto L2f
        L2e:
            r1 = r2
        L2f:
            com.airbnb.epoxy.g0<com.apple.android.music.x0, com.airbnb.epoxy.l$a> r3 = r5.l
            if (r3 != 0) goto L35
            r3 = r0
            goto L36
        L35:
            r3 = r2
        L36:
            if (r1 == r3) goto L3a
            goto La4
        L3a:
            G8.w r1 = r4.f51686x
            if (r1 != 0) goto L40
            r1 = r0
            goto L41
        L40:
            r1 = r2
        L41:
            G8.w r3 = r5.f51686x
            if (r3 != 0) goto L47
            r3 = r0
            goto L48
        L47:
            r3 = r2
        L48:
            if (r1 == r3) goto L4b
            goto La4
        L4b:
            java.lang.String r1 = r4.f51687y
            if (r1 == 0) goto L58
            java.lang.String r3 = r5.f51687y
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L5d
            goto La4
        L58:
            java.lang.String r1 = r5.f51687y
            if (r1 == 0) goto L5d
            goto La4
        L5d:
            java.lang.String r1 = r4.f51681H
            if (r1 == 0) goto L6a
            java.lang.String r3 = r5.f51681H
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L6f
            goto La4
        L6a:
            java.lang.String r1 = r5.f51681H
            if (r1 == 0) goto L6f
            goto La4
        L6f:
            java.lang.String r1 = r4.f51682L
            if (r1 == 0) goto L7c
            java.lang.String r3 = r5.f51682L
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L81
            goto La4
        L7c:
            java.lang.String r1 = r5.f51682L
            if (r1 == 0) goto L81
            goto La4
        L81:
            java.lang.String r1 = r4.f51683M
            if (r1 == 0) goto L8e
            java.lang.String r3 = r5.f51683M
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L93
            goto La4
        L8e:
            java.lang.String r1 = r5.f51683M
            if (r1 == 0) goto L93
            goto La4
        L93:
            java.lang.Float r4 = r4.f51684Q
            if (r4 == 0) goto La0
            java.lang.Float r5 = r5.f51684Q
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto La5
            goto La4
        La0:
            java.lang.Float r4 = r5.f51684Q
            if (r4 == 0) goto La5
        La4:
            return r2
        La5:
            return r0
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
            r4 = this;
            int r0 = super.hashCode()
            int r0 = r0 * 31
            com.airbnb.epoxy.b0<com.apple.android.music.x0, com.airbnb.epoxy.l$a> r1 = r4.f51685k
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
            com.airbnb.epoxy.g0<com.apple.android.music.x0, com.airbnb.epoxy.l$a> r1 = r4.l
            if (r1 == 0) goto L18
            r1 = r2
            goto L19
        L18:
            r1 = r3
        L19:
            int r0 = r0 + r1
            int r0 = r0 * 31
            G8.w r1 = r4.f51686x
            if (r1 == 0) goto L21
            goto L22
        L21:
            r2 = r3
        L22:
            int r0 = r0 + r2
            int r0 = r0 * 961
            java.lang.String r1 = r4.f51687y
            if (r1 == 0) goto L2e
            int r1 = r1.hashCode()
            goto L2f
        L2e:
            r1 = r3
        L2f:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r1 = r4.f51681H
            if (r1 == 0) goto L3b
            int r1 = r1.hashCode()
            goto L3c
        L3b:
            r1 = r3
        L3c:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r1 = r4.f51682L
            if (r1 == 0) goto L48
            int r1 = r1.hashCode()
            goto L49
        L48:
            r1 = r3
        L49:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r1 = r4.f51683M
            if (r1 == 0) goto L55
            int r1 = r1.hashCode()
            goto L56
        L55:
            r1 = r3
        L56:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.Float r4 = r4.f51684Q
            if (r4 == 0) goto L61
            int r3 = r4.hashCode()
        L61:
            int r0 = r0 + r3
            return r0
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
            r0 = this;
            r0 = 2131559433(0x7f0d0409, float:1.874421E38)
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
            java.lang.String r1 = "ListenNowPageHeaderC2ProfileBindingModel_{pageTitle="
            r0.<init>(r1)
            java.lang.String r1 = r2.f51687y
            r0.append(r1)
            java.lang.String r1 = ", profileImageUrl="
            r0.append(r1)
            java.lang.String r1 = r2.f51681H
            r0.append(r1)
            java.lang.String r1 = ", artworkBGColor="
            r0.append(r1)
            java.lang.String r1 = r2.f51682L
            r0.append(r1)
            java.lang.String r1 = ", profileUserName="
            r0.append(r1)
            java.lang.String r1 = r2.f51683M
            r0.append(r1)
            java.lang.String r1 = ", bottomMarginOverride="
            r0.append(r1)
            java.lang.Float r1 = r2.f51684Q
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
            G8.w r0 = r1.f51686x
            if (r0 == 0) goto L9
            r0.g(r1, r3, r2)
        L9:
            return
    }
}
