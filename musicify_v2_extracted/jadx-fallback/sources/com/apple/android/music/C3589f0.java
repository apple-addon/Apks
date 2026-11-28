package com.apple.android.music;

/* JADX INFO: renamed from: com.apple.android.music.f0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3589f0 extends com.airbnb.epoxy.AbstractC3235l implements com.airbnb.epoxy.N<com.airbnb.epoxy.AbstractC3235l.a>, com.apple.android.music.InterfaceC3586e0 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public com.apple.android.music.library2.C3652j f43095k;
    public com.apple.android.music.model.CommonHeaderCollectionItem l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public java.lang.String f43096x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public java.lang.String f43097y;

    public C3589f0() {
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
    public final /* bridge */ /* synthetic */ void H(int r1, com.airbnb.epoxy.AbstractC3243u r2) {
            r0 = this;
            com.airbnb.epoxy.l$a r2 = (com.airbnb.epoxy.AbstractC3235l.a) r2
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
            com.apple.android.music.model.CommonHeaderCollectionItem r0 = r2.l
            r1 = 92
            boolean r0 = r3.j0(r1, r0)
            if (r0 == 0) goto L41
            r0 = 17
            java.lang.String r1 = r2.f43096x
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L39
            r0 = 16
            java.lang.String r2 = r2.f43097y
            boolean r2 = r3.j0(r0, r2)
            if (r2 == 0) goto L31
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            r0 = 390(0x186, float:5.47E-43)
            boolean r2 = r3.j0(r0, r2)
            if (r2 == 0) goto L29
            return
        L29:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute showMoreOptionsButton was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L31:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute alternateSubtitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L39:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute alternateTitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L41:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute contentItem was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(com.airbnb.epoxy.AbstractC3245w r6, androidx.databinding.ViewDataBinding r7) {
            r5 = this;
            boolean r0 = r6 instanceof com.apple.android.music.C3589f0
            if (r0 != 0) goto L8
            r5.K(r7)
            return
        L8:
            com.apple.android.music.f0 r6 = (com.apple.android.music.C3589f0) r6
            com.apple.android.music.model.CommonHeaderCollectionItem r0 = r5.l
            r1 = 0
            r2 = 1
            if (r0 != 0) goto L12
            r3 = r2
            goto L13
        L12:
            r3 = r1
        L13:
            com.apple.android.music.model.CommonHeaderCollectionItem r4 = r6.l
            if (r4 != 0) goto L18
            r1 = r2
        L18:
            if (r3 == r1) goto L1f
            r1 = 92
            r7.j0(r1, r0)
        L1f:
            java.lang.String r0 = r5.f43096x
            if (r0 == 0) goto L2c
            java.lang.String r1 = r6.f43096x
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L37
            goto L30
        L2c:
            java.lang.String r0 = r6.f43096x
            if (r0 == 0) goto L37
        L30:
            r0 = 17
            java.lang.String r1 = r5.f43096x
            r7.j0(r0, r1)
        L37:
            java.lang.String r0 = r5.f43097y
            java.lang.String r6 = r6.f43097y
            if (r0 == 0) goto L44
            boolean r6 = r0.equals(r6)
            if (r6 != 0) goto L4d
            goto L46
        L44:
            if (r6 == 0) goto L4d
        L46:
            r6 = 16
            java.lang.String r5 = r5.f43097y
            r7.j0(r6, r5)
        L4d:
            return
    }

    @Override // com.airbnb.epoxy.N
    public final void b(int r2, java.lang.Object r3) {
            r1 = this;
            com.airbnb.epoxy.l$a r3 = (com.airbnb.epoxy.AbstractC3235l.a) r3
            com.apple.android.music.library2.j r0 = r1.f43095k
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
            goto L5b
        L5:
            boolean r1 = r5 instanceof com.apple.android.music.C3589f0
            r2 = 0
            if (r1 != 0) goto Lc
            goto L5a
        Lc:
            boolean r1 = super.equals(r5)
            if (r1 != 0) goto L13
            goto L5a
        L13:
            com.apple.android.music.f0 r5 = (com.apple.android.music.C3589f0) r5
            com.apple.android.music.library2.j r1 = r4.f43095k
            if (r1 != 0) goto L1b
            r1 = r0
            goto L1c
        L1b:
            r1 = r2
        L1c:
            com.apple.android.music.library2.j r3 = r5.f43095k
            if (r3 != 0) goto L22
            r3 = r0
            goto L23
        L22:
            r3 = r2
        L23:
            if (r1 == r3) goto L26
            goto L5a
        L26:
            com.apple.android.music.model.CommonHeaderCollectionItem r1 = r4.l
            if (r1 != 0) goto L2c
            r1 = r0
            goto L2d
        L2c:
            r1 = r2
        L2d:
            com.apple.android.music.model.CommonHeaderCollectionItem r3 = r5.l
            if (r3 != 0) goto L33
            r3 = r0
            goto L34
        L33:
            r3 = r2
        L34:
            if (r1 == r3) goto L37
            goto L5a
        L37:
            java.lang.String r1 = r4.f43096x
            if (r1 == 0) goto L44
            java.lang.String r3 = r5.f43096x
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L49
            goto L5a
        L44:
            java.lang.String r1 = r5.f43096x
            if (r1 == 0) goto L49
            goto L5a
        L49:
            java.lang.String r4 = r4.f43097y
            if (r4 == 0) goto L56
            java.lang.String r5 = r5.f43097y
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L5b
            goto L5a
        L56:
            java.lang.String r4 = r5.f43097y
            if (r4 == 0) goto L5b
        L5a:
            return r2
        L5b:
            return r0
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
            r4 = this;
            int r0 = super.hashCode()
            int r0 = r0 * 31
            com.apple.android.music.library2.j r1 = r4.f43095k
            r2 = 1
            r3 = 0
            if (r1 == 0) goto Le
            r1 = r2
            goto Lf
        Le:
            r1 = r3
        Lf:
            int r0 = r0 + r1
            r1 = 923521(0xe1781, float:1.294129E-39)
            int r0 = r0 * r1
            com.apple.android.music.model.CommonHeaderCollectionItem r1 = r4.l
            if (r1 == 0) goto L19
            goto L1a
        L19:
            r2 = r3
        L1a:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.String r1 = r4.f43096x
            if (r1 == 0) goto L26
            int r1 = r1.hashCode()
            goto L27
        L26:
            r1 = r3
        L27:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r4 = r4.f43097y
            if (r4 == 0) goto L32
            int r3 = r4.hashCode()
        L32:
            int r0 = r0 + r3
            int r0 = r0 * 31
            return r0
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
            r0 = this;
            r0 = 2131559341(0x7f0d03ad, float:1.8744023E38)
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
            java.lang.String r1 = "HeaderPageCABindingModel_{contentItem="
            r0.<init>(r1)
            com.apple.android.music.model.CommonHeaderCollectionItem r1 = r2.l
            r0.append(r1)
            java.lang.String r1 = ", alternateTitle="
            r0.append(r1)
            java.lang.String r1 = r2.f43096x
            r0.append(r1)
            java.lang.String r1 = ", alternateSubtitle="
            r0.append(r1)
            java.lang.String r1 = r2.f43097y
            r0.append(r1)
            java.lang.String r1 = ", showMoreOptionsButton=false}"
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
