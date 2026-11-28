package com.apple.android.music;

/* JADX INFO: renamed from: com.apple.android.music.g0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class C3592g0 extends com.airbnb.epoxy.AbstractC3235l implements com.airbnb.epoxy.N<com.airbnb.epoxy.AbstractC3235l.a> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public java.lang.String f43125H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public java.lang.String f43126L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public int f43127M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public int f43128Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public java.lang.String f43129T;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public J4.C1411i1 f43130k;
    public com.apple.android.music.profiles.ArtistEpoxyController.e l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public java.lang.String f43131x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public java.lang.String f43132y;

    public C3592g0() {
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
    public final void G(float r8, float r9, int r10, int r11, com.airbnb.epoxy.AbstractC3243u r12) {
            r7 = this;
            r2 = r12
            com.airbnb.epoxy.l$a r2 = (com.airbnb.epoxy.AbstractC3235l.a) r2
            com.apple.android.music.profiles.ArtistEpoxyController$e r0 = r7.l
            if (r0 == 0) goto Lf
            r1 = r7
            r3 = r8
            r4 = r9
            r5 = r10
            r6 = r11
            r0.a(r1, r2, r3, r4, r5, r6)
        Lf:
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
            java.lang.String r1 = r2.f43131x
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L7f
            r0 = 190(0xbe, float:2.66E-43)
            java.lang.String r1 = r2.f43132y
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L77
            r0 = 460(0x1cc, float:6.45E-43)
            java.lang.String r1 = r2.f43125H
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L6f
            r0 = 26
            java.lang.String r1 = r2.f43126L
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L67
            int r0 = r2.f43127M
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1 = 431(0x1af, float:6.04E-43)
            boolean r0 = r3.j0(r1, r0)
            if (r0 == 0) goto L5f
            int r0 = r2.f43128Q
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1 = 192(0xc0, float:2.69E-43)
            boolean r0 = r3.j0(r1, r0)
            if (r0 == 0) goto L57
            r0 = 20
            java.lang.String r2 = r2.f43129T
            boolean r2 = r3.j0(r0, r2)
            if (r2 == 0) goto L4f
            return
        L4f:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute artistBadge was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L57:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute imageViewVisible was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L5f:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute textColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L67:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute artworkBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L6f:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute videoAssetUrl was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L77:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute imageUrl was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L7f:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(com.airbnb.epoxy.AbstractC3245w r3, androidx.databinding.ViewDataBinding r4) {
            r2 = this;
            boolean r0 = r3 instanceof com.apple.android.music.C3592g0
            if (r0 != 0) goto L8
            r2.K(r4)
            return
        L8:
            com.apple.android.music.g0 r3 = (com.apple.android.music.C3592g0) r3
            java.lang.String r0 = r2.f43131x
            if (r0 == 0) goto L17
            java.lang.String r1 = r3.f43131x
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L22
            goto L1b
        L17:
            java.lang.String r0 = r3.f43131x
            if (r0 == 0) goto L22
        L1b:
            r0 = 441(0x1b9, float:6.18E-43)
            java.lang.String r1 = r2.f43131x
            r4.j0(r0, r1)
        L22:
            java.lang.String r0 = r2.f43132y
            if (r0 == 0) goto L2f
            java.lang.String r1 = r3.f43132y
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L3a
            goto L33
        L2f:
            java.lang.String r0 = r3.f43132y
            if (r0 == 0) goto L3a
        L33:
            r0 = 190(0xbe, float:2.66E-43)
            java.lang.String r1 = r2.f43132y
            r4.j0(r0, r1)
        L3a:
            java.lang.String r0 = r2.f43125H
            if (r0 == 0) goto L47
            java.lang.String r1 = r3.f43125H
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L52
            goto L4b
        L47:
            java.lang.String r0 = r3.f43125H
            if (r0 == 0) goto L52
        L4b:
            r0 = 460(0x1cc, float:6.45E-43)
            java.lang.String r1 = r2.f43125H
            r4.j0(r0, r1)
        L52:
            java.lang.String r0 = r2.f43126L
            if (r0 == 0) goto L5f
            java.lang.String r1 = r3.f43126L
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L6a
            goto L63
        L5f:
            java.lang.String r0 = r3.f43126L
            if (r0 == 0) goto L6a
        L63:
            r0 = 26
            java.lang.String r1 = r2.f43126L
            r4.j0(r0, r1)
        L6a:
            int r0 = r2.f43127M
            int r1 = r3.f43127M
            if (r0 == r1) goto L79
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1 = 431(0x1af, float:6.04E-43)
            r4.j0(r1, r0)
        L79:
            int r0 = r2.f43128Q
            int r1 = r3.f43128Q
            if (r0 == r1) goto L88
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1 = 192(0xc0, float:2.69E-43)
            r4.j0(r1, r0)
        L88:
            java.lang.String r0 = r2.f43129T
            java.lang.String r3 = r3.f43129T
            if (r0 == 0) goto L95
            boolean r3 = r0.equals(r3)
            if (r3 != 0) goto L9e
            goto L97
        L95:
            if (r3 == 0) goto L9e
        L97:
            r3 = 20
            java.lang.String r2 = r2.f43129T
            r4.j0(r3, r2)
        L9e:
            return
    }

    @Override // com.airbnb.epoxy.N
    public final void b(int r2, java.lang.Object r3) {
            r1 = this;
            com.airbnb.epoxy.l$a r3 = (com.airbnb.epoxy.AbstractC3235l.a) r3
            J4.i1 r0 = r1.f43130k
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
            goto La3
        L5:
            boolean r1 = r5 instanceof com.apple.android.music.C3592g0
            r2 = 0
            if (r1 != 0) goto Lc
            goto La2
        Lc:
            boolean r1 = super.equals(r5)
            if (r1 != 0) goto L14
            goto La2
        L14:
            com.apple.android.music.g0 r5 = (com.apple.android.music.C3592g0) r5
            J4.i1 r1 = r4.f43130k
            if (r1 != 0) goto L1c
            r1 = r0
            goto L1d
        L1c:
            r1 = r2
        L1d:
            J4.i1 r3 = r5.f43130k
            if (r3 != 0) goto L23
            r3 = r0
            goto L24
        L23:
            r3 = r2
        L24:
            if (r1 == r3) goto L28
            goto La2
        L28:
            com.apple.android.music.profiles.ArtistEpoxyController$e r1 = r4.l
            if (r1 != 0) goto L2e
            r1 = r0
            goto L2f
        L2e:
            r1 = r2
        L2f:
            com.apple.android.music.profiles.ArtistEpoxyController$e r3 = r5.l
            if (r3 != 0) goto L35
            r3 = r0
            goto L36
        L35:
            r3 = r2
        L36:
            if (r1 == r3) goto L3a
            goto La2
        L3a:
            java.lang.String r1 = r4.f43131x
            if (r1 == 0) goto L48
            java.lang.String r3 = r5.f43131x
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L4d
            goto La2
        L48:
            java.lang.String r1 = r5.f43131x
            if (r1 == 0) goto L4d
            goto La2
        L4d:
            java.lang.String r1 = r4.f43132y
            if (r1 == 0) goto L5a
            java.lang.String r3 = r5.f43132y
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L5f
            goto La2
        L5a:
            java.lang.String r1 = r5.f43132y
            if (r1 == 0) goto L5f
            goto La2
        L5f:
            java.lang.String r1 = r4.f43125H
            if (r1 == 0) goto L6c
            java.lang.String r3 = r5.f43125H
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L71
            goto La2
        L6c:
            java.lang.String r1 = r5.f43125H
            if (r1 == 0) goto L71
            goto La2
        L71:
            java.lang.String r1 = r4.f43126L
            if (r1 == 0) goto L7e
            java.lang.String r3 = r5.f43126L
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L83
            goto La2
        L7e:
            java.lang.String r1 = r5.f43126L
            if (r1 == 0) goto L83
            goto La2
        L83:
            int r1 = r4.f43127M
            int r3 = r5.f43127M
            if (r1 == r3) goto L8a
            goto La2
        L8a:
            int r1 = r4.f43128Q
            int r3 = r5.f43128Q
            if (r1 == r3) goto L91
            goto La2
        L91:
            java.lang.String r4 = r4.f43129T
            if (r4 == 0) goto L9e
            java.lang.String r5 = r5.f43129T
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto La3
            goto La2
        L9e:
            java.lang.String r4 = r5.f43129T
            if (r4 == 0) goto La3
        La2:
            return r2
        La3:
            return r0
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
            r4 = this;
            int r0 = super.hashCode()
            int r0 = r0 * 31
            J4.i1 r1 = r4.f43130k
            r2 = 1
            r3 = 0
            if (r1 == 0) goto Le
            r1 = r2
            goto Lf
        Le:
            r1 = r3
        Lf:
            int r0 = r0 + r1
            int r0 = r0 * 29791
            com.apple.android.music.profiles.ArtistEpoxyController$e r1 = r4.l
            if (r1 == 0) goto L17
            goto L18
        L17:
            r2 = r3
        L18:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.String r1 = r4.f43131x
            if (r1 == 0) goto L24
            int r1 = r1.hashCode()
            goto L25
        L24:
            r1 = r3
        L25:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r1 = r4.f43132y
            if (r1 == 0) goto L31
            int r1 = r1.hashCode()
            goto L32
        L31:
            r1 = r3
        L32:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r1 = r4.f43125H
            if (r1 == 0) goto L3e
            int r1 = r1.hashCode()
            goto L3f
        L3e:
            r1 = r3
        L3f:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r1 = r4.f43126L
            if (r1 == 0) goto L4b
            int r1 = r1.hashCode()
            goto L4c
        L4b:
            r1 = r3
        L4c:
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r4.f43127M
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r4.f43128Q
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r4 = r4.f43129T
            if (r4 == 0) goto L61
            int r3 = r4.hashCode()
        L61:
            int r0 = r0 + r3
            return r0
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
            r0 = this;
            r0 = 2131559345(0x7f0d03b1, float:1.8744031E38)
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
            java.lang.String r1 = "HeaderPageHParamBasicTypesBindingModel_{title="
            r0.<init>(r1)
            java.lang.String r1 = r2.f43131x
            r0.append(r1)
            java.lang.String r1 = ", imageUrl="
            r0.append(r1)
            java.lang.String r1 = r2.f43132y
            r0.append(r1)
            java.lang.String r1 = ", videoAssetUrl="
            r0.append(r1)
            java.lang.String r1 = r2.f43125H
            r0.append(r1)
            java.lang.String r1 = ", artworkBGColor="
            r0.append(r1)
            java.lang.String r1 = r2.f43126L
            r0.append(r1)
            java.lang.String r1 = ", textColor="
            r0.append(r1)
            int r1 = r2.f43127M
            r0.append(r1)
            java.lang.String r1 = ", imageViewVisible="
            r0.append(r1)
            int r1 = r2.f43128Q
            r0.append(r1)
            java.lang.String r1 = ", artistBadge="
            r0.append(r1)
            java.lang.String r1 = r2.f43129T
            r0.append(r1)
            java.lang.String r1 = "}"
            r0.append(r1)
            java.lang.String r2 = super.toString()
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final void w(float r8, float r9, int r10, int r11, java.lang.Object r12) {
            r7 = this;
            r2 = r12
            com.airbnb.epoxy.l$a r2 = (com.airbnb.epoxy.AbstractC3235l.a) r2
            com.apple.android.music.profiles.ArtistEpoxyController$e r0 = r7.l
            if (r0 == 0) goto Lf
            r1 = r7
            r3 = r8
            r4 = r9
            r5 = r10
            r6 = r11
            r0.a(r1, r2, r3, r4, r5, r6)
        Lf:
            return
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void x(int r1, java.lang.Object r2) {
            r0 = this;
            com.airbnb.epoxy.l$a r2 = (com.airbnb.epoxy.AbstractC3235l.a) r2
            return
    }
}
