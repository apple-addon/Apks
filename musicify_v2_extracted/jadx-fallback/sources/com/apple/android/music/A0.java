package com.apple.android.music;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class A0 extends com.airbnb.epoxy.AbstractC3235l implements com.airbnb.epoxy.N<com.airbnb.epoxy.AbstractC3235l.a> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public java.lang.String f37840H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public android.text.SpannableString f37841L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public java.lang.Boolean f37842M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public java.lang.Boolean f37843Q;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public J4.M f37844k;
    public androidx.lifecycle.H<java.lang.String[]> l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public java.lang.String f37845x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public java.lang.Integer f37846y;

    public A0() {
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
            r0 = 191(0xbf, float:2.68E-43)
            androidx.lifecycle.H<java.lang.String[]> r1 = r2.l
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L77
            r0 = 441(0x1b9, float:6.18E-43)
            java.lang.String r1 = r2.f37845x
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L6f
            r0 = 131(0x83, float:1.84E-43)
            java.lang.Integer r1 = r2.f37846y
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L67
            r0 = 80
            java.lang.String r1 = r2.f37840H
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L5f
            r0 = 135(0x87, float:1.89E-43)
            android.text.SpannableString r1 = r2.f37841L
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L57
            r0 = 208(0xd0, float:2.91E-43)
            java.lang.Boolean r1 = r2.f37842M
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L4f
            r0 = 393(0x189, float:5.51E-43)
            java.lang.Boolean r2 = r2.f37843Q
            boolean r2 = r3.j0(r0, r2)
            if (r2 == 0) goto L47
            return
        L47:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute showShareButtons was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L4f:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute isButtonEnabled was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L57:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute expiryString was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L5f:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute cloudLibraryId was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L67:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute entityType was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L6f:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L77:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute imageUrls was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(com.airbnb.epoxy.AbstractC3245w r3, androidx.databinding.ViewDataBinding r4) {
            r2 = this;
            boolean r0 = r3 instanceof com.apple.android.music.A0
            if (r0 != 0) goto L8
            r2.K(r4)
            return
        L8:
            com.apple.android.music.A0 r3 = (com.apple.android.music.A0) r3
            androidx.lifecycle.H<java.lang.String[]> r0 = r2.l
            if (r0 == 0) goto L17
            androidx.lifecycle.H<java.lang.String[]> r1 = r3.l
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L22
            goto L1b
        L17:
            androidx.lifecycle.H<java.lang.String[]> r0 = r3.l
            if (r0 == 0) goto L22
        L1b:
            r0 = 191(0xbf, float:2.68E-43)
            androidx.lifecycle.H<java.lang.String[]> r1 = r2.l
            r4.j0(r0, r1)
        L22:
            java.lang.String r0 = r2.f37845x
            if (r0 == 0) goto L2f
            java.lang.String r1 = r3.f37845x
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L3a
            goto L33
        L2f:
            java.lang.String r0 = r3.f37845x
            if (r0 == 0) goto L3a
        L33:
            r0 = 441(0x1b9, float:6.18E-43)
            java.lang.String r1 = r2.f37845x
            r4.j0(r0, r1)
        L3a:
            java.lang.Integer r0 = r2.f37846y
            if (r0 == 0) goto L47
            java.lang.Integer r1 = r3.f37846y
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L52
            goto L4b
        L47:
            java.lang.Integer r0 = r3.f37846y
            if (r0 == 0) goto L52
        L4b:
            r0 = 131(0x83, float:1.84E-43)
            java.lang.Integer r1 = r2.f37846y
            r4.j0(r0, r1)
        L52:
            java.lang.String r0 = r2.f37840H
            if (r0 == 0) goto L5f
            java.lang.String r1 = r3.f37840H
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L6a
            goto L63
        L5f:
            java.lang.String r0 = r3.f37840H
            if (r0 == 0) goto L6a
        L63:
            r0 = 80
            java.lang.String r1 = r2.f37840H
            r4.j0(r0, r1)
        L6a:
            android.text.SpannableString r0 = r2.f37841L
            if (r0 == 0) goto L77
            android.text.SpannableString r1 = r3.f37841L
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L82
            goto L7b
        L77:
            android.text.SpannableString r0 = r3.f37841L
            if (r0 == 0) goto L82
        L7b:
            r0 = 135(0x87, float:1.89E-43)
            android.text.SpannableString r1 = r2.f37841L
            r4.j0(r0, r1)
        L82:
            java.lang.Boolean r0 = r2.f37842M
            if (r0 == 0) goto L8f
            java.lang.Boolean r1 = r3.f37842M
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L9a
            goto L93
        L8f:
            java.lang.Boolean r0 = r3.f37842M
            if (r0 == 0) goto L9a
        L93:
            r0 = 208(0xd0, float:2.91E-43)
            java.lang.Boolean r1 = r2.f37842M
            r4.j0(r0, r1)
        L9a:
            java.lang.Boolean r0 = r2.f37843Q
            java.lang.Boolean r3 = r3.f37843Q
            if (r0 == 0) goto La7
            boolean r3 = r0.equals(r3)
            if (r3 != 0) goto Lb0
            goto La9
        La7:
            if (r3 == 0) goto Lb0
        La9:
            r3 = 393(0x189, float:5.51E-43)
            java.lang.Boolean r2 = r2.f37843Q
            r4.j0(r3, r2)
        Lb0:
            return
    }

    @Override // com.airbnb.epoxy.N
    public final void b(int r2, java.lang.Object r3) {
            r1 = this;
            com.airbnb.epoxy.l$a r3 = (com.airbnb.epoxy.AbstractC3235l.a) r3
            J4.M r0 = r1.f37844k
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
            goto La9
        L5:
            boolean r1 = r5 instanceof com.apple.android.music.A0
            r2 = 0
            if (r1 != 0) goto Lc
            goto La8
        Lc:
            boolean r1 = super.equals(r5)
            if (r1 != 0) goto L14
            goto La8
        L14:
            com.apple.android.music.A0 r5 = (com.apple.android.music.A0) r5
            J4.M r1 = r4.f37844k
            if (r1 != 0) goto L1c
            r1 = r0
            goto L1d
        L1c:
            r1 = r2
        L1d:
            J4.M r3 = r5.f37844k
            if (r3 != 0) goto L23
            r3 = r0
            goto L24
        L23:
            r3 = r2
        L24:
            if (r1 == r3) goto L28
            goto La8
        L28:
            androidx.lifecycle.H<java.lang.String[]> r1 = r4.l
            if (r1 == 0) goto L36
            androidx.lifecycle.H<java.lang.String[]> r3 = r5.l
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L3c
            goto La8
        L36:
            androidx.lifecycle.H<java.lang.String[]> r1 = r5.l
            if (r1 == 0) goto L3c
            goto La8
        L3c:
            java.lang.String r1 = r4.f37845x
            if (r1 == 0) goto L4a
            java.lang.String r3 = r5.f37845x
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L4f
            goto La8
        L4a:
            java.lang.String r1 = r5.f37845x
            if (r1 == 0) goto L4f
            goto La8
        L4f:
            java.lang.Integer r1 = r4.f37846y
            if (r1 == 0) goto L5c
            java.lang.Integer r3 = r5.f37846y
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L61
            goto La8
        L5c:
            java.lang.Integer r1 = r5.f37846y
            if (r1 == 0) goto L61
            goto La8
        L61:
            java.lang.String r1 = r4.f37840H
            if (r1 == 0) goto L6e
            java.lang.String r3 = r5.f37840H
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L73
            goto La8
        L6e:
            java.lang.String r1 = r5.f37840H
            if (r1 == 0) goto L73
            goto La8
        L73:
            android.text.SpannableString r1 = r4.f37841L
            if (r1 == 0) goto L80
            android.text.SpannableString r3 = r5.f37841L
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L85
            goto La8
        L80:
            android.text.SpannableString r1 = r5.f37841L
            if (r1 == 0) goto L85
            goto La8
        L85:
            java.lang.Boolean r1 = r4.f37842M
            if (r1 == 0) goto L92
            java.lang.Boolean r3 = r5.f37842M
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L97
            goto La8
        L92:
            java.lang.Boolean r1 = r5.f37842M
            if (r1 == 0) goto L97
            goto La8
        L97:
            java.lang.Boolean r4 = r4.f37843Q
            if (r4 == 0) goto La4
            java.lang.Boolean r5 = r5.f37843Q
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto La9
            goto La8
        La4:
            java.lang.Boolean r4 = r5.f37843Q
            if (r4 == 0) goto La9
        La8:
            return r2
        La9:
            return r0
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
            r3 = this;
            int r0 = super.hashCode()
            int r0 = r0 * 31
            J4.M r1 = r3.f37844k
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
            androidx.lifecycle.H<java.lang.String[]> r1 = r3.l
            if (r1 == 0) goto L1c
            int r1 = r1.hashCode()
            goto L1d
        L1c:
            r1 = r2
        L1d:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r1 = r3.f37845x
            if (r1 == 0) goto L29
            int r1 = r1.hashCode()
            goto L2a
        L29:
            r1 = r2
        L2a:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.Integer r1 = r3.f37846y
            if (r1 == 0) goto L36
            int r1 = r1.hashCode()
            goto L37
        L36:
            r1 = r2
        L37:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r1 = r3.f37840H
            if (r1 == 0) goto L43
            int r1 = r1.hashCode()
            goto L44
        L43:
            r1 = r2
        L44:
            int r0 = r0 + r1
            int r0 = r0 * 31
            android.text.SpannableString r1 = r3.f37841L
            if (r1 == 0) goto L50
            int r1 = r1.hashCode()
            goto L51
        L50:
            r1 = r2
        L51:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.Boolean r1 = r3.f37842M
            if (r1 == 0) goto L5d
            int r1 = r1.hashCode()
            goto L5e
        L5d:
            r1 = r2
        L5e:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.Boolean r3 = r3.f37843Q
            if (r3 == 0) goto L69
            int r2 = r3.hashCode()
        L69:
            int r0 = r0 + r2
            return r0
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
            r0 = this;
            r0 = 2131559462(0x7f0d0426, float:1.8744269E38)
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
            java.lang.String r1 = "ManageCollabHeaderBindingModel_{imageUrls="
            r0.<init>(r1)
            androidx.lifecycle.H<java.lang.String[]> r1 = r2.l
            r0.append(r1)
            java.lang.String r1 = ", title="
            r0.append(r1)
            java.lang.String r1 = r2.f37845x
            r0.append(r1)
            java.lang.String r1 = ", entityType="
            r0.append(r1)
            java.lang.Integer r1 = r2.f37846y
            r0.append(r1)
            java.lang.String r1 = ", cloudLibraryId="
            r0.append(r1)
            java.lang.String r1 = r2.f37840H
            r0.append(r1)
            java.lang.String r1 = ", expiryString="
            r0.append(r1)
            android.text.SpannableString r1 = r2.f37841L
            r0.append(r1)
            java.lang.String r1 = ", isButtonEnabled="
            r0.append(r1)
            java.lang.Boolean r1 = r2.f37842M
            r0.append(r1)
            java.lang.String r1 = ", showShareButtons="
            r0.append(r1)
            java.lang.Boolean r1 = r2.f37843Q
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
