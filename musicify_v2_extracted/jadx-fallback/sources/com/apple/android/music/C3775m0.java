package com.apple.android.music;

/* JADX INFO: renamed from: com.apple.android.music.m0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3775m0 extends com.airbnb.epoxy.AbstractC3235l implements com.airbnb.epoxy.N<com.airbnb.epoxy.AbstractC3235l.a> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public java.lang.String f45331H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public java.lang.String f45332L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public java.lang.String f45333M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public java.lang.Integer f45334Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public float f45335T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public boolean f45336U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public boolean f45337V;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public com.apple.android.music.profiles.C4018j f45338k;
    public com.apple.android.music.profiles.C4019k l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public java.lang.String f45339x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public java.lang.String f45340y;

    public C3775m0() {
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
            com.apple.android.music.profiles.k r0 = r1.l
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
    public final void K(androidx.databinding.ViewDataBinding r4) {
            r3 = this;
            r0 = 190(0xbe, float:2.66E-43)
            java.lang.String r1 = r3.f45339x
            boolean r0 = r4.j0(r0, r1)
            if (r0 == 0) goto Le8
            r0 = 26
            java.lang.String r1 = r3.f45340y
            boolean r0 = r4.j0(r0, r1)
            if (r0 == 0) goto Le0
            r0 = 323(0x143, float:4.53E-43)
            r1 = 0
            boolean r0 = r4.j0(r0, r1)
            if (r0 == 0) goto Ld8
            r0 = 28
            boolean r0 = r4.j0(r0, r1)
            if (r0 == 0) goto Ld0
            r0 = 68
            java.lang.String r2 = r3.f45331H
            boolean r0 = r4.j0(r0, r2)
            if (r0 == 0) goto Lc8
            r0 = 441(0x1b9, float:6.18E-43)
            java.lang.String r2 = r3.f45332L
            boolean r0 = r4.j0(r0, r2)
            if (r0 == 0) goto Lc0
            r0 = 336(0x150, float:4.71E-43)
            boolean r0 = r4.j0(r0, r1)
            if (r0 == 0) goto Lb8
            r0 = 424(0x1a8, float:5.94E-43)
            java.lang.String r2 = r3.f45333M
            boolean r0 = r4.j0(r0, r2)
            if (r0 == 0) goto Lb0
            r0 = 146(0x92, float:2.05E-43)
            boolean r0 = r4.j0(r0, r1)
            if (r0 == 0) goto La8
            r0 = 131(0x83, float:1.84E-43)
            java.lang.Integer r1 = r3.f45334Q
            boolean r0 = r4.j0(r0, r1)
            if (r0 == 0) goto La0
            float r0 = r3.f45335T
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            r1 = 186(0xba, float:2.6E-43)
            boolean r0 = r4.j0(r1, r0)
            if (r0 == 0) goto L98
            boolean r0 = r3.f45336U
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r1 = 223(0xdf, float:3.12E-43)
            boolean r0 = r4.j0(r1, r0)
            if (r0 == 0) goto L90
            boolean r3 = r3.f45337V
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            r0 = 224(0xe0, float:3.14E-43)
            boolean r3 = r4.j0(r0, r3)
            if (r3 == 0) goto L88
            return
        L88:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "The attribute isFavorite was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r3.<init>(r4)
            throw r3
        L90:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "The attribute isExplicit was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r3.<init>(r4)
            throw r3
        L98:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "The attribute imageAspectRatio was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r3.<init>(r4)
            throw r3
        La0:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "The attribute entityType was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r3.<init>(r4)
            throw r3
        La8:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "The attribute footnote was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r3.<init>(r4)
            throw r3
        Lb0:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "The attribute subtitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r3.<init>(r4)
            throw r3
        Lb8:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "The attribute position was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r3.<init>(r4)
            throw r3
        Lc0:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r3.<init>(r4)
            throw r3
        Lc8:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "The attribute caption was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r3.<init>(r4)
            throw r3
        Ld0:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "The attribute artworkShapeType was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r3.<init>(r4)
            throw r3
        Ld8:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "The attribute placeholderId was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r3.<init>(r4)
            throw r3
        Le0:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "The attribute artworkBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r3.<init>(r4)
            throw r3
        Le8:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "The attribute imageUrl was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r3.<init>(r4)
            throw r3
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(com.airbnb.epoxy.AbstractC3245w r3, androidx.databinding.ViewDataBinding r4) {
            r2 = this;
            boolean r0 = r3 instanceof com.apple.android.music.C3775m0
            if (r0 != 0) goto L8
            r2.K(r4)
            return
        L8:
            com.apple.android.music.m0 r3 = (com.apple.android.music.C3775m0) r3
            java.lang.String r0 = r2.f45339x
            if (r0 == 0) goto L17
            java.lang.String r1 = r3.f45339x
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L22
            goto L1b
        L17:
            java.lang.String r0 = r3.f45339x
            if (r0 == 0) goto L22
        L1b:
            r0 = 190(0xbe, float:2.66E-43)
            java.lang.String r1 = r2.f45339x
            r4.j0(r0, r1)
        L22:
            java.lang.String r0 = r2.f45340y
            if (r0 == 0) goto L2f
            java.lang.String r1 = r3.f45340y
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L3a
            goto L33
        L2f:
            java.lang.String r0 = r3.f45340y
            if (r0 == 0) goto L3a
        L33:
            r0 = 26
            java.lang.String r1 = r2.f45340y
            r4.j0(r0, r1)
        L3a:
            java.lang.String r0 = r2.f45331H
            if (r0 == 0) goto L47
            java.lang.String r1 = r3.f45331H
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L52
            goto L4b
        L47:
            java.lang.String r0 = r3.f45331H
            if (r0 == 0) goto L52
        L4b:
            r0 = 68
            java.lang.String r1 = r2.f45331H
            r4.j0(r0, r1)
        L52:
            java.lang.String r0 = r2.f45332L
            if (r0 == 0) goto L5f
            java.lang.String r1 = r3.f45332L
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L6a
            goto L63
        L5f:
            java.lang.String r0 = r3.f45332L
            if (r0 == 0) goto L6a
        L63:
            r0 = 441(0x1b9, float:6.18E-43)
            java.lang.String r1 = r2.f45332L
            r4.j0(r0, r1)
        L6a:
            java.lang.String r0 = r2.f45333M
            if (r0 == 0) goto L77
            java.lang.String r1 = r3.f45333M
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L82
            goto L7b
        L77:
            java.lang.String r0 = r3.f45333M
            if (r0 == 0) goto L82
        L7b:
            r0 = 424(0x1a8, float:5.94E-43)
            java.lang.String r1 = r2.f45333M
            r4.j0(r0, r1)
        L82:
            java.lang.Integer r0 = r2.f45334Q
            if (r0 == 0) goto L8f
            java.lang.Integer r1 = r3.f45334Q
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L9a
            goto L93
        L8f:
            java.lang.Integer r0 = r3.f45334Q
            if (r0 == 0) goto L9a
        L93:
            r0 = 131(0x83, float:1.84E-43)
            java.lang.Integer r1 = r2.f45334Q
            r4.j0(r0, r1)
        L9a:
            float r0 = r3.f45335T
            float r1 = r2.f45335T
            int r0 = java.lang.Float.compare(r0, r1)
            if (r0 == 0) goto Laf
            float r0 = r2.f45335T
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            r1 = 186(0xba, float:2.6E-43)
            r4.j0(r1, r0)
        Laf:
            boolean r0 = r2.f45336U
            boolean r1 = r3.f45336U
            if (r0 == r1) goto Lbe
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r1 = 223(0xdf, float:3.12E-43)
            r4.j0(r1, r0)
        Lbe:
            boolean r2 = r2.f45337V
            boolean r3 = r3.f45337V
            if (r2 == r3) goto Lcd
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r3 = 224(0xe0, float:3.14E-43)
            r4.j0(r3, r2)
        Lcd:
            return
    }

    @Override // com.airbnb.epoxy.N
    public final void b(int r2, java.lang.Object r3) {
            r1 = this;
            com.airbnb.epoxy.l$a r3 = (com.airbnb.epoxy.AbstractC3235l.a) r3
            com.apple.android.music.profiles.j r0 = r1.f45338k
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
            goto Lc3
        L5:
            boolean r1 = r5 instanceof com.apple.android.music.C3775m0
            r2 = 0
            if (r1 != 0) goto Lc
            goto Lc2
        Lc:
            boolean r1 = super.equals(r5)
            if (r1 != 0) goto L14
            goto Lc2
        L14:
            com.apple.android.music.m0 r5 = (com.apple.android.music.C3775m0) r5
            com.apple.android.music.profiles.j r1 = r4.f45338k
            if (r1 != 0) goto L1c
            r1 = r0
            goto L1d
        L1c:
            r1 = r2
        L1d:
            com.apple.android.music.profiles.j r3 = r5.f45338k
            if (r3 != 0) goto L23
            r3 = r0
            goto L24
        L23:
            r3 = r2
        L24:
            if (r1 == r3) goto L28
            goto Lc2
        L28:
            com.apple.android.music.profiles.k r1 = r4.l
            if (r1 != 0) goto L2e
            r1 = r0
            goto L2f
        L2e:
            r1 = r2
        L2f:
            com.apple.android.music.profiles.k r3 = r5.l
            if (r3 != 0) goto L35
            r3 = r0
            goto L36
        L35:
            r3 = r2
        L36:
            if (r1 == r3) goto L3a
            goto Lc2
        L3a:
            java.lang.String r1 = r4.f45339x
            if (r1 == 0) goto L48
            java.lang.String r3 = r5.f45339x
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L4e
            goto Lc2
        L48:
            java.lang.String r1 = r5.f45339x
            if (r1 == 0) goto L4e
            goto Lc2
        L4e:
            java.lang.String r1 = r4.f45340y
            if (r1 == 0) goto L5c
            java.lang.String r3 = r5.f45340y
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L62
            goto Lc2
        L5c:
            java.lang.String r1 = r5.f45340y
            if (r1 == 0) goto L62
            goto Lc2
        L62:
            java.lang.String r1 = r4.f45331H
            if (r1 == 0) goto L6f
            java.lang.String r3 = r5.f45331H
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L74
            goto Lc2
        L6f:
            java.lang.String r1 = r5.f45331H
            if (r1 == 0) goto L74
            goto Lc2
        L74:
            java.lang.String r1 = r4.f45332L
            if (r1 == 0) goto L81
            java.lang.String r3 = r5.f45332L
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L86
            goto Lc2
        L81:
            java.lang.String r1 = r5.f45332L
            if (r1 == 0) goto L86
            goto Lc2
        L86:
            java.lang.String r1 = r4.f45333M
            if (r1 == 0) goto L93
            java.lang.String r3 = r5.f45333M
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L98
            goto Lc2
        L93:
            java.lang.String r1 = r5.f45333M
            if (r1 == 0) goto L98
            goto Lc2
        L98:
            java.lang.Integer r1 = r4.f45334Q
            if (r1 == 0) goto La5
            java.lang.Integer r3 = r5.f45334Q
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto Laa
            goto Lc2
        La5:
            java.lang.Integer r1 = r5.f45334Q
            if (r1 == 0) goto Laa
            goto Lc2
        Laa:
            float r1 = r5.f45335T
            float r3 = r4.f45335T
            int r1 = java.lang.Float.compare(r1, r3)
            if (r1 == 0) goto Lb5
            goto Lc2
        Lb5:
            boolean r1 = r4.f45336U
            boolean r3 = r5.f45336U
            if (r1 == r3) goto Lbc
            goto Lc2
        Lbc:
            boolean r4 = r4.f45337V
            boolean r5 = r5.f45337V
            if (r4 == r5) goto Lc3
        Lc2:
            return r2
        Lc3:
            return r0
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
            r4 = this;
            int r0 = super.hashCode()
            int r0 = r0 * 31
            com.apple.android.music.profiles.j r1 = r4.f45338k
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
            com.apple.android.music.profiles.k r1 = r4.l
            if (r1 == 0) goto L17
            goto L18
        L17:
            r2 = r3
        L18:
            int r0 = r0 + r2
            int r0 = r0 * 961
            java.lang.String r1 = r4.f45339x
            if (r1 == 0) goto L24
            int r1 = r1.hashCode()
            goto L25
        L24:
            r1 = r3
        L25:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r1 = r4.f45340y
            if (r1 == 0) goto L31
            int r1 = r1.hashCode()
            goto L32
        L31:
            r1 = r3
        L32:
            int r0 = r0 + r1
            int r0 = r0 * 29791
            java.lang.String r1 = r4.f45331H
            if (r1 == 0) goto L3e
            int r1 = r1.hashCode()
            goto L3f
        L3e:
            r1 = r3
        L3f:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r1 = r4.f45332L
            if (r1 == 0) goto L4b
            int r1 = r1.hashCode()
            goto L4c
        L4b:
            r1 = r3
        L4c:
            int r0 = r0 + r1
            int r0 = r0 * 961
            java.lang.String r1 = r4.f45333M
            if (r1 == 0) goto L58
            int r1 = r1.hashCode()
            goto L59
        L58:
            r1 = r3
        L59:
            int r0 = r0 + r1
            int r0 = r0 * 961
            java.lang.Integer r1 = r4.f45334Q
            if (r1 == 0) goto L65
            int r1 = r1.hashCode()
            goto L66
        L65:
            r1 = r3
        L66:
            int r0 = r0 + r1
            int r0 = r0 * 31
            float r1 = r4.f45335T
            r2 = 0
            int r2 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r2 == 0) goto L74
            int r3 = java.lang.Float.floatToIntBits(r1)
        L74:
            int r0 = r0 + r3
            int r0 = r0 * 31
            boolean r1 = r4.f45336U
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r4 = r4.f45337V
            int r0 = r0 + r4
            return r0
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
            r0 = this;
            r0 = 2131559395(0x7f0d03e3, float:1.8744133E38)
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
            java.lang.String r1 = "LargeListD3BindingModel_{imageUrl="
            r0.<init>(r1)
            java.lang.String r1 = r2.f45339x
            r0.append(r1)
            java.lang.String r1 = ", artworkBGColor="
            r0.append(r1)
            java.lang.String r1 = r2.f45340y
            r0.append(r1)
            java.lang.String r1 = ", placeholderId=null, artworkShapeType=null, caption="
            r0.append(r1)
            java.lang.String r1 = r2.f45331H
            r0.append(r1)
            java.lang.String r1 = ", title="
            r0.append(r1)
            java.lang.String r1 = r2.f45332L
            r0.append(r1)
            java.lang.String r1 = ", position=null, subtitle="
            r0.append(r1)
            java.lang.String r1 = r2.f45333M
            r0.append(r1)
            java.lang.String r1 = ", footnote=null, entityType="
            r0.append(r1)
            java.lang.Integer r1 = r2.f45334Q
            r0.append(r1)
            java.lang.String r1 = ", imageAspectRatio="
            r0.append(r1)
            float r1 = r2.f45335T
            r0.append(r1)
            java.lang.String r1 = ", isExplicit="
            r0.append(r1)
            boolean r1 = r2.f45336U
            r0.append(r1)
            java.lang.String r1 = ", isFavorite="
            r0.append(r1)
            boolean r1 = r2.f45337V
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
            com.apple.android.music.profiles.k r0 = r1.l
            if (r0 == 0) goto L9
            r0.g(r1, r3, r2)
        L9:
            return
    }
}
