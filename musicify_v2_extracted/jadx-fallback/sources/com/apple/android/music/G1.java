package com.apple.android.music;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class G1 extends com.airbnb.epoxy.AbstractC3235l implements com.airbnb.epoxy.N<com.airbnb.epoxy.AbstractC3235l.a> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public boolean f38001H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public int f38002L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public java.lang.String f38003M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public java.lang.String f38004Q;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public X8.G f38005k;
    public I3.B l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public java.lang.String f38006x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public java.lang.String f38007y;

    public G1() {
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
            I3.B r0 = r1.l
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
    public final void K(androidx.databinding.ViewDataBinding r4) {
            r3 = this;
            r0 = 370(0x172, float:5.18E-43)
            r1 = 0
            boolean r0 = r4.j0(r0, r1)
            if (r0 == 0) goto L9e
            r0 = 441(0x1b9, float:6.18E-43)
            java.lang.String r2 = r3.f38006x
            boolean r0 = r4.j0(r0, r2)
            if (r0 == 0) goto L96
            r0 = 424(0x1a8, float:5.94E-43)
            java.lang.String r2 = r3.f38007y
            boolean r0 = r4.j0(r0, r2)
            if (r0 == 0) goto L8e
            r0 = 391(0x187, float:5.48E-43)
            boolean r0 = r4.j0(r0, r1)
            if (r0 == 0) goto L86
            boolean r0 = r3.f38001H
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r2 = 223(0xdf, float:3.12E-43)
            boolean r0 = r4.j0(r2, r0)
            if (r0 == 0) goto L7e
            int r0 = r3.f38002L
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2 = 336(0x150, float:4.71E-43)
            boolean r0 = r4.j0(r2, r0)
            if (r0 == 0) goto L76
            r0 = 138(0x8a, float:1.93E-43)
            boolean r0 = r4.j0(r0, r1)
            if (r0 == 0) goto L6e
            r0 = 190(0xbe, float:2.66E-43)
            java.lang.String r1 = r3.f38003M
            boolean r0 = r4.j0(r0, r1)
            if (r0 == 0) goto L66
            r0 = 26
            java.lang.String r3 = r3.f38004Q
            boolean r3 = r4.j0(r0, r3)
            if (r3 == 0) goto L5e
            return
        L5e:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "The attribute artworkBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r3.<init>(r4)
            throw r3
        L66:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "The attribute imageUrl was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r3.<init>(r4)
            throw r3
        L6e:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "The attribute explicitDescription was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r3.<init>(r4)
            throw r3
        L76:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "The attribute position was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r3.<init>(r4)
            throw r3
        L7e:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "The attribute isExplicit was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r3.<init>(r4)
            throw r3
        L86:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "The attribute showProviderName was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r3.<init>(r4)
            throw r3
        L8e:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "The attribute subtitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r3.<init>(r4)
            throw r3
        L96:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r3.<init>(r4)
            throw r3
        L9e:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "The attribute secondarySubTitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r3.<init>(r4)
            throw r3
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(com.airbnb.epoxy.AbstractC3245w r3, androidx.databinding.ViewDataBinding r4) {
            r2 = this;
            boolean r0 = r3 instanceof com.apple.android.music.G1
            if (r0 != 0) goto L8
            r2.K(r4)
            return
        L8:
            com.apple.android.music.G1 r3 = (com.apple.android.music.G1) r3
            java.lang.String r0 = r2.f38006x
            if (r0 == 0) goto L17
            java.lang.String r1 = r3.f38006x
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L22
            goto L1b
        L17:
            java.lang.String r0 = r3.f38006x
            if (r0 == 0) goto L22
        L1b:
            r0 = 441(0x1b9, float:6.18E-43)
            java.lang.String r1 = r2.f38006x
            r4.j0(r0, r1)
        L22:
            java.lang.String r0 = r2.f38007y
            if (r0 == 0) goto L2f
            java.lang.String r1 = r3.f38007y
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L3a
            goto L33
        L2f:
            java.lang.String r0 = r3.f38007y
            if (r0 == 0) goto L3a
        L33:
            r0 = 424(0x1a8, float:5.94E-43)
            java.lang.String r1 = r2.f38007y
            r4.j0(r0, r1)
        L3a:
            boolean r0 = r2.f38001H
            boolean r1 = r3.f38001H
            if (r0 == r1) goto L49
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r1 = 223(0xdf, float:3.12E-43)
            r4.j0(r1, r0)
        L49:
            int r0 = r2.f38002L
            int r1 = r3.f38002L
            if (r0 == r1) goto L58
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1 = 336(0x150, float:4.71E-43)
            r4.j0(r1, r0)
        L58:
            java.lang.String r0 = r2.f38003M
            if (r0 == 0) goto L65
            java.lang.String r1 = r3.f38003M
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L70
            goto L69
        L65:
            java.lang.String r0 = r3.f38003M
            if (r0 == 0) goto L70
        L69:
            r0 = 190(0xbe, float:2.66E-43)
            java.lang.String r1 = r2.f38003M
            r4.j0(r0, r1)
        L70:
            java.lang.String r0 = r2.f38004Q
            java.lang.String r3 = r3.f38004Q
            if (r0 == 0) goto L7d
            boolean r3 = r0.equals(r3)
            if (r3 != 0) goto L86
            goto L7f
        L7d:
            if (r3 == 0) goto L86
        L7f:
            r3 = 26
            java.lang.String r2 = r2.f38004Q
            r4.j0(r3, r2)
        L86:
            return
    }

    @Override // com.airbnb.epoxy.N
    public final void b(int r2, java.lang.Object r3) {
            r1 = this;
            com.airbnb.epoxy.l$a r3 = (com.airbnb.epoxy.AbstractC3235l.a) r3
            X8.G r0 = r1.f38005k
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
            goto L8f
        L5:
            boolean r1 = r5 instanceof com.apple.android.music.G1
            r2 = 0
            if (r1 != 0) goto Lc
            goto L8e
        Lc:
            boolean r1 = super.equals(r5)
            if (r1 != 0) goto L14
            goto L8e
        L14:
            com.apple.android.music.G1 r5 = (com.apple.android.music.G1) r5
            X8.G r1 = r4.f38005k
            if (r1 != 0) goto L1c
            r1 = r0
            goto L1d
        L1c:
            r1 = r2
        L1d:
            X8.G r3 = r5.f38005k
            if (r3 != 0) goto L23
            r3 = r0
            goto L24
        L23:
            r3 = r2
        L24:
            if (r1 == r3) goto L28
            goto L8e
        L28:
            I3.B r1 = r4.l
            if (r1 != 0) goto L2e
            r1 = r0
            goto L2f
        L2e:
            r1 = r2
        L2f:
            I3.B r3 = r5.l
            if (r3 != 0) goto L35
            r3 = r0
            goto L36
        L35:
            r3 = r2
        L36:
            if (r1 == r3) goto L39
            goto L8e
        L39:
            java.lang.String r1 = r4.f38006x
            if (r1 == 0) goto L46
            java.lang.String r3 = r5.f38006x
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L4b
            goto L8e
        L46:
            java.lang.String r1 = r5.f38006x
            if (r1 == 0) goto L4b
            goto L8e
        L4b:
            java.lang.String r1 = r4.f38007y
            if (r1 == 0) goto L58
            java.lang.String r3 = r5.f38007y
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L5d
            goto L8e
        L58:
            java.lang.String r1 = r5.f38007y
            if (r1 == 0) goto L5d
            goto L8e
        L5d:
            boolean r1 = r4.f38001H
            boolean r3 = r5.f38001H
            if (r1 == r3) goto L64
            goto L8e
        L64:
            int r1 = r4.f38002L
            int r3 = r5.f38002L
            if (r1 == r3) goto L6b
            goto L8e
        L6b:
            java.lang.String r1 = r4.f38003M
            if (r1 == 0) goto L78
            java.lang.String r3 = r5.f38003M
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L7d
            goto L8e
        L78:
            java.lang.String r1 = r5.f38003M
            if (r1 == 0) goto L7d
            goto L8e
        L7d:
            java.lang.String r4 = r4.f38004Q
            if (r4 == 0) goto L8a
            java.lang.String r5 = r5.f38004Q
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L8f
            goto L8e
        L8a:
            java.lang.String r4 = r5.f38004Q
            if (r4 == 0) goto L8f
        L8e:
            return r2
        L8f:
            return r0
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
            r4 = this;
            int r0 = super.hashCode()
            int r0 = r0 * 31
            X8.G r1 = r4.f38005k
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
            I3.B r1 = r4.l
            if (r1 == 0) goto L17
            goto L18
        L17:
            r2 = r3
        L18:
            int r0 = r0 + r2
            int r0 = r0 * 29791
            java.lang.String r1 = r4.f38006x
            if (r1 == 0) goto L24
            int r1 = r1.hashCode()
            goto L25
        L24:
            r1 = r3
        L25:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r1 = r4.f38007y
            if (r1 == 0) goto L31
            int r1 = r1.hashCode()
            goto L32
        L31:
            r1 = r3
        L32:
            int r0 = r0 + r1
            int r0 = r0 * 961
            boolean r1 = r4.f38001H
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r4.f38002L
            int r0 = r0 + r1
            int r0 = r0 * 961
            java.lang.String r1 = r4.f38003M
            if (r1 == 0) goto L48
            int r1 = r1.hashCode()
            goto L49
        L48:
            r1 = r3
        L49:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r4 = r4.f38004Q
            if (r4 == 0) goto L54
            int r3 = r4.hashCode()
        L54:
            int r0 = r0 + r3
            return r0
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
            r0 = this;
            r0 = 2131560324(0x7f0d0784, float:1.8746017E38)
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
            java.lang.String r1 = "SwpingLargeListD2StationBindingModel_{secondarySubTitle=null, title="
            r0.<init>(r1)
            java.lang.String r1 = r2.f38006x
            r0.append(r1)
            java.lang.String r1 = ", subtitle="
            r0.append(r1)
            java.lang.String r1 = r2.f38007y
            r0.append(r1)
            java.lang.String r1 = ", showProviderName=null, isExplicit="
            r0.append(r1)
            boolean r1 = r2.f38001H
            r0.append(r1)
            java.lang.String r1 = ", position="
            r0.append(r1)
            int r1 = r2.f38002L
            r0.append(r1)
            java.lang.String r1 = ", explicitDescription=null, imageUrl="
            r0.append(r1)
            java.lang.String r1 = r2.f38003M
            r0.append(r1)
            java.lang.String r1 = ", artworkBGColor="
            r0.append(r1)
            java.lang.String r1 = r2.f38004Q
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
            I3.B r0 = r1.l
            if (r0 == 0) goto L9
            r0.g(r1, r3, r2)
        L9:
            return
    }
}
