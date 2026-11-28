package Fa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class l extends Fa.k implements com.airbnb.epoxy.N<Fa.c> {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public com.apple.android.music.search2.a f4192X;

    @Override // p054c8.h, com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final void A(java.lang.Object r1) {
            r0 = this;
            Fa.c r1 = (Fa.c) r1
            super.I(r1)
            return
    }

    @Override // com.airbnb.epoxy.D
    public final com.airbnb.epoxy.AbstractC3243u D(android.view.ViewGroup r1) {
            r0 = this;
            Fa.c r0 = new Fa.c
            r0.<init>()
            return r0
    }

    @Override // com.airbnb.epoxy.D
    public final /* bridge */ /* synthetic */ void G(float r1, float r2, int r3, int r4, com.airbnb.epoxy.AbstractC3243u r5) {
            r0 = this;
            Fa.c r5 = (Fa.c) r5
            return
    }

    @Override // p054c8.h, com.airbnb.epoxy.D
    public final void H(int r1, com.airbnb.epoxy.AbstractC3243u r2) {
            r0 = this;
            Fa.c r2 = (Fa.c) r2
            super.H(r1, r2)
            return
    }

    @Override // p054c8.h, com.airbnb.epoxy.D
    public final void I(com.airbnb.epoxy.AbstractC3243u r1) {
            r0 = this;
            Fa.c r1 = (Fa.c) r1
            super.I(r1)
            return
    }

    @Override // Fa.k
    public final boolean K() {
            r0 = this;
            boolean r0 = r0.f4182H
            return r0
    }

    @Override // Fa.k
    public final boolean L() {
            r0 = this;
            boolean r0 = r0.f4187U
            return r0
    }

    @Override // Fa.k
    public final boolean M() {
            r0 = this;
            boolean r0 = r0.f4189W
            return r0
    }

    @Override // Fa.k
    public final boolean N() {
            r0 = this;
            boolean r0 = r0.f4184M
            return r0
    }

    @Override // com.airbnb.epoxy.N
    public final void b(int r2, java.lang.Object r3) {
            r1 = this;
            Fa.c r3 = (Fa.c) r3
            com.apple.android.music.search2.a r0 = r1.f4192X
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
            Fa.c r2 = (Fa.c) r2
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
            goto L77
        L5:
            boolean r1 = r5 instanceof Fa.l
            r2 = 0
            if (r1 != 0) goto Lc
            goto L76
        Lc:
            boolean r1 = super.equals(r5)
            if (r1 != 0) goto L14
            goto L76
        L14:
            Fa.l r5 = (Fa.l) r5
            com.apple.android.music.search2.a r1 = r4.f4192X
            if (r1 != 0) goto L1c
            r1 = r0
            goto L1d
        L1c:
            r1 = r2
        L1d:
            com.apple.android.music.search2.a r3 = r5.f4192X
            if (r3 != 0) goto L23
            r3 = r0
            goto L24
        L23:
            r3 = r2
        L24:
            if (r1 == r3) goto L27
            goto L76
        L27:
            java.lang.String r1 = r5.f4191y
            java.lang.String r3 = r4.f4191y
            if (r3 == 0) goto L34
            boolean r1 = r3.equals(r1)
            if (r1 != 0) goto L37
            goto L76
        L34:
            if (r1 == 0) goto L37
            goto L76
        L37:
            boolean r1 = r4.f4182H
            boolean r3 = r5.f4182H
            if (r1 == r3) goto L3e
            goto L76
        L3e:
            boolean r1 = r4.f4184M
            boolean r3 = r5.f4184M
            if (r1 == r3) goto L45
            goto L76
        L45:
            int r1 = r4.f4185Q
            int r3 = r5.f4185Q
            if (r1 == r3) goto L4c
            goto L76
        L4c:
            float r1 = r5.f4186T
            float r3 = r4.f4186T
            int r1 = java.lang.Float.compare(r1, r3)
            if (r1 == 0) goto L57
            goto L76
        L57:
            boolean r1 = r4.f4187U
            boolean r3 = r5.f4187U
            if (r1 == r3) goto L5e
            goto L76
        L5e:
            java.lang.Integer r1 = r4.f4188V
            if (r1 == 0) goto L6b
            java.lang.Integer r3 = r5.f4188V
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L70
            goto L76
        L6b:
            java.lang.Integer r1 = r5.f4188V
            if (r1 == 0) goto L70
            goto L76
        L70:
            boolean r4 = r4.f4189W
            boolean r5 = r5.f4189W
            if (r4 == r5) goto L77
        L76:
            return r2
        L77:
            return r0
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
            r4 = this;
            int r0 = super.hashCode()
            int r0 = r0 * 31
            com.apple.android.music.search2.a r1 = r4.f4192X
            r2 = 0
            if (r1 == 0) goto Ld
            r1 = 1
            goto Le
        Ld:
            r1 = r2
        Le:
            int r0 = r0 + r1
            r1 = 923521(0xe1781, float:1.294129E-39)
            int r0 = r0 * r1
            java.lang.String r1 = r4.f4191y
            if (r1 == 0) goto L1c
            int r1 = r1.hashCode()
            goto L1d
        L1c:
            r1 = r2
        L1d:
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r1 = r4.f4182H
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r1 = r4.f4184M
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r4.f4185Q
            int r0 = r0 + r1
            int r0 = r0 * 31
            float r1 = r4.f4186T
            r3 = 0
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 == 0) goto L3b
            int r1 = java.lang.Float.floatToIntBits(r1)
            goto L3c
        L3b:
            r1 = r2
        L3c:
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r1 = r4.f4187U
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.Integer r1 = r4.f4188V
            if (r1 == 0) goto L4c
            int r2 = r1.hashCode()
        L4c:
            int r0 = r0 + r2
            int r0 = r0 * 31
            boolean r4 = r4.f4189W
            int r0 = r0 + r4
            return r0
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
            r0 = this;
            r0 = 2131560215(0x7f0d0717, float:1.8745796E38)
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
            java.lang.String r1 = "SingleRecentlySearchedModel_{mediaEntityId="
            r0.<init>(r1)
            java.lang.String r1 = r2.f4191y
            r0.append(r1)
            java.lang.String r1 = ", isAddMusicMode="
            r0.append(r1)
            boolean r1 = r2.f4182H
            r0.append(r1)
            java.lang.String r1 = ", isSelected="
            r0.append(r1)
            boolean r1 = r2.f4184M
            r0.append(r1)
            java.lang.String r1 = ", buttonState="
            r0.append(r1)
            int r1 = r2.f4185Q
            r0.append(r1)
            java.lang.String r1 = ", downloadProgress="
            r0.append(r1)
            float r1 = r2.f4186T
            r0.append(r1)
            java.lang.String r1 = ", isFavorite="
            r0.append(r1)
            boolean r1 = r2.f4187U
            r0.append(r1)
            java.lang.String r1 = ", horizontalMarginOverride="
            r0.append(r1)
            java.lang.Integer r1 = r2.f4188V
            r0.append(r1)
            java.lang.String r1 = ", isNowPlaying="
            r0.append(r1)
            boolean r1 = r2.f4189W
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
            Fa.c r5 = (Fa.c) r5
            return
    }

    @Override // p054c8.h, com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final void x(int r1, java.lang.Object r2) {
            r0 = this;
            Fa.c r2 = (Fa.c) r2
            super.H(r1, r2)
            return
    }
}
