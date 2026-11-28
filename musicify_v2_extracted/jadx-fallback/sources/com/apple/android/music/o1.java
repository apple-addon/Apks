package com.apple.android.music;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class o1 extends com.airbnb.epoxy.AbstractC3235l implements com.airbnb.epoxy.N<com.airbnb.epoxy.AbstractC3235l.a> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public com.airbnb.epoxy.b0<com.apple.android.music.o1, com.airbnb.epoxy.AbstractC3235l.a> f45680k;
    public com.apple.android.music.model.BaseCollectionItemView l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public java.lang.String f45681x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public java.lang.Boolean f45682y;

    public o1() {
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
            r0 = 92
            com.apple.android.music.model.BaseCollectionItemView r1 = r2.l
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L2f
            r0 = 455(0x1c7, float:6.38E-43)
            java.lang.String r1 = r2.f45681x
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L27
            r0 = 211(0xd3, float:2.96E-43)
            java.lang.Boolean r2 = r2.f45682y
            boolean r2 = r3.j0(r0, r2)
            if (r2 == 0) goto L1f
            return
        L1f:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute isDarkArtwork was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L27:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute upsellTitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L2f:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute contentItem was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(com.airbnb.epoxy.AbstractC3245w r3, androidx.databinding.ViewDataBinding r4) {
            r2 = this;
            boolean r0 = r3 instanceof com.apple.android.music.o1
            if (r0 != 0) goto L8
            r2.K(r4)
            return
        L8:
            com.apple.android.music.o1 r3 = (com.apple.android.music.o1) r3
            com.apple.android.music.model.BaseCollectionItemView r0 = r2.l
            if (r0 == 0) goto L17
            com.apple.android.music.model.BaseCollectionItemView r1 = r3.l
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L22
            goto L1b
        L17:
            com.apple.android.music.model.BaseCollectionItemView r0 = r3.l
            if (r0 == 0) goto L22
        L1b:
            r0 = 92
            com.apple.android.music.model.BaseCollectionItemView r1 = r2.l
            r4.j0(r0, r1)
        L22:
            java.lang.String r0 = r2.f45681x
            if (r0 == 0) goto L2f
            java.lang.String r1 = r3.f45681x
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L3a
            goto L33
        L2f:
            java.lang.String r0 = r3.f45681x
            if (r0 == 0) goto L3a
        L33:
            r0 = 455(0x1c7, float:6.38E-43)
            java.lang.String r1 = r2.f45681x
            r4.j0(r0, r1)
        L3a:
            java.lang.Boolean r0 = r2.f45682y
            java.lang.Boolean r3 = r3.f45682y
            if (r0 == 0) goto L47
            boolean r3 = r0.equals(r3)
            if (r3 != 0) goto L50
            goto L49
        L47:
            if (r3 == 0) goto L50
        L49:
            r3 = 211(0xd3, float:2.96E-43)
            java.lang.Boolean r2 = r2.f45682y
            r4.j0(r3, r2)
        L50:
            return
    }

    @Override // com.airbnb.epoxy.N
    public final void b(int r2, java.lang.Object r3) {
            r1 = this;
            com.airbnb.epoxy.l$a r3 = (com.airbnb.epoxy.AbstractC3235l.a) r3
            com.airbnb.epoxy.b0<com.apple.android.music.o1, com.airbnb.epoxy.l$a> r0 = r1.f45680k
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
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.o1
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            boolean r1 = super.equals(r5)
            if (r1 != 0) goto L11
            return r2
        L11:
            com.apple.android.music.o1 r5 = (com.apple.android.music.o1) r5
            com.airbnb.epoxy.b0<com.apple.android.music.o1, com.airbnb.epoxy.l$a> r1 = r4.f45680k
            if (r1 != 0) goto L19
            r1 = r0
            goto L1a
        L19:
            r1 = r2
        L1a:
            com.airbnb.epoxy.b0<com.apple.android.music.o1, com.airbnb.epoxy.l$a> r3 = r5.f45680k
            if (r3 != 0) goto L20
            r3 = r0
            goto L21
        L20:
            r3 = r2
        L21:
            if (r1 == r3) goto L24
            return r2
        L24:
            com.apple.android.music.model.BaseCollectionItemView r1 = r4.l
            if (r1 == 0) goto L31
            com.apple.android.music.model.BaseCollectionItemView r3 = r5.l
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L36
            goto L35
        L31:
            com.apple.android.music.model.BaseCollectionItemView r1 = r5.l
            if (r1 == 0) goto L36
        L35:
            return r2
        L36:
            java.lang.String r1 = r4.f45681x
            if (r1 == 0) goto L43
            java.lang.String r3 = r5.f45681x
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L48
            goto L47
        L43:
            java.lang.String r1 = r5.f45681x
            if (r1 == 0) goto L48
        L47:
            return r2
        L48:
            java.lang.Boolean r4 = r4.f45682y
            if (r4 == 0) goto L55
            java.lang.Boolean r5 = r5.f45682y
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L5a
            goto L59
        L55:
            java.lang.Boolean r4 = r5.f45682y
            if (r4 == 0) goto L5a
        L59:
            return r2
        L5a:
            return r0
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
            r3 = this;
            int r0 = super.hashCode()
            int r0 = r0 * 31
            com.airbnb.epoxy.b0<com.apple.android.music.o1, com.airbnb.epoxy.l$a> r1 = r3.f45680k
            r2 = 0
            if (r1 == 0) goto Ld
            r1 = 1
            goto Le
        Ld:
            r1 = r2
        Le:
            int r0 = r0 + r1
            r1 = 923521(0xe1781, float:1.294129E-39)
            int r0 = r0 * r1
            com.apple.android.music.model.BaseCollectionItemView r1 = r3.l
            if (r1 == 0) goto L1c
            int r1 = r1.hashCode()
            goto L1d
        L1c:
            r1 = r2
        L1d:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r1 = r3.f45681x
            if (r1 == 0) goto L29
            int r1 = r1.hashCode()
            goto L2a
        L29:
            r1 = r2
        L2a:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.Boolean r3 = r3.f45682y
            if (r3 == 0) goto L35
            int r2 = r3.hashCode()
        L35:
            int r0 = r0 + r2
            return r0
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
            r0 = this;
            r0 = 2131560288(0x7f0d0760, float:1.8745944E38)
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
            java.lang.String r1 = "SubscriptionUpsellButtonBindingModel_{contentItem="
            r0.<init>(r1)
            com.apple.android.music.model.BaseCollectionItemView r1 = r2.l
            r0.append(r1)
            java.lang.String r1 = ", upsellTitle="
            r0.append(r1)
            java.lang.String r1 = r2.f45681x
            r0.append(r1)
            java.lang.String r1 = ", isDarkArtwork="
            r0.append(r1)
            java.lang.Boolean r1 = r2.f45682y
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
