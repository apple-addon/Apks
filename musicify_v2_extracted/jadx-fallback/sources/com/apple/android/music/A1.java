package com.apple.android.music;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class A1 extends com.airbnb.epoxy.AbstractC3235l implements com.airbnb.epoxy.N<com.airbnb.epoxy.AbstractC3235l.a> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public java.lang.String f37847H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public java.lang.String f37848L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public java.lang.String f37849M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public java.lang.String f37850Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public int f37851T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public boolean f37852U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public boolean f37853V;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public com.airbnb.epoxy.b0<com.apple.android.music.A1, com.airbnb.epoxy.AbstractC3235l.a> f37854k;
    public J3.G l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public com.airbnb.epoxy.i0<com.apple.android.music.A1, com.airbnb.epoxy.AbstractC3235l.a> f37855x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public java.lang.String f37856y;

    public A1() {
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
    public final void H(int r2, com.airbnb.epoxy.AbstractC3243u r3) {
            r1 = this;
            com.airbnb.epoxy.l$a r3 = (com.airbnb.epoxy.AbstractC3235l.a) r3
            com.airbnb.epoxy.i0<com.apple.android.music.A1, com.airbnb.epoxy.l$a> r0 = r1.f37855x
            if (r0 == 0) goto L9
            r0.g(r1, r3, r2)
        L9:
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
            r0 = 371(0x173, float:5.2E-43)
            java.lang.String r1 = r2.f37856y
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto Laa
            r0 = 441(0x1b9, float:6.18E-43)
            java.lang.String r1 = r2.f37847H
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto La2
            r0 = 424(0x1a8, float:5.94E-43)
            java.lang.String r1 = r2.f37848L
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L9a
            r0 = 0
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            r1 = 186(0xba, float:2.6E-43)
            boolean r0 = r3.j0(r1, r0)
            if (r0 == 0) goto L92
            r0 = 190(0xbe, float:2.66E-43)
            java.lang.String r1 = r2.f37849M
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L8a
            r0 = 26
            java.lang.String r1 = r2.f37850Q
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L82
            int r0 = r2.f37851T
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1 = 56
            boolean r0 = r3.j0(r1, r0)
            if (r0 == 0) goto L7a
            boolean r0 = r2.f37852U
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r1 = 224(0xe0, float:3.14E-43)
            boolean r0 = r3.j0(r1, r0)
            if (r0 == 0) goto L72
            boolean r2 = r2.f37853V
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r0 = 223(0xdf, float:3.12E-43)
            boolean r2 = r3.j0(r0, r2)
            if (r2 == 0) goto L6a
            return
        L6a:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute isExplicit was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L72:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute isFavorite was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L7a:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute buttonDownloadState was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L82:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute artworkBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L8a:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute imageUrl was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L92:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute imageAspectRatio was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L9a:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute subtitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        La2:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        Laa:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute secondarySubtitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(com.airbnb.epoxy.AbstractC3245w r3, androidx.databinding.ViewDataBinding r4) {
            r2 = this;
            boolean r0 = r3 instanceof com.apple.android.music.A1
            if (r0 != 0) goto L8
            r2.K(r4)
            return
        L8:
            com.apple.android.music.A1 r3 = (com.apple.android.music.A1) r3
            java.lang.String r0 = r2.f37856y
            if (r0 == 0) goto L17
            java.lang.String r1 = r3.f37856y
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L22
            goto L1b
        L17:
            java.lang.String r0 = r3.f37856y
            if (r0 == 0) goto L22
        L1b:
            r0 = 371(0x173, float:5.2E-43)
            java.lang.String r1 = r2.f37856y
            r4.j0(r0, r1)
        L22:
            java.lang.String r0 = r2.f37847H
            if (r0 == 0) goto L2f
            java.lang.String r1 = r3.f37847H
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L3a
            goto L33
        L2f:
            java.lang.String r0 = r3.f37847H
            if (r0 == 0) goto L3a
        L33:
            r0 = 441(0x1b9, float:6.18E-43)
            java.lang.String r1 = r2.f37847H
            r4.j0(r0, r1)
        L3a:
            java.lang.String r0 = r2.f37848L
            if (r0 == 0) goto L47
            java.lang.String r1 = r3.f37848L
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L52
            goto L4b
        L47:
            java.lang.String r0 = r3.f37848L
            if (r0 == 0) goto L52
        L4b:
            r0 = 424(0x1a8, float:5.94E-43)
            java.lang.String r1 = r2.f37848L
            r4.j0(r0, r1)
        L52:
            r0 = 0
            int r1 = java.lang.Float.compare(r0, r0)
            if (r1 == 0) goto L62
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            r1 = 186(0xba, float:2.6E-43)
            r4.j0(r1, r0)
        L62:
            java.lang.String r0 = r2.f37849M
            if (r0 == 0) goto L6f
            java.lang.String r1 = r3.f37849M
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L7a
            goto L73
        L6f:
            java.lang.String r0 = r3.f37849M
            if (r0 == 0) goto L7a
        L73:
            r0 = 190(0xbe, float:2.66E-43)
            java.lang.String r1 = r2.f37849M
            r4.j0(r0, r1)
        L7a:
            java.lang.String r0 = r2.f37850Q
            if (r0 == 0) goto L87
            java.lang.String r1 = r3.f37850Q
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L92
            goto L8b
        L87:
            java.lang.String r0 = r3.f37850Q
            if (r0 == 0) goto L92
        L8b:
            r0 = 26
            java.lang.String r1 = r2.f37850Q
            r4.j0(r0, r1)
        L92:
            int r0 = r2.f37851T
            int r1 = r3.f37851T
            if (r0 == r1) goto La1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1 = 56
            r4.j0(r1, r0)
        La1:
            boolean r0 = r2.f37852U
            boolean r1 = r3.f37852U
            if (r0 == r1) goto Lb0
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r1 = 224(0xe0, float:3.14E-43)
            r4.j0(r1, r0)
        Lb0:
            boolean r2 = r2.f37853V
            boolean r3 = r3.f37853V
            if (r2 == r3) goto Lbf
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r3 = 223(0xdf, float:3.12E-43)
            r4.j0(r3, r2)
        Lbf:
            return
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void M(com.airbnb.epoxy.AbstractC3235l.a r2) {
            r1 = this;
            super.M(r2)
            J3.G r0 = r1.l
            if (r0 == 0) goto La
            r0.d(r1, r2)
        La:
            return
    }

    @Override // com.airbnb.epoxy.N
    public final void b(int r2, java.lang.Object r3) {
            r1 = this;
            com.airbnb.epoxy.l$a r3 = (com.airbnb.epoxy.AbstractC3235l.a) r3
            com.airbnb.epoxy.b0<com.apple.android.music.A1, com.airbnb.epoxy.l$a> r0 = r1.f37854k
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
            goto Lc5
        L5:
            boolean r1 = r5 instanceof com.apple.android.music.A1
            r2 = 0
            if (r1 != 0) goto Lc
            goto Lc4
        Lc:
            boolean r1 = super.equals(r5)
            if (r1 != 0) goto L14
            goto Lc4
        L14:
            com.apple.android.music.A1 r5 = (com.apple.android.music.A1) r5
            com.airbnb.epoxy.b0<com.apple.android.music.A1, com.airbnb.epoxy.l$a> r1 = r4.f37854k
            if (r1 != 0) goto L1c
            r1 = r0
            goto L1d
        L1c:
            r1 = r2
        L1d:
            com.airbnb.epoxy.b0<com.apple.android.music.A1, com.airbnb.epoxy.l$a> r3 = r5.f37854k
            if (r3 != 0) goto L23
            r3 = r0
            goto L24
        L23:
            r3 = r2
        L24:
            if (r1 == r3) goto L28
            goto Lc4
        L28:
            J3.G r1 = r4.l
            if (r1 != 0) goto L2e
            r1 = r0
            goto L2f
        L2e:
            r1 = r2
        L2f:
            J3.G r3 = r5.l
            if (r3 != 0) goto L35
            r3 = r0
            goto L36
        L35:
            r3 = r2
        L36:
            if (r1 == r3) goto L3a
            goto Lc4
        L3a:
            com.airbnb.epoxy.i0<com.apple.android.music.A1, com.airbnb.epoxy.l$a> r1 = r4.f37855x
            if (r1 != 0) goto L40
            r1 = r0
            goto L41
        L40:
            r1 = r2
        L41:
            com.airbnb.epoxy.i0<com.apple.android.music.A1, com.airbnb.epoxy.l$a> r3 = r5.f37855x
            if (r3 != 0) goto L47
            r3 = r0
            goto L48
        L47:
            r3 = r2
        L48:
            if (r1 == r3) goto L4c
            goto Lc4
        L4c:
            java.lang.String r1 = r4.f37856y
            if (r1 == 0) goto L5a
            java.lang.String r3 = r5.f37856y
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L60
            goto Lc4
        L5a:
            java.lang.String r1 = r5.f37856y
            if (r1 == 0) goto L60
            goto Lc4
        L60:
            java.lang.String r1 = r4.f37847H
            if (r1 == 0) goto L6d
            java.lang.String r3 = r5.f37847H
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L72
            goto Lc4
        L6d:
            java.lang.String r1 = r5.f37847H
            if (r1 == 0) goto L72
            goto Lc4
        L72:
            java.lang.String r1 = r4.f37848L
            if (r1 == 0) goto L7f
            java.lang.String r3 = r5.f37848L
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L84
            goto Lc4
        L7f:
            java.lang.String r1 = r5.f37848L
            if (r1 == 0) goto L84
            goto Lc4
        L84:
            r1 = 0
            int r1 = java.lang.Float.compare(r1, r1)
            if (r1 == 0) goto L8c
            goto Lc4
        L8c:
            java.lang.String r1 = r4.f37849M
            if (r1 == 0) goto L99
            java.lang.String r3 = r5.f37849M
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L9e
            goto Lc4
        L99:
            java.lang.String r1 = r5.f37849M
            if (r1 == 0) goto L9e
            goto Lc4
        L9e:
            java.lang.String r1 = r4.f37850Q
            if (r1 == 0) goto Lab
            java.lang.String r3 = r5.f37850Q
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto Lb0
            goto Lc4
        Lab:
            java.lang.String r1 = r5.f37850Q
            if (r1 == 0) goto Lb0
            goto Lc4
        Lb0:
            int r1 = r4.f37851T
            int r3 = r5.f37851T
            if (r1 == r3) goto Lb7
            goto Lc4
        Lb7:
            boolean r1 = r4.f37852U
            boolean r3 = r5.f37852U
            if (r1 == r3) goto Lbe
            goto Lc4
        Lbe:
            boolean r4 = r4.f37853V
            boolean r5 = r5.f37853V
            if (r4 == r5) goto Lc5
        Lc4:
            return r2
        Lc5:
            return r0
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
            r4 = this;
            int r0 = super.hashCode()
            int r0 = r0 * 31
            com.airbnb.epoxy.b0<com.apple.android.music.A1, com.airbnb.epoxy.l$a> r1 = r4.f37854k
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
            J3.G r1 = r4.l
            if (r1 == 0) goto L18
            r1 = r2
            goto L19
        L18:
            r1 = r3
        L19:
            int r0 = r0 + r1
            int r0 = r0 * 31
            com.airbnb.epoxy.i0<com.apple.android.music.A1, com.airbnb.epoxy.l$a> r1 = r4.f37855x
            if (r1 == 0) goto L21
            goto L22
        L21:
            r2 = r3
        L22:
            int r0 = r0 + r2
            int r0 = r0 * 961
            java.lang.String r1 = r4.f37856y
            if (r1 == 0) goto L2e
            int r1 = r1.hashCode()
            goto L2f
        L2e:
            r1 = r3
        L2f:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r1 = r4.f37847H
            if (r1 == 0) goto L3b
            int r1 = r1.hashCode()
            goto L3c
        L3b:
            r1 = r3
        L3c:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r1 = r4.f37848L
            if (r1 == 0) goto L48
            int r1 = r1.hashCode()
            goto L49
        L48:
            r1 = r3
        L49:
            int r0 = r0 + r1
            int r0 = r0 * 961
            java.lang.String r1 = r4.f37849M
            if (r1 == 0) goto L55
            int r1 = r1.hashCode()
            goto L56
        L55:
            r1 = r3
        L56:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r1 = r4.f37850Q
            if (r1 == 0) goto L61
            int r3 = r1.hashCode()
        L61:
            int r0 = r0 + r3
            int r0 = r0 * 31
            int r1 = r4.f37851T
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r1 = r4.f37852U
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r4 = r4.f37853V
            int r0 = r0 + r4
            return r0
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
            r0 = this;
            r0 = 2131560310(0x7f0d0776, float:1.8745989E38)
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
            java.lang.String r1 = "SwipingGridE7BindingModel_{secondarySubtitle="
            r0.<init>(r1)
            java.lang.String r1 = r2.f37856y
            r0.append(r1)
            java.lang.String r1 = ", title="
            r0.append(r1)
            java.lang.String r1 = r2.f37847H
            r0.append(r1)
            java.lang.String r1 = ", subtitle="
            r0.append(r1)
            java.lang.String r1 = r2.f37848L
            r0.append(r1)
            java.lang.String r1 = ", imageAspectRatio=0.0, imageUrl="
            r0.append(r1)
            java.lang.String r1 = r2.f37849M
            r0.append(r1)
            java.lang.String r1 = ", artworkBGColor="
            r0.append(r1)
            java.lang.String r1 = r2.f37850Q
            r0.append(r1)
            java.lang.String r1 = ", buttonDownloadState="
            r0.append(r1)
            int r1 = r2.f37851T
            r0.append(r1)
            java.lang.String r1 = ", isFavorite="
            r0.append(r1)
            boolean r1 = r2.f37852U
            r0.append(r1)
            java.lang.String r1 = ", isExplicit="
            r0.append(r1)
            boolean r1 = r2.f37853V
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
            com.airbnb.epoxy.i0<com.apple.android.music.A1, com.airbnb.epoxy.l$a> r0 = r1.f37855x
            if (r0 == 0) goto L9
            r0.g(r1, r3, r2)
        L9:
            return
    }
}
