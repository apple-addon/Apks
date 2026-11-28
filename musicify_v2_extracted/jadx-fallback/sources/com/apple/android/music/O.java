package com.apple.android.music;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class O extends com.airbnb.epoxy.AbstractC3235l implements com.airbnb.epoxy.N<com.airbnb.epoxy.AbstractC3235l.a> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public java.lang.String f38127H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public java.lang.String f38128L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public boolean f38129M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public int f38130Q;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public com.apple.android.music.listennow.ListenNowEpoxyController.C3739o f38131k;
    public float l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public java.lang.Integer f38132x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public java.lang.String f38133y;

    public O() {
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
    public final void K(androidx.databinding.ViewDataBinding r4) {
            r3 = this;
            float r0 = r3.l
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            r1 = 180(0xb4, float:2.52E-43)
            boolean r0 = r4.j0(r1, r0)
            if (r0 == 0) goto La4
            r0 = 188(0xbc, float:2.63E-43)
            r1 = 0
            boolean r0 = r4.j0(r0, r1)
            if (r0 == 0) goto L9c
            r0 = 189(0xbd, float:2.65E-43)
            java.lang.Integer r2 = r3.f38132x
            boolean r0 = r4.j0(r0, r2)
            if (r0 == 0) goto L94
            r0 = 441(0x1b9, float:6.18E-43)
            java.lang.String r2 = r3.f38133y
            boolean r0 = r4.j0(r0, r2)
            if (r0 == 0) goto L8c
            r0 = 108(0x6c, float:1.51E-43)
            java.lang.String r2 = r3.f38127H
            boolean r0 = r4.j0(r0, r2)
            if (r0 == 0) goto L84
            r0 = 12
            java.lang.String r2 = r3.f38128L
            boolean r0 = r4.j0(r0, r2)
            if (r0 == 0) goto L7c
            r0 = 8
            boolean r0 = r4.j0(r0, r1)
            if (r0 == 0) goto L74
            boolean r0 = r3.f38129M
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r1 = 383(0x17f, float:5.37E-43)
            boolean r0 = r4.j0(r1, r0)
            if (r0 == 0) goto L6c
            int r3 = r3.f38130Q
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r0 = 428(0x1ac, float:6.0E-43)
            boolean r3 = r4.j0(r0, r3)
            if (r3 == 0) goto L64
            return
        L64:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "The attribute symbolImageRes was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r3.<init>(r4)
            throw r3
        L6c:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "The attribute showCloseButton was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r3.<init>(r4)
            throw r3
        L74:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "The attribute actionClickListener was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r3.<init>(r4)
            throw r3
        L7c:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "The attribute actionText was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r3.<init>(r4)
            throw r3
        L84:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "The attribute description was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r3.<init>(r4)
            throw r3
        L8c:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r3.<init>(r4)
            throw r3
        L94:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "The attribute imageTint was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r3.<init>(r4)
            throw r3
        L9c:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "The attribute imageSrc was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r3.<init>(r4)
            throw r3
        La4:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "The attribute horizontalMargin was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r3.<init>(r4)
            throw r3
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(com.airbnb.epoxy.AbstractC3245w r3, androidx.databinding.ViewDataBinding r4) {
            r2 = this;
            boolean r0 = r3 instanceof com.apple.android.music.O
            if (r0 != 0) goto L8
            r2.K(r4)
            return
        L8:
            com.apple.android.music.O r3 = (com.apple.android.music.O) r3
            float r0 = r3.l
            float r1 = r2.l
            int r0 = java.lang.Float.compare(r0, r1)
            if (r0 == 0) goto L1f
            float r0 = r2.l
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            r1 = 180(0xb4, float:2.52E-43)
            r4.j0(r1, r0)
        L1f:
            java.lang.Integer r0 = r2.f38132x
            if (r0 == 0) goto L2c
            java.lang.Integer r1 = r3.f38132x
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L37
            goto L30
        L2c:
            java.lang.Integer r0 = r3.f38132x
            if (r0 == 0) goto L37
        L30:
            r0 = 189(0xbd, float:2.65E-43)
            java.lang.Integer r1 = r2.f38132x
            r4.j0(r0, r1)
        L37:
            java.lang.String r0 = r2.f38133y
            if (r0 == 0) goto L44
            java.lang.String r1 = r3.f38133y
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L4f
            goto L48
        L44:
            java.lang.String r0 = r3.f38133y
            if (r0 == 0) goto L4f
        L48:
            r0 = 441(0x1b9, float:6.18E-43)
            java.lang.String r1 = r2.f38133y
            r4.j0(r0, r1)
        L4f:
            java.lang.String r0 = r2.f38127H
            if (r0 == 0) goto L5c
            java.lang.String r1 = r3.f38127H
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L67
            goto L60
        L5c:
            java.lang.String r0 = r3.f38127H
            if (r0 == 0) goto L67
        L60:
            r0 = 108(0x6c, float:1.51E-43)
            java.lang.String r1 = r2.f38127H
            r4.j0(r0, r1)
        L67:
            java.lang.String r0 = r2.f38128L
            if (r0 == 0) goto L74
            java.lang.String r1 = r3.f38128L
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L7f
            goto L78
        L74:
            java.lang.String r0 = r3.f38128L
            if (r0 == 0) goto L7f
        L78:
            r0 = 12
            java.lang.String r1 = r2.f38128L
            r4.j0(r0, r1)
        L7f:
            boolean r0 = r2.f38129M
            boolean r1 = r3.f38129M
            if (r0 == r1) goto L8e
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r1 = 383(0x17f, float:5.37E-43)
            r4.j0(r1, r0)
        L8e:
            int r2 = r2.f38130Q
            int r3 = r3.f38130Q
            if (r2 == r3) goto L9d
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r3 = 428(0x1ac, float:6.0E-43)
            r4.j0(r3, r2)
        L9d:
            return
    }

    @Override // com.airbnb.epoxy.N
    public final void b(int r2, java.lang.Object r3) {
            r1 = this;
            com.airbnb.epoxy.l$a r3 = (com.airbnb.epoxy.AbstractC3235l.a) r3
            com.apple.android.music.listennow.ListenNowEpoxyController$o r0 = r1.f38131k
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
            goto L89
        L5:
            boolean r1 = r5 instanceof com.apple.android.music.O
            r2 = 0
            if (r1 != 0) goto Lc
            goto L88
        Lc:
            boolean r1 = super.equals(r5)
            if (r1 != 0) goto L14
            goto L88
        L14:
            com.apple.android.music.O r5 = (com.apple.android.music.O) r5
            com.apple.android.music.listennow.ListenNowEpoxyController$o r1 = r4.f38131k
            if (r1 != 0) goto L1c
            r1 = r0
            goto L1d
        L1c:
            r1 = r2
        L1d:
            com.apple.android.music.listennow.ListenNowEpoxyController$o r3 = r5.f38131k
            if (r3 != 0) goto L23
            r3 = r0
            goto L24
        L23:
            r3 = r2
        L24:
            if (r1 == r3) goto L28
            goto L88
        L28:
            float r1 = r5.l
            float r3 = r4.l
            int r1 = java.lang.Float.compare(r1, r3)
            if (r1 == 0) goto L33
            goto L88
        L33:
            java.lang.Integer r1 = r4.f38132x
            if (r1 == 0) goto L40
            java.lang.Integer r3 = r5.f38132x
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L45
            goto L88
        L40:
            java.lang.Integer r1 = r5.f38132x
            if (r1 == 0) goto L45
            goto L88
        L45:
            java.lang.String r1 = r4.f38133y
            if (r1 == 0) goto L52
            java.lang.String r3 = r5.f38133y
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L57
            goto L88
        L52:
            java.lang.String r1 = r5.f38133y
            if (r1 == 0) goto L57
            goto L88
        L57:
            java.lang.String r1 = r4.f38127H
            if (r1 == 0) goto L64
            java.lang.String r3 = r5.f38127H
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L69
            goto L88
        L64:
            java.lang.String r1 = r5.f38127H
            if (r1 == 0) goto L69
            goto L88
        L69:
            java.lang.String r1 = r4.f38128L
            if (r1 == 0) goto L76
            java.lang.String r3 = r5.f38128L
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L7b
            goto L88
        L76:
            java.lang.String r1 = r5.f38128L
            if (r1 == 0) goto L7b
            goto L88
        L7b:
            boolean r1 = r4.f38129M
            boolean r3 = r5.f38129M
            if (r1 == r3) goto L82
            goto L88
        L82:
            int r4 = r4.f38130Q
            int r5 = r5.f38130Q
            if (r4 == r5) goto L89
        L88:
            return r2
        L89:
            return r0
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
            r4 = this;
            int r0 = super.hashCode()
            int r0 = r0 * 31
            com.apple.android.music.listennow.ListenNowEpoxyController$o r1 = r4.f38131k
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
            float r1 = r4.l
            r3 = 0
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 == 0) goto L1f
            int r1 = java.lang.Float.floatToIntBits(r1)
            goto L20
        L1f:
            r1 = r2
        L20:
            int r0 = r0 + r1
            int r0 = r0 * 961
            java.lang.Integer r1 = r4.f38132x
            if (r1 == 0) goto L2c
            int r1 = r1.hashCode()
            goto L2d
        L2c:
            r1 = r2
        L2d:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r1 = r4.f38133y
            if (r1 == 0) goto L39
            int r1 = r1.hashCode()
            goto L3a
        L39:
            r1 = r2
        L3a:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r1 = r4.f38127H
            if (r1 == 0) goto L46
            int r1 = r1.hashCode()
            goto L47
        L46:
            r1 = r2
        L47:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r1 = r4.f38128L
            if (r1 == 0) goto L52
            int r2 = r1.hashCode()
        L52:
            int r0 = r0 + r2
            int r0 = r0 * 961
            boolean r1 = r4.f38129M
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r4 = r4.f38130Q
            int r0 = r0 + r4
            return r0
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
            r0 = this;
            r0 = 2131558867(0x7f0d01d3, float:1.8743062E38)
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
            java.lang.String r1 = "ConcertsTooltipLayoutBindingModel_{horizontalMargin="
            r0.<init>(r1)
            float r1 = r2.l
            r0.append(r1)
            java.lang.String r1 = ", imageSrc=null, imageTint="
            r0.append(r1)
            java.lang.Integer r1 = r2.f38132x
            r0.append(r1)
            java.lang.String r1 = ", title="
            r0.append(r1)
            java.lang.String r1 = r2.f38133y
            r0.append(r1)
            java.lang.String r1 = ", description="
            r0.append(r1)
            java.lang.String r1 = r2.f38127H
            r0.append(r1)
            java.lang.String r1 = ", actionText="
            r0.append(r1)
            java.lang.String r1 = r2.f38128L
            r0.append(r1)
            java.lang.String r1 = ", actionClickListener=null, showCloseButton="
            r0.append(r1)
            boolean r1 = r2.f38129M
            r0.append(r1)
            java.lang.String r1 = ", symbolImageRes="
            r0.append(r1)
            int r1 = r2.f38130Q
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
