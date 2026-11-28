package com.apple.android.music;

/* JADX INFO: renamed from: com.apple.android.music.p0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3844p0 extends com.airbnb.epoxy.AbstractC3235l implements com.airbnb.epoxy.N<com.airbnb.epoxy.AbstractC3235l.a> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Fd.b f45699k;
    public com.apple.android.music.model.CollectionItemView l;

    public C3844p0() {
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
            com.apple.android.music.model.CollectionItemView r2 = r2.l
            boolean r2 = r3.j0(r0, r2)
            if (r2 == 0) goto L41
            r2 = 95
            r0 = 0
            boolean r2 = r3.j0(r2, r0)
            if (r2 == 0) goto L39
            r2 = 0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r1 = 336(0x150, float:4.71E-43)
            boolean r2 = r3.j0(r1, r2)
            if (r2 == 0) goto L31
            r2 = 266(0x10a, float:3.73E-43)
            boolean r2 = r3.j0(r2, r0)
            if (r2 == 0) goto L29
            return
        L29:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute label was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L31:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute position was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L39:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute controller was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L41:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute contentItem was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(com.airbnb.epoxy.AbstractC3245w r4, androidx.databinding.ViewDataBinding r5) {
            r3 = this;
            boolean r0 = r4 instanceof com.apple.android.music.C3844p0
            if (r0 != 0) goto L8
            r3.K(r5)
            return
        L8:
            com.apple.android.music.p0 r4 = (com.apple.android.music.C3844p0) r4
            com.apple.android.music.model.CollectionItemView r3 = r3.l
            r0 = 0
            r1 = 1
            if (r3 != 0) goto L12
            r2 = r1
            goto L13
        L12:
            r2 = r0
        L13:
            com.apple.android.music.model.CollectionItemView r4 = r4.l
            if (r4 != 0) goto L18
            r0 = r1
        L18:
            if (r2 == r0) goto L1f
            r4 = 92
            r5.j0(r4, r3)
        L1f:
            return
    }

    @Override // com.airbnb.epoxy.N
    public final void b(int r2, java.lang.Object r3) {
            r1 = this;
            com.airbnb.epoxy.l$a r3 = (com.airbnb.epoxy.AbstractC3235l.a) r3
            Fd.b r0 = r1.f45699k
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
            goto L35
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.C3844p0
            r2 = 0
            if (r1 != 0) goto La
            goto L34
        La:
            boolean r1 = super.equals(r5)
            if (r1 != 0) goto L11
            goto L34
        L11:
            com.apple.android.music.p0 r5 = (com.apple.android.music.C3844p0) r5
            Fd.b r1 = r4.f45699k
            if (r1 != 0) goto L19
            r1 = r0
            goto L1a
        L19:
            r1 = r2
        L1a:
            Fd.b r3 = r5.f45699k
            if (r3 != 0) goto L20
            r3 = r0
            goto L21
        L20:
            r3 = r2
        L21:
            if (r1 == r3) goto L24
            goto L34
        L24:
            com.apple.android.music.model.CollectionItemView r4 = r4.l
            if (r4 != 0) goto L2a
            r4 = r0
            goto L2b
        L2a:
            r4 = r2
        L2b:
            com.apple.android.music.model.CollectionItemView r5 = r5.l
            if (r5 != 0) goto L31
            r5 = r0
            goto L32
        L31:
            r5 = r2
        L32:
            if (r4 == r5) goto L35
        L34:
            return r2
        L35:
            return r0
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
            r4 = this;
            int r0 = super.hashCode()
            int r0 = r0 * 31
            Fd.b r1 = r4.f45699k
            r2 = 0
            r3 = 1
            if (r1 == 0) goto Le
            r1 = r3
            goto Lf
        Le:
            r1 = r2
        Lf:
            int r0 = r0 + r1
            r1 = 923521(0xe1781, float:1.294129E-39)
            int r0 = r0 * r1
            com.apple.android.music.model.CollectionItemView r4 = r4.l
            if (r4 == 0) goto L19
            r2 = r3
        L19:
            int r0 = r0 + r2
            int r0 = r0 * 29791
            return r0
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
            r0 = this;
            r0 = 2131559408(0x7f0d03f0, float:1.874416E38)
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
            java.lang.String r1 = "LayoutUpsellBindingModel_{contentItem="
            r0.<init>(r1)
            com.apple.android.music.model.CollectionItemView r1 = r2.l
            r0.append(r1)
            java.lang.String r1 = ", controller=null, position=0, label=null}"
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
