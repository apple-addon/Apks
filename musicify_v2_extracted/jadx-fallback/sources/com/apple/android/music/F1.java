package com.apple.android.music;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class F1 extends com.airbnb.epoxy.AbstractC3235l implements com.airbnb.epoxy.N<com.airbnb.epoxy.AbstractC3235l.a> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public java.lang.String f37985H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public java.lang.String f37986L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public int f37987M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public java.lang.String f37988Q;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public X8.j0 f37989k;
    public X8.k0 l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public float f37990x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public java.lang.String f37991y;

    public F1() {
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
            X8.k0 r0 = r1.l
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
            float r0 = r2.f37990x
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            r1 = 186(0xba, float:2.6E-43)
            boolean r0 = r3.j0(r1, r0)
            if (r0 == 0) goto L90
            r0 = 441(0x1b9, float:6.18E-43)
            java.lang.String r1 = r2.f37991y
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L88
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r1 = 137(0x89, float:1.92E-43)
            boolean r0 = r3.j0(r1, r0)
            if (r0 == 0) goto L80
            r0 = 138(0x8a, float:1.93E-43)
            r1 = 0
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L78
            r0 = 424(0x1a8, float:5.94E-43)
            java.lang.String r1 = r2.f37985H
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L70
            r0 = 108(0x6c, float:1.51E-43)
            java.lang.String r1 = r2.f37986L
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L68
            int r0 = r2.f37987M
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1 = 93
            boolean r0 = r3.j0(r1, r0)
            if (r0 == 0) goto L60
            r0 = 190(0xbe, float:2.66E-43)
            java.lang.String r2 = r2.f37988Q
            boolean r2 = r3.j0(r0, r2)
            if (r2 == 0) goto L58
            return
        L58:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute imageUrl was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L60:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute contentType was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L68:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute description was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L70:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute subtitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L78:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute explicitDescription was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L80:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute explicit was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L88:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L90:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute imageAspectRatio was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(com.airbnb.epoxy.AbstractC3245w r3, androidx.databinding.ViewDataBinding r4) {
            r2 = this;
            boolean r0 = r3 instanceof com.apple.android.music.F1
            if (r0 != 0) goto L8
            r2.K(r4)
            return
        L8:
            com.apple.android.music.F1 r3 = (com.apple.android.music.F1) r3
            float r0 = r3.f37990x
            float r1 = r2.f37990x
            int r0 = java.lang.Float.compare(r0, r1)
            if (r0 == 0) goto L1f
            float r0 = r2.f37990x
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            r1 = 186(0xba, float:2.6E-43)
            r4.j0(r1, r0)
        L1f:
            java.lang.String r0 = r2.f37991y
            if (r0 == 0) goto L2c
            java.lang.String r1 = r3.f37991y
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L37
            goto L30
        L2c:
            java.lang.String r0 = r3.f37991y
            if (r0 == 0) goto L37
        L30:
            r0 = 441(0x1b9, float:6.18E-43)
            java.lang.String r1 = r2.f37991y
            r4.j0(r0, r1)
        L37:
            java.lang.String r0 = r2.f37985H
            if (r0 == 0) goto L44
            java.lang.String r1 = r3.f37985H
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L4f
            goto L48
        L44:
            java.lang.String r0 = r3.f37985H
            if (r0 == 0) goto L4f
        L48:
            r0 = 424(0x1a8, float:5.94E-43)
            java.lang.String r1 = r2.f37985H
            r4.j0(r0, r1)
        L4f:
            java.lang.String r0 = r2.f37986L
            if (r0 == 0) goto L5c
            java.lang.String r1 = r3.f37986L
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L67
            goto L60
        L5c:
            java.lang.String r0 = r3.f37986L
            if (r0 == 0) goto L67
        L60:
            r0 = 108(0x6c, float:1.51E-43)
            java.lang.String r1 = r2.f37986L
            r4.j0(r0, r1)
        L67:
            int r0 = r2.f37987M
            int r1 = r3.f37987M
            if (r0 == r1) goto L76
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1 = 93
            r4.j0(r1, r0)
        L76:
            java.lang.String r0 = r2.f37988Q
            java.lang.String r3 = r3.f37988Q
            if (r0 == 0) goto L83
            boolean r3 = r0.equals(r3)
            if (r3 != 0) goto L8c
            goto L85
        L83:
            if (r3 == 0) goto L8c
        L85:
            r3 = 190(0xbe, float:2.66E-43)
            java.lang.String r2 = r2.f37988Q
            r4.j0(r3, r2)
        L8c:
            return
    }

    @Override // com.airbnb.epoxy.N
    public final void b(int r2, java.lang.Object r3) {
            r1 = this;
            com.airbnb.epoxy.l$a r3 = (com.airbnb.epoxy.AbstractC3235l.a) r3
            X8.j0 r0 = r1.f37989k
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
            goto L93
        L5:
            boolean r1 = r5 instanceof com.apple.android.music.F1
            r2 = 0
            if (r1 != 0) goto Lc
            goto L92
        Lc:
            boolean r1 = super.equals(r5)
            if (r1 != 0) goto L14
            goto L92
        L14:
            com.apple.android.music.F1 r5 = (com.apple.android.music.F1) r5
            X8.j0 r1 = r4.f37989k
            if (r1 != 0) goto L1c
            r1 = r0
            goto L1d
        L1c:
            r1 = r2
        L1d:
            X8.j0 r3 = r5.f37989k
            if (r3 != 0) goto L23
            r3 = r0
            goto L24
        L23:
            r3 = r2
        L24:
            if (r1 == r3) goto L28
            goto L92
        L28:
            X8.k0 r1 = r4.l
            if (r1 != 0) goto L2e
            r1 = r0
            goto L2f
        L2e:
            r1 = r2
        L2f:
            X8.k0 r3 = r5.l
            if (r3 != 0) goto L35
            r3 = r0
            goto L36
        L35:
            r3 = r2
        L36:
            if (r1 == r3) goto L39
            goto L92
        L39:
            float r1 = r5.f37990x
            float r3 = r4.f37990x
            int r1 = java.lang.Float.compare(r1, r3)
            if (r1 == 0) goto L44
            goto L92
        L44:
            java.lang.String r1 = r4.f37991y
            if (r1 == 0) goto L51
            java.lang.String r3 = r5.f37991y
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L56
            goto L92
        L51:
            java.lang.String r1 = r5.f37991y
            if (r1 == 0) goto L56
            goto L92
        L56:
            java.lang.String r1 = r4.f37985H
            if (r1 == 0) goto L63
            java.lang.String r3 = r5.f37985H
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L68
            goto L92
        L63:
            java.lang.String r1 = r5.f37985H
            if (r1 == 0) goto L68
            goto L92
        L68:
            java.lang.String r1 = r4.f37986L
            if (r1 == 0) goto L75
            java.lang.String r3 = r5.f37986L
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L7a
            goto L92
        L75:
            java.lang.String r1 = r5.f37986L
            if (r1 == 0) goto L7a
            goto L92
        L7a:
            int r1 = r4.f37987M
            int r3 = r5.f37987M
            if (r1 == r3) goto L81
            goto L92
        L81:
            java.lang.String r4 = r4.f37988Q
            if (r4 == 0) goto L8e
            java.lang.String r5 = r5.f37988Q
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L93
            goto L92
        L8e:
            java.lang.String r4 = r5.f37988Q
            if (r4 == 0) goto L93
        L92:
            return r2
        L93:
            return r0
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
            r4 = this;
            int r0 = super.hashCode()
            int r0 = r0 * 31
            X8.j0 r1 = r4.f37989k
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
            X8.k0 r1 = r4.l
            if (r1 == 0) goto L17
            goto L18
        L17:
            r2 = r3
        L18:
            int r0 = r0 + r2
            int r0 = r0 * 961
            float r1 = r4.f37990x
            r2 = 0
            int r2 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r2 == 0) goto L27
            int r1 = java.lang.Float.floatToIntBits(r1)
            goto L28
        L27:
            r1 = r3
        L28:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r1 = r4.f37991y
            if (r1 == 0) goto L34
            int r1 = r1.hashCode()
            goto L35
        L34:
            r1 = r3
        L35:
            int r0 = r0 + r1
            int r0 = r0 * 29791
            java.lang.String r1 = r4.f37985H
            if (r1 == 0) goto L41
            int r1 = r1.hashCode()
            goto L42
        L41:
            r1 = r3
        L42:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r1 = r4.f37986L
            if (r1 == 0) goto L4e
            int r1 = r1.hashCode()
            goto L4f
        L4e:
            r1 = r3
        L4f:
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r4.f37987M
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r4 = r4.f37988Q
            if (r4 == 0) goto L5f
            int r3 = r4.hashCode()
        L5f:
            int r0 = r0 + r3
            return r0
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
            r0 = this;
            r0 = 2131560317(0x7f0d077d, float:1.8746003E38)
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
            java.lang.String r1 = "SwipingMultiroomFeatureBBindingModel_{imageAspectRatio="
            r0.<init>(r1)
            float r1 = r2.f37990x
            r0.append(r1)
            java.lang.String r1 = ", title="
            r0.append(r1)
            java.lang.String r1 = r2.f37991y
            r0.append(r1)
            java.lang.String r1 = ", explicit=false, explicitDescription=null, subtitle="
            r0.append(r1)
            java.lang.String r1 = r2.f37985H
            r0.append(r1)
            java.lang.String r1 = ", description="
            r0.append(r1)
            java.lang.String r1 = r2.f37986L
            r0.append(r1)
            java.lang.String r1 = ", contentType="
            r0.append(r1)
            int r1 = r2.f37987M
            r0.append(r1)
            java.lang.String r1 = ", imageUrl="
            r0.append(r1)
            java.lang.String r1 = r2.f37988Q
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
            X8.k0 r0 = r1.l
            if (r0 == 0) goto L9
            r0.g(r1, r3, r2)
        L9:
            return
    }
}
