package com.apple.android.music;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class H0 extends com.airbnb.epoxy.AbstractC3235l implements com.airbnb.epoxy.N<com.airbnb.epoxy.AbstractC3235l.a> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public com.apple.android.music.commerce.billing.viewmodel.OffersEpoxyController$buildModels$1$1$1 f38009k;
    public boolean l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public android.text.SpannableString f38010x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public java.lang.String f38011y;

    public H0() {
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
            boolean r0 = r2.l
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r1 = 127(0x7f, float:1.78E-43)
            boolean r0 = r3.j0(r1, r0)
            if (r0 == 0) goto L33
            r0 = 441(0x1b9, float:6.18E-43)
            android.text.SpannableString r1 = r2.f38010x
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L2b
            r0 = 108(0x6c, float:1.51E-43)
            java.lang.String r2 = r2.f38011y
            boolean r2 = r3.j0(r0, r2)
            if (r2 == 0) goto L23
            return
        L23:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute description was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L2b:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L33:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute enabled was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(com.airbnb.epoxy.AbstractC3245w r3, androidx.databinding.ViewDataBinding r4) {
            r2 = this;
            boolean r0 = r3 instanceof com.apple.android.music.H0
            if (r0 != 0) goto L8
            r2.K(r4)
            return
        L8:
            com.apple.android.music.H0 r3 = (com.apple.android.music.H0) r3
            boolean r0 = r2.l
            boolean r1 = r3.l
            if (r0 == r1) goto L19
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r1 = 127(0x7f, float:1.78E-43)
            r4.j0(r1, r0)
        L19:
            android.text.SpannableString r0 = r2.f38010x
            if (r0 == 0) goto L26
            android.text.SpannableString r1 = r3.f38010x
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L31
            goto L2a
        L26:
            android.text.SpannableString r0 = r3.f38010x
            if (r0 == 0) goto L31
        L2a:
            r0 = 441(0x1b9, float:6.18E-43)
            android.text.SpannableString r1 = r2.f38010x
            r4.j0(r0, r1)
        L31:
            java.lang.String r0 = r2.f38011y
            java.lang.String r3 = r3.f38011y
            if (r0 == 0) goto L3e
            boolean r3 = r0.equals(r3)
            if (r3 != 0) goto L47
            goto L40
        L3e:
            if (r3 == 0) goto L47
        L40:
            r3 = 108(0x6c, float:1.51E-43)
            java.lang.String r2 = r2.f38011y
            r4.j0(r3, r2)
        L47:
            return
    }

    @Override // com.airbnb.epoxy.N
    public final void b(int r2, java.lang.Object r3) {
            r1 = this;
            com.airbnb.epoxy.l$a r3 = (com.airbnb.epoxy.AbstractC3235l.a) r3
            com.apple.android.music.commerce.billing.viewmodel.OffersEpoxyController$buildModels$1$1$1 r0 = r1.f38009k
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
            goto L4f
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.H0
            r2 = 0
            if (r1 != 0) goto La
            goto L4e
        La:
            boolean r1 = super.equals(r5)
            if (r1 != 0) goto L11
            goto L4e
        L11:
            com.apple.android.music.H0 r5 = (com.apple.android.music.H0) r5
            com.apple.android.music.commerce.billing.viewmodel.OffersEpoxyController$buildModels$1$1$1 r1 = r4.f38009k
            if (r1 != 0) goto L19
            r1 = r0
            goto L1a
        L19:
            r1 = r2
        L1a:
            com.apple.android.music.commerce.billing.viewmodel.OffersEpoxyController$buildModels$1$1$1 r3 = r5.f38009k
            if (r3 != 0) goto L20
            r3 = r0
            goto L21
        L20:
            r3 = r2
        L21:
            if (r1 == r3) goto L24
            goto L4e
        L24:
            boolean r1 = r4.l
            boolean r3 = r5.l
            if (r1 == r3) goto L2b
            goto L4e
        L2b:
            android.text.SpannableString r1 = r4.f38010x
            if (r1 == 0) goto L38
            android.text.SpannableString r3 = r5.f38010x
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L3d
            goto L4e
        L38:
            android.text.SpannableString r1 = r5.f38010x
            if (r1 == 0) goto L3d
            goto L4e
        L3d:
            java.lang.String r4 = r4.f38011y
            if (r4 == 0) goto L4a
            java.lang.String r5 = r5.f38011y
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L4f
            goto L4e
        L4a:
            java.lang.String r4 = r5.f38011y
            if (r4 == 0) goto L4f
        L4e:
            return r2
        L4f:
            return r0
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
            r3 = this;
            int r0 = super.hashCode()
            int r0 = r0 * 31
            com.apple.android.music.commerce.billing.viewmodel.OffersEpoxyController$buildModels$1$1$1 r1 = r3.f38009k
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
            boolean r1 = r3.l
            int r0 = r0 + r1
            int r0 = r0 * 31
            android.text.SpannableString r1 = r3.f38010x
            if (r1 == 0) goto L21
            int r1 = r1.hashCode()
            goto L22
        L21:
            r1 = r2
        L22:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r3 = r3.f38011y
            if (r3 == 0) goto L2d
            int r2 = r3.hashCode()
        L2d:
            int r0 = r0 + r2
            return r0
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
            r0 = this;
            r0 = 2131559573(0x7f0d0495, float:1.8744494E38)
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
            java.lang.String r1 = "OfferItemBindingModel_{enabled="
            r0.<init>(r1)
            boolean r1 = r2.l
            r0.append(r1)
            java.lang.String r1 = ", title="
            r0.append(r1)
            android.text.SpannableString r1 = r2.f38010x
            r0.append(r1)
            java.lang.String r1 = ", description="
            r0.append(r1)
            java.lang.String r1 = r2.f38011y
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
