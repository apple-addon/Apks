package com.apple.android.music;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class x1 extends com.airbnb.epoxy.AbstractC3235l implements com.airbnb.epoxy.N<com.airbnb.epoxy.AbstractC3235l.a> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public com.apple.android.music.EnumC3607i0 f51688H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public java.lang.String f51689L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public java.lang.String f51690M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public java.lang.String f51691Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public java.lang.Integer f51692T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public float f51693U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public boolean f51694V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public boolean f51695W;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public X8.Z f51696k;
    public X8.a0 l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public java.lang.String f51697x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public java.lang.String f51698y;

    public x1() {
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
            X8.a0 r0 = r1.l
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
            java.lang.String r1 = r2.f51697x
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto Lca
            r0 = 26
            java.lang.String r1 = r2.f51698y
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto Lc2
            r0 = 323(0x143, float:4.53E-43)
            r1 = 0
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto Lba
            r0 = 28
            com.apple.android.music.i0 r1 = r2.f51688H
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto Lb2
            r0 = 441(0x1b9, float:6.18E-43)
            java.lang.String r1 = r2.f51689L
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto Laa
            r0 = 424(0x1a8, float:5.94E-43)
            java.lang.String r1 = r2.f51690M
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto La2
            r0 = 108(0x6c, float:1.51E-43)
            java.lang.String r1 = r2.f51691Q
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L9a
            r0 = 131(0x83, float:1.84E-43)
            java.lang.Integer r1 = r2.f51692T
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L92
            float r0 = r2.f51693U
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            r1 = 186(0xba, float:2.6E-43)
            boolean r0 = r3.j0(r1, r0)
            if (r0 == 0) goto L8a
            boolean r0 = r2.f51694V
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r1 = 223(0xdf, float:3.12E-43)
            boolean r0 = r3.j0(r1, r0)
            if (r0 == 0) goto L82
            boolean r2 = r2.f51695W
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r0 = 224(0xe0, float:3.14E-43)
            boolean r2 = r3.j0(r0, r2)
            if (r2 == 0) goto L7a
            return
        L7a:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute isFavorite was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L82:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute isExplicit was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L8a:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute imageAspectRatio was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L92:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute entityType was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L9a:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute description was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        La2:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute subtitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        Laa:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        Lb2:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute artworkShapeType was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        Lba:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute placeholderId was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        Lc2:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute artworkBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        Lca:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute imageUrl was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(com.airbnb.epoxy.AbstractC3245w r3, androidx.databinding.ViewDataBinding r4) {
            r2 = this;
            boolean r0 = r3 instanceof com.apple.android.music.x1
            if (r0 != 0) goto L8
            r2.K(r4)
            return
        L8:
            com.apple.android.music.x1 r3 = (com.apple.android.music.x1) r3
            java.lang.String r0 = r2.f51697x
            if (r0 == 0) goto L17
            java.lang.String r1 = r3.f51697x
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L22
            goto L1b
        L17:
            java.lang.String r0 = r3.f51697x
            if (r0 == 0) goto L22
        L1b:
            r0 = 190(0xbe, float:2.66E-43)
            java.lang.String r1 = r2.f51697x
            r4.j0(r0, r1)
        L22:
            java.lang.String r0 = r2.f51698y
            if (r0 == 0) goto L2f
            java.lang.String r1 = r3.f51698y
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L3a
            goto L33
        L2f:
            java.lang.String r0 = r3.f51698y
            if (r0 == 0) goto L3a
        L33:
            r0 = 26
            java.lang.String r1 = r2.f51698y
            r4.j0(r0, r1)
        L3a:
            com.apple.android.music.i0 r0 = r2.f51688H
            if (r0 == 0) goto L47
            com.apple.android.music.i0 r1 = r3.f51688H
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L52
            goto L4b
        L47:
            com.apple.android.music.i0 r0 = r3.f51688H
            if (r0 == 0) goto L52
        L4b:
            r0 = 28
            com.apple.android.music.i0 r1 = r2.f51688H
            r4.j0(r0, r1)
        L52:
            java.lang.String r0 = r2.f51689L
            if (r0 == 0) goto L5f
            java.lang.String r1 = r3.f51689L
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L6a
            goto L63
        L5f:
            java.lang.String r0 = r3.f51689L
            if (r0 == 0) goto L6a
        L63:
            r0 = 441(0x1b9, float:6.18E-43)
            java.lang.String r1 = r2.f51689L
            r4.j0(r0, r1)
        L6a:
            java.lang.String r0 = r2.f51690M
            if (r0 == 0) goto L77
            java.lang.String r1 = r3.f51690M
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L82
            goto L7b
        L77:
            java.lang.String r0 = r3.f51690M
            if (r0 == 0) goto L82
        L7b:
            r0 = 424(0x1a8, float:5.94E-43)
            java.lang.String r1 = r2.f51690M
            r4.j0(r0, r1)
        L82:
            java.lang.String r0 = r2.f51691Q
            if (r0 == 0) goto L8f
            java.lang.String r1 = r3.f51691Q
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L9a
            goto L93
        L8f:
            java.lang.String r0 = r3.f51691Q
            if (r0 == 0) goto L9a
        L93:
            r0 = 108(0x6c, float:1.51E-43)
            java.lang.String r1 = r2.f51691Q
            r4.j0(r0, r1)
        L9a:
            java.lang.Integer r0 = r2.f51692T
            if (r0 == 0) goto La7
            java.lang.Integer r1 = r3.f51692T
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto Lb2
            goto Lab
        La7:
            java.lang.Integer r0 = r3.f51692T
            if (r0 == 0) goto Lb2
        Lab:
            r0 = 131(0x83, float:1.84E-43)
            java.lang.Integer r1 = r2.f51692T
            r4.j0(r0, r1)
        Lb2:
            float r0 = r3.f51693U
            float r1 = r2.f51693U
            int r0 = java.lang.Float.compare(r0, r1)
            if (r0 == 0) goto Lc7
            float r0 = r2.f51693U
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            r1 = 186(0xba, float:2.6E-43)
            r4.j0(r1, r0)
        Lc7:
            boolean r0 = r2.f51694V
            boolean r1 = r3.f51694V
            if (r0 == r1) goto Ld6
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r1 = 223(0xdf, float:3.12E-43)
            r4.j0(r1, r0)
        Ld6:
            boolean r2 = r2.f51695W
            boolean r3 = r3.f51695W
            if (r2 == r3) goto Le5
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r3 = 224(0xe0, float:3.14E-43)
            r4.j0(r3, r2)
        Le5:
            return
    }

    @Override // com.airbnb.epoxy.N
    public final void b(int r2, java.lang.Object r3) {
            r1 = this;
            com.airbnb.epoxy.l$a r3 = (com.airbnb.epoxy.AbstractC3235l.a) r3
            X8.Z r0 = r1.f51696k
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
            boolean r1 = r5 instanceof com.apple.android.music.x1
            r2 = 0
            if (r1 != 0) goto Lc
            goto Ld6
        Lc:
            boolean r1 = super.equals(r5)
            if (r1 != 0) goto L14
            goto Ld6
        L14:
            com.apple.android.music.x1 r5 = (com.apple.android.music.x1) r5
            X8.Z r1 = r4.f51696k
            if (r1 != 0) goto L1c
            r1 = r0
            goto L1d
        L1c:
            r1 = r2
        L1d:
            X8.Z r3 = r5.f51696k
            if (r3 != 0) goto L23
            r3 = r0
            goto L24
        L23:
            r3 = r2
        L24:
            if (r1 == r3) goto L28
            goto Ld6
        L28:
            X8.a0 r1 = r4.l
            if (r1 != 0) goto L2e
            r1 = r0
            goto L2f
        L2e:
            r1 = r2
        L2f:
            X8.a0 r3 = r5.l
            if (r3 != 0) goto L35
            r3 = r0
            goto L36
        L35:
            r3 = r2
        L36:
            if (r1 == r3) goto L3a
            goto Ld6
        L3a:
            java.lang.String r1 = r4.f51697x
            if (r1 == 0) goto L48
            java.lang.String r3 = r5.f51697x
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L4e
            goto Ld6
        L48:
            java.lang.String r1 = r5.f51697x
            if (r1 == 0) goto L4e
            goto Ld6
        L4e:
            java.lang.String r1 = r4.f51698y
            if (r1 == 0) goto L5c
            java.lang.String r3 = r5.f51698y
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L62
            goto Ld6
        L5c:
            java.lang.String r1 = r5.f51698y
            if (r1 == 0) goto L62
            goto Ld6
        L62:
            com.apple.android.music.i0 r1 = r4.f51688H
            if (r1 == 0) goto L70
            com.apple.android.music.i0 r3 = r5.f51688H
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L76
            goto Ld6
        L70:
            com.apple.android.music.i0 r1 = r5.f51688H
            if (r1 == 0) goto L76
            goto Ld6
        L76:
            java.lang.String r1 = r4.f51689L
            if (r1 == 0) goto L83
            java.lang.String r3 = r5.f51689L
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L88
            goto Ld6
        L83:
            java.lang.String r1 = r5.f51689L
            if (r1 == 0) goto L88
            goto Ld6
        L88:
            java.lang.String r1 = r4.f51690M
            if (r1 == 0) goto L95
            java.lang.String r3 = r5.f51690M
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L9a
            goto Ld6
        L95:
            java.lang.String r1 = r5.f51690M
            if (r1 == 0) goto L9a
            goto Ld6
        L9a:
            java.lang.String r1 = r4.f51691Q
            if (r1 == 0) goto La7
            java.lang.String r3 = r5.f51691Q
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto Lac
            goto Ld6
        La7:
            java.lang.String r1 = r5.f51691Q
            if (r1 == 0) goto Lac
            goto Ld6
        Lac:
            java.lang.Integer r1 = r4.f51692T
            if (r1 == 0) goto Lb9
            java.lang.Integer r3 = r5.f51692T
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto Lbe
            goto Ld6
        Lb9:
            java.lang.Integer r1 = r5.f51692T
            if (r1 == 0) goto Lbe
            goto Ld6
        Lbe:
            float r1 = r5.f51693U
            float r3 = r4.f51693U
            int r1 = java.lang.Float.compare(r1, r3)
            if (r1 == 0) goto Lc9
            goto Ld6
        Lc9:
            boolean r1 = r4.f51694V
            boolean r3 = r5.f51694V
            if (r1 == r3) goto Ld0
            goto Ld6
        Ld0:
            boolean r4 = r4.f51695W
            boolean r5 = r5.f51695W
            if (r4 == r5) goto Ld7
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
            X8.Z r1 = r4.f51696k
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
            X8.a0 r1 = r4.l
            if (r1 == 0) goto L17
            goto L18
        L17:
            r2 = r3
        L18:
            int r0 = r0 + r2
            int r0 = r0 * 961
            java.lang.String r1 = r4.f51697x
            if (r1 == 0) goto L24
            int r1 = r1.hashCode()
            goto L25
        L24:
            r1 = r3
        L25:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r1 = r4.f51698y
            if (r1 == 0) goto L31
            int r1 = r1.hashCode()
            goto L32
        L31:
            r1 = r3
        L32:
            int r0 = r0 + r1
            int r0 = r0 * 961
            com.apple.android.music.i0 r1 = r4.f51688H
            if (r1 == 0) goto L3e
            int r1 = r1.hashCode()
            goto L3f
        L3e:
            r1 = r3
        L3f:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r1 = r4.f51689L
            if (r1 == 0) goto L4b
            int r1 = r1.hashCode()
            goto L4c
        L4b:
            r1 = r3
        L4c:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r1 = r4.f51690M
            if (r1 == 0) goto L58
            int r1 = r1.hashCode()
            goto L59
        L58:
            r1 = r3
        L59:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r1 = r4.f51691Q
            if (r1 == 0) goto L65
            int r1 = r1.hashCode()
            goto L66
        L65:
            r1 = r3
        L66:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.Integer r1 = r4.f51692T
            if (r1 == 0) goto L72
            int r1 = r1.hashCode()
            goto L73
        L72:
            r1 = r3
        L73:
            int r0 = r0 + r1
            int r0 = r0 * 31
            float r1 = r4.f51693U
            r2 = 0
            int r2 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r2 == 0) goto L81
            int r3 = java.lang.Float.floatToIntBits(r1)
        L81:
            int r0 = r0 + r3
            int r0 = r0 * 31
            boolean r1 = r4.f51694V
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r4 = r4.f51695W
            int r0 = r0 + r4
            return r0
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
            r0 = this;
            r0 = 2131560306(0x7f0d0772, float:1.874598E38)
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
            java.lang.String r1 = "SwipingGridBMultiroomBindingModel_{imageUrl="
            r0.<init>(r1)
            java.lang.String r1 = r2.f51697x
            r0.append(r1)
            java.lang.String r1 = ", artworkBGColor="
            r0.append(r1)
            java.lang.String r1 = r2.f51698y
            r0.append(r1)
            java.lang.String r1 = ", placeholderId=null, artworkShapeType="
            r0.append(r1)
            com.apple.android.music.i0 r1 = r2.f51688H
            r0.append(r1)
            java.lang.String r1 = ", title="
            r0.append(r1)
            java.lang.String r1 = r2.f51689L
            r0.append(r1)
            java.lang.String r1 = ", subtitle="
            r0.append(r1)
            java.lang.String r1 = r2.f51690M
            r0.append(r1)
            java.lang.String r1 = ", description="
            r0.append(r1)
            java.lang.String r1 = r2.f51691Q
            r0.append(r1)
            java.lang.String r1 = ", entityType="
            r0.append(r1)
            java.lang.Integer r1 = r2.f51692T
            r0.append(r1)
            java.lang.String r1 = ", imageAspectRatio="
            r0.append(r1)
            float r1 = r2.f51693U
            r0.append(r1)
            java.lang.String r1 = ", isExplicit="
            r0.append(r1)
            boolean r1 = r2.f51694V
            r0.append(r1)
            java.lang.String r1 = ", isFavorite="
            r0.append(r1)
            boolean r1 = r2.f51695W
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
            X8.a0 r0 = r1.l
            if (r0 == 0) goto L9
            r0.g(r1, r3, r2)
        L9:
            return
    }
}
