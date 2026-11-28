package com.apple.android.music;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class m1 extends com.airbnb.epoxy.AbstractC3235l implements com.airbnb.epoxy.N<com.airbnb.epoxy.AbstractC3235l.a> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public java.lang.String f45341H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public java.lang.String f45342L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public java.lang.String f45343M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public boolean f45344Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public boolean f45345T;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public com.apple.android.music.profiles.C4027t f45346k;
    public com.apple.android.music.profiles.C4028u l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public float f45347x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public java.lang.String f45348y;

    public m1() {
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
            com.apple.android.music.profiles.u r0 = r1.l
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
    public final void K(androidx.databinding.ViewDataBinding r3) {
            r2 = this;
            float r0 = r2.f45347x
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            r1 = 186(0xba, float:2.6E-43)
            boolean r0 = r3.j0(r1, r0)
            if (r0 == 0) goto L83
            r0 = 441(0x1b9, float:6.18E-43)
            java.lang.String r1 = r2.f45348y
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L7b
            r0 = 424(0x1a8, float:5.94E-43)
            java.lang.String r1 = r2.f45341H
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L73
            r0 = 190(0xbe, float:2.66E-43)
            java.lang.String r1 = r2.f45342L
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L6b
            r0 = 26
            java.lang.String r1 = r2.f45343M
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L63
            boolean r0 = r2.f45344Q
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r1 = 223(0xdf, float:3.12E-43)
            boolean r0 = r3.j0(r1, r0)
            if (r0 == 0) goto L5b
            boolean r2 = r2.f45345T
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r0 = 224(0xe0, float:3.14E-43)
            boolean r2 = r3.j0(r0, r2)
            if (r2 == 0) goto L53
            return
        L53:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute isFavorite was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L5b:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute isExplicit was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L63:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute artworkBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L6b:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute imageUrl was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L73:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute subtitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L7b:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L83:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute imageAspectRatio was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(com.airbnb.epoxy.AbstractC3245w r3, androidx.databinding.ViewDataBinding r4) {
            r2 = this;
            boolean r0 = r3 instanceof com.apple.android.music.m1
            if (r0 != 0) goto L8
            r2.K(r4)
            return
        L8:
            com.apple.android.music.m1 r3 = (com.apple.android.music.m1) r3
            float r0 = r3.f45347x
            float r1 = r2.f45347x
            int r0 = java.lang.Float.compare(r0, r1)
            if (r0 == 0) goto L1f
            float r0 = r2.f45347x
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            r1 = 186(0xba, float:2.6E-43)
            r4.j0(r1, r0)
        L1f:
            java.lang.String r0 = r2.f45348y
            if (r0 == 0) goto L2c
            java.lang.String r1 = r3.f45348y
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L37
            goto L30
        L2c:
            java.lang.String r0 = r3.f45348y
            if (r0 == 0) goto L37
        L30:
            r0 = 441(0x1b9, float:6.18E-43)
            java.lang.String r1 = r2.f45348y
            r4.j0(r0, r1)
        L37:
            java.lang.String r0 = r2.f45341H
            if (r0 == 0) goto L44
            java.lang.String r1 = r3.f45341H
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L4f
            goto L48
        L44:
            java.lang.String r0 = r3.f45341H
            if (r0 == 0) goto L4f
        L48:
            r0 = 424(0x1a8, float:5.94E-43)
            java.lang.String r1 = r2.f45341H
            r4.j0(r0, r1)
        L4f:
            java.lang.String r0 = r2.f45342L
            if (r0 == 0) goto L5c
            java.lang.String r1 = r3.f45342L
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L67
            goto L60
        L5c:
            java.lang.String r0 = r3.f45342L
            if (r0 == 0) goto L67
        L60:
            r0 = 190(0xbe, float:2.66E-43)
            java.lang.String r1 = r2.f45342L
            r4.j0(r0, r1)
        L67:
            java.lang.String r0 = r2.f45343M
            if (r0 == 0) goto L74
            java.lang.String r1 = r3.f45343M
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L7f
            goto L78
        L74:
            java.lang.String r0 = r3.f45343M
            if (r0 == 0) goto L7f
        L78:
            r0 = 26
            java.lang.String r1 = r2.f45343M
            r4.j0(r0, r1)
        L7f:
            boolean r0 = r2.f45344Q
            boolean r1 = r3.f45344Q
            if (r0 == r1) goto L8e
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r1 = 223(0xdf, float:3.12E-43)
            r4.j0(r1, r0)
        L8e:
            boolean r2 = r2.f45345T
            boolean r3 = r3.f45345T
            if (r2 == r3) goto L9d
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r3 = 224(0xe0, float:3.14E-43)
            r4.j0(r3, r2)
        L9d:
            return
    }

    @Override // com.airbnb.epoxy.N
    public final void b(int r2, java.lang.Object r3) {
            r1 = this;
            com.airbnb.epoxy.l$a r3 = (com.airbnb.epoxy.AbstractC3235l.a) r3
            com.apple.android.music.profiles.t r0 = r1.f45346k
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
            goto L9b
        L5:
            boolean r1 = r5 instanceof com.apple.android.music.m1
            r2 = 0
            if (r1 != 0) goto Lc
            goto L9a
        Lc:
            boolean r1 = super.equals(r5)
            if (r1 != 0) goto L14
            goto L9a
        L14:
            com.apple.android.music.m1 r5 = (com.apple.android.music.m1) r5
            com.apple.android.music.profiles.t r1 = r4.f45346k
            if (r1 != 0) goto L1c
            r1 = r0
            goto L1d
        L1c:
            r1 = r2
        L1d:
            com.apple.android.music.profiles.t r3 = r5.f45346k
            if (r3 != 0) goto L23
            r3 = r0
            goto L24
        L23:
            r3 = r2
        L24:
            if (r1 == r3) goto L28
            goto L9a
        L28:
            com.apple.android.music.profiles.u r1 = r4.l
            if (r1 != 0) goto L2e
            r1 = r0
            goto L2f
        L2e:
            r1 = r2
        L2f:
            com.apple.android.music.profiles.u r3 = r5.l
            if (r3 != 0) goto L35
            r3 = r0
            goto L36
        L35:
            r3 = r2
        L36:
            if (r1 == r3) goto L3a
            goto L9a
        L3a:
            float r1 = r5.f45347x
            float r3 = r4.f45347x
            int r1 = java.lang.Float.compare(r1, r3)
            if (r1 == 0) goto L45
            goto L9a
        L45:
            java.lang.String r1 = r4.f45348y
            if (r1 == 0) goto L52
            java.lang.String r3 = r5.f45348y
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L57
            goto L9a
        L52:
            java.lang.String r1 = r5.f45348y
            if (r1 == 0) goto L57
            goto L9a
        L57:
            java.lang.String r1 = r4.f45341H
            if (r1 == 0) goto L64
            java.lang.String r3 = r5.f45341H
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L69
            goto L9a
        L64:
            java.lang.String r1 = r5.f45341H
            if (r1 == 0) goto L69
            goto L9a
        L69:
            java.lang.String r1 = r4.f45342L
            if (r1 == 0) goto L76
            java.lang.String r3 = r5.f45342L
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L7b
            goto L9a
        L76:
            java.lang.String r1 = r5.f45342L
            if (r1 == 0) goto L7b
            goto L9a
        L7b:
            java.lang.String r1 = r4.f45343M
            if (r1 == 0) goto L88
            java.lang.String r3 = r5.f45343M
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L8d
            goto L9a
        L88:
            java.lang.String r1 = r5.f45343M
            if (r1 == 0) goto L8d
            goto L9a
        L8d:
            boolean r1 = r4.f45344Q
            boolean r3 = r5.f45344Q
            if (r1 == r3) goto L94
            goto L9a
        L94:
            boolean r4 = r4.f45345T
            boolean r5 = r5.f45345T
            if (r4 == r5) goto L9b
        L9a:
            return r2
        L9b:
            return r0
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
            r4 = this;
            int r0 = super.hashCode()
            int r0 = r0 * 31
            com.apple.android.music.profiles.t r1 = r4.f45346k
            r2 = 1
            r3 = 0
            if (r1 == 0) goto Le
            r1 = r2
            goto Lf
        Le:
            r1 = r3
        Lf:
            int r0 = r0 + r1
            int r0 = r0 * 961
            com.apple.android.music.profiles.u r1 = r4.l
            if (r1 == 0) goto L17
            goto L18
        L17:
            r2 = r3
        L18:
            int r0 = r0 + r2
            int r0 = r0 * 961
            float r1 = r4.f45347x
            r2 = 0
            int r2 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r2 == 0) goto L27
            int r1 = java.lang.Float.floatToIntBits(r1)
            goto L28
        L27:
            r1 = r3
        L28:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r1 = r4.f45348y
            if (r1 == 0) goto L34
            int r1 = r1.hashCode()
            goto L35
        L34:
            r1 = r3
        L35:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r1 = r4.f45341H
            if (r1 == 0) goto L41
            int r1 = r1.hashCode()
            goto L42
        L41:
            r1 = r3
        L42:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r1 = r4.f45342L
            if (r1 == 0) goto L4e
            int r1 = r1.hashCode()
            goto L4f
        L4e:
            r1 = r3
        L4f:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r1 = r4.f45343M
            if (r1 == 0) goto L5a
            int r3 = r1.hashCode()
        L5a:
            int r0 = r0 + r3
            int r0 = r0 * 31
            boolean r1 = r4.f45344Q
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r4 = r4.f45345T
            int r0 = r0 + r4
            return r0
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
            r0 = this;
            r0 = 2131560284(0x7f0d075c, float:1.8745936E38)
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
            java.lang.String r1 = "StackedGridFVideoBindingModel_{imageAspectRatio="
            r0.<init>(r1)
            float r1 = r2.f45347x
            r0.append(r1)
            java.lang.String r1 = ", title="
            r0.append(r1)
            java.lang.String r1 = r2.f45348y
            r0.append(r1)
            java.lang.String r1 = ", subtitle="
            r0.append(r1)
            java.lang.String r1 = r2.f45341H
            r0.append(r1)
            java.lang.String r1 = ", imageUrl="
            r0.append(r1)
            java.lang.String r1 = r2.f45342L
            r0.append(r1)
            java.lang.String r1 = ", artworkBGColor="
            r0.append(r1)
            java.lang.String r1 = r2.f45343M
            r0.append(r1)
            java.lang.String r1 = ", isExplicit="
            r0.append(r1)
            boolean r1 = r2.f45344Q
            r0.append(r1)
            java.lang.String r1 = ", isFavorite="
            r0.append(r1)
            boolean r1 = r2.f45345T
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
            com.apple.android.music.profiles.u r0 = r1.l
            if (r0 == 0) goto L9
            r0.g(r1, r3, r2)
        L9:
            return
    }
}
