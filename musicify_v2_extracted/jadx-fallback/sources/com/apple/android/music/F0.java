package com.apple.android.music;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class F0 extends com.airbnb.epoxy.AbstractC3235l implements com.airbnb.epoxy.N<com.airbnb.epoxy.AbstractC3235l.a> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public java.lang.String f37974H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public boolean f37975L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public java.lang.Float f37976M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public java.lang.Float f37977Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public java.lang.Boolean f37978T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public java.lang.Integer f37979U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public java.lang.Integer f37980V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public com.airbnb.epoxy.q0 f37981W;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public com.airbnb.epoxy.b0<com.apple.android.music.F0, com.airbnb.epoxy.AbstractC3235l.a> f37982k;
    public J4.N l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public com.airbnb.epoxy.i0<com.apple.android.music.F0, com.airbnb.epoxy.AbstractC3235l.a> f37983x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public android.text.SpannableString f37984y;

    public F0() {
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
            com.airbnb.epoxy.i0<com.apple.android.music.F0, com.airbnb.epoxy.l$a> r0 = r1.f37983x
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
            r0 = 441(0x1b9, float:6.18E-43)
            android.text.SpannableString r1 = r2.f37984y
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L9f
            r0 = 424(0x1a8, float:5.94E-43)
            java.lang.String r1 = r2.f37974H
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L97
            boolean r0 = r2.f37975L
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r1 = 207(0xcf, float:2.9E-43)
            boolean r0 = r3.j0(r1, r0)
            if (r0 == 0) goto L8f
            r0 = 181(0xb5, float:2.54E-43)
            java.lang.Float r1 = r2.f37976M
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L87
            r0 = 446(0x1be, float:6.25E-43)
            java.lang.Float r1 = r2.f37977Q
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L7f
            r0 = 211(0xd3, float:2.96E-43)
            java.lang.Boolean r1 = r2.f37978T
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L77
            r0 = 26
            java.lang.Integer r1 = r2.f37979U
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L6f
            r0 = 38
            java.lang.Integer r1 = r2.f37980V
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L67
            com.airbnb.epoxy.q0 r2 = r2.f37981W
            r0 = 312(0x138, float:4.37E-43)
            boolean r2 = r3.j0(r0, r2)
            if (r2 == 0) goto L5f
            return
        L5f:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute onHeaderClickListener was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L67:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute backgroundColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L6f:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute artworkBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L77:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute isDarkArtwork was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L7f:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute topPadding was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L87:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute horizontalMarginOverride was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L8f:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute isBottomMarginBare was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L97:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute subtitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L9f:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(com.airbnb.epoxy.AbstractC3245w r4, androidx.databinding.ViewDataBinding r5) {
            r3 = this;
            boolean r0 = r4 instanceof com.apple.android.music.F0
            if (r0 != 0) goto L8
            r3.K(r5)
            return
        L8:
            com.apple.android.music.F0 r4 = (com.apple.android.music.F0) r4
            android.text.SpannableString r0 = r3.f37984y
            if (r0 == 0) goto L17
            android.text.SpannableString r1 = r4.f37984y
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L22
            goto L1b
        L17:
            android.text.SpannableString r0 = r4.f37984y
            if (r0 == 0) goto L22
        L1b:
            r0 = 441(0x1b9, float:6.18E-43)
            android.text.SpannableString r1 = r3.f37984y
            r5.j0(r0, r1)
        L22:
            java.lang.String r0 = r3.f37974H
            if (r0 == 0) goto L2f
            java.lang.String r1 = r4.f37974H
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L3a
            goto L33
        L2f:
            java.lang.String r0 = r4.f37974H
            if (r0 == 0) goto L3a
        L33:
            r0 = 424(0x1a8, float:5.94E-43)
            java.lang.String r1 = r3.f37974H
            r5.j0(r0, r1)
        L3a:
            boolean r0 = r3.f37975L
            boolean r1 = r4.f37975L
            if (r0 == r1) goto L49
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r1 = 207(0xcf, float:2.9E-43)
            r5.j0(r1, r0)
        L49:
            java.lang.Float r0 = r3.f37976M
            if (r0 == 0) goto L56
            java.lang.Float r1 = r4.f37976M
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L61
            goto L5a
        L56:
            java.lang.Float r0 = r4.f37976M
            if (r0 == 0) goto L61
        L5a:
            r0 = 181(0xb5, float:2.54E-43)
            java.lang.Float r1 = r3.f37976M
            r5.j0(r0, r1)
        L61:
            java.lang.Float r0 = r3.f37977Q
            if (r0 == 0) goto L6e
            java.lang.Float r1 = r4.f37977Q
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L79
            goto L72
        L6e:
            java.lang.Float r0 = r4.f37977Q
            if (r0 == 0) goto L79
        L72:
            r0 = 446(0x1be, float:6.25E-43)
            java.lang.Float r1 = r3.f37977Q
            r5.j0(r0, r1)
        L79:
            java.lang.Boolean r0 = r3.f37978T
            if (r0 == 0) goto L86
            java.lang.Boolean r1 = r4.f37978T
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L91
            goto L8a
        L86:
            java.lang.Boolean r0 = r4.f37978T
            if (r0 == 0) goto L91
        L8a:
            r0 = 211(0xd3, float:2.96E-43)
            java.lang.Boolean r1 = r3.f37978T
            r5.j0(r0, r1)
        L91:
            java.lang.Integer r0 = r3.f37979U
            if (r0 == 0) goto L9e
            java.lang.Integer r1 = r4.f37979U
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto La9
            goto La2
        L9e:
            java.lang.Integer r0 = r4.f37979U
            if (r0 == 0) goto La9
        La2:
            r0 = 26
            java.lang.Integer r1 = r3.f37979U
            r5.j0(r0, r1)
        La9:
            java.lang.Integer r0 = r3.f37980V
            if (r0 == 0) goto Lb6
            java.lang.Integer r1 = r4.f37980V
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto Lc1
            goto Lba
        Lb6:
            java.lang.Integer r0 = r4.f37980V
            if (r0 == 0) goto Lc1
        Lba:
            r0 = 38
            java.lang.Integer r1 = r3.f37980V
            r5.j0(r0, r1)
        Lc1:
            com.airbnb.epoxy.q0 r3 = r3.f37981W
            r0 = 0
            r1 = 1
            if (r3 != 0) goto Lc9
            r2 = r1
            goto Lca
        Lc9:
            r2 = r0
        Lca:
            com.airbnb.epoxy.q0 r4 = r4.f37981W
            if (r4 != 0) goto Lcf
            r0 = r1
        Lcf:
            if (r2 == r0) goto Ld6
            r4 = 312(0x138, float:4.37E-43)
            r5.j0(r4, r3)
        Ld6:
            return
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void M(com.airbnb.epoxy.AbstractC3235l.a r2) {
            r1 = this;
            super.M(r2)
            J4.N r0 = r1.l
            if (r0 == 0) goto La
            r0.d(r1, r2)
        La:
            return
    }

    public final com.apple.android.music.F0 N(boolean r1) {
            r0 = this;
            r0.t()
            r0.f37975L = r1
            return r0
    }

    public final com.apple.android.music.F0 O(android.text.SpannableString r1) {
            r0 = this;
            r0.t()
            r0.f37984y = r1
            return r0
    }

    @Override // com.airbnb.epoxy.N
    public final void b(int r2, java.lang.Object r3) {
            r1 = this;
            com.airbnb.epoxy.l$a r3 = (com.airbnb.epoxy.AbstractC3235l.a) r3
            com.airbnb.epoxy.b0<com.apple.android.music.F0, com.airbnb.epoxy.l$a> r0 = r1.f37982k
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
            goto Le9
        L5:
            boolean r1 = r5 instanceof com.apple.android.music.F0
            r2 = 0
            if (r1 != 0) goto Lc
            goto Le8
        Lc:
            boolean r1 = super.equals(r5)
            if (r1 != 0) goto L14
            goto Le8
        L14:
            com.apple.android.music.F0 r5 = (com.apple.android.music.F0) r5
            com.airbnb.epoxy.b0<com.apple.android.music.F0, com.airbnb.epoxy.l$a> r1 = r4.f37982k
            if (r1 != 0) goto L1c
            r1 = r0
            goto L1d
        L1c:
            r1 = r2
        L1d:
            com.airbnb.epoxy.b0<com.apple.android.music.F0, com.airbnb.epoxy.l$a> r3 = r5.f37982k
            if (r3 != 0) goto L23
            r3 = r0
            goto L24
        L23:
            r3 = r2
        L24:
            if (r1 == r3) goto L28
            goto Le8
        L28:
            J4.N r1 = r4.l
            if (r1 != 0) goto L2e
            r1 = r0
            goto L2f
        L2e:
            r1 = r2
        L2f:
            J4.N r3 = r5.l
            if (r3 != 0) goto L35
            r3 = r0
            goto L36
        L35:
            r3 = r2
        L36:
            if (r1 == r3) goto L3a
            goto Le8
        L3a:
            com.airbnb.epoxy.i0<com.apple.android.music.F0, com.airbnb.epoxy.l$a> r1 = r4.f37983x
            if (r1 != 0) goto L40
            r1 = r0
            goto L41
        L40:
            r1 = r2
        L41:
            com.airbnb.epoxy.i0<com.apple.android.music.F0, com.airbnb.epoxy.l$a> r3 = r5.f37983x
            if (r3 != 0) goto L47
            r3 = r0
            goto L48
        L47:
            r3 = r2
        L48:
            if (r1 == r3) goto L4c
            goto Le8
        L4c:
            android.text.SpannableString r1 = r4.f37984y
            if (r1 == 0) goto L5a
            android.text.SpannableString r3 = r5.f37984y
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L60
            goto Le8
        L5a:
            android.text.SpannableString r1 = r5.f37984y
            if (r1 == 0) goto L60
            goto Le8
        L60:
            java.lang.String r1 = r4.f37974H
            if (r1 == 0) goto L6e
            java.lang.String r3 = r5.f37974H
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L74
            goto Le8
        L6e:
            java.lang.String r1 = r5.f37974H
            if (r1 == 0) goto L74
            goto Le8
        L74:
            boolean r1 = r4.f37975L
            boolean r3 = r5.f37975L
            if (r1 == r3) goto L7c
            goto Le8
        L7c:
            java.lang.Float r1 = r4.f37976M
            if (r1 == 0) goto L8a
            java.lang.Float r3 = r5.f37976M
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L90
            goto Le8
        L8a:
            java.lang.Float r1 = r5.f37976M
            if (r1 == 0) goto L90
            goto Le8
        L90:
            java.lang.Float r1 = r4.f37977Q
            if (r1 == 0) goto L9d
            java.lang.Float r3 = r5.f37977Q
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto La2
            goto Le8
        L9d:
            java.lang.Float r1 = r5.f37977Q
            if (r1 == 0) goto La2
            goto Le8
        La2:
            java.lang.Boolean r1 = r4.f37978T
            if (r1 == 0) goto Laf
            java.lang.Boolean r3 = r5.f37978T
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto Lb4
            goto Le8
        Laf:
            java.lang.Boolean r1 = r5.f37978T
            if (r1 == 0) goto Lb4
            goto Le8
        Lb4:
            java.lang.Integer r1 = r4.f37979U
            if (r1 == 0) goto Lc1
            java.lang.Integer r3 = r5.f37979U
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto Lc6
            goto Le8
        Lc1:
            java.lang.Integer r1 = r5.f37979U
            if (r1 == 0) goto Lc6
            goto Le8
        Lc6:
            java.lang.Integer r1 = r4.f37980V
            if (r1 == 0) goto Ld3
            java.lang.Integer r3 = r5.f37980V
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto Ld8
            goto Le8
        Ld3:
            java.lang.Integer r1 = r5.f37980V
            if (r1 == 0) goto Ld8
            goto Le8
        Ld8:
            com.airbnb.epoxy.q0 r4 = r4.f37981W
            if (r4 != 0) goto Lde
            r4 = r0
            goto Ldf
        Lde:
            r4 = r2
        Ldf:
            com.airbnb.epoxy.q0 r5 = r5.f37981W
            if (r5 != 0) goto Le5
            r5 = r0
            goto Le6
        Le5:
            r5 = r2
        Le6:
            if (r4 == r5) goto Le9
        Le8:
            return r2
        Le9:
            return r0
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
            r4 = this;
            int r0 = super.hashCode()
            int r0 = r0 * 31
            com.airbnb.epoxy.b0<com.apple.android.music.F0, com.airbnb.epoxy.l$a> r1 = r4.f37982k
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
            J4.N r1 = r4.l
            if (r1 == 0) goto L18
            r1 = r2
            goto L19
        L18:
            r1 = r3
        L19:
            int r0 = r0 + r1
            int r0 = r0 * 31
            com.airbnb.epoxy.i0<com.apple.android.music.F0, com.airbnb.epoxy.l$a> r1 = r4.f37983x
            if (r1 == 0) goto L22
            r1 = r2
            goto L23
        L22:
            r1 = r3
        L23:
            int r0 = r0 + r1
            int r0 = r0 * 961
            android.text.SpannableString r1 = r4.f37984y
            if (r1 == 0) goto L2f
            int r1 = r1.hashCode()
            goto L30
        L2f:
            r1 = r3
        L30:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r1 = r4.f37974H
            if (r1 == 0) goto L3c
            int r1 = r1.hashCode()
            goto L3d
        L3c:
            r1 = r3
        L3d:
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r1 = r4.f37975L
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.Float r1 = r4.f37976M
            if (r1 == 0) goto L4e
            int r1 = r1.hashCode()
            goto L4f
        L4e:
            r1 = r3
        L4f:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.Float r1 = r4.f37977Q
            if (r1 == 0) goto L5b
            int r1 = r1.hashCode()
            goto L5c
        L5b:
            r1 = r3
        L5c:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.Boolean r1 = r4.f37978T
            if (r1 == 0) goto L68
            int r1 = r1.hashCode()
            goto L69
        L68:
            r1 = r3
        L69:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.Integer r1 = r4.f37979U
            if (r1 == 0) goto L75
            int r1 = r1.hashCode()
            goto L76
        L75:
            r1 = r3
        L76:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.Integer r1 = r4.f37980V
            if (r1 == 0) goto L82
            int r1 = r1.hashCode()
            goto L83
        L82:
            r1 = r3
        L83:
            int r0 = r0 + r1
            int r0 = r0 * 31
            com.airbnb.epoxy.q0 r4 = r4.f37981W
            if (r4 == 0) goto L8b
            goto L8c
        L8b:
            r2 = r3
        L8c:
            int r0 = r0 + r2
            return r0
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
            r0 = this;
            r0 = 2131559550(0x7f0d047e, float:1.8744447E38)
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
            java.lang.String r1 = "NewRowLinkedHeaderBindingModel_{title="
            r0.<init>(r1)
            android.text.SpannableString r1 = r2.f37984y
            r0.append(r1)
            java.lang.String r1 = ", subtitle="
            r0.append(r1)
            java.lang.String r1 = r2.f37974H
            r0.append(r1)
            java.lang.String r1 = ", isBottomMarginBare="
            r0.append(r1)
            boolean r1 = r2.f37975L
            r0.append(r1)
            java.lang.String r1 = ", horizontalMarginOverride="
            r0.append(r1)
            java.lang.Float r1 = r2.f37976M
            r0.append(r1)
            java.lang.String r1 = ", topPadding="
            r0.append(r1)
            java.lang.Float r1 = r2.f37977Q
            r0.append(r1)
            java.lang.String r1 = ", isDarkArtwork="
            r0.append(r1)
            java.lang.Boolean r1 = r2.f37978T
            r0.append(r1)
            java.lang.String r1 = ", artworkBGColor="
            r0.append(r1)
            java.lang.Integer r1 = r2.f37979U
            r0.append(r1)
            java.lang.String r1 = ", backgroundColor="
            r0.append(r1)
            java.lang.Integer r1 = r2.f37980V
            r0.append(r1)
            java.lang.String r1 = ", onHeaderClickListener="
            r0.append(r1)
            com.airbnb.epoxy.q0 r1 = r2.f37981W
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
            com.airbnb.epoxy.i0<com.apple.android.music.F0, com.airbnb.epoxy.l$a> r0 = r1.f37983x
            if (r0 == 0) goto L9
            r0.g(r1, r3, r2)
        L9:
            return
    }
}
