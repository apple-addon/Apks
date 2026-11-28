package com.apple.android.music;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class n1 extends com.airbnb.epoxy.AbstractC3235l implements com.airbnb.epoxy.N<com.airbnb.epoxy.AbstractC3235l.a> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public J4.L0 f45553k;
    public java.lang.String l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public java.lang.String f45554x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public java.lang.String f45555y;

    public n1() {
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
            r0 = 441(0x1b9, float:6.18E-43)
            java.lang.String r1 = r2.l
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L2f
            r0 = 422(0x1a6, float:5.91E-43)
            java.lang.String r1 = r2.f45554x
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L27
            r0 = 65
            java.lang.String r2 = r2.f45555y
            boolean r2 = r3.j0(r0, r2)
            if (r2 == 0) goto L1f
            return
        L1f:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute buttonText was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L27:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute subText was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L2f:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(com.airbnb.epoxy.AbstractC3245w r3, androidx.databinding.ViewDataBinding r4) {
            r2 = this;
            boolean r0 = r3 instanceof com.apple.android.music.n1
            if (r0 != 0) goto L8
            r2.K(r4)
            return
        L8:
            com.apple.android.music.n1 r3 = (com.apple.android.music.n1) r3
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
            r0 = 441(0x1b9, float:6.18E-43)
            java.lang.String r1 = r2.l
            r4.j0(r0, r1)
        L22:
            java.lang.String r0 = r2.f45554x
            if (r0 == 0) goto L2f
            java.lang.String r1 = r3.f45554x
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L3a
            goto L33
        L2f:
            java.lang.String r0 = r3.f45554x
            if (r0 == 0) goto L3a
        L33:
            r0 = 422(0x1a6, float:5.91E-43)
            java.lang.String r1 = r2.f45554x
            r4.j0(r0, r1)
        L3a:
            java.lang.String r0 = r2.f45555y
            java.lang.String r3 = r3.f45555y
            if (r0 == 0) goto L47
            boolean r3 = r0.equals(r3)
            if (r3 != 0) goto L50
            goto L49
        L47:
            if (r3 == 0) goto L50
        L49:
            r3 = 65
            java.lang.String r2 = r2.f45555y
            r4.j0(r3, r2)
        L50:
            return
    }

    @Override // com.airbnb.epoxy.N
    public final void b(int r2, java.lang.Object r3) {
            r1 = this;
            com.airbnb.epoxy.l$a r3 = (com.airbnb.epoxy.AbstractC3235l.a) r3
            J4.L0 r0 = r1.f45553k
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
            goto L5b
        L5:
            boolean r1 = r5 instanceof com.apple.android.music.n1
            r2 = 0
            if (r1 != 0) goto Lb
            goto L5a
        Lb:
            boolean r1 = super.equals(r5)
            if (r1 != 0) goto L12
            goto L5a
        L12:
            com.apple.android.music.n1 r5 = (com.apple.android.music.n1) r5
            J4.L0 r1 = r4.f45553k
            if (r1 != 0) goto L1a
            r1 = r0
            goto L1b
        L1a:
            r1 = r2
        L1b:
            J4.L0 r3 = r5.f45553k
            if (r3 != 0) goto L21
            r3 = r0
            goto L22
        L21:
            r3 = r2
        L22:
            if (r1 == r3) goto L25
            goto L5a
        L25:
            java.lang.String r1 = r4.l
            if (r1 == 0) goto L32
            java.lang.String r3 = r5.l
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L37
            goto L5a
        L32:
            java.lang.String r1 = r5.l
            if (r1 == 0) goto L37
            goto L5a
        L37:
            java.lang.String r1 = r4.f45554x
            if (r1 == 0) goto L44
            java.lang.String r3 = r5.f45554x
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L49
            goto L5a
        L44:
            java.lang.String r1 = r5.f45554x
            if (r1 == 0) goto L49
            goto L5a
        L49:
            java.lang.String r4 = r4.f45555y
            if (r4 == 0) goto L56
            java.lang.String r5 = r5.f45555y
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L5b
            goto L5a
        L56:
            java.lang.String r4 = r5.f45555y
            if (r4 == 0) goto L5b
        L5a:
            return r2
        L5b:
            return r0
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
            r3 = this;
            int r0 = super.hashCode()
            int r0 = r0 * 31
            J4.L0 r1 = r3.f45553k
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
            java.lang.String r1 = r3.l
            if (r1 == 0) goto L1c
            int r1 = r1.hashCode()
            goto L1d
        L1c:
            r1 = r2
        L1d:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r1 = r3.f45554x
            if (r1 == 0) goto L29
            int r1 = r1.hashCode()
            goto L2a
        L29:
            r1 = r2
        L2a:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r3 = r3.f45555y
            if (r3 == 0) goto L35
            int r2 = r3.hashCode()
        L35:
            int r0 = r0 + r2
            return r0
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
            r0 = this;
            r0 = 2131560287(0x7f0d075f, float:1.8745942E38)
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
            java.lang.String r1 = "SubheaderWithButtonBindingModel_{title="
            r0.<init>(r1)
            java.lang.String r1 = r2.l
            r0.append(r1)
            java.lang.String r1 = ", subText="
            r0.append(r1)
            java.lang.String r1 = r2.f45554x
            r0.append(r1)
            java.lang.String r1 = ", buttonText="
            r0.append(r1)
            java.lang.String r1 = r2.f45555y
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
