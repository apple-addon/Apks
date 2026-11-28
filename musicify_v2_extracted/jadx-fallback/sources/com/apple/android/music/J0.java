package com.apple.android.music;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class J0 extends com.airbnb.epoxy.AbstractC3235l implements com.airbnb.epoxy.N<com.airbnb.epoxy.AbstractC3235l.a> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f38026k;
    public java.lang.String l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public java.lang.String f38027x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f38028y;

    public J0() {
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
            float r0 = r2.f38026k
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            r1 = 180(0xb4, float:2.52E-43)
            boolean r0 = r3.j0(r1, r0)
            if (r0 == 0) goto L49
            r0 = 441(0x1b9, float:6.18E-43)
            java.lang.String r1 = r2.l
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L41
            r0 = 291(0x123, float:4.08E-43)
            java.lang.String r1 = r2.f38027x
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L39
            int r2 = r2.f38028y
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0 = 197(0xc5, float:2.76E-43)
            boolean r2 = r3.j0(r0, r2)
            if (r2 == 0) goto L31
            return
        L31:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute indicatorColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L39:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute message was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L41:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L49:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute horizontalMargin was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(com.airbnb.epoxy.AbstractC3245w r3, androidx.databinding.ViewDataBinding r4) {
            r2 = this;
            boolean r0 = r3 instanceof com.apple.android.music.J0
            if (r0 != 0) goto L8
            r2.K(r4)
            return
        L8:
            com.apple.android.music.J0 r3 = (com.apple.android.music.J0) r3
            float r0 = r3.f38026k
            float r1 = r2.f38026k
            int r0 = java.lang.Float.compare(r0, r1)
            if (r0 == 0) goto L1f
            float r0 = r2.f38026k
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            r1 = 180(0xb4, float:2.52E-43)
            r4.j0(r1, r0)
        L1f:
            java.lang.String r0 = r2.l
            if (r0 == 0) goto L2c
            java.lang.String r1 = r3.l
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L37
            goto L30
        L2c:
            java.lang.String r0 = r3.l
            if (r0 == 0) goto L37
        L30:
            r0 = 441(0x1b9, float:6.18E-43)
            java.lang.String r1 = r2.l
            r4.j0(r0, r1)
        L37:
            java.lang.String r0 = r2.f38027x
            if (r0 == 0) goto L44
            java.lang.String r1 = r3.f38027x
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L4f
            goto L48
        L44:
            java.lang.String r0 = r3.f38027x
            if (r0 == 0) goto L4f
        L48:
            r0 = 291(0x123, float:4.08E-43)
            java.lang.String r1 = r2.f38027x
            r4.j0(r0, r1)
        L4f:
            int r2 = r2.f38028y
            int r3 = r3.f38028y
            if (r2 == r3) goto L5e
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r3 = 197(0xc5, float:2.76E-43)
            r4.j0(r3, r2)
        L5e:
            return
    }

    @Override // com.airbnb.epoxy.N
    public final void b(int r1, java.lang.Object r2) {
            r0 = this;
            com.airbnb.epoxy.l$a r2 = (com.airbnb.epoxy.AbstractC3235l.a) r2
            java.lang.String r2 = "The model was changed during the bind call."
            r0.B(r1, r2)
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
    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r3 != r2) goto L3
            goto L4b
        L3:
            boolean r0 = r3 instanceof com.apple.android.music.J0
            if (r0 != 0) goto L8
            goto L49
        L8:
            boolean r0 = super.equals(r3)
            if (r0 != 0) goto Lf
            goto L49
        Lf:
            com.apple.android.music.J0 r3 = (com.apple.android.music.J0) r3
            r3.getClass()
            float r0 = r3.f38026k
            float r1 = r2.f38026k
            int r0 = java.lang.Float.compare(r0, r1)
            if (r0 == 0) goto L1f
            goto L49
        L1f:
            java.lang.String r0 = r2.l
            if (r0 == 0) goto L2c
            java.lang.String r1 = r3.l
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L31
            goto L49
        L2c:
            java.lang.String r0 = r3.l
            if (r0 == 0) goto L31
            goto L49
        L31:
            java.lang.String r0 = r2.f38027x
            if (r0 == 0) goto L3e
            java.lang.String r1 = r3.f38027x
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L43
            goto L49
        L3e:
            java.lang.String r0 = r3.f38027x
            if (r0 == 0) goto L43
            goto L49
        L43:
            int r2 = r2.f38028y
            int r3 = r3.f38028y
            if (r2 == r3) goto L4b
        L49:
            r2 = 0
            return r2
        L4b:
            r2 = 1
            return r2
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
            r4 = this;
            int r0 = super.hashCode()
            r1 = 28629151(0x1b4d89f, float:6.6432393E-38)
            int r0 = r0 * r1
            float r1 = r4.f38026k
            r2 = 0
            int r2 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            r3 = 0
            if (r2 == 0) goto L15
            int r1 = java.lang.Float.floatToIntBits(r1)
            goto L16
        L15:
            r1 = r3
        L16:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r1 = r4.l
            if (r1 == 0) goto L22
            int r1 = r1.hashCode()
            goto L23
        L22:
            r1 = r3
        L23:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r1 = r4.f38027x
            if (r1 == 0) goto L2e
            int r3 = r1.hashCode()
        L2e:
            int r0 = r0 + r3
            int r0 = r0 * 31
            int r4 = r4.f38028y
            int r0 = r0 + r4
            return r0
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
            r0 = this;
            r0 = 2131559577(0x7f0d0499, float:1.8744502E38)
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
            java.lang.String r1 = "OfflineBannerBindingModel_{horizontalMargin="
            r0.<init>(r1)
            float r1 = r2.f38026k
            r0.append(r1)
            java.lang.String r1 = ", title="
            r0.append(r1)
            java.lang.String r1 = r2.l
            r0.append(r1)
            java.lang.String r1 = ", message="
            r0.append(r1)
            java.lang.String r1 = r2.f38027x
            r0.append(r1)
            java.lang.String r1 = ", indicatorColor="
            r0.append(r1)
            int r1 = r2.f38028y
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
