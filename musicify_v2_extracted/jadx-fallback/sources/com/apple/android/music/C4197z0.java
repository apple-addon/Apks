package com.apple.android.music;

/* JADX INFO: renamed from: com.apple.android.music.z0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C4197z0 extends com.airbnb.epoxy.AbstractC3235l implements com.airbnb.epoxy.N<com.airbnb.epoxy.AbstractC3235l.a> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public java.lang.String f51717H;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public com.airbnb.epoxy.b0<com.apple.android.music.C4197z0, com.airbnb.epoxy.AbstractC3235l.a> f51718k;
    public com.apple.android.music.radio2.RadioEpoxyController.C4049l l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public java.lang.String f51719x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public java.lang.String f51720y;

    public C4197z0() {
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
            com.apple.android.music.radio2.RadioEpoxyController$l r0 = r1.l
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
            r0 = 417(0x1a1, float:5.84E-43)
            java.lang.String r1 = r2.f51719x
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L2f
            r0 = 26
            java.lang.String r1 = r2.f51720y
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L27
            r0 = 190(0xbe, float:2.66E-43)
            java.lang.String r2 = r2.f51717H
            boolean r2 = r3.j0(r0, r2)
            if (r2 == 0) goto L1f
            return
        L1f:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute imageUrl was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L27:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute artworkBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L2f:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute stationTitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(com.airbnb.epoxy.AbstractC3245w r3, androidx.databinding.ViewDataBinding r4) {
            r2 = this;
            boolean r0 = r3 instanceof com.apple.android.music.C4197z0
            if (r0 != 0) goto L8
            r2.K(r4)
            return
        L8:
            com.apple.android.music.z0 r3 = (com.apple.android.music.C4197z0) r3
            java.lang.String r0 = r2.f51719x
            if (r0 == 0) goto L17
            java.lang.String r1 = r3.f51719x
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L22
            goto L1b
        L17:
            java.lang.String r0 = r3.f51719x
            if (r0 == 0) goto L22
        L1b:
            r0 = 417(0x1a1, float:5.84E-43)
            java.lang.String r1 = r2.f51719x
            r4.j0(r0, r1)
        L22:
            java.lang.String r0 = r2.f51720y
            if (r0 == 0) goto L2f
            java.lang.String r1 = r3.f51720y
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L3a
            goto L33
        L2f:
            java.lang.String r0 = r3.f51720y
            if (r0 == 0) goto L3a
        L33:
            r0 = 26
            java.lang.String r1 = r2.f51720y
            r4.j0(r0, r1)
        L3a:
            java.lang.String r0 = r2.f51717H
            java.lang.String r3 = r3.f51717H
            if (r0 == 0) goto L47
            boolean r3 = r0.equals(r3)
            if (r3 != 0) goto L50
            goto L49
        L47:
            if (r3 == 0) goto L50
        L49:
            r3 = 190(0xbe, float:2.66E-43)
            java.lang.String r2 = r2.f51717H
            r4.j0(r3, r2)
        L50:
            return
    }

    @Override // com.airbnb.epoxy.N
    public final void b(int r2, java.lang.Object r3) {
            r1 = this;
            com.airbnb.epoxy.l$a r3 = (com.airbnb.epoxy.AbstractC3235l.a) r3
            com.airbnb.epoxy.b0<com.apple.android.music.z0, com.airbnb.epoxy.l$a> r0 = r1.f51718k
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
            goto L6e
        L5:
            boolean r1 = r5 instanceof com.apple.android.music.C4197z0
            r2 = 0
            if (r1 != 0) goto Lc
            goto L6d
        Lc:
            boolean r1 = super.equals(r5)
            if (r1 != 0) goto L14
            goto L6d
        L14:
            com.apple.android.music.z0 r5 = (com.apple.android.music.C4197z0) r5
            com.airbnb.epoxy.b0<com.apple.android.music.z0, com.airbnb.epoxy.l$a> r1 = r4.f51718k
            if (r1 != 0) goto L1c
            r1 = r0
            goto L1d
        L1c:
            r1 = r2
        L1d:
            com.airbnb.epoxy.b0<com.apple.android.music.z0, com.airbnb.epoxy.l$a> r3 = r5.f51718k
            if (r3 != 0) goto L23
            r3 = r0
            goto L24
        L23:
            r3 = r2
        L24:
            if (r1 == r3) goto L27
            goto L6d
        L27:
            com.apple.android.music.radio2.RadioEpoxyController$l r1 = r4.l
            if (r1 != 0) goto L2d
            r1 = r0
            goto L2e
        L2d:
            r1 = r2
        L2e:
            com.apple.android.music.radio2.RadioEpoxyController$l r3 = r5.l
            if (r3 != 0) goto L34
            r3 = r0
            goto L35
        L34:
            r3 = r2
        L35:
            if (r1 == r3) goto L38
            goto L6d
        L38:
            java.lang.String r1 = r4.f51719x
            if (r1 == 0) goto L45
            java.lang.String r3 = r5.f51719x
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L4a
            goto L6d
        L45:
            java.lang.String r1 = r5.f51719x
            if (r1 == 0) goto L4a
            goto L6d
        L4a:
            java.lang.String r1 = r4.f51720y
            if (r1 == 0) goto L57
            java.lang.String r3 = r5.f51720y
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L5c
            goto L6d
        L57:
            java.lang.String r1 = r5.f51720y
            if (r1 == 0) goto L5c
            goto L6d
        L5c:
            java.lang.String r4 = r4.f51717H
            if (r4 == 0) goto L69
            java.lang.String r5 = r5.f51717H
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L6e
            goto L6d
        L69:
            java.lang.String r4 = r5.f51717H
            if (r4 == 0) goto L6e
        L6d:
            return r2
        L6e:
            return r0
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
            r4 = this;
            int r0 = super.hashCode()
            int r0 = r0 * 31
            com.airbnb.epoxy.b0<com.apple.android.music.z0, com.airbnb.epoxy.l$a> r1 = r4.f51718k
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
            com.apple.android.music.radio2.RadioEpoxyController$l r1 = r4.l
            if (r1 == 0) goto L17
            goto L18
        L17:
            r2 = r3
        L18:
            int r0 = r0 + r2
            int r0 = r0 * 961
            java.lang.String r1 = r4.f51719x
            if (r1 == 0) goto L24
            int r1 = r1.hashCode()
            goto L25
        L24:
            r1 = r3
        L25:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r1 = r4.f51720y
            if (r1 == 0) goto L31
            int r1 = r1.hashCode()
            goto L32
        L31:
            r1 = r3
        L32:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r4 = r4.f51717H
            if (r4 == 0) goto L3d
            int r3 = r4.hashCode()
        L3d:
            int r0 = r0 + r3
            return r0
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
            r0 = this;
            r0 = 2131559436(0x7f0d040c, float:1.8744216E38)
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
            java.lang.String r1 = "LiveRadioTileBindingModel_{stationTitle="
            r0.<init>(r1)
            java.lang.String r1 = r2.f51719x
            r0.append(r1)
            java.lang.String r1 = ", artworkBGColor="
            r0.append(r1)
            java.lang.String r1 = r2.f51720y
            r0.append(r1)
            java.lang.String r1 = ", imageUrl="
            r0.append(r1)
            java.lang.String r1 = r2.f51717H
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
            com.apple.android.music.radio2.RadioEpoxyController$l r0 = r1.l
            if (r0 == 0) goto L9
            r0.g(r1, r3, r2)
        L9:
            return
    }
}
