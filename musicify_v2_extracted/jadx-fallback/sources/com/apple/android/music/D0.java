package com.apple.android.music;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class D0 extends com.airbnb.epoxy.AbstractC3235l implements com.airbnb.epoxy.N<com.airbnb.epoxy.AbstractC3235l.a> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public java.lang.String f37943k;
    public com.airbnb.epoxy.q0 l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public java.lang.Boolean f37944x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public java.lang.Integer f37945y;

    public D0() {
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
            r0 = 114(0x72, float:1.6E-43)
            java.lang.String r1 = r2.f37943k
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L52
            r0 = 183(0xb7, float:2.56E-43)
            r1 = 0
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L4a
            com.airbnb.epoxy.q0 r0 = r2.l
            r1 = 79
            boolean r0 = r3.j0(r1, r0)
            if (r0 == 0) goto L42
            r0 = 211(0xd3, float:2.96E-43)
            java.lang.Boolean r1 = r2.f37944x
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L3a
            r0 = 26
            java.lang.Integer r2 = r2.f37945y
            boolean r2 = r3.j0(r0, r2)
            if (r2 == 0) goto L32
            return
        L32:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute artworkBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L3a:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute isDarkArtwork was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L42:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute clickListener was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L4a:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute horizontalPaddingOverride was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L52:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute displayText was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(com.airbnb.epoxy.AbstractC3245w r6, androidx.databinding.ViewDataBinding r7) {
            r5 = this;
            boolean r0 = r6 instanceof com.apple.android.music.D0
            if (r0 != 0) goto L8
            r5.K(r7)
            return
        L8:
            com.apple.android.music.D0 r6 = (com.apple.android.music.D0) r6
            java.lang.String r0 = r5.f37943k
            if (r0 == 0) goto L17
            java.lang.String r1 = r6.f37943k
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L22
            goto L1b
        L17:
            java.lang.String r0 = r6.f37943k
            if (r0 == 0) goto L22
        L1b:
            r0 = 114(0x72, float:1.6E-43)
            java.lang.String r1 = r5.f37943k
            r7.j0(r0, r1)
        L22:
            com.airbnb.epoxy.q0 r0 = r5.l
            r1 = 0
            r2 = 1
            if (r0 != 0) goto L2a
            r3 = r2
            goto L2b
        L2a:
            r3 = r1
        L2b:
            com.airbnb.epoxy.q0 r4 = r6.l
            if (r4 != 0) goto L30
            r1 = r2
        L30:
            if (r3 == r1) goto L37
            r1 = 79
            r7.j0(r1, r0)
        L37:
            java.lang.Boolean r0 = r5.f37944x
            if (r0 == 0) goto L44
            java.lang.Boolean r1 = r6.f37944x
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L4f
            goto L48
        L44:
            java.lang.Boolean r0 = r6.f37944x
            if (r0 == 0) goto L4f
        L48:
            r0 = 211(0xd3, float:2.96E-43)
            java.lang.Boolean r1 = r5.f37944x
            r7.j0(r0, r1)
        L4f:
            java.lang.Integer r0 = r5.f37945y
            java.lang.Integer r6 = r6.f37945y
            if (r0 == 0) goto L5c
            boolean r6 = r0.equals(r6)
            if (r6 != 0) goto L65
            goto L5e
        L5c:
            if (r6 == 0) goto L65
        L5e:
            r6 = 26
            java.lang.Integer r5 = r5.f37945y
            r7.j0(r6, r5)
        L65:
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
            goto L5e
        L5:
            boolean r1 = r5 instanceof com.apple.android.music.D0
            r2 = 0
            if (r1 != 0) goto Lb
            goto L5d
        Lb:
            boolean r1 = super.equals(r5)
            if (r1 != 0) goto L12
            goto L5d
        L12:
            com.apple.android.music.D0 r5 = (com.apple.android.music.D0) r5
            r5.getClass()
            java.lang.String r1 = r4.f37943k
            if (r1 == 0) goto L24
            java.lang.String r3 = r5.f37943k
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L29
            goto L5d
        L24:
            java.lang.String r1 = r5.f37943k
            if (r1 == 0) goto L29
            goto L5d
        L29:
            com.airbnb.epoxy.q0 r1 = r4.l
            if (r1 != 0) goto L2f
            r1 = r0
            goto L30
        L2f:
            r1 = r2
        L30:
            com.airbnb.epoxy.q0 r3 = r5.l
            if (r3 != 0) goto L36
            r3 = r0
            goto L37
        L36:
            r3 = r2
        L37:
            if (r1 == r3) goto L3a
            goto L5d
        L3a:
            java.lang.Boolean r1 = r4.f37944x
            if (r1 == 0) goto L47
            java.lang.Boolean r3 = r5.f37944x
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L4c
            goto L5d
        L47:
            java.lang.Boolean r1 = r5.f37944x
            if (r1 == 0) goto L4c
            goto L5d
        L4c:
            java.lang.Integer r4 = r4.f37945y
            if (r4 == 0) goto L59
            java.lang.Integer r5 = r5.f37945y
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L5e
            goto L5d
        L59:
            java.lang.Integer r4 = r5.f37945y
            if (r4 == 0) goto L5e
        L5d:
            return r2
        L5e:
            return r0
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
            r3 = this;
            int r0 = super.hashCode()
            r1 = 28629151(0x1b4d89f, float:6.6432393E-38)
            int r0 = r0 * r1
            java.lang.String r1 = r3.f37943k
            r2 = 0
            if (r1 == 0) goto L12
            int r1 = r1.hashCode()
            goto L13
        L12:
            r1 = r2
        L13:
            int r0 = r0 + r1
            int r0 = r0 * 961
            com.airbnb.epoxy.q0 r1 = r3.l
            if (r1 == 0) goto L1c
            r1 = 1
            goto L1d
        L1c:
            r1 = r2
        L1d:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.Boolean r1 = r3.f37944x
            if (r1 == 0) goto L29
            int r1 = r1.hashCode()
            goto L2a
        L29:
            r1 = r2
        L2a:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.Integer r3 = r3.f37945y
            if (r3 == 0) goto L35
            int r2 = r3.hashCode()
        L35:
            int r0 = r0 + r2
            return r0
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
            r0 = this;
            r0 = 2131559548(0x7f0d047c, float:1.8744443E38)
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
            java.lang.String r1 = "NewPlaylistAddMusicBindingModel_{displayText="
            r0.<init>(r1)
            java.lang.String r1 = r2.f37943k
            r0.append(r1)
            java.lang.String r1 = ", horizontalPaddingOverride=null, clickListener="
            r0.append(r1)
            com.airbnb.epoxy.q0 r1 = r2.l
            r0.append(r1)
            java.lang.String r1 = ", isDarkArtwork="
            r0.append(r1)
            java.lang.Boolean r1 = r2.f37944x
            r0.append(r1)
            java.lang.String r1 = ", artworkBGColor="
            r0.append(r1)
            java.lang.Integer r1 = r2.f37945y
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
