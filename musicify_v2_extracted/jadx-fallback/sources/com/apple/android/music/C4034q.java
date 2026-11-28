package com.apple.android.music;

/* JADX INFO: renamed from: com.apple.android.music.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C4034q extends com.airbnb.epoxy.AbstractC3235l implements com.airbnb.epoxy.N<com.airbnb.epoxy.AbstractC3235l.a> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public java.lang.String f47968H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public java.lang.String f47969L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public java.lang.Integer f47970M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public java.util.ArrayList f47971Q;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f47972k;
    public java.lang.Boolean l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public java.lang.Integer f47973x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public java.lang.String f47974y;

    public C4034q() {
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
            boolean r0 = r2.f47972k
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r1 = 216(0xd8, float:3.03E-43)
            boolean r0 = r3.j0(r1, r0)
            if (r0 == 0) goto L8d
            r0 = 211(0xd3, float:2.96E-43)
            java.lang.Boolean r1 = r2.l
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L85
            r0 = 26
            java.lang.Integer r1 = r2.f47973x
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L7d
            r0 = 119(0x77, float:1.67E-43)
            java.lang.String r1 = r2.f47974y
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L75
            r0 = 358(0x166, float:5.02E-43)
            java.lang.String r1 = r2.f47968H
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L6d
            r0 = 96
            java.lang.String r1 = r2.f47969L
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L65
            r0 = 308(0x134, float:4.32E-43)
            java.lang.Integer r1 = r2.f47970M
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L5d
            java.util.ArrayList r2 = r2.f47971Q
            r0 = 268(0x10c, float:3.76E-43)
            boolean r2 = r3.j0(r0, r2)
            if (r2 == 0) goto L55
            return
        L55:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute labelViews was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L5d:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute numOfItems was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L65:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute copyright was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L6d:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute releaseDate was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L75:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute duration was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L7d:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute artworkBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L85:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute isDarkArtwork was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L8d:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute isDigitalMaster was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(com.airbnb.epoxy.AbstractC3245w r4, androidx.databinding.ViewDataBinding r5) {
            r3 = this;
            boolean r0 = r4 instanceof com.apple.android.music.C4034q
            if (r0 != 0) goto L8
            r3.K(r5)
            return
        L8:
            com.apple.android.music.q r4 = (com.apple.android.music.C4034q) r4
            boolean r0 = r3.f47972k
            boolean r1 = r4.f47972k
            if (r0 == r1) goto L19
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r1 = 216(0xd8, float:3.03E-43)
            r5.j0(r1, r0)
        L19:
            java.lang.Boolean r0 = r3.l
            if (r0 == 0) goto L26
            java.lang.Boolean r1 = r4.l
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L31
            goto L2a
        L26:
            java.lang.Boolean r0 = r4.l
            if (r0 == 0) goto L31
        L2a:
            r0 = 211(0xd3, float:2.96E-43)
            java.lang.Boolean r1 = r3.l
            r5.j0(r0, r1)
        L31:
            java.lang.Integer r0 = r3.f47973x
            if (r0 == 0) goto L3e
            java.lang.Integer r1 = r4.f47973x
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L49
            goto L42
        L3e:
            java.lang.Integer r0 = r4.f47973x
            if (r0 == 0) goto L49
        L42:
            r0 = 26
            java.lang.Integer r1 = r3.f47973x
            r5.j0(r0, r1)
        L49:
            java.lang.String r0 = r3.f47974y
            if (r0 == 0) goto L56
            java.lang.String r1 = r4.f47974y
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L61
            goto L5a
        L56:
            java.lang.String r0 = r4.f47974y
            if (r0 == 0) goto L61
        L5a:
            r0 = 119(0x77, float:1.67E-43)
            java.lang.String r1 = r3.f47974y
            r5.j0(r0, r1)
        L61:
            java.lang.String r0 = r3.f47968H
            if (r0 == 0) goto L6e
            java.lang.String r1 = r4.f47968H
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L79
            goto L72
        L6e:
            java.lang.String r0 = r4.f47968H
            if (r0 == 0) goto L79
        L72:
            r0 = 358(0x166, float:5.02E-43)
            java.lang.String r1 = r3.f47968H
            r5.j0(r0, r1)
        L79:
            java.lang.String r0 = r3.f47969L
            if (r0 == 0) goto L86
            java.lang.String r1 = r4.f47969L
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L91
            goto L8a
        L86:
            java.lang.String r0 = r4.f47969L
            if (r0 == 0) goto L91
        L8a:
            r0 = 96
            java.lang.String r1 = r3.f47969L
            r5.j0(r0, r1)
        L91:
            java.lang.Integer r0 = r3.f47970M
            if (r0 == 0) goto L9e
            java.lang.Integer r1 = r4.f47970M
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto La9
            goto La2
        L9e:
            java.lang.Integer r0 = r4.f47970M
            if (r0 == 0) goto La9
        La2:
            r0 = 308(0x134, float:4.32E-43)
            java.lang.Integer r1 = r3.f47970M
            r5.j0(r0, r1)
        La9:
            java.util.ArrayList r3 = r3.f47971Q
            r0 = 0
            r1 = 1
            if (r3 != 0) goto Lb1
            r2 = r1
            goto Lb2
        Lb1:
            r2 = r0
        Lb2:
            java.util.ArrayList r4 = r4.f47971Q
            if (r4 != 0) goto Lb7
            r0 = r1
        Lb7:
            if (r2 == r0) goto Lbe
            r4 = 268(0x10c, float:3.76E-43)
            r5.j0(r4, r3)
        Lbe:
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
            goto La2
        L5:
            boolean r1 = r5 instanceof com.apple.android.music.C4034q
            r2 = 0
            if (r1 != 0) goto Lc
            goto La1
        Lc:
            boolean r1 = super.equals(r5)
            if (r1 != 0) goto L14
            goto La1
        L14:
            com.apple.android.music.q r5 = (com.apple.android.music.C4034q) r5
            r5.getClass()
            boolean r1 = r4.f47972k
            boolean r3 = r5.f47972k
            if (r1 == r3) goto L21
            goto La1
        L21:
            java.lang.Boolean r1 = r4.l
            if (r1 == 0) goto L2f
            java.lang.Boolean r3 = r5.l
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L35
            goto La1
        L2f:
            java.lang.Boolean r1 = r5.l
            if (r1 == 0) goto L35
            goto La1
        L35:
            java.lang.Integer r1 = r4.f47973x
            if (r1 == 0) goto L43
            java.lang.Integer r3 = r5.f47973x
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L49
            goto La1
        L43:
            java.lang.Integer r1 = r5.f47973x
            if (r1 == 0) goto L49
            goto La1
        L49:
            java.lang.String r1 = r4.f47974y
            if (r1 == 0) goto L56
            java.lang.String r3 = r5.f47974y
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L5b
            goto La1
        L56:
            java.lang.String r1 = r5.f47974y
            if (r1 == 0) goto L5b
            goto La1
        L5b:
            java.lang.String r1 = r4.f47968H
            if (r1 == 0) goto L68
            java.lang.String r3 = r5.f47968H
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L6d
            goto La1
        L68:
            java.lang.String r1 = r5.f47968H
            if (r1 == 0) goto L6d
            goto La1
        L6d:
            java.lang.String r1 = r4.f47969L
            if (r1 == 0) goto L7a
            java.lang.String r3 = r5.f47969L
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L7f
            goto La1
        L7a:
            java.lang.String r1 = r5.f47969L
            if (r1 == 0) goto L7f
            goto La1
        L7f:
            java.lang.Integer r1 = r4.f47970M
            if (r1 == 0) goto L8c
            java.lang.Integer r3 = r5.f47970M
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L91
            goto La1
        L8c:
            java.lang.Integer r1 = r5.f47970M
            if (r1 == 0) goto L91
            goto La1
        L91:
            java.util.ArrayList r4 = r4.f47971Q
            if (r4 != 0) goto L97
            r4 = r0
            goto L98
        L97:
            r4 = r2
        L98:
            java.util.ArrayList r5 = r5.f47971Q
            if (r5 != 0) goto L9e
            r5 = r0
            goto L9f
        L9e:
            r5 = r2
        L9f:
            if (r4 == r5) goto La2
        La1:
            return r2
        La2:
            return r0
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
            r3 = this;
            int r0 = super.hashCode()
            r1 = 28629151(0x1b4d89f, float:6.6432393E-38)
            int r0 = r0 * r1
            boolean r1 = r3.f47972k
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.Boolean r1 = r3.l
            r2 = 0
            if (r1 == 0) goto L17
            int r1 = r1.hashCode()
            goto L18
        L17:
            r1 = r2
        L18:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.Integer r1 = r3.f47973x
            if (r1 == 0) goto L24
            int r1 = r1.hashCode()
            goto L25
        L24:
            r1 = r2
        L25:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r1 = r3.f47974y
            if (r1 == 0) goto L31
            int r1 = r1.hashCode()
            goto L32
        L31:
            r1 = r2
        L32:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r1 = r3.f47968H
            if (r1 == 0) goto L3e
            int r1 = r1.hashCode()
            goto L3f
        L3e:
            r1 = r2
        L3f:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r1 = r3.f47969L
            if (r1 == 0) goto L4b
            int r1 = r1.hashCode()
            goto L4c
        L4b:
            r1 = r2
        L4c:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.Integer r1 = r3.f47970M
            if (r1 == 0) goto L58
            int r1 = r1.hashCode()
            goto L59
        L58:
            r1 = r2
        L59:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.util.ArrayList r3 = r3.f47971Q
            if (r3 == 0) goto L61
            r2 = 1
        L61:
            int r0 = r0 + r2
            return r0
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
            r0 = this;
            r0 = 2131558482(0x7f0d0052, float:1.8742281E38)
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
            java.lang.String r1 = "AlbumPageFooterBindingModel_{isDigitalMaster="
            r0.<init>(r1)
            boolean r1 = r2.f47972k
            r0.append(r1)
            java.lang.String r1 = ", isDarkArtwork="
            r0.append(r1)
            java.lang.Boolean r1 = r2.l
            r0.append(r1)
            java.lang.String r1 = ", artworkBGColor="
            r0.append(r1)
            java.lang.Integer r1 = r2.f47973x
            r0.append(r1)
            java.lang.String r1 = ", duration="
            r0.append(r1)
            java.lang.String r1 = r2.f47974y
            r0.append(r1)
            java.lang.String r1 = ", releaseDate="
            r0.append(r1)
            java.lang.String r1 = r2.f47968H
            r0.append(r1)
            java.lang.String r1 = ", copyright="
            r0.append(r1)
            java.lang.String r1 = r2.f47969L
            r0.append(r1)
            java.lang.String r1 = ", numOfItems="
            r0.append(r1)
            java.lang.Integer r1 = r2.f47970M
            r0.append(r1)
            java.lang.String r1 = ", labelViews="
            r0.append(r1)
            java.util.ArrayList r1 = r2.f47971Q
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
