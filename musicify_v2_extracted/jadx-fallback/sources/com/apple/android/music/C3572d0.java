package com.apple.android.music;

/* JADX INFO: renamed from: com.apple.android.music.d0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3572d0 extends com.airbnb.epoxy.AbstractC3235l implements com.airbnb.epoxy.N<com.airbnb.epoxy.AbstractC3235l.a> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f42976k;
    public java.lang.String l;

    public C3572d0() {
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
            boolean r0 = r2.f42976k
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r1 = 359(0x167, float:5.03E-43)
            boolean r0 = r3.j0(r1, r0)
            if (r0 == 0) goto L44
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r1 = 384(0x180, float:5.38E-43)
            boolean r0 = r3.j0(r1, r0)
            if (r0 == 0) goto L3c
            r0 = 108(0x6c, float:1.51E-43)
            r1 = 0
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L34
            r0 = 441(0x1b9, float:6.18E-43)
            java.lang.String r2 = r2.l
            boolean r2 = r3.j0(r0, r2)
            if (r2 == 0) goto L2c
            return
        L2c:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L34:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute description was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L3c:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute showDescription was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L44:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute removeThreeDotsIcon was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(com.airbnb.epoxy.AbstractC3245w r3, androidx.databinding.ViewDataBinding r4) {
            r2 = this;
            boolean r0 = r3 instanceof com.apple.android.music.C3572d0
            if (r0 != 0) goto L8
            r2.K(r4)
            return
        L8:
            com.apple.android.music.d0 r3 = (com.apple.android.music.C3572d0) r3
            boolean r0 = r2.f42976k
            boolean r1 = r3.f42976k
            if (r0 == r1) goto L19
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r1 = 359(0x167, float:5.03E-43)
            r4.j0(r1, r0)
        L19:
            java.lang.String r0 = r2.l
            java.lang.String r3 = r3.l
            if (r0 == 0) goto L26
            boolean r3 = r0.equals(r3)
            if (r3 != 0) goto L2f
            goto L28
        L26:
            if (r3 == 0) goto L2f
        L28:
            r3 = 441(0x1b9, float:6.18E-43)
            java.lang.String r2 = r2.l
            r4.j0(r3, r2)
        L2f:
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
            goto L2e
        L3:
            boolean r0 = r3 instanceof com.apple.android.music.C3572d0
            if (r0 != 0) goto L8
            goto L2c
        L8:
            boolean r0 = super.equals(r3)
            if (r0 != 0) goto Lf
            goto L2c
        Lf:
            com.apple.android.music.d0 r3 = (com.apple.android.music.C3572d0) r3
            r3.getClass()
            boolean r0 = r2.f42976k
            boolean r1 = r3.f42976k
            if (r0 == r1) goto L1b
            goto L2c
        L1b:
            java.lang.String r2 = r2.l
            if (r2 == 0) goto L28
            java.lang.String r3 = r3.l
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L2e
            goto L2c
        L28:
            java.lang.String r2 = r3.l
            if (r2 == 0) goto L2e
        L2c:
            r2 = 0
            return r2
        L2e:
            r2 = 1
            return r2
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
            r2 = this;
            int r0 = super.hashCode()
            r1 = 28629151(0x1b4d89f, float:6.6432393E-38)
            int r0 = r0 * r1
            boolean r1 = r2.f42976k
            int r0 = r0 + r1
            int r0 = r0 * 29791
            java.lang.String r2 = r2.l
            if (r2 == 0) goto L16
            int r2 = r2.hashCode()
            goto L17
        L16:
            r2 = 0
        L17:
            int r0 = r0 + r2
            return r0
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
            r0 = this;
            r0 = 2131559338(0x7f0d03aa, float:1.8744017E38)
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
            java.lang.String r1 = "HeaderBCommonBindingModel_{removeThreeDotsIcon="
            r0.<init>(r1)
            boolean r1 = r2.f42976k
            r0.append(r1)
            java.lang.String r1 = ", showDescription=false, description=null, title="
            r0.append(r1)
            java.lang.String r1 = r2.l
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
