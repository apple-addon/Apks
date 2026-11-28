package com.apple.android.music;

/* JADX INFO: renamed from: com.apple.android.music.t0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C4083t0 extends com.airbnb.epoxy.AbstractC3235l implements com.airbnb.epoxy.N<com.airbnb.epoxy.AbstractC3235l.a> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public java.lang.String f50597k;

    public C4083t0() {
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
    public final void K(androidx.databinding.ViewDataBinding r2) {
            r1 = this;
            r0 = 441(0x1b9, float:6.18E-43)
            java.lang.String r1 = r1.f50597k
            boolean r1 = r2.j0(r0, r1)
            if (r1 == 0) goto Lb
            return
        Lb:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r1.<init>(r2)
            throw r1
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(com.airbnb.epoxy.AbstractC3245w r2, androidx.databinding.ViewDataBinding r3) {
            r1 = this;
            boolean r0 = r2 instanceof com.apple.android.music.C4083t0
            if (r0 != 0) goto L8
            r1.K(r3)
            return
        L8:
            com.apple.android.music.t0 r2 = (com.apple.android.music.C4083t0) r2
            java.lang.String r0 = r1.f50597k
            java.lang.String r2 = r2.f50597k
            if (r0 == 0) goto L17
            boolean r2 = r0.equals(r2)
            if (r2 != 0) goto L20
            goto L19
        L17:
            if (r2 == 0) goto L20
        L19:
            r2 = 441(0x1b9, float:6.18E-43)
            java.lang.String r1 = r1.f50597k
            r3.j0(r2, r1)
        L20:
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
    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r4 != r3) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof com.apple.android.music.C4083t0
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            boolean r1 = super.equals(r4)
            if (r1 != 0) goto L11
            return r2
        L11:
            com.apple.android.music.t0 r4 = (com.apple.android.music.C4083t0) r4
            r4.getClass()
            java.lang.String r3 = r3.f50597k
            if (r3 == 0) goto L23
            java.lang.String r4 = r4.f50597k
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L28
            goto L27
        L23:
            java.lang.String r3 = r4.f50597k
            if (r3 == 0) goto L28
        L27:
            return r2
        L28:
            return r0
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
            r2 = this;
            int r0 = super.hashCode()
            r1 = 28629151(0x1b4d89f, float:6.6432393E-38)
            int r0 = r0 * r1
            java.lang.String r2 = r2.f50597k
            if (r2 == 0) goto L11
            int r2 = r2.hashCode()
            goto L12
        L11:
            r2 = 0
        L12:
            int r0 = r0 + r2
            return r0
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
            r0 = this;
            r0 = 2131559425(0x7f0d0401, float:1.8744194E38)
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
            java.lang.String r1 = "ListItemActionsheetTitleBindingModel_{title="
            r0.<init>(r1)
            java.lang.String r1 = r2.f50597k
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
