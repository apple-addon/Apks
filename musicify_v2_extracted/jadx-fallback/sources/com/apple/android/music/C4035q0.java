package com.apple.android.music;

/* JADX INFO: renamed from: com.apple.android.music.q0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C4035q0 extends com.airbnb.epoxy.AbstractC3235l implements com.airbnb.epoxy.N<com.airbnb.epoxy.AbstractC3235l.a> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public com.airbnb.epoxy.q0 f47975H;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public java.lang.String f47976k;
    public java.lang.Float l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public java.lang.String f47977x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public com.airbnb.epoxy.q0 f47978y;

    public C4035q0() {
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
            r0 = 419(0x1a3, float:5.87E-43)
            java.lang.String r1 = r2.f47976k
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L53
            r0 = 343(0x157, float:4.8E-43)
            java.lang.Float r1 = r2.l
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L4b
            r0 = 132(0x84, float:1.85E-43)
            java.lang.String r1 = r2.f47977x
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L43
            com.airbnb.epoxy.q0 r0 = r2.f47978y
            r1 = 361(0x169, float:5.06E-43)
            boolean r0 = r3.j0(r1, r0)
            if (r0 == 0) goto L3b
            com.airbnb.epoxy.q0 r2 = r2.f47975H
            r0 = 112(0x70, float:1.57E-43)
            boolean r2 = r3.j0(r0, r2)
            if (r2 == 0) goto L33
            return
        L33:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute dismissClickListener was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L3b:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute retryClickListener was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L43:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute errorButtonMessage was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L4b:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute progress was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L53:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute statusMessage was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(com.airbnb.epoxy.AbstractC3245w r6, androidx.databinding.ViewDataBinding r7) {
            r5 = this;
            boolean r0 = r6 instanceof com.apple.android.music.C4035q0
            if (r0 != 0) goto L8
            r5.K(r7)
            return
        L8:
            com.apple.android.music.q0 r6 = (com.apple.android.music.C4035q0) r6
            java.lang.String r0 = r5.f47976k
            if (r0 == 0) goto L17
            java.lang.String r1 = r6.f47976k
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L22
            goto L1b
        L17:
            java.lang.String r0 = r6.f47976k
            if (r0 == 0) goto L22
        L1b:
            r0 = 419(0x1a3, float:5.87E-43)
            java.lang.String r1 = r5.f47976k
            r7.j0(r0, r1)
        L22:
            java.lang.Float r0 = r5.l
            if (r0 == 0) goto L2f
            java.lang.Float r1 = r6.l
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L3a
            goto L33
        L2f:
            java.lang.Float r0 = r6.l
            if (r0 == 0) goto L3a
        L33:
            r0 = 343(0x157, float:4.8E-43)
            java.lang.Float r1 = r5.l
            r7.j0(r0, r1)
        L3a:
            java.lang.String r0 = r5.f47977x
            if (r0 == 0) goto L47
            java.lang.String r1 = r6.f47977x
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L52
            goto L4b
        L47:
            java.lang.String r0 = r6.f47977x
            if (r0 == 0) goto L52
        L4b:
            r0 = 132(0x84, float:1.85E-43)
            java.lang.String r1 = r5.f47977x
            r7.j0(r0, r1)
        L52:
            com.airbnb.epoxy.q0 r0 = r5.f47978y
            r1 = 0
            r2 = 1
            if (r0 != 0) goto L5a
            r3 = r2
            goto L5b
        L5a:
            r3 = r1
        L5b:
            com.airbnb.epoxy.q0 r4 = r6.f47978y
            if (r4 != 0) goto L61
            r4 = r2
            goto L62
        L61:
            r4 = r1
        L62:
            if (r3 == r4) goto L69
            r3 = 361(0x169, float:5.06E-43)
            r7.j0(r3, r0)
        L69:
            com.airbnb.epoxy.q0 r5 = r5.f47975H
            if (r5 != 0) goto L6f
            r0 = r2
            goto L70
        L6f:
            r0 = r1
        L70:
            com.airbnb.epoxy.q0 r6 = r6.f47975H
            if (r6 != 0) goto L75
            r1 = r2
        L75:
            if (r0 == r1) goto L7c
            r6 = 112(0x70, float:1.57E-43)
            r7.j0(r6, r5)
        L7c:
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
            if (r5 != r4) goto L5
            goto L71
        L5:
            boolean r1 = r5 instanceof com.apple.android.music.C4035q0
            r2 = 0
            if (r1 != 0) goto Lc
            goto L70
        Lc:
            boolean r1 = super.equals(r5)
            if (r1 != 0) goto L14
            goto L70
        L14:
            com.apple.android.music.q0 r5 = (com.apple.android.music.C4035q0) r5
            r5.getClass()
            java.lang.String r1 = r4.f47976k
            if (r1 == 0) goto L26
            java.lang.String r3 = r5.f47976k
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L2b
            goto L70
        L26:
            java.lang.String r1 = r5.f47976k
            if (r1 == 0) goto L2b
            goto L70
        L2b:
            java.lang.Float r1 = r4.l
            if (r1 == 0) goto L38
            java.lang.Float r3 = r5.l
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L3d
            goto L70
        L38:
            java.lang.Float r1 = r5.l
            if (r1 == 0) goto L3d
            goto L70
        L3d:
            java.lang.String r1 = r4.f47977x
            if (r1 == 0) goto L4a
            java.lang.String r3 = r5.f47977x
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L4f
            goto L70
        L4a:
            java.lang.String r1 = r5.f47977x
            if (r1 == 0) goto L4f
            goto L70
        L4f:
            com.airbnb.epoxy.q0 r1 = r4.f47978y
            if (r1 != 0) goto L55
            r1 = r0
            goto L56
        L55:
            r1 = r2
        L56:
            com.airbnb.epoxy.q0 r3 = r5.f47978y
            if (r3 != 0) goto L5c
            r3 = r0
            goto L5d
        L5c:
            r3 = r2
        L5d:
            if (r1 == r3) goto L60
            goto L70
        L60:
            com.airbnb.epoxy.q0 r4 = r4.f47975H
            if (r4 != 0) goto L66
            r4 = r0
            goto L67
        L66:
            r4 = r2
        L67:
            com.airbnb.epoxy.q0 r5 = r5.f47975H
            if (r5 != 0) goto L6d
            r5 = r0
            goto L6e
        L6d:
            r5 = r2
        L6e:
            if (r4 == r5) goto L71
        L70:
            return r2
        L71:
            return r0
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
            r4 = this;
            int r0 = super.hashCode()
            r1 = 28629151(0x1b4d89f, float:6.6432393E-38)
            int r0 = r0 * r1
            java.lang.String r1 = r4.f47976k
            r2 = 0
            if (r1 == 0) goto L12
            int r1 = r1.hashCode()
            goto L13
        L12:
            r1 = r2
        L13:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.Float r1 = r4.l
            if (r1 == 0) goto L1f
            int r1 = r1.hashCode()
            goto L20
        L1f:
            r1 = r2
        L20:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r1 = r4.f47977x
            if (r1 == 0) goto L2c
            int r1 = r1.hashCode()
            goto L2d
        L2c:
            r1 = r2
        L2d:
            int r0 = r0 + r1
            int r0 = r0 * 31
            com.airbnb.epoxy.q0 r1 = r4.f47978y
            r3 = 1
            if (r1 == 0) goto L37
            r1 = r3
            goto L38
        L37:
            r1 = r2
        L38:
            int r0 = r0 + r1
            int r0 = r0 * 31
            com.airbnb.epoxy.q0 r4 = r4.f47975H
            if (r4 == 0) goto L40
            r2 = r3
        L40:
            int r0 = r0 + r2
            return r0
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
            r0 = this;
            r0 = 2131559421(0x7f0d03fd, float:1.8744186E38)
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
            java.lang.String r1 = "LibraryUpdateBannerBasicParamTypesBindingModel_{statusMessage="
            r0.<init>(r1)
            java.lang.String r1 = r2.f47976k
            r0.append(r1)
            java.lang.String r1 = ", progress="
            r0.append(r1)
            java.lang.Float r1 = r2.l
            r0.append(r1)
            java.lang.String r1 = ", errorButtonMessage="
            r0.append(r1)
            java.lang.String r1 = r2.f47977x
            r0.append(r1)
            java.lang.String r1 = ", retryClickListener="
            r0.append(r1)
            com.airbnb.epoxy.q0 r1 = r2.f47978y
            r0.append(r1)
            java.lang.String r1 = ", dismissClickListener="
            r0.append(r1)
            com.airbnb.epoxy.q0 r1 = r2.f47975H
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
