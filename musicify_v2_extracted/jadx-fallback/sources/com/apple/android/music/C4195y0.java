package com.apple.android.music;

/* JADX INFO: renamed from: com.apple.android.music.y0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C4195y0 extends com.airbnb.epoxy.AbstractC3235l implements com.airbnb.epoxy.N<com.airbnb.epoxy.AbstractC3235l.a> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public java.lang.String f51699k;
    public java.lang.String l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f51700x;

    public C4195y0() {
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
            java.lang.String r1 = r2.f51699k
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L33
            r0 = 423(0x1a7, float:5.93E-43)
            java.lang.String r1 = r2.l
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L2b
            boolean r2 = r2.f51700x
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r0 = 173(0xad, float:2.42E-43)
            boolean r2 = r3.j0(r0, r2)
            if (r2 == 0) goto L23
            return
        L23:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute hideSchedule was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L2b:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute subTitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L33:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(com.airbnb.epoxy.AbstractC3245w r3, androidx.databinding.ViewDataBinding r4) {
            r2 = this;
            boolean r0 = r3 instanceof com.apple.android.music.C4195y0
            if (r0 != 0) goto L8
            r2.K(r4)
            return
        L8:
            com.apple.android.music.y0 r3 = (com.apple.android.music.C4195y0) r3
            java.lang.String r0 = r2.f51699k
            if (r0 == 0) goto L17
            java.lang.String r1 = r3.f51699k
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L22
            goto L1b
        L17:
            java.lang.String r0 = r3.f51699k
            if (r0 == 0) goto L22
        L1b:
            r0 = 441(0x1b9, float:6.18E-43)
            java.lang.String r1 = r2.f51699k
            r4.j0(r0, r1)
        L22:
            java.lang.String r0 = r2.l
            if (r0 == 0) goto L2f
            java.lang.String r1 = r3.l
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L3a
            goto L33
        L2f:
            java.lang.String r0 = r3.l
            if (r0 == 0) goto L3a
        L33:
            r0 = 423(0x1a7, float:5.93E-43)
            java.lang.String r1 = r2.l
            r4.j0(r0, r1)
        L3a:
            boolean r2 = r2.f51700x
            boolean r3 = r3.f51700x
            if (r2 == r3) goto L49
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r3 = 173(0xad, float:2.42E-43)
            r4.j0(r3, r2)
        L49:
            return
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
    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r3 != r2) goto L3
            goto L40
        L3:
            boolean r0 = r3 instanceof com.apple.android.music.C4195y0
            if (r0 != 0) goto L8
            goto L3e
        L8:
            boolean r0 = super.equals(r3)
            if (r0 != 0) goto Lf
            goto L3e
        Lf:
            com.apple.android.music.y0 r3 = (com.apple.android.music.C4195y0) r3
            r3.getClass()
            java.lang.String r0 = r2.f51699k
            if (r0 == 0) goto L21
            java.lang.String r1 = r3.f51699k
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L26
            goto L3e
        L21:
            java.lang.String r0 = r3.f51699k
            if (r0 == 0) goto L26
            goto L3e
        L26:
            java.lang.String r0 = r2.l
            if (r0 == 0) goto L33
            java.lang.String r1 = r3.l
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L38
            goto L3e
        L33:
            java.lang.String r0 = r3.l
            if (r0 == 0) goto L38
            goto L3e
        L38:
            boolean r2 = r2.f51700x
            boolean r3 = r3.f51700x
            if (r2 == r3) goto L40
        L3e:
            r2 = 0
            return r2
        L40:
            r2 = 1
            return r2
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
            r3 = this;
            int r0 = super.hashCode()
            r1 = 28629151(0x1b4d89f, float:6.6432393E-38)
            int r0 = r0 * r1
            java.lang.String r1 = r3.f51699k
            r2 = 0
            if (r1 == 0) goto L12
            int r1 = r1.hashCode()
            goto L13
        L12:
            r1 = r2
        L13:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r1 = r3.l
            if (r1 == 0) goto L1e
            int r2 = r1.hashCode()
        L1e:
            int r0 = r0 + r2
            int r0 = r0 * 31
            boolean r3 = r3.f51700x
            int r0 = r0 + r3
            return r0
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
            r0 = this;
            r0 = 2131559435(0x7f0d040b, float:1.8744214E38)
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
            java.lang.String r1 = "LiveRadioShowcaseHeaderBindingModel_{title="
            r0.<init>(r1)
            java.lang.String r1 = r2.f51699k
            r0.append(r1)
            java.lang.String r1 = ", subTitle="
            r0.append(r1)
            java.lang.String r1 = r2.l
            r0.append(r1)
            java.lang.String r1 = ", hideSchedule="
            r0.append(r1)
            boolean r1 = r2.f51700x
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
