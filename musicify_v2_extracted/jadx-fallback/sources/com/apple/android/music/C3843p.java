package com.apple.android.music;

/* JADX INFO: renamed from: com.apple.android.music.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3843p extends com.airbnb.epoxy.AbstractC3235l implements com.airbnb.epoxy.N<com.airbnb.epoxy.AbstractC3235l.a> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public java.lang.String f45691H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public java.lang.String f45692L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public boolean f45693M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public java.lang.String f45694Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public java.lang.Boolean f45695T;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public com.airbnb.epoxy.b0<com.apple.android.music.C3843p, com.airbnb.epoxy.AbstractC3235l.a> f45696k;
    public G4.C1138f l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public androidx.lifecycle.H<java.lang.String[]> f45697x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public java.lang.Integer f45698y;

    public C3843p() {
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
    public final void K(androidx.databinding.ViewDataBinding r4) {
            r3 = this;
            r0 = 191(0xbf, float:2.68E-43)
            androidx.lifecycle.H<java.lang.String[]> r1 = r3.f45697x
            boolean r0 = r4.j0(r0, r1)
            if (r0 == 0) goto L9c
            r0 = 26
            java.lang.Integer r1 = r3.f45698y
            boolean r0 = r4.j0(r0, r1)
            if (r0 == 0) goto L94
            r0 = 323(0x143, float:4.53E-43)
            r1 = 0
            boolean r0 = r4.j0(r0, r1)
            if (r0 == 0) goto L8c
            r0 = 441(0x1b9, float:6.18E-43)
            java.lang.String r2 = r3.f45691H
            boolean r0 = r4.j0(r0, r2)
            if (r0 == 0) goto L84
            r0 = 424(0x1a8, float:5.94E-43)
            java.lang.String r2 = r3.f45692L
            boolean r0 = r4.j0(r0, r2)
            if (r0 == 0) goto L7c
            r0 = 205(0xcd, float:2.87E-43)
            boolean r0 = r4.j0(r0, r1)
            if (r0 == 0) goto L74
            boolean r0 = r3.f45693M
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r1 = 252(0xfc, float:3.53E-43)
            boolean r0 = r4.j0(r1, r0)
            if (r0 == 0) goto L6c
            r0 = 309(0x135, float:4.33E-43)
            java.lang.String r1 = r3.f45694Q
            boolean r0 = r4.j0(r0, r1)
            if (r0 == 0) goto L64
            r0 = 245(0xf5, float:3.43E-43)
            java.lang.Boolean r3 = r3.f45695T
            boolean r3 = r4.j0(r0, r3)
            if (r3 == 0) goto L5c
            return
        L5c:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "The attribute isPlaylist was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r3.<init>(r4)
            throw r3
        L64:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "The attribute numberSongs was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r3.<init>(r4)
            throw r3
        L6c:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "The attribute isSelectAllChecked was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r3.<init>(r4)
            throw r3
        L74:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "The attribute isAddMusicMode was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r3.<init>(r4)
            throw r3
        L7c:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "The attribute subtitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r3.<init>(r4)
            throw r3
        L84:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r3.<init>(r4)
            throw r3
        L8c:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "The attribute placeholderId was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r3.<init>(r4)
            throw r3
        L94:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "The attribute artworkBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r3.<init>(r4)
            throw r3
        L9c:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "The attribute imageUrls was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r3.<init>(r4)
            throw r3
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(com.airbnb.epoxy.AbstractC3245w r3, androidx.databinding.ViewDataBinding r4) {
            r2 = this;
            boolean r0 = r3 instanceof com.apple.android.music.C3843p
            if (r0 != 0) goto L8
            r2.K(r4)
            return
        L8:
            com.apple.android.music.p r3 = (com.apple.android.music.C3843p) r3
            androidx.lifecycle.H<java.lang.String[]> r0 = r2.f45697x
            if (r0 == 0) goto L17
            androidx.lifecycle.H<java.lang.String[]> r1 = r3.f45697x
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L22
            goto L1b
        L17:
            androidx.lifecycle.H<java.lang.String[]> r0 = r3.f45697x
            if (r0 == 0) goto L22
        L1b:
            r0 = 191(0xbf, float:2.68E-43)
            androidx.lifecycle.H<java.lang.String[]> r1 = r2.f45697x
            r4.j0(r0, r1)
        L22:
            java.lang.Integer r0 = r2.f45698y
            if (r0 == 0) goto L2f
            java.lang.Integer r1 = r3.f45698y
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L3a
            goto L33
        L2f:
            java.lang.Integer r0 = r3.f45698y
            if (r0 == 0) goto L3a
        L33:
            r0 = 26
            java.lang.Integer r1 = r2.f45698y
            r4.j0(r0, r1)
        L3a:
            java.lang.String r0 = r2.f45691H
            if (r0 == 0) goto L47
            java.lang.String r1 = r3.f45691H
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L52
            goto L4b
        L47:
            java.lang.String r0 = r3.f45691H
            if (r0 == 0) goto L52
        L4b:
            r0 = 441(0x1b9, float:6.18E-43)
            java.lang.String r1 = r2.f45691H
            r4.j0(r0, r1)
        L52:
            java.lang.String r0 = r2.f45692L
            if (r0 == 0) goto L5f
            java.lang.String r1 = r3.f45692L
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L6a
            goto L63
        L5f:
            java.lang.String r0 = r3.f45692L
            if (r0 == 0) goto L6a
        L63:
            r0 = 424(0x1a8, float:5.94E-43)
            java.lang.String r1 = r2.f45692L
            r4.j0(r0, r1)
        L6a:
            boolean r0 = r2.f45693M
            boolean r1 = r3.f45693M
            if (r0 == r1) goto L79
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r1 = 252(0xfc, float:3.53E-43)
            r4.j0(r1, r0)
        L79:
            java.lang.String r0 = r2.f45694Q
            if (r0 == 0) goto L86
            java.lang.String r1 = r3.f45694Q
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L91
            goto L8a
        L86:
            java.lang.String r0 = r3.f45694Q
            if (r0 == 0) goto L91
        L8a:
            r0 = 309(0x135, float:4.33E-43)
            java.lang.String r1 = r2.f45694Q
            r4.j0(r0, r1)
        L91:
            java.lang.Boolean r0 = r2.f45695T
            java.lang.Boolean r3 = r3.f45695T
            if (r0 == 0) goto L9e
            boolean r3 = r0.equals(r3)
            if (r3 != 0) goto La7
            goto La0
        L9e:
            if (r3 == 0) goto La7
        La0:
            r3 = 245(0xf5, float:3.43E-43)
            java.lang.Boolean r2 = r2.f45695T
            r4.j0(r3, r2)
        La7:
            return
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void M(com.airbnb.epoxy.AbstractC3235l.a r2) {
            r1 = this;
            super.M(r2)
            G4.f r0 = r1.l
            if (r0 == 0) goto La
            com.apple.android.music.collection.mediaapi.controller.AlbumPageController.m(r1, r2)
        La:
            return
    }

    @Override // com.airbnb.epoxy.N
    public final void b(int r2, java.lang.Object r3) {
            r1 = this;
            com.airbnb.epoxy.l$a r3 = (com.airbnb.epoxy.AbstractC3235l.a) r3
            com.airbnb.epoxy.b0<com.apple.android.music.p, com.airbnb.epoxy.l$a> r0 = r1.f45696k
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
            goto Laf
        L5:
            boolean r1 = r5 instanceof com.apple.android.music.C3843p
            r2 = 0
            if (r1 != 0) goto Lc
            goto Lae
        Lc:
            boolean r1 = super.equals(r5)
            if (r1 != 0) goto L14
            goto Lae
        L14:
            com.apple.android.music.p r5 = (com.apple.android.music.C3843p) r5
            com.airbnb.epoxy.b0<com.apple.android.music.p, com.airbnb.epoxy.l$a> r1 = r4.f45696k
            if (r1 != 0) goto L1c
            r1 = r0
            goto L1d
        L1c:
            r1 = r2
        L1d:
            com.airbnb.epoxy.b0<com.apple.android.music.p, com.airbnb.epoxy.l$a> r3 = r5.f45696k
            if (r3 != 0) goto L23
            r3 = r0
            goto L24
        L23:
            r3 = r2
        L24:
            if (r1 == r3) goto L28
            goto Lae
        L28:
            G4.f r1 = r4.l
            if (r1 != 0) goto L2e
            r1 = r0
            goto L2f
        L2e:
            r1 = r2
        L2f:
            G4.f r3 = r5.l
            if (r3 != 0) goto L35
            r3 = r0
            goto L36
        L35:
            r3 = r2
        L36:
            if (r1 == r3) goto L3a
            goto Lae
        L3a:
            androidx.lifecycle.H<java.lang.String[]> r1 = r4.f45697x
            if (r1 == 0) goto L48
            androidx.lifecycle.H<java.lang.String[]> r3 = r5.f45697x
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L4e
            goto Lae
        L48:
            androidx.lifecycle.H<java.lang.String[]> r1 = r5.f45697x
            if (r1 == 0) goto L4e
            goto Lae
        L4e:
            java.lang.Integer r1 = r4.f45698y
            if (r1 == 0) goto L5b
            java.lang.Integer r3 = r5.f45698y
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L60
            goto Lae
        L5b:
            java.lang.Integer r1 = r5.f45698y
            if (r1 == 0) goto L60
            goto Lae
        L60:
            java.lang.String r1 = r4.f45691H
            if (r1 == 0) goto L6d
            java.lang.String r3 = r5.f45691H
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L72
            goto Lae
        L6d:
            java.lang.String r1 = r5.f45691H
            if (r1 == 0) goto L72
            goto Lae
        L72:
            java.lang.String r1 = r4.f45692L
            if (r1 == 0) goto L7f
            java.lang.String r3 = r5.f45692L
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L84
            goto Lae
        L7f:
            java.lang.String r1 = r5.f45692L
            if (r1 == 0) goto L84
            goto Lae
        L84:
            boolean r1 = r4.f45693M
            boolean r3 = r5.f45693M
            if (r1 == r3) goto L8b
            goto Lae
        L8b:
            java.lang.String r1 = r4.f45694Q
            if (r1 == 0) goto L98
            java.lang.String r3 = r5.f45694Q
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L9d
            goto Lae
        L98:
            java.lang.String r1 = r5.f45694Q
            if (r1 == 0) goto L9d
            goto Lae
        L9d:
            java.lang.Boolean r4 = r4.f45695T
            if (r4 == 0) goto Laa
            java.lang.Boolean r5 = r5.f45695T
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto Laf
            goto Lae
        Laa:
            java.lang.Boolean r4 = r5.f45695T
            if (r4 == 0) goto Laf
        Lae:
            return r2
        Laf:
            return r0
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
            r4 = this;
            int r0 = super.hashCode()
            int r0 = r0 * 31
            com.airbnb.epoxy.b0<com.apple.android.music.p, com.airbnb.epoxy.l$a> r1 = r4.f45696k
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
            G4.f r1 = r4.l
            if (r1 == 0) goto L17
            goto L18
        L17:
            r2 = r3
        L18:
            int r0 = r0 + r2
            int r0 = r0 * 29791
            androidx.lifecycle.H<java.lang.String[]> r1 = r4.f45697x
            if (r1 == 0) goto L24
            int r1 = r1.hashCode()
            goto L25
        L24:
            r1 = r3
        L25:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.Integer r1 = r4.f45698y
            if (r1 == 0) goto L31
            int r1 = r1.hashCode()
            goto L32
        L31:
            r1 = r3
        L32:
            int r0 = r0 + r1
            int r0 = r0 * 961
            java.lang.String r1 = r4.f45691H
            if (r1 == 0) goto L3e
            int r1 = r1.hashCode()
            goto L3f
        L3e:
            r1 = r3
        L3f:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r1 = r4.f45692L
            if (r1 == 0) goto L4b
            int r1 = r1.hashCode()
            goto L4c
        L4b:
            r1 = r3
        L4c:
            int r0 = r0 + r1
            int r0 = r0 * 961
            boolean r1 = r4.f45693M
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r1 = r4.f45694Q
            if (r1 == 0) goto L5d
            int r1 = r1.hashCode()
            goto L5e
        L5d:
            r1 = r3
        L5e:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.Boolean r4 = r4.f45695T
            if (r4 == 0) goto L69
            int r3 = r4.hashCode()
        L69:
            int r0 = r0 + r3
            return r0
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
            r0 = this;
            r0 = 2131558480(0x7f0d0050, float:1.8742277E38)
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
            java.lang.String r1 = "AddedMusicCollectionPageHeaderBindingModel_{imageUrls="
            r0.<init>(r1)
            androidx.lifecycle.H<java.lang.String[]> r1 = r2.f45697x
            r0.append(r1)
            java.lang.String r1 = ", artworkBGColor="
            r0.append(r1)
            java.lang.Integer r1 = r2.f45698y
            r0.append(r1)
            java.lang.String r1 = ", placeholderId=null, title="
            r0.append(r1)
            java.lang.String r1 = r2.f45691H
            r0.append(r1)
            java.lang.String r1 = ", subtitle="
            r0.append(r1)
            java.lang.String r1 = r2.f45692L
            r0.append(r1)
            java.lang.String r1 = ", isAddMusicMode=null, isSelectAllChecked="
            r0.append(r1)
            boolean r1 = r2.f45693M
            r0.append(r1)
            java.lang.String r1 = ", numberSongs="
            r0.append(r1)
            java.lang.String r1 = r2.f45694Q
            r0.append(r1)
            java.lang.String r1 = ", isPlaylist="
            r0.append(r1)
            java.lang.Boolean r1 = r2.f45695T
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
