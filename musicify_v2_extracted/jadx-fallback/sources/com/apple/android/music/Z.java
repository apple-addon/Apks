package com.apple.android.music;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Z extends com.airbnb.epoxy.AbstractC3235l implements com.airbnb.epoxy.N<com.airbnb.epoxy.AbstractC3235l.a> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public A6.e f38262k;
    public A6.f l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public java.lang.String f38263x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public java.lang.String f38264y;

    public Z() {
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
            java.lang.String r1 = r2.f38263x
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L32
            r0 = 108(0x6c, float:1.51E-43)
            java.lang.String r2 = r2.f38264y
            boolean r2 = r3.j0(r0, r2)
            if (r2 == 0) goto L2a
            r2 = 0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0 = 406(0x196, float:5.69E-43)
            boolean r2 = r3.j0(r0, r2)
            if (r2 == 0) goto L22
            return
        L22:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute softKeyboardHeight was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L2a:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute description was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L32:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(com.airbnb.epoxy.AbstractC3245w r3, androidx.databinding.ViewDataBinding r4) {
            r2 = this;
            boolean r0 = r3 instanceof com.apple.android.music.Z
            if (r0 != 0) goto L8
            r2.K(r4)
            return
        L8:
            com.apple.android.music.Z r3 = (com.apple.android.music.Z) r3
            java.lang.String r0 = r2.f38263x
            if (r0 == 0) goto L17
            java.lang.String r1 = r3.f38263x
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L22
            goto L1b
        L17:
            java.lang.String r0 = r3.f38263x
            if (r0 == 0) goto L22
        L1b:
            r0 = 441(0x1b9, float:6.18E-43)
            java.lang.String r1 = r2.f38263x
            r4.j0(r0, r1)
        L22:
            java.lang.String r0 = r2.f38264y
            java.lang.String r3 = r3.f38264y
            if (r0 == 0) goto L2f
            boolean r3 = r0.equals(r3)
            if (r3 != 0) goto L38
            goto L31
        L2f:
            if (r3 == 0) goto L38
        L31:
            r3 = 108(0x6c, float:1.51E-43)
            java.lang.String r2 = r2.f38264y
            r4.j0(r3, r2)
        L38:
            return
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void M(com.airbnb.epoxy.AbstractC3235l.a r2) {
            r1 = this;
            super.M(r2)
            A6.f r0 = r1.l
            if (r0 == 0) goto La
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController.W(r1, r2)
        La:
            return
    }

    @Override // com.airbnb.epoxy.N
    public final void b(int r2, java.lang.Object r3) {
            r1 = this;
            com.airbnb.epoxy.l$a r3 = (com.airbnb.epoxy.AbstractC3235l.a) r3
            A6.e r0 = r1.f38262k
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
            boolean r1 = r5 instanceof com.apple.android.music.Z
            r2 = 0
            if (r1 != 0) goto Lc
            goto L5a
        Lc:
            boolean r1 = super.equals(r5)
            if (r1 != 0) goto L13
            goto L5a
        L13:
            com.apple.android.music.Z r5 = (com.apple.android.music.Z) r5
            A6.e r1 = r4.f38262k
            if (r1 != 0) goto L1b
            r1 = r0
            goto L1c
        L1b:
            r1 = r2
        L1c:
            A6.e r3 = r5.f38262k
            if (r3 != 0) goto L22
            r3 = r0
            goto L23
        L22:
            r3 = r2
        L23:
            if (r1 == r3) goto L26
            goto L5a
        L26:
            A6.f r1 = r4.l
            if (r1 != 0) goto L2c
            r1 = r0
            goto L2d
        L2c:
            r1 = r2
        L2d:
            A6.f r3 = r5.l
            if (r3 != 0) goto L33
            r3 = r0
            goto L34
        L33:
            r3 = r2
        L34:
            if (r1 == r3) goto L37
            goto L5a
        L37:
            java.lang.String r1 = r4.f38263x
            if (r1 == 0) goto L44
            java.lang.String r3 = r5.f38263x
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L49
            goto L5a
        L44:
            java.lang.String r1 = r5.f38263x
            if (r1 == 0) goto L49
            goto L5a
        L49:
            java.lang.String r4 = r4.f38264y
            if (r4 == 0) goto L56
            java.lang.String r5 = r5.f38264y
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L5b
            goto L5a
        L56:
            java.lang.String r4 = r5.f38264y
            if (r4 == 0) goto L5b
        L5a:
            return r2
        L5b:
            return r0
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
            r4 = this;
            int r0 = super.hashCode()
            int r0 = r0 * 31
            A6.e r1 = r4.f38262k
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
            A6.f r1 = r4.l
            if (r1 == 0) goto L17
            goto L18
        L17:
            r2 = r3
        L18:
            int r0 = r0 + r2
            int r0 = r0 * 29791
            java.lang.String r1 = r4.f38263x
            if (r1 == 0) goto L24
            int r1 = r1.hashCode()
            goto L25
        L24:
            r1 = r3
        L25:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r4 = r4.f38264y
            if (r4 == 0) goto L30
            int r3 = r4.hashCode()
        L30:
            int r0 = r0 + r3
            int r0 = r0 * 31
            return r0
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
            r0 = this;
            r0 = 2131558958(0x7f0d022e, float:1.8743246E38)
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
            java.lang.String r1 = "FavoriteContainerEmptyMessageBindingModel_{title="
            r0.<init>(r1)
            java.lang.String r1 = r2.f38263x
            r0.append(r1)
            java.lang.String r1 = ", description="
            r0.append(r1)
            java.lang.String r1 = r2.f38264y
            r0.append(r1)
            java.lang.String r1 = ", softKeyboardHeight=0}"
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
