package com.apple.android.music;

/* JADX INFO: renamed from: com.apple.android.music.k1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3614k1 extends com.airbnb.epoxy.AbstractC3235l implements com.airbnb.epoxy.N<com.airbnb.epoxy.AbstractC3235l.a> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public java.lang.Boolean f43602H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public boolean f43603L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public java.lang.Float f43604M;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public com.airbnb.epoxy.b0<com.apple.android.music.C3614k1, com.airbnb.epoxy.AbstractC3235l.a> f43605k;
    public C3.C0993k l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public java.lang.String f43606x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public java.lang.String f43607y;

    public C3614k1() {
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
            r0 = 116(0x74, float:1.63E-43)
            java.lang.String r1 = r2.f43606x
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L57
            r0 = 115(0x73, float:1.61E-43)
            java.lang.String r1 = r2.f43607y
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L4f
            r0 = 253(0xfd, float:3.55E-43)
            java.lang.Boolean r1 = r2.f43602H
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L47
            boolean r0 = r2.f43603L
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r1 = 403(0x193, float:5.65E-43)
            boolean r0 = r3.j0(r1, r0)
            if (r0 == 0) goto L3f
            r0 = 183(0xb7, float:2.56E-43)
            java.lang.Float r2 = r2.f43604M
            boolean r2 = r3.j0(r0, r2)
            if (r2 == 0) goto L37
            return
        L37:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute horizontalPaddingOverride was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L3f:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute skipTopPadding was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L47:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute isSelected was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L4f:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute displayTextSubTitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L57:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute displayTextTitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(com.airbnb.epoxy.AbstractC3245w r3, androidx.databinding.ViewDataBinding r4) {
            r2 = this;
            boolean r0 = r3 instanceof com.apple.android.music.C3614k1
            if (r0 != 0) goto L8
            r2.K(r4)
            return
        L8:
            com.apple.android.music.k1 r3 = (com.apple.android.music.C3614k1) r3
            java.lang.String r0 = r2.f43606x
            if (r0 == 0) goto L17
            java.lang.String r1 = r3.f43606x
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L22
            goto L1b
        L17:
            java.lang.String r0 = r3.f43606x
            if (r0 == 0) goto L22
        L1b:
            r0 = 116(0x74, float:1.63E-43)
            java.lang.String r1 = r2.f43606x
            r4.j0(r0, r1)
        L22:
            java.lang.String r0 = r2.f43607y
            if (r0 == 0) goto L2f
            java.lang.String r1 = r3.f43607y
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L3a
            goto L33
        L2f:
            java.lang.String r0 = r3.f43607y
            if (r0 == 0) goto L3a
        L33:
            r0 = 115(0x73, float:1.61E-43)
            java.lang.String r1 = r2.f43607y
            r4.j0(r0, r1)
        L3a:
            java.lang.Boolean r0 = r2.f43602H
            if (r0 == 0) goto L47
            java.lang.Boolean r1 = r3.f43602H
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L52
            goto L4b
        L47:
            java.lang.Boolean r0 = r3.f43602H
            if (r0 == 0) goto L52
        L4b:
            r0 = 253(0xfd, float:3.55E-43)
            java.lang.Boolean r1 = r2.f43602H
            r4.j0(r0, r1)
        L52:
            boolean r0 = r2.f43603L
            boolean r1 = r3.f43603L
            if (r0 == r1) goto L61
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r1 = 403(0x193, float:5.65E-43)
            r4.j0(r1, r0)
        L61:
            java.lang.Float r0 = r2.f43604M
            java.lang.Float r3 = r3.f43604M
            if (r0 == 0) goto L6e
            boolean r3 = r0.equals(r3)
            if (r3 != 0) goto L77
            goto L70
        L6e:
            if (r3 == 0) goto L77
        L70:
            r3 = 183(0xb7, float:2.56E-43)
            java.lang.Float r2 = r2.f43604M
            r4.j0(r3, r2)
        L77:
            return
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void M(com.airbnb.epoxy.AbstractC3235l.a r2) {
            r1 = this;
            super.M(r2)
            C3.k r0 = r1.l
            if (r0 == 0) goto La
            com.apple.android.music.collection.mediaapi.fragment.ManageCollabEpoxyController.k(r1, r2)
        La:
            return
    }

    @Override // com.airbnb.epoxy.N
    public final void b(int r2, java.lang.Object r3) {
            r1 = this;
            com.airbnb.epoxy.l$a r3 = (com.airbnb.epoxy.AbstractC3235l.a) r3
            com.airbnb.epoxy.b0<com.apple.android.music.k1, com.airbnb.epoxy.l$a> r0 = r1.f43605k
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
            goto L88
        L5:
            boolean r1 = r5 instanceof com.apple.android.music.C3614k1
            r2 = 0
            if (r1 != 0) goto Lc
            goto L87
        Lc:
            boolean r1 = super.equals(r5)
            if (r1 != 0) goto L14
            goto L87
        L14:
            com.apple.android.music.k1 r5 = (com.apple.android.music.C3614k1) r5
            com.airbnb.epoxy.b0<com.apple.android.music.k1, com.airbnb.epoxy.l$a> r1 = r4.f43605k
            if (r1 != 0) goto L1c
            r1 = r0
            goto L1d
        L1c:
            r1 = r2
        L1d:
            com.airbnb.epoxy.b0<com.apple.android.music.k1, com.airbnb.epoxy.l$a> r3 = r5.f43605k
            if (r3 != 0) goto L23
            r3 = r0
            goto L24
        L23:
            r3 = r2
        L24:
            if (r1 == r3) goto L28
            goto L87
        L28:
            C3.k r1 = r4.l
            if (r1 != 0) goto L2e
            r1 = r0
            goto L2f
        L2e:
            r1 = r2
        L2f:
            C3.k r3 = r5.l
            if (r3 != 0) goto L35
            r3 = r0
            goto L36
        L35:
            r3 = r2
        L36:
            if (r1 == r3) goto L39
            goto L87
        L39:
            java.lang.String r1 = r4.f43606x
            if (r1 == 0) goto L46
            java.lang.String r3 = r5.f43606x
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L4b
            goto L87
        L46:
            java.lang.String r1 = r5.f43606x
            if (r1 == 0) goto L4b
            goto L87
        L4b:
            java.lang.String r1 = r4.f43607y
            if (r1 == 0) goto L58
            java.lang.String r3 = r5.f43607y
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L5d
            goto L87
        L58:
            java.lang.String r1 = r5.f43607y
            if (r1 == 0) goto L5d
            goto L87
        L5d:
            java.lang.Boolean r1 = r4.f43602H
            if (r1 == 0) goto L6a
            java.lang.Boolean r3 = r5.f43602H
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L6f
            goto L87
        L6a:
            java.lang.Boolean r1 = r5.f43602H
            if (r1 == 0) goto L6f
            goto L87
        L6f:
            boolean r1 = r4.f43603L
            boolean r3 = r5.f43603L
            if (r1 == r3) goto L76
            goto L87
        L76:
            java.lang.Float r4 = r4.f43604M
            if (r4 == 0) goto L83
            java.lang.Float r5 = r5.f43604M
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L88
            goto L87
        L83:
            java.lang.Float r4 = r5.f43604M
            if (r4 == 0) goto L88
        L87:
            return r2
        L88:
            return r0
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
            r4 = this;
            int r0 = super.hashCode()
            int r0 = r0 * 31
            com.airbnb.epoxy.b0<com.apple.android.music.k1, com.airbnb.epoxy.l$a> r1 = r4.f43605k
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
            C3.k r1 = r4.l
            if (r1 == 0) goto L17
            goto L18
        L17:
            r2 = r3
        L18:
            int r0 = r0 + r2
            int r0 = r0 * 29791
            java.lang.String r1 = r4.f43606x
            if (r1 == 0) goto L24
            int r1 = r1.hashCode()
            goto L25
        L24:
            r1 = r3
        L25:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r1 = r4.f43607y
            if (r1 == 0) goto L31
            int r1 = r1.hashCode()
            goto L32
        L31:
            r1 = r3
        L32:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.Boolean r1 = r4.f43602H
            if (r1 == 0) goto L3e
            int r1 = r1.hashCode()
            goto L3f
        L3e:
            r1 = r3
        L3f:
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r1 = r4.f43603L
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.Float r4 = r4.f43604M
            if (r4 == 0) goto L4f
            int r3 = r4.hashCode()
        L4f:
            int r0 = r0 + r3
            return r0
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
            r0 = this;
            r0 = 2131560270(0x7f0d074e, float:1.8745908E38)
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
            java.lang.String r1 = "SmallSwitchBindingModel_{displayTextTitle="
            r0.<init>(r1)
            java.lang.String r1 = r2.f43606x
            r0.append(r1)
            java.lang.String r1 = ", displayTextSubTitle="
            r0.append(r1)
            java.lang.String r1 = r2.f43607y
            r0.append(r1)
            java.lang.String r1 = ", isSelected="
            r0.append(r1)
            java.lang.Boolean r1 = r2.f43602H
            r0.append(r1)
            java.lang.String r1 = ", skipTopPadding="
            r0.append(r1)
            boolean r1 = r2.f43603L
            r0.append(r1)
            java.lang.String r1 = ", horizontalPaddingOverride="
            r0.append(r1)
            java.lang.Float r1 = r2.f43604M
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
