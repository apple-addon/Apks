package Fa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class n extends Fa.m implements com.airbnb.epoxy.N<Fa.c> {

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public com.apple.android.music.search.fragments.viewpager.B f4202W;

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

    @Override // Fa.m
    public final boolean K() {
            r0 = this;
            boolean r0 = r0.f4194L
            return r0
    }

    @Override // Fa.m
    public final boolean L() {
            r0 = this;
            boolean r0 = r0.f4197T
            return r0
    }

    @Override // Fa.m
    public final boolean M() {
            r0 = this;
            boolean r0 = r0.f4199V
            return r0
    }

    @Override // Fa.m
    public final boolean N() {
            r0 = this;
            boolean r0 = r0.f4195M
            return r0
    }

    @Override // com.airbnb.epoxy.N
    public final void b(int r2, java.lang.Object r3) {
            r1 = this;
            Fa.c r3 = (Fa.c) r3
            com.apple.android.music.search.fragments.viewpager.B r0 = r1.f4202W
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
            goto L64
        L5:
            boolean r1 = r5 instanceof Fa.n
            r2 = 0
            if (r1 != 0) goto Lc
            goto L63
        Lc:
            boolean r1 = super.equals(r5)
            if (r1 != 0) goto L13
            goto L63
        L13:
            Fa.n r5 = (Fa.n) r5
            com.apple.android.music.search.fragments.viewpager.B r1 = r4.f4202W
            if (r1 != 0) goto L1b
            r1 = r0
            goto L1c
        L1b:
            r1 = r2
        L1c:
            com.apple.android.music.search.fragments.viewpager.B r3 = r5.f4202W
            if (r3 != 0) goto L22
            r3 = r0
            goto L23
        L22:
            r3 = r2
        L23:
            if (r1 == r3) goto L26
            goto L63
        L26:
            java.lang.String r1 = r5.f4201y
            java.lang.String r3 = r4.f4201y
            if (r3 == 0) goto L33
            boolean r1 = r3.equals(r1)
            if (r1 != 0) goto L36
            goto L63
        L33:
            if (r1 == 0) goto L36
            goto L63
        L36:
            int r1 = r4.f4193H
            int r3 = r5.f4193H
            if (r1 == r3) goto L3d
            goto L63
        L3d:
            boolean r1 = r4.f4194L
            boolean r3 = r5.f4194L
            if (r1 == r3) goto L44
            goto L63
        L44:
            boolean r1 = r4.f4195M
            boolean r3 = r5.f4195M
            if (r1 == r3) goto L4b
            goto L63
        L4b:
            float r1 = r5.f4196Q
            float r3 = r4.f4196Q
            int r1 = java.lang.Float.compare(r1, r3)
            if (r1 == 0) goto L56
            goto L63
        L56:
            boolean r1 = r4.f4197T
            boolean r3 = r5.f4197T
            if (r1 == r3) goto L5d
            goto L63
        L5d:
            boolean r4 = r4.f4199V
            boolean r5 = r5.f4199V
            if (r4 == r5) goto L64
        L63:
            return r2
        L64:
            return r0
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
            r4 = this;
            int r0 = super.hashCode()
            int r0 = r0 * 31
            com.apple.android.music.search.fragments.viewpager.B r1 = r4.f4202W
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
            java.lang.String r1 = r4.f4201y
            if (r1 == 0) goto L1c
            int r1 = r1.hashCode()
            goto L1d
        L1c:
            r1 = r2
        L1d:
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r4.f4193H
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r1 = r4.f4194L
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r1 = r4.f4195M
            int r0 = r0 + r1
            int r0 = r0 * 31
            float r1 = r4.f4196Q
            r3 = 0
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 == 0) goto L3a
            int r2 = java.lang.Float.floatToIntBits(r1)
        L3a:
            int r0 = r0 + r2
            int r0 = r0 * 31
            boolean r1 = r4.f4197T
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r4 = r4.f4199V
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
            java.lang.String r1 = "SingleSearchResultModel_{mediaEntity="
            r0.<init>(r1)
            java.lang.String r1 = r2.f4201y
            r0.append(r1)
            java.lang.String r1 = ", buttonState="
            r0.append(r1)
            int r1 = r2.f4193H
            r0.append(r1)
            java.lang.String r1 = ", isAddMusicMode="
            r0.append(r1)
            boolean r1 = r2.f4194L
            r0.append(r1)
            java.lang.String r1 = ", isSelected="
            r0.append(r1)
            boolean r1 = r2.f4195M
            r0.append(r1)
            java.lang.String r1 = ", downloadProgress="
            r0.append(r1)
            float r1 = r2.f4196Q
            r0.append(r1)
            java.lang.String r1 = ", isFavorite="
            r0.append(r1)
            boolean r1 = r2.f4197T
            r0.append(r1)
            java.lang.String r1 = ", isNowPlaying="
            r0.append(r1)
            boolean r1 = r2.f4199V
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
