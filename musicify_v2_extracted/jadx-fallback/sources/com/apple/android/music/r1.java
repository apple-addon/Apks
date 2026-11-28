package com.apple.android.music;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class r1 extends com.airbnb.epoxy.AbstractC3235l implements com.airbnb.epoxy.N<com.airbnb.epoxy.AbstractC3235l.a> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public java.lang.String f47985H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public java.lang.String f47986L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public java.lang.Integer f47987M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public boolean f47988Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public java.lang.Boolean f47989T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public java.lang.String f47990U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public java.util.List<p020ai.u<java.lang.String, java.lang.String, java.lang.String>> f47991V;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public com.apple.android.music.listennow.ListenNowEpoxyController.X f47992k;
    public com.apple.android.music.listennow.ListenNowEpoxyController.Y l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public java.lang.String f47993x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public java.lang.String f47994y;

    public r1() {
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
            com.apple.android.music.listennow.ListenNowEpoxyController$Y r0 = r1.l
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
            java.lang.String r1 = r2.f47993x
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L9f
            r0 = 26
            java.lang.String r1 = r2.f47994y
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L97
            r0 = 460(0x1cc, float:6.45E-43)
            java.lang.String r1 = r2.f47985H
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L8f
            r0 = 305(0x131, float:4.27E-43)
            java.lang.String r1 = r2.f47986L
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L87
            r0 = 131(0x83, float:1.84E-43)
            java.lang.Integer r1 = r2.f47987M
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L7f
            boolean r0 = r2.f47988Q
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r1 = 113(0x71, float:1.58E-43)
            boolean r0 = r3.j0(r1, r0)
            if (r0 == 0) goto L77
            r0 = 236(0xec, float:3.31E-43)
            java.lang.Boolean r1 = r2.f47989T
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L6f
            r0 = 454(0x1c6, float:6.36E-43)
            java.lang.String r1 = r2.f47990U
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L67
            r0 = 41
            java.util.List<ai.u<java.lang.String, java.lang.String, java.lang.String>> r2 = r2.f47991V
            boolean r2 = r3.j0(r0, r2)
            if (r2 == 0) goto L5f
            return
        L5f:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute badgeProfileAttributesList was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L67:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute upcomingTime was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L6f:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute isLive was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L77:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute displayLegibilityGradient was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L7f:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute entityType was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L87:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute notes was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L8f:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute videoAssetUrl was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L97:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute artworkBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L9f:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute imageUrl was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(com.airbnb.epoxy.AbstractC3245w r3, androidx.databinding.ViewDataBinding r4) {
            r2 = this;
            boolean r0 = r3 instanceof com.apple.android.music.r1
            if (r0 != 0) goto L8
            r2.K(r4)
            return
        L8:
            com.apple.android.music.r1 r3 = (com.apple.android.music.r1) r3
            java.lang.String r0 = r2.f47993x
            if (r0 == 0) goto L17
            java.lang.String r1 = r3.f47993x
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L22
            goto L1b
        L17:
            java.lang.String r0 = r3.f47993x
            if (r0 == 0) goto L22
        L1b:
            r0 = 190(0xbe, float:2.66E-43)
            java.lang.String r1 = r2.f47993x
            r4.j0(r0, r1)
        L22:
            java.lang.String r0 = r2.f47994y
            if (r0 == 0) goto L2f
            java.lang.String r1 = r3.f47994y
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L3a
            goto L33
        L2f:
            java.lang.String r0 = r3.f47994y
            if (r0 == 0) goto L3a
        L33:
            r0 = 26
            java.lang.String r1 = r2.f47994y
            r4.j0(r0, r1)
        L3a:
            java.lang.String r0 = r2.f47985H
            if (r0 == 0) goto L47
            java.lang.String r1 = r3.f47985H
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L52
            goto L4b
        L47:
            java.lang.String r0 = r3.f47985H
            if (r0 == 0) goto L52
        L4b:
            r0 = 460(0x1cc, float:6.45E-43)
            java.lang.String r1 = r2.f47985H
            r4.j0(r0, r1)
        L52:
            java.lang.String r0 = r2.f47986L
            if (r0 == 0) goto L5f
            java.lang.String r1 = r3.f47986L
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L6a
            goto L63
        L5f:
            java.lang.String r0 = r3.f47986L
            if (r0 == 0) goto L6a
        L63:
            r0 = 305(0x131, float:4.27E-43)
            java.lang.String r1 = r2.f47986L
            r4.j0(r0, r1)
        L6a:
            java.lang.Integer r0 = r2.f47987M
            if (r0 == 0) goto L77
            java.lang.Integer r1 = r3.f47987M
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L82
            goto L7b
        L77:
            java.lang.Integer r0 = r3.f47987M
            if (r0 == 0) goto L82
        L7b:
            r0 = 131(0x83, float:1.84E-43)
            java.lang.Integer r1 = r2.f47987M
            r4.j0(r0, r1)
        L82:
            boolean r0 = r2.f47988Q
            boolean r1 = r3.f47988Q
            if (r0 == r1) goto L91
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r1 = 113(0x71, float:1.58E-43)
            r4.j0(r1, r0)
        L91:
            java.lang.Boolean r0 = r2.f47989T
            if (r0 == 0) goto L9e
            java.lang.Boolean r1 = r3.f47989T
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto La9
            goto La2
        L9e:
            java.lang.Boolean r0 = r3.f47989T
            if (r0 == 0) goto La9
        La2:
            r0 = 236(0xec, float:3.31E-43)
            java.lang.Boolean r1 = r2.f47989T
            r4.j0(r0, r1)
        La9:
            java.lang.String r0 = r2.f47990U
            if (r0 == 0) goto Lb6
            java.lang.String r1 = r3.f47990U
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto Lc1
            goto Lba
        Lb6:
            java.lang.String r0 = r3.f47990U
            if (r0 == 0) goto Lc1
        Lba:
            r0 = 454(0x1c6, float:6.36E-43)
            java.lang.String r1 = r2.f47990U
            r4.j0(r0, r1)
        Lc1:
            java.util.List<ai.u<java.lang.String, java.lang.String, java.lang.String>> r0 = r2.f47991V
            java.util.List<ai.u<java.lang.String, java.lang.String, java.lang.String>> r3 = r3.f47991V
            if (r0 == 0) goto Lce
            boolean r3 = r0.equals(r3)
            if (r3 != 0) goto Ld7
            goto Ld0
        Lce:
            if (r3 == 0) goto Ld7
        Ld0:
            r3 = 41
            java.util.List<ai.u<java.lang.String, java.lang.String, java.lang.String>> r2 = r2.f47991V
            r4.j0(r3, r2)
        Ld7:
            return
    }

    @Override // com.airbnb.epoxy.N
    public final void b(int r2, java.lang.Object r3) {
            r1 = this;
            com.airbnb.epoxy.l$a r3 = (com.airbnb.epoxy.AbstractC3235l.a) r3
            com.apple.android.music.listennow.ListenNowEpoxyController$X r0 = r1.f47992k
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
            goto Ld7
        L5:
            boolean r1 = r5 instanceof com.apple.android.music.r1
            r2 = 0
            if (r1 != 0) goto Lc
            goto Ld6
        Lc:
            boolean r1 = super.equals(r5)
            if (r1 != 0) goto L14
            goto Ld6
        L14:
            com.apple.android.music.r1 r5 = (com.apple.android.music.r1) r5
            com.apple.android.music.listennow.ListenNowEpoxyController$X r1 = r4.f47992k
            if (r1 != 0) goto L1c
            r1 = r0
            goto L1d
        L1c:
            r1 = r2
        L1d:
            com.apple.android.music.listennow.ListenNowEpoxyController$X r3 = r5.f47992k
            if (r3 != 0) goto L23
            r3 = r0
            goto L24
        L23:
            r3 = r2
        L24:
            if (r1 == r3) goto L28
            goto Ld6
        L28:
            com.apple.android.music.listennow.ListenNowEpoxyController$Y r1 = r4.l
            if (r1 != 0) goto L2e
            r1 = r0
            goto L2f
        L2e:
            r1 = r2
        L2f:
            com.apple.android.music.listennow.ListenNowEpoxyController$Y r3 = r5.l
            if (r3 != 0) goto L35
            r3 = r0
            goto L36
        L35:
            r3 = r2
        L36:
            if (r1 == r3) goto L3a
            goto Ld6
        L3a:
            java.lang.String r1 = r4.f47993x
            if (r1 == 0) goto L48
            java.lang.String r3 = r5.f47993x
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L4e
            goto Ld6
        L48:
            java.lang.String r1 = r5.f47993x
            if (r1 == 0) goto L4e
            goto Ld6
        L4e:
            java.lang.String r1 = r4.f47994y
            if (r1 == 0) goto L5c
            java.lang.String r3 = r5.f47994y
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L62
            goto Ld6
        L5c:
            java.lang.String r1 = r5.f47994y
            if (r1 == 0) goto L62
            goto Ld6
        L62:
            java.lang.String r1 = r4.f47985H
            if (r1 == 0) goto L70
            java.lang.String r3 = r5.f47985H
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L76
            goto Ld6
        L70:
            java.lang.String r1 = r5.f47985H
            if (r1 == 0) goto L76
            goto Ld6
        L76:
            java.lang.String r1 = r4.f47986L
            if (r1 == 0) goto L83
            java.lang.String r3 = r5.f47986L
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L88
            goto Ld6
        L83:
            java.lang.String r1 = r5.f47986L
            if (r1 == 0) goto L88
            goto Ld6
        L88:
            java.lang.Integer r1 = r4.f47987M
            if (r1 == 0) goto L95
            java.lang.Integer r3 = r5.f47987M
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L9a
            goto Ld6
        L95:
            java.lang.Integer r1 = r5.f47987M
            if (r1 == 0) goto L9a
            goto Ld6
        L9a:
            boolean r1 = r4.f47988Q
            boolean r3 = r5.f47988Q
            if (r1 == r3) goto La1
            goto Ld6
        La1:
            java.lang.Boolean r1 = r4.f47989T
            if (r1 == 0) goto Lae
            java.lang.Boolean r3 = r5.f47989T
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto Lb3
            goto Ld6
        Lae:
            java.lang.Boolean r1 = r5.f47989T
            if (r1 == 0) goto Lb3
            goto Ld6
        Lb3:
            java.lang.String r1 = r4.f47990U
            if (r1 == 0) goto Lc0
            java.lang.String r3 = r5.f47990U
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto Lc5
            goto Ld6
        Lc0:
            java.lang.String r1 = r5.f47990U
            if (r1 == 0) goto Lc5
            goto Ld6
        Lc5:
            java.util.List<ai.u<java.lang.String, java.lang.String, java.lang.String>> r4 = r4.f47991V
            if (r4 == 0) goto Ld2
            java.util.List<ai.u<java.lang.String, java.lang.String, java.lang.String>> r5 = r5.f47991V
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto Ld7
            goto Ld6
        Ld2:
            java.util.List<ai.u<java.lang.String, java.lang.String, java.lang.String>> r4 = r5.f47991V
            if (r4 == 0) goto Ld7
        Ld6:
            return r2
        Ld7:
            return r0
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
            r4 = this;
            int r0 = super.hashCode()
            int r0 = r0 * 31
            com.apple.android.music.listennow.ListenNowEpoxyController$X r1 = r4.f47992k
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
            com.apple.android.music.listennow.ListenNowEpoxyController$Y r1 = r4.l
            if (r1 == 0) goto L17
            goto L18
        L17:
            r2 = r3
        L18:
            int r0 = r0 + r2
            int r0 = r0 * 961
            java.lang.String r1 = r4.f47993x
            if (r1 == 0) goto L24
            int r1 = r1.hashCode()
            goto L25
        L24:
            r1 = r3
        L25:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r1 = r4.f47994y
            if (r1 == 0) goto L31
            int r1 = r1.hashCode()
            goto L32
        L31:
            r1 = r3
        L32:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r1 = r4.f47985H
            if (r1 == 0) goto L3e
            int r1 = r1.hashCode()
            goto L3f
        L3e:
            r1 = r3
        L3f:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r1 = r4.f47986L
            if (r1 == 0) goto L4b
            int r1 = r1.hashCode()
            goto L4c
        L4b:
            r1 = r3
        L4c:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.Integer r1 = r4.f47987M
            if (r1 == 0) goto L58
            int r1 = r1.hashCode()
            goto L59
        L58:
            r1 = r3
        L59:
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r1 = r4.f47988Q
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.Boolean r1 = r4.f47989T
            if (r1 == 0) goto L6a
            int r1 = r1.hashCode()
            goto L6b
        L6a:
            r1 = r3
        L6b:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r1 = r4.f47990U
            if (r1 == 0) goto L77
            int r1 = r1.hashCode()
            goto L78
        L77:
            r1 = r3
        L78:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.util.List<ai.u<java.lang.String, java.lang.String, java.lang.String>> r4 = r4.f47991V
            if (r4 == 0) goto L83
            int r3 = r4.hashCode()
        L83:
            int r0 = r0 + r3
            return r0
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
            r0 = this;
            r0 = 2131560291(0x7f0d0763, float:1.874595E38)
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
            java.lang.String r1 = "SuperHeroContainerABindingModel_{imageUrl="
            r0.<init>(r1)
            java.lang.String r1 = r2.f47993x
            r0.append(r1)
            java.lang.String r1 = ", artworkBGColor="
            r0.append(r1)
            java.lang.String r1 = r2.f47994y
            r0.append(r1)
            java.lang.String r1 = ", videoAssetUrl="
            r0.append(r1)
            java.lang.String r1 = r2.f47985H
            r0.append(r1)
            java.lang.String r1 = ", notes="
            r0.append(r1)
            java.lang.String r1 = r2.f47986L
            r0.append(r1)
            java.lang.String r1 = ", entityType="
            r0.append(r1)
            java.lang.Integer r1 = r2.f47987M
            r0.append(r1)
            java.lang.String r1 = ", displayLegibilityGradient="
            r0.append(r1)
            boolean r1 = r2.f47988Q
            r0.append(r1)
            java.lang.String r1 = ", isLive="
            r0.append(r1)
            java.lang.Boolean r1 = r2.f47989T
            r0.append(r1)
            java.lang.String r1 = ", upcomingTime="
            r0.append(r1)
            java.lang.String r1 = r2.f47990U
            r0.append(r1)
            java.lang.String r1 = ", badgeProfileAttributesList="
            r0.append(r1)
            java.util.List<ai.u<java.lang.String, java.lang.String, java.lang.String>> r1 = r2.f47991V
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
            com.apple.android.music.listennow.ListenNowEpoxyController$Y r0 = r1.l
            if (r0 == 0) goto L9
            r0.g(r1, r3, r2)
        L9:
            return
    }
}
