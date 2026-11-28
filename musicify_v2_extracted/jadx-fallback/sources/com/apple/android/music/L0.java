package com.apple.android.music;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class L0 extends com.airbnb.epoxy.AbstractC3235l implements com.airbnb.epoxy.N<com.airbnb.epoxy.AbstractC3235l.a> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public java.lang.Boolean f38076k;
    public java.lang.Integer l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public java.lang.String f38077x;

    public L0() {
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
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r1 = 216(0xd8, float:3.03E-43)
            boolean r0 = r3.j0(r1, r0)
            if (r0 == 0) goto L62
            r0 = 211(0xd3, float:2.96E-43)
            java.lang.Boolean r1 = r2.f38076k
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L5a
            r0 = 26
            java.lang.Integer r1 = r2.l
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L52
            r0 = 119(0x77, float:1.67E-43)
            java.lang.String r2 = r2.f38077x
            boolean r2 = r3.j0(r0, r2)
            if (r2 == 0) goto L4a
            r2 = 358(0x166, float:5.02E-43)
            r0 = 0
            boolean r2 = r3.j0(r2, r0)
            if (r2 == 0) goto L42
            r2 = 96
            boolean r2 = r3.j0(r2, r0)
            if (r2 == 0) goto L3a
            return
        L3a:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute copyright was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L42:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute releaseDate was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L4a:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute duration was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L52:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute artworkBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L5a:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute isDarkArtwork was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L62:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute isDigitalMaster was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(com.airbnb.epoxy.AbstractC3245w r3, androidx.databinding.ViewDataBinding r4) {
            r2 = this;
            boolean r0 = r3 instanceof com.apple.android.music.L0
            if (r0 != 0) goto L8
            r2.K(r4)
            return
        L8:
            com.apple.android.music.L0 r3 = (com.apple.android.music.L0) r3
            java.lang.Boolean r0 = r2.f38076k
            if (r0 == 0) goto L17
            java.lang.Boolean r1 = r3.f38076k
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L22
            goto L1b
        L17:
            java.lang.Boolean r0 = r3.f38076k
            if (r0 == 0) goto L22
        L1b:
            r0 = 211(0xd3, float:2.96E-43)
            java.lang.Boolean r1 = r2.f38076k
            r4.j0(r0, r1)
        L22:
            java.lang.Integer r0 = r2.l
            if (r0 == 0) goto L2f
            java.lang.Integer r1 = r3.l
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L3a
            goto L33
        L2f:
            java.lang.Integer r0 = r3.l
            if (r0 == 0) goto L3a
        L33:
            r0 = 26
            java.lang.Integer r1 = r2.l
            r4.j0(r0, r1)
        L3a:
            java.lang.String r0 = r2.f38077x
            java.lang.String r3 = r3.f38077x
            if (r0 == 0) goto L47
            boolean r3 = r0.equals(r3)
            if (r3 != 0) goto L50
            goto L49
        L47:
            if (r3 == 0) goto L50
        L49:
            r3 = 119(0x77, float:1.67E-43)
            java.lang.String r2 = r2.f38077x
            r4.j0(r3, r2)
        L50:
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
            boolean r1 = r5 instanceof com.apple.android.music.L0
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            boolean r1 = super.equals(r5)
            if (r1 != 0) goto L11
            return r2
        L11:
            com.apple.android.music.L0 r5 = (com.apple.android.music.L0) r5
            r5.getClass()
            java.lang.Boolean r1 = r4.f38076k
            if (r1 == 0) goto L23
            java.lang.Boolean r3 = r5.f38076k
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L28
            goto L27
        L23:
            java.lang.Boolean r1 = r5.f38076k
            if (r1 == 0) goto L28
        L27:
            return r2
        L28:
            java.lang.Integer r1 = r4.l
            if (r1 == 0) goto L35
            java.lang.Integer r3 = r5.l
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L3a
            goto L39
        L35:
            java.lang.Integer r1 = r5.l
            if (r1 == 0) goto L3a
        L39:
            return r2
        L3a:
            java.lang.String r4 = r4.f38077x
            if (r4 == 0) goto L47
            java.lang.String r5 = r5.f38077x
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L4c
            goto L4b
        L47:
            java.lang.String r4 = r5.f38077x
            if (r4 == 0) goto L4c
        L4b:
            return r2
        L4c:
            return r0
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
            r3 = this;
            int r0 = super.hashCode()
            r1 = 887503681(0x34e63b41, float:4.288395E-7)
            int r0 = r0 * r1
            java.lang.Boolean r1 = r3.f38076k
            r2 = 0
            if (r1 == 0) goto L12
            int r1 = r1.hashCode()
            goto L13
        L12:
            r1 = r2
        L13:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.Integer r1 = r3.l
            if (r1 == 0) goto L1f
            int r1 = r1.hashCode()
            goto L20
        L1f:
            r1 = r2
        L20:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r3 = r3.f38077x
            if (r3 == 0) goto L2b
            int r2 = r3.hashCode()
        L2b:
            int r0 = r0 + r2
            int r0 = r0 * 961
            return r0
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
            r0 = this;
            r0 = 2131559603(0x7f0d04b3, float:1.8744555E38)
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
            java.lang.String r1 = "PlaylistPageFooterBindingModel_{isDigitalMaster=false, isDarkArtwork="
            r0.<init>(r1)
            java.lang.Boolean r1 = r2.f38076k
            r0.append(r1)
            java.lang.String r1 = ", artworkBGColor="
            r0.append(r1)
            java.lang.Integer r1 = r2.l
            r0.append(r1)
            java.lang.String r1 = ", duration="
            r0.append(r1)
            java.lang.String r1 = r2.f38077x
            r0.append(r1)
            java.lang.String r1 = ", releaseDate=null, copyright=null}"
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
