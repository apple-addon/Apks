package com.apple.android.music;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class E0 extends com.airbnb.epoxy.AbstractC3235l implements com.airbnb.epoxy.N<com.airbnb.epoxy.AbstractC3235l.a> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public java.lang.String f37958H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public boolean f37959L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public boolean f37960M;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public J4.C1443o3 f37961k;
    public J4.F0 l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public java.lang.String f37962x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f37963y;

    public E0() {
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
    public final void K(androidx.databinding.ViewDataBinding r3) {
            r2 = this;
            r0 = 441(0x1b9, float:6.18E-43)
            java.lang.String r1 = r2.f37962x
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L5f
            boolean r0 = r2.f37963y
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r1 = 260(0x104, float:3.64E-43)
            boolean r0 = r3.j0(r1, r0)
            if (r0 == 0) goto L57
            r0 = 108(0x6c, float:1.51E-43)
            java.lang.String r1 = r2.f37958H
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L4f
            boolean r0 = r2.f37959L
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r1 = 215(0xd7, float:3.01E-43)
            boolean r0 = r3.j0(r1, r0)
            if (r0 == 0) goto L47
            boolean r2 = r2.f37960M
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r0 = 214(0xd6, float:3.0E-43)
            boolean r2 = r3.j0(r0, r2)
            if (r2 == 0) goto L3f
            return
        L3f:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute isDescriptionEnabled was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L47:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute isDescriptionVisible was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L4f:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute description was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L57:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute isTitleEditable was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L5f:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(com.airbnb.epoxy.AbstractC3245w r3, androidx.databinding.ViewDataBinding r4) {
            r2 = this;
            boolean r0 = r3 instanceof com.apple.android.music.E0
            if (r0 != 0) goto L8
            r2.K(r4)
            return
        L8:
            com.apple.android.music.E0 r3 = (com.apple.android.music.E0) r3
            java.lang.String r0 = r2.f37962x
            if (r0 == 0) goto L17
            java.lang.String r1 = r3.f37962x
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L22
            goto L1b
        L17:
            java.lang.String r0 = r3.f37962x
            if (r0 == 0) goto L22
        L1b:
            r0 = 441(0x1b9, float:6.18E-43)
            java.lang.String r1 = r2.f37962x
            r4.j0(r0, r1)
        L22:
            boolean r0 = r2.f37963y
            boolean r1 = r3.f37963y
            if (r0 == r1) goto L31
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r1 = 260(0x104, float:3.64E-43)
            r4.j0(r1, r0)
        L31:
            java.lang.String r0 = r2.f37958H
            if (r0 == 0) goto L3e
            java.lang.String r1 = r3.f37958H
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L49
            goto L42
        L3e:
            java.lang.String r0 = r3.f37958H
            if (r0 == 0) goto L49
        L42:
            r0 = 108(0x6c, float:1.51E-43)
            java.lang.String r1 = r2.f37958H
            r4.j0(r0, r1)
        L49:
            boolean r0 = r2.f37959L
            boolean r1 = r3.f37959L
            if (r0 == r1) goto L58
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r1 = 215(0xd7, float:3.01E-43)
            r4.j0(r1, r0)
        L58:
            boolean r2 = r2.f37960M
            boolean r3 = r3.f37960M
            if (r2 == r3) goto L67
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r3 = 214(0xd6, float:3.0E-43)
            r4.j0(r3, r2)
        L67:
            return
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void M(com.airbnb.epoxy.AbstractC3235l.a r2) {
            r1 = this;
            super.M(r2)
            J4.F0 r0 = r1.l
            if (r0 == 0) goto La
            r0.d(r1, r2)
        La:
            return
    }

    @Override // com.airbnb.epoxy.N
    public final void b(int r2, java.lang.Object r3) {
            r1 = this;
            com.airbnb.epoxy.l$a r3 = (com.airbnb.epoxy.AbstractC3235l.a) r3
            J4.o3 r0 = r1.f37961k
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
            goto L71
        L5:
            boolean r1 = r5 instanceof com.apple.android.music.E0
            r2 = 0
            if (r1 != 0) goto Lc
            goto L70
        Lc:
            boolean r1 = super.equals(r5)
            if (r1 != 0) goto L14
            goto L70
        L14:
            com.apple.android.music.E0 r5 = (com.apple.android.music.E0) r5
            J4.o3 r1 = r4.f37961k
            if (r1 != 0) goto L1c
            r1 = r0
            goto L1d
        L1c:
            r1 = r2
        L1d:
            J4.o3 r3 = r5.f37961k
            if (r3 != 0) goto L23
            r3 = r0
            goto L24
        L23:
            r3 = r2
        L24:
            if (r1 == r3) goto L27
            goto L70
        L27:
            J4.F0 r1 = r4.l
            if (r1 != 0) goto L2d
            r1 = r0
            goto L2e
        L2d:
            r1 = r2
        L2e:
            J4.F0 r3 = r5.l
            if (r3 != 0) goto L34
            r3 = r0
            goto L35
        L34:
            r3 = r2
        L35:
            if (r1 == r3) goto L38
            goto L70
        L38:
            java.lang.String r1 = r4.f37962x
            if (r1 == 0) goto L45
            java.lang.String r3 = r5.f37962x
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L4a
            goto L70
        L45:
            java.lang.String r1 = r5.f37962x
            if (r1 == 0) goto L4a
            goto L70
        L4a:
            boolean r1 = r4.f37963y
            boolean r3 = r5.f37963y
            if (r1 == r3) goto L51
            goto L70
        L51:
            java.lang.String r1 = r4.f37958H
            if (r1 == 0) goto L5e
            java.lang.String r3 = r5.f37958H
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L63
            goto L70
        L5e:
            java.lang.String r1 = r5.f37958H
            if (r1 == 0) goto L63
            goto L70
        L63:
            boolean r1 = r4.f37959L
            boolean r3 = r5.f37959L
            if (r1 == r3) goto L6a
            goto L70
        L6a:
            boolean r4 = r4.f37960M
            boolean r5 = r5.f37960M
            if (r4 == r5) goto L71
        L70:
            return r2
        L71:
            return r0
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
            r4 = this;
            int r0 = super.hashCode()
            int r0 = r0 * 31
            J4.o3 r1 = r4.f37961k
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
            J4.F0 r1 = r4.l
            if (r1 == 0) goto L17
            goto L18
        L17:
            r2 = r3
        L18:
            int r0 = r0 + r2
            int r0 = r0 * 29791
            java.lang.String r1 = r4.f37962x
            if (r1 == 0) goto L24
            int r1 = r1.hashCode()
            goto L25
        L24:
            r1 = r3
        L25:
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r1 = r4.f37963y
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r1 = r4.f37958H
            if (r1 == 0) goto L35
            int r3 = r1.hashCode()
        L35:
            int r0 = r0 + r3
            int r0 = r0 * 31
            boolean r1 = r4.f37959L
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r4 = r4.f37960M
            int r0 = r0 + r4
            return r0
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
            r0 = this;
            r0 = 2131559549(0x7f0d047d, float:1.8744445E38)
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
            java.lang.String r1 = "NewPlaylistHeaderBindingModel_{title="
            r0.<init>(r1)
            java.lang.String r1 = r2.f37962x
            r0.append(r1)
            java.lang.String r1 = ", isTitleEditable="
            r0.append(r1)
            boolean r1 = r2.f37963y
            r0.append(r1)
            java.lang.String r1 = ", description="
            r0.append(r1)
            java.lang.String r1 = r2.f37958H
            r0.append(r1)
            java.lang.String r1 = ", isDescriptionVisible="
            r0.append(r1)
            boolean r1 = r2.f37959L
            r0.append(r1)
            java.lang.String r1 = ", isDescriptionEnabled="
            r0.append(r1)
            boolean r1 = r2.f37960M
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
