package com.apple.android.music;

/* JADX INFO: renamed from: com.apple.android.music.k0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3613k0 extends com.airbnb.epoxy.AbstractC3235l implements com.airbnb.epoxy.N<com.airbnb.epoxy.AbstractC3235l.a> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public boolean f43595H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public java.lang.Float f43596L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public com.airbnb.epoxy.q0 f43597M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public com.airbnb.epoxy.p0 f43598Q;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public com.airbnb.epoxy.b0<com.apple.android.music.C3613k0, com.airbnb.epoxy.AbstractC3235l.a> f43599k;
    public com.apple.android.music.library.model.LibrarySections l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f43600x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f43601y;

    public C3613k0() {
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
            r0 = 372(0x174, float:5.21E-43)
            com.apple.android.music.library.model.LibrarySections r1 = r2.l
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L83
            boolean r0 = r2.f43600x
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r1 = 380(0x17c, float:5.32E-43)
            boolean r0 = r3.j0(r1, r0)
            if (r0 == 0) goto L7b
            boolean r0 = r2.f43601y
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r1 = 219(0xdb, float:3.07E-43)
            boolean r0 = r3.j0(r1, r0)
            if (r0 == 0) goto L73
            boolean r0 = r2.f43595H
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r1 = 253(0xfd, float:3.55E-43)
            boolean r0 = r3.j0(r1, r0)
            if (r0 == 0) goto L6b
            r0 = 181(0xb5, float:2.54E-43)
            java.lang.Float r1 = r2.f43596L
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L63
            com.airbnb.epoxy.q0 r0 = r2.f43597M
            r1 = 79
            boolean r0 = r3.j0(r1, r0)
            if (r0 == 0) goto L5b
            com.airbnb.epoxy.p0 r2 = r2.f43598Q
            r0 = 78
            boolean r2 = r3.j0(r0, r2)
            if (r2 == 0) goto L53
            return
        L53:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute checkedChangeListener was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L5b:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute clickListener was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L63:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute horizontalMarginOverride was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L6b:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute isSelected was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L73:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute isEditMode was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L7b:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute showBottomMargin was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L83:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute section was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(com.airbnb.epoxy.AbstractC3245w r6, androidx.databinding.ViewDataBinding r7) {
            r5 = this;
            boolean r0 = r6 instanceof com.apple.android.music.C3613k0
            if (r0 != 0) goto L8
            r5.K(r7)
            return
        L8:
            com.apple.android.music.k0 r6 = (com.apple.android.music.C3613k0) r6
            com.apple.android.music.library.model.LibrarySections r0 = r5.l
            if (r0 == 0) goto L17
            com.apple.android.music.library.model.LibrarySections r1 = r6.l
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L22
            goto L1b
        L17:
            com.apple.android.music.library.model.LibrarySections r0 = r6.l
            if (r0 == 0) goto L22
        L1b:
            r0 = 372(0x174, float:5.21E-43)
            com.apple.android.music.library.model.LibrarySections r1 = r5.l
            r7.j0(r0, r1)
        L22:
            boolean r0 = r5.f43600x
            boolean r1 = r6.f43600x
            if (r0 == r1) goto L31
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r1 = 380(0x17c, float:5.32E-43)
            r7.j0(r1, r0)
        L31:
            boolean r0 = r5.f43601y
            boolean r1 = r6.f43601y
            if (r0 == r1) goto L40
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r1 = 219(0xdb, float:3.07E-43)
            r7.j0(r1, r0)
        L40:
            boolean r0 = r5.f43595H
            boolean r1 = r6.f43595H
            if (r0 == r1) goto L4f
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r1 = 253(0xfd, float:3.55E-43)
            r7.j0(r1, r0)
        L4f:
            java.lang.Float r0 = r5.f43596L
            if (r0 == 0) goto L5c
            java.lang.Float r1 = r6.f43596L
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L67
            goto L60
        L5c:
            java.lang.Float r0 = r6.f43596L
            if (r0 == 0) goto L67
        L60:
            r0 = 181(0xb5, float:2.54E-43)
            java.lang.Float r1 = r5.f43596L
            r7.j0(r0, r1)
        L67:
            com.airbnb.epoxy.q0 r0 = r5.f43597M
            r1 = 0
            r2 = 1
            if (r0 != 0) goto L6f
            r3 = r2
            goto L70
        L6f:
            r3 = r1
        L70:
            com.airbnb.epoxy.q0 r4 = r6.f43597M
            if (r4 != 0) goto L76
            r4 = r2
            goto L77
        L76:
            r4 = r1
        L77:
            if (r3 == r4) goto L7e
            r3 = 79
            r7.j0(r3, r0)
        L7e:
            com.airbnb.epoxy.p0 r5 = r5.f43598Q
            if (r5 != 0) goto L84
            r0 = r2
            goto L85
        L84:
            r0 = r1
        L85:
            com.airbnb.epoxy.p0 r6 = r6.f43598Q
            if (r6 != 0) goto L8a
            r1 = r2
        L8a:
            if (r0 == r1) goto L91
            r6 = 78
            r7.j0(r6, r5)
        L91:
            return
    }

    @Override // com.airbnb.epoxy.N
    public final void b(int r2, java.lang.Object r3) {
            r1 = this;
            com.airbnb.epoxy.l$a r3 = (com.airbnb.epoxy.AbstractC3235l.a) r3
            com.airbnb.epoxy.b0<com.apple.android.music.k0, com.airbnb.epoxy.l$a> r0 = r1.f43599k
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
            goto L84
        L5:
            boolean r1 = r5 instanceof com.apple.android.music.C3613k0
            r2 = 0
            if (r1 != 0) goto Lc
            goto L83
        Lc:
            boolean r1 = super.equals(r5)
            if (r1 != 0) goto L14
            goto L83
        L14:
            com.apple.android.music.k0 r5 = (com.apple.android.music.C3613k0) r5
            com.airbnb.epoxy.b0<com.apple.android.music.k0, com.airbnb.epoxy.l$a> r1 = r4.f43599k
            if (r1 != 0) goto L1c
            r1 = r0
            goto L1d
        L1c:
            r1 = r2
        L1d:
            com.airbnb.epoxy.b0<com.apple.android.music.k0, com.airbnb.epoxy.l$a> r3 = r5.f43599k
            if (r3 != 0) goto L23
            r3 = r0
            goto L24
        L23:
            r3 = r2
        L24:
            if (r1 == r3) goto L28
            goto L83
        L28:
            com.apple.android.music.library.model.LibrarySections r1 = r4.l
            if (r1 == 0) goto L36
            com.apple.android.music.library.model.LibrarySections r3 = r5.l
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L3b
            goto L83
        L36:
            com.apple.android.music.library.model.LibrarySections r1 = r5.l
            if (r1 == 0) goto L3b
            goto L83
        L3b:
            boolean r1 = r4.f43600x
            boolean r3 = r5.f43600x
            if (r1 == r3) goto L42
            goto L83
        L42:
            boolean r1 = r4.f43601y
            boolean r3 = r5.f43601y
            if (r1 == r3) goto L49
            goto L83
        L49:
            boolean r1 = r4.f43595H
            boolean r3 = r5.f43595H
            if (r1 == r3) goto L50
            goto L83
        L50:
            java.lang.Float r1 = r4.f43596L
            if (r1 == 0) goto L5d
            java.lang.Float r3 = r5.f43596L
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L62
            goto L83
        L5d:
            java.lang.Float r1 = r5.f43596L
            if (r1 == 0) goto L62
            goto L83
        L62:
            com.airbnb.epoxy.q0 r1 = r4.f43597M
            if (r1 != 0) goto L68
            r1 = r0
            goto L69
        L68:
            r1 = r2
        L69:
            com.airbnb.epoxy.q0 r3 = r5.f43597M
            if (r3 != 0) goto L6f
            r3 = r0
            goto L70
        L6f:
            r3 = r2
        L70:
            if (r1 == r3) goto L73
            goto L83
        L73:
            com.airbnb.epoxy.p0 r4 = r4.f43598Q
            if (r4 != 0) goto L79
            r4 = r0
            goto L7a
        L79:
            r4 = r2
        L7a:
            com.airbnb.epoxy.p0 r5 = r5.f43598Q
            if (r5 != 0) goto L80
            r5 = r0
            goto L81
        L80:
            r5 = r2
        L81:
            if (r4 == r5) goto L84
        L83:
            return r2
        L84:
            return r0
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
            r4 = this;
            int r0 = super.hashCode()
            int r0 = r0 * 31
            com.airbnb.epoxy.b0<com.apple.android.music.k0, com.airbnb.epoxy.l$a> r1 = r4.f43599k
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
            com.apple.android.music.library.model.LibrarySections r1 = r4.l
            if (r1 == 0) goto L1d
            int r1 = r1.hashCode()
            goto L1e
        L1d:
            r1 = r3
        L1e:
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r1 = r4.f43600x
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r1 = r4.f43601y
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r1 = r4.f43595H
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.Float r1 = r4.f43596L
            if (r1 == 0) goto L39
            int r1 = r1.hashCode()
            goto L3a
        L39:
            r1 = r3
        L3a:
            int r0 = r0 + r1
            int r0 = r0 * 31
            com.airbnb.epoxy.q0 r1 = r4.f43597M
            if (r1 == 0) goto L43
            r1 = r2
            goto L44
        L43:
            r1 = r3
        L44:
            int r0 = r0 + r1
            int r0 = r0 * 31
            com.airbnb.epoxy.p0 r4 = r4.f43598Q
            if (r4 == 0) goto L4c
            goto L4d
        L4c:
            r2 = r3
        L4d:
            int r0 = r0 + r2
            return r0
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
            r0 = this;
            r0 = 2131559386(0x7f0d03da, float:1.8744115E38)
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
            java.lang.String r1 = "LargeLinkListBindingModel_{section="
            r0.<init>(r1)
            com.apple.android.music.library.model.LibrarySections r1 = r2.l
            r0.append(r1)
            java.lang.String r1 = ", showBottomMargin="
            r0.append(r1)
            boolean r1 = r2.f43600x
            r0.append(r1)
            java.lang.String r1 = ", isEditMode="
            r0.append(r1)
            boolean r1 = r2.f43601y
            r0.append(r1)
            java.lang.String r1 = ", isSelected="
            r0.append(r1)
            boolean r1 = r2.f43595H
            r0.append(r1)
            java.lang.String r1 = ", horizontalMarginOverride="
            r0.append(r1)
            java.lang.Float r1 = r2.f43596L
            r0.append(r1)
            java.lang.String r1 = ", clickListener="
            r0.append(r1)
            com.airbnb.epoxy.q0 r1 = r2.f43597M
            r0.append(r1)
            java.lang.String r1 = ", checkedChangeListener="
            r0.append(r1)
            com.airbnb.epoxy.p0 r1 = r2.f43598Q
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
