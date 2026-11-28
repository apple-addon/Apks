package p337q7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class e extends p337q7.d implements com.airbnb.epoxy.N<q7.d.a> {

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public com.airbnb.epoxy.b0<p337q7.e, q7.d.a> f69487m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public H4.a f69488n0;

    @Override // p054c8.h, com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final void A(java.lang.Object r2) {
            r1 = this;
            q7.d$a r2 = (q7.d.a) r2
            super.I(r2)
            H4.a r0 = r1.f69488n0
            if (r0 == 0) goto Lc
            com.apple.android.music.collection.mediaapi.controller.AddMusicSuggestionsEpoxyController.c(r1, r2)
        Lc:
            return
    }

    @Override // com.airbnb.epoxy.D
    public final com.airbnb.epoxy.AbstractC3243u D(android.view.ViewGroup r1) {
            r0 = this;
            q7.d$a r0 = new q7.d$a
            r0.<init>()
            return r0
    }

    @Override // com.airbnb.epoxy.D
    public final /* bridge */ /* synthetic */ void G(float r1, float r2, int r3, int r4, com.airbnb.epoxy.AbstractC3243u r5) {
            r0 = this;
            q7.d$a r5 = (q7.d.a) r5
            return
    }

    @Override // p054c8.h, com.airbnb.epoxy.D
    public final void H(int r1, com.airbnb.epoxy.AbstractC3243u r2) {
            r0 = this;
            q7.d$a r2 = (q7.d.a) r2
            super.H(r1, r2)
            return
    }

    @Override // p054c8.h, com.airbnb.epoxy.D
    public final void I(com.airbnb.epoxy.AbstractC3243u r2) {
            r1 = this;
            q7.d$a r2 = (q7.d.a) r2
            super.I(r2)
            H4.a r0 = r1.f69488n0
            if (r0 == 0) goto Lc
            com.apple.android.music.collection.mediaapi.controller.AddMusicSuggestionsEpoxyController.c(r1, r2)
        Lc:
            return
    }

    @Override // p337q7.d
    public final boolean L() {
            r0 = this;
            boolean r0 = r0.f69448W
            return r0
    }

    @Override // p337q7.d
    public final boolean M() {
            r0 = this;
            boolean r0 = r0.f69450Y
            return r0
    }

    @Override // p337q7.d
    public final boolean N() {
            r0 = this;
            boolean r0 = r0.f69457f0
            return r0
    }

    @Override // p337q7.d
    public final boolean O() {
            r0 = this;
            boolean r0 = r0.f69455d0
            return r0
    }

    @Override // p337q7.d
    public final boolean P() {
            r0 = this;
            boolean r0 = r0.f69449X
            return r0
    }

    @Override // p337q7.d
    public final boolean Q() {
            r0 = this;
            boolean r0 = r0.f69452a0
            return r0
    }

    public final p337q7.e R(int r1) {
            r0 = this;
            r0.t()
            r0.f69453b0 = r1
            return r0
    }

    @Override // com.airbnb.epoxy.N
    public final void b(int r2, java.lang.Object r3) {
            r1 = this;
            q7.d$a r3 = (q7.d.a) r3
            com.airbnb.epoxy.b0<q7.e, q7.d$a> r0 = r1.f69487m0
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
            q7.d$a r2 = (q7.d.a) r2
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
            goto L158
        L5:
            boolean r1 = r5 instanceof p337q7.e
            r2 = 0
            if (r1 != 0) goto Lc
            goto L157
        Lc:
            boolean r1 = super.equals(r5)
            if (r1 != 0) goto L14
            goto L157
        L14:
            q7.e r5 = (p337q7.e) r5
            com.airbnb.epoxy.b0<q7.e, q7.d$a> r1 = r4.f69487m0
            if (r1 != 0) goto L1c
            r1 = r0
            goto L1d
        L1c:
            r1 = r2
        L1d:
            com.airbnb.epoxy.b0<q7.e, q7.d$a> r3 = r5.f69487m0
            if (r3 != 0) goto L23
            r3 = r0
            goto L24
        L23:
            r3 = r2
        L24:
            if (r1 == r3) goto L28
            goto L157
        L28:
            H4.a r1 = r4.f69488n0
            if (r1 != 0) goto L2e
            r1 = r0
            goto L2f
        L2e:
            r1 = r2
        L2f:
            H4.a r3 = r5.f69488n0
            if (r3 != 0) goto L35
            r3 = r0
            goto L36
        L35:
            r3 = r2
        L36:
            if (r1 == r3) goto L3a
            goto L157
        L3a:
            java.lang.String r1 = r5.f69465y
            java.lang.String r3 = r4.f69465y
            if (r3 == 0) goto L48
            boolean r1 = r3.equals(r1)
            if (r1 != 0) goto L4c
            goto L157
        L48:
            if (r1 == 0) goto L4c
            goto L157
        L4c:
            int r1 = r4.f69441H
            int r3 = r5.f69441H
            if (r1 == r3) goto L54
            goto L157
        L54:
            int r1 = r4.f69442L
            int r3 = r5.f69442L
            if (r1 == r3) goto L5c
            goto L157
        L5c:
            java.lang.String r1 = r4.f69443M
            if (r1 == 0) goto L6a
            java.lang.String r3 = r5.f69443M
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L70
            goto L157
        L6a:
            java.lang.String r1 = r5.f69443M
            if (r1 == 0) goto L70
            goto L157
        L70:
            java.lang.String r1 = r4.f69444Q
            if (r1 == 0) goto L7e
            java.lang.String r3 = r5.f69444Q
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L84
            goto L157
        L7e:
            java.lang.String r1 = r5.f69444Q
            if (r1 == 0) goto L84
            goto L157
        L84:
            java.lang.String r1 = r4.f69445T
            if (r1 == 0) goto L92
            java.lang.String r3 = r5.f69445T
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L98
            goto L157
        L92:
            java.lang.String r1 = r5.f69445T
            if (r1 == 0) goto L98
            goto L157
        L98:
            boolean r1 = r4.f69446U
            boolean r3 = r5.f69446U
            if (r1 == r3) goto La0
            goto L157
        La0:
            boolean r1 = r4.f69447V
            boolean r3 = r5.f69447V
            if (r1 == r3) goto La8
            goto L157
        La8:
            boolean r1 = r4.f69448W
            boolean r3 = r5.f69448W
            if (r1 == r3) goto Lb0
            goto L157
        Lb0:
            boolean r1 = r4.f69449X
            boolean r3 = r5.f69449X
            if (r1 == r3) goto Lb8
            goto L157
        Lb8:
            boolean r1 = r4.f69450Y
            boolean r3 = r5.f69450Y
            if (r1 == r3) goto Lc0
            goto L157
        Lc0:
            m7.f r1 = r4.f69451Z
            if (r1 == 0) goto Lce
            m7.f r3 = r5.f69451Z
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto Ld4
            goto L157
        Lce:
            m7.f r1 = r5.f69451Z
            if (r1 == 0) goto Ld4
            goto L157
        Ld4:
            boolean r1 = r4.f69452a0
            boolean r3 = r5.f69452a0
            if (r1 == r3) goto Ldc
            goto L157
        Ldc:
            int r1 = r4.f69453b0
            int r3 = r5.f69453b0
            if (r1 == r3) goto Le4
            goto L157
        Le4:
            float r1 = r5.f69454c0
            float r3 = r4.f69454c0
            int r1 = java.lang.Float.compare(r1, r3)
            if (r1 == 0) goto Lf0
            goto L157
        Lf0:
            boolean r1 = r4.f69455d0
            boolean r3 = r5.f69455d0
            if (r1 == r3) goto Lf8
            goto L157
        Lf8:
            float r1 = r5.f69456e0
            float r3 = r4.f69456e0
            int r1 = java.lang.Float.compare(r1, r3)
            if (r1 == 0) goto L104
            goto L157
        L104:
            boolean r1 = r4.f69457f0
            boolean r3 = r5.f69457f0
            if (r1 == r3) goto L10c
            goto L157
        L10c:
            boolean r1 = r4.f69458g0
            boolean r3 = r5.f69458g0
            if (r1 == r3) goto L114
            goto L157
        L114:
            com.airbnb.epoxy.q0 r1 = r4.f69459h0
            if (r1 != 0) goto L11a
            r1 = r0
            goto L11b
        L11a:
            r1 = r2
        L11b:
            com.airbnb.epoxy.q0 r3 = r5.f69459h0
            if (r3 != 0) goto L121
            r3 = r0
            goto L122
        L121:
            r3 = r2
        L122:
            if (r1 == r3) goto L125
            goto L157
        L125:
            com.airbnb.epoxy.q0 r1 = r4.f69460i0
            if (r1 != 0) goto L12b
            r1 = r0
            goto L12c
        L12b:
            r1 = r2
        L12c:
            com.airbnb.epoxy.q0 r3 = r5.f69460i0
            if (r3 != 0) goto L132
            r3 = r0
            goto L133
        L132:
            r3 = r2
        L133:
            if (r1 == r3) goto L136
            goto L157
        L136:
            com.airbnb.epoxy.q0 r1 = r4.f69461j0
            if (r1 != 0) goto L13c
            r1 = r0
            goto L13d
        L13c:
            r1 = r2
        L13d:
            com.airbnb.epoxy.q0 r3 = r5.f69461j0
            if (r3 != 0) goto L143
            r3 = r0
            goto L144
        L143:
            r3 = r2
        L144:
            if (r1 == r3) goto L147
            goto L157
        L147:
            com.airbnb.epoxy.q0 r4 = r4.f69462k0
            if (r4 != 0) goto L14d
            r4 = r0
            goto L14e
        L14d:
            r4 = r2
        L14e:
            com.airbnb.epoxy.q0 r5 = r5.f69462k0
            if (r5 != 0) goto L154
            r5 = r0
            goto L155
        L154:
            r5 = r2
        L155:
            if (r4 == r5) goto L158
        L157:
            return r2
        L158:
            return r0
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
            r6 = this;
            int r0 = super.hashCode()
            int r0 = r0 * 31
            com.airbnb.epoxy.b0<q7.e, q7.d$a> r1 = r6.f69487m0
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
            H4.a r1 = r6.f69488n0
            if (r1 == 0) goto L18
            r1 = r2
            goto L19
        L18:
            r1 = r3
        L19:
            int r0 = r0 + r1
            int r0 = r0 * 29791
            java.lang.String r1 = r6.f69465y
            if (r1 == 0) goto L25
            int r1 = r1.hashCode()
            goto L26
        L25:
            r1 = r3
        L26:
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r6.f69441H
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r6.f69442L
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r1 = r6.f69443M
            if (r1 == 0) goto L3c
            int r1 = r1.hashCode()
            goto L3d
        L3c:
            r1 = r3
        L3d:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r1 = r6.f69444Q
            if (r1 == 0) goto L49
            int r1 = r1.hashCode()
            goto L4a
        L49:
            r1 = r3
        L4a:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r1 = r6.f69445T
            if (r1 == 0) goto L56
            int r1 = r1.hashCode()
            goto L57
        L56:
            r1 = r3
        L57:
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r1 = r6.f69446U
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r1 = r6.f69447V
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r1 = r6.f69448W
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r1 = r6.f69449X
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r1 = r6.f69450Y
            int r0 = r0 + r1
            int r0 = r0 * 31
            m7.f r1 = r6.f69451Z
            if (r1 == 0) goto L7c
            int r1 = r1.hashCode()
            goto L7d
        L7c:
            r1 = r3
        L7d:
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r1 = r6.f69452a0
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r6.f69453b0
            int r0 = r0 + r1
            int r0 = r0 * 31
            float r1 = r6.f69454c0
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
            boolean r1 = r6.f69455d0
            int r0 = r0 + r1
            int r0 = r0 * 31
            float r1 = r6.f69456e0
            int r4 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r4 == 0) goto Laa
            int r1 = java.lang.Float.floatToIntBits(r1)
            goto Lab
        Laa:
            r1 = r3
        Lab:
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r1 = r6.f69457f0
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r1 = r6.f69458g0
            int r0 = r0 + r1
            int r0 = r0 * 31
            com.airbnb.epoxy.q0 r1 = r6.f69459h0
            if (r1 == 0) goto Lbe
            r1 = r2
            goto Lbf
        Lbe:
            r1 = r3
        Lbf:
            int r0 = r0 + r1
            int r0 = r0 * 31
            com.airbnb.epoxy.q0 r1 = r6.f69460i0
            if (r1 == 0) goto Lc8
            r1 = r2
            goto Lc9
        Lc8:
            r1 = r3
        Lc9:
            int r0 = r0 + r1
            int r0 = r0 * 31
            com.airbnb.epoxy.q0 r1 = r6.f69461j0
            if (r1 == 0) goto Ld2
            r1 = r2
            goto Ld3
        Ld2:
            r1 = r3
        Ld3:
            int r0 = r0 + r1
            int r0 = r0 * 31
            com.airbnb.epoxy.q0 r6 = r6.f69462k0
            if (r6 == 0) goto Ldb
            goto Ldc
        Ldb:
            r2 = r3
        Ldc:
            int r0 = r0 + r2
            return r0
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
            r0 = this;
            r0 = 2131558771(0x7f0d0173, float:1.8742867E38)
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
            java.lang.String r1 = "CollectionPlaylistItemViewHolder_{entityId="
            r0.<init>(r1)
            java.lang.String r1 = r2.f69465y
            r0.append(r1)
            java.lang.String r1 = ", chartPosition="
            r0.append(r1)
            int r1 = r2.f69441H
            r0.append(r1)
            java.lang.String r1 = ", maxChartPosition="
            r0.append(r1)
            int r1 = r2.f69442L
            r0.append(r1)
            java.lang.String r1 = ", itemTitle="
            r0.append(r1)
            java.lang.String r1 = r2.f69443M
            r0.append(r1)
            java.lang.String r1 = ", itemSubTitle="
            r0.append(r1)
            java.lang.String r1 = r2.f69444Q
            r0.append(r1)
            java.lang.String r1 = ", itemDuration="
            r0.append(r1)
            java.lang.String r1 = r2.f69445T
            r0.append(r1)
            java.lang.String r1 = ", shouldShowPlaying="
            r0.append(r1)
            boolean r1 = r2.f69446U
            r0.append(r1)
            java.lang.String r1 = ", isExplicit="
            r0.append(r1)
            boolean r1 = r2.f69447V
            r0.append(r1)
            java.lang.String r1 = ", isAddMusicMode="
            r0.append(r1)
            boolean r1 = r2.f69448W
            r0.append(r1)
            java.lang.String r1 = ", isSelected="
            r0.append(r1)
            boolean r1 = r2.f69449X
            r0.append(r1)
            java.lang.String r1 = ", isAvailable="
            r0.append(r1)
            boolean r1 = r2.f69450Y
            r0.append(r1)
            java.lang.String r1 = ", colorScheme="
            r0.append(r1)
            m7.f r1 = r2.f69451Z
            r0.append(r1)
            java.lang.String r1 = ", isViewOffline="
            r0.append(r1)
            boolean r1 = r2.f69452a0
            r0.append(r1)
            java.lang.String r1 = ", buttonState="
            r0.append(r1)
            int r1 = r2.f69453b0
            r0.append(r1)
            java.lang.String r1 = ", downloadProgress="
            r0.append(r1)
            float r1 = r2.f69454c0
            r0.append(r1)
            java.lang.String r1 = ", isPreviewPlaying="
            r0.append(r1)
            boolean r1 = r2.f69455d0
            r0.append(r1)
            java.lang.String r1 = ", previewProgress="
            r0.append(r1)
            float r1 = r2.f69456e0
            r0.append(r1)
            java.lang.String r1 = ", isFavorite="
            r0.append(r1)
            boolean r1 = r2.f69457f0
            r0.append(r1)
            java.lang.String r1 = ", hasCollaborator="
            r0.append(r1)
            boolean r1 = r2.f69458g0
            r0.append(r1)
            java.lang.String r1 = ", clickListener="
            r0.append(r1)
            com.airbnb.epoxy.q0 r1 = r2.f69459h0
            r0.append(r1)
            java.lang.String r1 = ", longClickListener="
            r0.append(r1)
            com.airbnb.epoxy.q0 r1 = r2.f69460i0
            r0.append(r1)
            java.lang.String r1 = ", menuActionButtonClickListener="
            r0.append(r1)
            com.airbnb.epoxy.q0 r1 = r2.f69461j0
            r0.append(r1)
            java.lang.String r1 = ", reactionsClickListener="
            r0.append(r1)
            com.airbnb.epoxy.q0 r1 = r2.f69462k0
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
            q7.d$a r5 = (q7.d.a) r5
            return
    }

    @Override // p054c8.h, com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final void x(int r1, java.lang.Object r2) {
            r0 = this;
            q7.d$a r2 = (q7.d.a) r2
            super.H(r1, r2)
            return
    }
}
