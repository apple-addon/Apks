package com.apple.android.music;

/* JADX INFO: renamed from: com.apple.android.music.j1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3611j1 extends com.airbnb.epoxy.AbstractC3235l implements com.airbnb.epoxy.N<com.airbnb.epoxy.AbstractC3235l.a> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public com.apple.android.music.model.CollectionItemView f43593k;
    public com.apple.android.music.common.R0 l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f43594x;

    public C3611j1() {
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
            r0 = 92
            com.apple.android.music.model.CollectionItemView r1 = r2.f43593k
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L33
            r0 = 95
            com.apple.android.music.common.R0 r1 = r2.l
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L2b
            int r2 = r2.f43594x
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0 = 336(0x150, float:4.71E-43)
            boolean r2 = r3.j0(r0, r2)
            if (r2 == 0) goto L23
            return
        L23:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute position was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L2b:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute controller was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L33:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute contentItem was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(com.airbnb.epoxy.AbstractC3245w r6, androidx.databinding.ViewDataBinding r7) {
            r5 = this;
            boolean r0 = r6 instanceof com.apple.android.music.C3611j1
            if (r0 != 0) goto L8
            r5.K(r7)
            return
        L8:
            com.apple.android.music.j1 r6 = (com.apple.android.music.C3611j1) r6
            com.apple.android.music.model.CollectionItemView r0 = r5.f43593k
            r1 = 0
            r2 = 1
            if (r0 != 0) goto L12
            r3 = r2
            goto L13
        L12:
            r3 = r1
        L13:
            com.apple.android.music.model.CollectionItemView r4 = r6.f43593k
            if (r4 != 0) goto L19
            r4 = r2
            goto L1a
        L19:
            r4 = r1
        L1a:
            if (r3 == r4) goto L21
            r3 = 92
            r7.j0(r3, r0)
        L21:
            com.apple.android.music.common.R0 r0 = r5.l
            if (r0 != 0) goto L27
            r3 = r2
            goto L28
        L27:
            r3 = r1
        L28:
            com.apple.android.music.common.R0 r4 = r6.l
            if (r4 != 0) goto L2d
            r1 = r2
        L2d:
            if (r3 == r1) goto L34
            r1 = 95
            r7.j0(r1, r0)
        L34:
            int r5 = r5.f43594x
            int r6 = r6.f43594x
            if (r5 == r6) goto L43
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            r6 = 336(0x150, float:4.71E-43)
            r7.j0(r6, r5)
        L43:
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
    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r5 != r4) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.C3611j1
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            boolean r1 = super.equals(r5)
            if (r1 != 0) goto L11
            return r2
        L11:
            com.apple.android.music.j1 r5 = (com.apple.android.music.C3611j1) r5
            r5.getClass()
            com.apple.android.music.model.CollectionItemView r1 = r4.f43593k
            if (r1 != 0) goto L1c
            r1 = r0
            goto L1d
        L1c:
            r1 = r2
        L1d:
            com.apple.android.music.model.CollectionItemView r3 = r5.f43593k
            if (r3 != 0) goto L23
            r3 = r0
            goto L24
        L23:
            r3 = r2
        L24:
            if (r1 == r3) goto L27
            return r2
        L27:
            com.apple.android.music.common.R0 r1 = r4.l
            if (r1 != 0) goto L2d
            r1 = r0
            goto L2e
        L2d:
            r1 = r2
        L2e:
            com.apple.android.music.common.R0 r3 = r5.l
            if (r3 != 0) goto L34
            r3 = r0
            goto L35
        L34:
            r3 = r2
        L35:
            if (r1 == r3) goto L38
            return r2
        L38:
            int r4 = r4.f43594x
            int r5 = r5.f43594x
            if (r4 == r5) goto L3f
            return r2
        L3f:
            return r0
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
            r4 = this;
            int r0 = super.hashCode()
            r1 = 28629151(0x1b4d89f, float:6.6432393E-38)
            int r0 = r0 * r1
            com.apple.android.music.model.CollectionItemView r1 = r4.f43593k
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L10
            r1 = r3
            goto L11
        L10:
            r1 = r2
        L11:
            int r0 = r0 + r1
            int r0 = r0 * 31
            com.apple.android.music.common.R0 r1 = r4.l
            if (r1 == 0) goto L19
            r2 = r3
        L19:
            int r0 = r0 + r2
            int r0 = r0 * 31
            int r4 = r4.f43594x
            int r0 = r0 + r4
            return r0
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
            r0 = this;
            r0 = 2131560267(0x7f0d074b, float:1.8745901E38)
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
            java.lang.String r1 = "SmallListHItemBindingModel_{contentItem="
            r0.<init>(r1)
            com.apple.android.music.model.CollectionItemView r1 = r2.f43593k
            r0.append(r1)
            java.lang.String r1 = ", controller="
            r0.append(r1)
            com.apple.android.music.common.R0 r1 = r2.l
            r0.append(r1)
            java.lang.String r1 = ", position="
            r0.append(r1)
            int r1 = r2.f43594x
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
