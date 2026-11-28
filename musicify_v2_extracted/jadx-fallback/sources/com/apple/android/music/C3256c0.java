package com.apple.android.music;

/* JADX INFO: renamed from: com.apple.android.music.c0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3256c0 extends com.airbnb.epoxy.AbstractC3235l implements com.airbnb.epoxy.N<com.airbnb.epoxy.AbstractC3235l.a>, com.apple.android.music.InterfaceC3253b0 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public J4.G0 f38400k;
    public java.lang.String l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f38401x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public java.lang.String f38402y;

    public C3256c0() {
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
            J4.G0 r0 = r1.f38400k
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
            r0 = 190(0xbe, float:2.66E-43)
            java.lang.String r1 = r3.l
            boolean r0 = r4.j0(r0, r1)
            if (r0 == 0) goto L66
            r0 = 421(0x1a5, float:5.9E-43)
            r1 = 0
            boolean r0 = r4.j0(r0, r1)
            if (r0 == 0) goto L5e
            boolean r0 = r3.f38401x
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r2 = 359(0x167, float:5.03E-43)
            boolean r0 = r4.j0(r2, r0)
            if (r0 == 0) goto L56
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r2 = 384(0x180, float:5.38E-43)
            boolean r0 = r4.j0(r2, r0)
            if (r0 == 0) goto L4e
            r0 = 108(0x6c, float:1.51E-43)
            boolean r0 = r4.j0(r0, r1)
            if (r0 == 0) goto L46
            r0 = 441(0x1b9, float:6.18E-43)
            java.lang.String r3 = r3.f38402y
            boolean r3 = r4.j0(r0, r3)
            if (r3 == 0) goto L3e
            return
        L3e:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r3.<init>(r4)
            throw r3
        L46:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "The attribute description was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r3.<init>(r4)
            throw r3
        L4e:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "The attribute showDescription was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r3.<init>(r4)
            throw r3
        L56:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "The attribute removeThreeDotsIcon was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r3.<init>(r4)
            throw r3
        L5e:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "The attribute subImageUrl was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r3.<init>(r4)
            throw r3
        L66:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "The attribute imageUrl was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r3.<init>(r4)
            throw r3
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(com.airbnb.epoxy.AbstractC3245w r3, androidx.databinding.ViewDataBinding r4) {
            r2 = this;
            boolean r0 = r3 instanceof com.apple.android.music.C3256c0
            if (r0 != 0) goto L8
            r2.K(r4)
            return
        L8:
            com.apple.android.music.c0 r3 = (com.apple.android.music.C3256c0) r3
            java.lang.String r0 = r2.l
            if (r0 == 0) goto L17
            java.lang.String r1 = r3.l
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L22
            goto L1b
        L17:
            java.lang.String r0 = r3.l
            if (r0 == 0) goto L22
        L1b:
            r0 = 190(0xbe, float:2.66E-43)
            java.lang.String r1 = r2.l
            r4.j0(r0, r1)
        L22:
            boolean r0 = r2.f38401x
            boolean r1 = r3.f38401x
            if (r0 == r1) goto L31
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r1 = 359(0x167, float:5.03E-43)
            r4.j0(r1, r0)
        L31:
            java.lang.String r0 = r2.f38402y
            java.lang.String r3 = r3.f38402y
            if (r0 == 0) goto L3e
            boolean r3 = r0.equals(r3)
            if (r3 != 0) goto L47
            goto L40
        L3e:
            if (r3 == 0) goto L47
        L40:
            r3 = 441(0x1b9, float:6.18E-43)
            java.lang.String r2 = r2.f38402y
            r4.j0(r3, r2)
        L47:
            return
    }

    @Override // com.apple.android.music.InterfaceC3253b0
    public final com.apple.android.music.C3256c0 a(J4.G0 r1) {
            r0 = this;
            r0.t()
            r0.f38400k = r1
            return r0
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
    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r5 != r4) goto L4
            goto L52
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.C3256c0
            r2 = 0
            if (r1 != 0) goto La
            goto L51
        La:
            boolean r1 = super.equals(r5)
            if (r1 != 0) goto L11
            goto L51
        L11:
            com.apple.android.music.c0 r5 = (com.apple.android.music.C3256c0) r5
            r5.getClass()
            J4.G0 r1 = r4.f38400k
            if (r1 != 0) goto L1c
            r1 = r0
            goto L1d
        L1c:
            r1 = r2
        L1d:
            J4.G0 r3 = r5.f38400k
            if (r3 != 0) goto L23
            r3 = r0
            goto L24
        L23:
            r3 = r2
        L24:
            if (r1 == r3) goto L27
            goto L51
        L27:
            java.lang.String r1 = r4.l
            if (r1 == 0) goto L34
            java.lang.String r3 = r5.l
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L39
            goto L51
        L34:
            java.lang.String r1 = r5.l
            if (r1 == 0) goto L39
            goto L51
        L39:
            boolean r1 = r4.f38401x
            boolean r3 = r5.f38401x
            if (r1 == r3) goto L40
            goto L51
        L40:
            java.lang.String r4 = r4.f38402y
            if (r4 == 0) goto L4d
            java.lang.String r5 = r5.f38402y
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L52
            goto L51
        L4d:
            java.lang.String r4 = r5.f38402y
            if (r4 == 0) goto L52
        L51:
            return r2
        L52:
            return r0
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
            r3 = this;
            int r0 = super.hashCode()
            int r0 = r0 * 29791
            J4.G0 r1 = r3.f38400k
            r2 = 0
            if (r1 == 0) goto Ld
            r1 = 1
            goto Le
        Ld:
            r1 = r2
        Le:
            int r0 = r0 + r1
            int r0 = r0 * 961
            java.lang.String r1 = r3.l
            if (r1 == 0) goto L1a
            int r1 = r1.hashCode()
            goto L1b
        L1a:
            r1 = r2
        L1b:
            int r0 = r0 + r1
            int r0 = r0 * 961
            boolean r1 = r3.f38401x
            int r0 = r0 + r1
            int r0 = r0 * 29791
            java.lang.String r3 = r3.f38402y
            if (r3 == 0) goto L2b
            int r2 = r3.hashCode()
        L2b:
            int r0 = r0 + r2
            return r0
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
            r0 = this;
            r0 = 2131559337(0x7f0d03a9, float:1.8744015E38)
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
            java.lang.String r1 = "HeaderBArtworkBindingModel_{imageUrl="
            r0.<init>(r1)
            java.lang.String r1 = r2.l
            r0.append(r1)
            java.lang.String r1 = ", subImageUrl=null, removeThreeDotsIcon="
            r0.append(r1)
            boolean r1 = r2.f38401x
            r0.append(r1)
            java.lang.String r1 = ", showDescription=false, description=null, title="
            r0.append(r1)
            java.lang.String r1 = r2.f38402y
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
            J4.G0 r0 = r1.f38400k
            if (r0 == 0) goto L9
            r0.g(r1, r3, r2)
        L9:
            return
    }
}
