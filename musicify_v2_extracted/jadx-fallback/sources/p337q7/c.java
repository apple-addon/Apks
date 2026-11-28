package p337q7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class c extends p337q7.b implements com.airbnb.epoxy.N<p337q7.a> {

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public com.apple.android.music.common.actionsheet.a0 f69439l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public G4.A f69440m0;

    @Override // p337q7.b, com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void A(java.lang.Object r1) {
            r0 = this;
            q7.a r1 = (p337q7.a) r1
            r0.S(r1)
            return
    }

    @Override // com.airbnb.epoxy.D
    public final com.airbnb.epoxy.AbstractC3243u D(android.view.ViewGroup r1) {
            r0 = this;
            q7.a r0 = new q7.a
            r0.<init>()
            return r0
    }

    @Override // com.airbnb.epoxy.D
    public final /* bridge */ /* synthetic */ void G(float r1, float r2, int r3, int r4, com.airbnb.epoxy.AbstractC3243u r5) {
            r0 = this;
            q7.a r5 = (p337q7.a) r5
            return
    }

    @Override // com.airbnb.epoxy.D
    public final /* bridge */ /* synthetic */ void H(int r1, com.airbnb.epoxy.AbstractC3243u r2) {
            r0 = this;
            q7.a r2 = (p337q7.a) r2
            return
    }

    @Override // p337q7.b, com.airbnb.epoxy.D
    public final /* bridge */ /* synthetic */ void I(com.airbnb.epoxy.AbstractC3243u r1) {
            r0 = this;
            q7.a r1 = (p337q7.a) r1
            r0.S(r1)
            return
    }

    @Override // p337q7.b
    public final boolean L() {
            r0 = this;
            boolean r0 = r0.f69419U
            return r0
    }

    @Override // p337q7.b
    public final boolean M() {
            r0 = this;
            boolean r0 = r0.f69421W
            return r0
    }

    @Override // p337q7.b
    public final boolean N() {
            r0 = this;
            boolean r0 = r0.f69429e0
            return r0
    }

    @Override // p337q7.b
    public final boolean O() {
            r0 = this;
            boolean r0 = r0.f69423Y
            return r0
    }

    @Override // p337q7.b
    public final boolean P() {
            r0 = this;
            boolean r0 = r0.f69426b0
            return r0
    }

    @Override // p337q7.b
    public final boolean Q() {
            r0 = this;
            boolean r0 = r0.f69420V
            return r0
    }

    @Override // p337q7.b
    public final boolean R() {
            r0 = this;
            boolean r0 = r0.f69428d0
            return r0
    }

    @Override // p337q7.b
    public final void S(p337q7.a r2) {
            r1 = this;
            super.S(r2)
            G4.A r0 = r1.f69440m0
            if (r0 == 0) goto La
            com.apple.android.music.collection.mediaapi.controller.AlbumPageController.x(r1, r2)
        La:
            return
    }

    @Override // com.airbnb.epoxy.N
    public final void b(int r2, java.lang.Object r3) {
            r1 = this;
            q7.a r3 = (p337q7.a) r3
            com.apple.android.music.common.actionsheet.a0 r0 = r1.f69439l0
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
            q7.a r2 = (p337q7.a) r2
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
            goto L146
        L5:
            boolean r1 = r5 instanceof p337q7.c
            r2 = 0
            if (r1 != 0) goto Lc
            goto L145
        Lc:
            boolean r1 = super.equals(r5)
            if (r1 != 0) goto L14
            goto L145
        L14:
            q7.c r5 = (p337q7.c) r5
            com.apple.android.music.common.actionsheet.a0 r1 = r4.f69439l0
            if (r1 != 0) goto L1c
            r1 = r0
            goto L1d
        L1c:
            r1 = r2
        L1d:
            com.apple.android.music.common.actionsheet.a0 r3 = r5.f69439l0
            if (r3 != 0) goto L23
            r3 = r0
            goto L24
        L23:
            r3 = r2
        L24:
            if (r1 == r3) goto L28
            goto L145
        L28:
            G4.A r1 = r4.f69440m0
            if (r1 != 0) goto L2e
            r1 = r0
            goto L2f
        L2e:
            r1 = r2
        L2f:
            G4.A r3 = r5.f69440m0
            if (r3 != 0) goto L35
            r3 = r0
            goto L36
        L35:
            r3 = r2
        L36:
            if (r1 == r3) goto L3a
            goto L145
        L3a:
            java.lang.String r1 = r4.l
            if (r1 == 0) goto L48
            java.lang.String r3 = r5.l
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L4e
            goto L145
        L48:
            java.lang.String r1 = r5.l
            if (r1 == 0) goto L4e
            goto L145
        L4e:
            java.lang.String r1 = r4.f69437x
            if (r1 == 0) goto L5c
            java.lang.String r3 = r5.f69437x
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L62
            goto L145
        L5c:
            java.lang.String r1 = r5.f69437x
            if (r1 == 0) goto L62
            goto L145
        L62:
            boolean r1 = r4.f69438y
            boolean r3 = r5.f69438y
            if (r1 == r3) goto L6a
            goto L145
        L6a:
            boolean r1 = r4.f69414H
            boolean r3 = r5.f69414H
            if (r1 == r3) goto L72
            goto L145
        L72:
            java.lang.String r1 = r4.f69415L
            if (r1 == 0) goto L80
            java.lang.String r3 = r5.f69415L
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L86
            goto L145
        L80:
            java.lang.String r1 = r5.f69415L
            if (r1 == 0) goto L86
            goto L145
        L86:
            java.lang.String r1 = r4.f69416M
            if (r1 == 0) goto L94
            java.lang.String r3 = r5.f69416M
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L9a
            goto L145
        L94:
            java.lang.String r1 = r5.f69416M
            if (r1 == 0) goto L9a
            goto L145
        L9a:
            java.lang.String r1 = r4.f69417Q
            if (r1 == 0) goto La8
            java.lang.String r3 = r5.f69417Q
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto Lae
            goto L145
        La8:
            java.lang.String r1 = r5.f69417Q
            if (r1 == 0) goto Lae
            goto L145
        Lae:
            boolean r1 = r4.f69418T
            boolean r3 = r5.f69418T
            if (r1 == r3) goto Lb6
            goto L145
        Lb6:
            boolean r1 = r4.f69419U
            boolean r3 = r5.f69419U
            if (r1 == r3) goto Lbe
            goto L145
        Lbe:
            boolean r1 = r4.f69420V
            boolean r3 = r5.f69420V
            if (r1 == r3) goto Lc6
            goto L145
        Lc6:
            boolean r1 = r4.f69421W
            boolean r3 = r5.f69421W
            if (r1 == r3) goto Lce
            goto L145
        Lce:
            boolean r1 = r4.f69422X
            boolean r3 = r5.f69422X
            if (r1 == r3) goto Ld6
            goto L145
        Ld6:
            boolean r1 = r4.f69423Y
            boolean r3 = r5.f69423Y
            if (r1 == r3) goto Lde
            goto L145
        Lde:
            int r1 = r4.f69424Z
            int r3 = r5.f69424Z
            if (r1 == r3) goto Le6
            goto L145
        Le6:
            float r1 = r5.f69425a0
            float r3 = r4.f69425a0
            int r1 = java.lang.Float.compare(r1, r3)
            if (r1 == 0) goto Lf2
            goto L145
        Lf2:
            boolean r1 = r4.f69426b0
            boolean r3 = r5.f69426b0
            if (r1 == r3) goto Lf9
            goto L145
        Lf9:
            float r1 = r5.f69427c0
            float r3 = r4.f69427c0
            int r1 = java.lang.Float.compare(r1, r3)
            if (r1 == 0) goto L104
            goto L145
        L104:
            boolean r1 = r4.f69428d0
            boolean r3 = r5.f69428d0
            if (r1 == r3) goto L10b
            goto L145
        L10b:
            boolean r1 = r4.f69429e0
            boolean r3 = r5.f69429e0
            if (r1 == r3) goto L112
            goto L145
        L112:
            m7.f r1 = r4.f69430f0
            if (r1 == 0) goto L11f
            m7.f r3 = r5.f69430f0
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L124
            goto L145
        L11f:
            m7.f r1 = r5.f69430f0
            if (r1 == 0) goto L124
            goto L145
        L124:
            com.airbnb.epoxy.q0 r1 = r4.f69431g0
            if (r1 != 0) goto L12a
            r1 = r0
            goto L12b
        L12a:
            r1 = r2
        L12b:
            com.airbnb.epoxy.q0 r3 = r5.f69431g0
            if (r3 != 0) goto L131
            r3 = r0
            goto L132
        L131:
            r3 = r2
        L132:
            if (r1 == r3) goto L135
            goto L145
        L135:
            com.airbnb.epoxy.q0 r4 = r4.f69432h0
            if (r4 != 0) goto L13b
            r4 = r0
            goto L13c
        L13b:
            r4 = r2
        L13c:
            com.airbnb.epoxy.q0 r5 = r5.f69432h0
            if (r5 != 0) goto L142
            r5 = r0
            goto L143
        L142:
            r5 = r2
        L143:
            if (r4 == r5) goto L146
        L145:
            return r2
        L146:
            return r0
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
            r6 = this;
            int r0 = super.hashCode()
            int r0 = r0 * 31
            com.apple.android.music.common.actionsheet.a0 r1 = r6.f69439l0
            r2 = 1
            r3 = 0
            if (r1 == 0) goto Le
            r1 = r2
            goto Lf
        Le:
            r1 = r3
        Lf:
            int r0 = r0 + r1
            int r0 = r0 * 31
            G4.A r1 = r6.f69440m0
            if (r1 == 0) goto L18
            r1 = r2
            goto L19
        L18:
            r1 = r3
        L19:
            int r0 = r0 + r1
            int r0 = r0 * 29791
            java.lang.String r1 = r6.l
            if (r1 == 0) goto L25
            int r1 = r1.hashCode()
            goto L26
        L25:
            r1 = r3
        L26:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r1 = r6.f69437x
            if (r1 == 0) goto L32
            int r1 = r1.hashCode()
            goto L33
        L32:
            r1 = r3
        L33:
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r1 = r6.f69438y
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r1 = r6.f69414H
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r1 = r6.f69415L
            if (r1 == 0) goto L49
            int r1 = r1.hashCode()
            goto L4a
        L49:
            r1 = r3
        L4a:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r1 = r6.f69416M
            if (r1 == 0) goto L56
            int r1 = r1.hashCode()
            goto L57
        L56:
            r1 = r3
        L57:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r1 = r6.f69417Q
            if (r1 == 0) goto L63
            int r1 = r1.hashCode()
            goto L64
        L63:
            r1 = r3
        L64:
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r1 = r6.f69418T
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r1 = r6.f69419U
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r1 = r6.f69420V
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r1 = r6.f69421W
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r1 = r6.f69422X
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r1 = r6.f69423Y
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r6.f69424Z
            int r0 = r0 + r1
            int r0 = r0 * 31
            float r1 = r6.f69425a0
            r4 = 0
            int r5 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r5 == 0) goto L96
            int r1 = java.lang.Float.floatToIntBits(r1)
            goto L97
        L96:
            r1 = r3
        L97:
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r1 = r6.f69426b0
            int r0 = r0 + r1
            int r0 = r0 * 31
            float r1 = r6.f69427c0
            int r4 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r4 == 0) goto Laa
            int r1 = java.lang.Float.floatToIntBits(r1)
            goto Lab
        Laa:
            r1 = r3
        Lab:
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r1 = r6.f69428d0
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r1 = r6.f69429e0
            int r0 = r0 + r1
            int r0 = r0 * 31
            m7.f r1 = r6.f69430f0
            if (r1 == 0) goto Lc1
            int r1 = r1.hashCode()
            goto Lc2
        Lc1:
            r1 = r3
        Lc2:
            int r0 = r0 + r1
            int r0 = r0 * 31
            com.airbnb.epoxy.q0 r1 = r6.f69431g0
            if (r1 == 0) goto Lcb
            r1 = r2
            goto Lcc
        Lcb:
            r1 = r3
        Lcc:
            int r0 = r0 + r1
            int r0 = r0 * 31
            com.airbnb.epoxy.q0 r6 = r6.f69432h0
            if (r6 == 0) goto Ld4
            goto Ld5
        Ld4:
            r2 = r3
        Ld5:
            int r0 = r0 + r2
            return r0
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
            r0 = this;
            r0 = 2131558770(0x7f0d0172, float:1.8742865E38)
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
            java.lang.String r1 = "CollectionAlbumItemViewHolder_{itemTitle="
            r0.<init>(r1)
            java.lang.String r1 = r2.l
            r0.append(r1)
            java.lang.String r1 = ", itemSubtitle="
            r0.append(r1)
            java.lang.String r1 = r2.f69437x
            r0.append(r1)
            java.lang.String r1 = ", hasPopularityIndicator="
            r0.append(r1)
            boolean r1 = r2.f69438y
            r0.append(r1)
            java.lang.String r1 = ", shouldShowPlaying="
            r0.append(r1)
            boolean r1 = r2.f69414H
            r0.append(r1)
            java.lang.String r1 = ", itemIndex="
            r0.append(r1)
            java.lang.String r1 = r2.f69415L
            r0.append(r1)
            java.lang.String r1 = ", itemDuration="
            r0.append(r1)
            java.lang.String r1 = r2.f69416M
            r0.append(r1)
            java.lang.String r1 = ", highlightedTrackId="
            r0.append(r1)
            java.lang.String r1 = r2.f69417Q
            r0.append(r1)
            java.lang.String r1 = ", isExplicit="
            r0.append(r1)
            boolean r1 = r2.f69418T
            r0.append(r1)
            java.lang.String r1 = ", isAddMusicMode="
            r0.append(r1)
            boolean r1 = r2.f69419U
            r0.append(r1)
            java.lang.String r1 = ", isSelected="
            r0.append(r1)
            boolean r1 = r2.f69420V
            r0.append(r1)
            java.lang.String r1 = ", isAvailable="
            r0.append(r1)
            boolean r1 = r2.f69421W
            r0.append(r1)
            java.lang.String r1 = ", hasCoAuthor="
            r0.append(r1)
            boolean r1 = r2.f69422X
            r0.append(r1)
            java.lang.String r1 = ", isMusicVideo="
            r0.append(r1)
            boolean r1 = r2.f69423Y
            r0.append(r1)
            java.lang.String r1 = ", buttonState="
            r0.append(r1)
            int r1 = r2.f69424Z
            r0.append(r1)
            java.lang.String r1 = ", downloadProgress="
            r0.append(r1)
            float r1 = r2.f69425a0
            r0.append(r1)
            java.lang.String r1 = ", isPreviewPlaying="
            r0.append(r1)
            boolean r1 = r2.f69426b0
            r0.append(r1)
            java.lang.String r1 = ", previewProgress="
            r0.append(r1)
            float r1 = r2.f69427c0
            r0.append(r1)
            java.lang.String r1 = ", isViewOffline="
            r0.append(r1)
            boolean r1 = r2.f69428d0
            r0.append(r1)
            java.lang.String r1 = ", isFavorite="
            r0.append(r1)
            boolean r1 = r2.f69429e0
            r0.append(r1)
            java.lang.String r1 = ", colorScheme="
            r0.append(r1)
            m7.f r1 = r2.f69430f0
            r0.append(r1)
            java.lang.String r1 = ", clickListener="
            r0.append(r1)
            com.airbnb.epoxy.q0 r1 = r2.f69431g0
            r0.append(r1)
            java.lang.String r1 = ", longClickListener="
            r0.append(r1)
            com.airbnb.epoxy.q0 r1 = r2.f69432h0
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
            q7.a r5 = (p337q7.a) r5
            return
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void x(int r1, java.lang.Object r2) {
            r0 = this;
            q7.a r2 = (p337q7.a) r2
            return
    }
}
