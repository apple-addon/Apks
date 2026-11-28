package Fa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class g extends Fa.f implements com.airbnb.epoxy.N<Fa.c> {

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public com.airbnb.epoxy.b0<Fa.g, Fa.c> f4173Y;

    public g(com.apple.android.music.mediaapi.models.MediaEntity r2) {
            r1 = this;
            java.lang.String r0 = "topResult"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f4171x = r2
            java.lang.String r2 = r2.getId()
            r1.f4172y = r2
            java.lang.String r2 = ""
            r1.f4167U = r2
            return
    }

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

    @Override // Fa.f
    public final boolean K() {
            r0 = this;
            boolean r0 = r0.f4163L
            return r0
    }

    @Override // Fa.f
    public final boolean L() {
            r0 = this;
            boolean r0 = r0.f4168V
            return r0
    }

    @Override // Fa.f
    public final boolean M() {
            r0 = this;
            boolean r0 = r0.f4170X
            return r0
    }

    @Override // Fa.f
    public final boolean N() {
            r0 = this;
            boolean r0 = r0.f4165Q
            return r0
    }

    public final void O(int r1) {
            r0 = this;
            r0.t()
            r0.f4162H = r1
            return
    }

    @Override // com.airbnb.epoxy.N
    public final void b(int r2, java.lang.Object r3) {
            r1 = this;
            Fa.c r3 = (Fa.c) r3
            com.airbnb.epoxy.b0<Fa.g, Fa.c> r0 = r1.f4173Y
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
            if (r5 != r4) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof Fa.g
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            boolean r1 = super.equals(r5)
            if (r1 != 0) goto L11
            return r2
        L11:
            Fa.g r5 = (Fa.g) r5
            com.airbnb.epoxy.b0<Fa.g, Fa.c> r1 = r4.f4173Y
            if (r1 != 0) goto L19
            r1 = r0
            goto L1a
        L19:
            r1 = r2
        L1a:
            com.airbnb.epoxy.b0<Fa.g, Fa.c> r3 = r5.f4173Y
            if (r3 != 0) goto L20
            r3 = r0
            goto L21
        L20:
            r3 = r2
        L21:
            if (r1 == r3) goto L24
            return r2
        L24:
            java.lang.String r1 = r5.f4172y
            java.lang.String r3 = r4.f4172y
            if (r3 == 0) goto L31
            boolean r1 = r3.equals(r1)
            if (r1 != 0) goto L34
            goto L33
        L31:
            if (r1 == 0) goto L34
        L33:
            return r2
        L34:
            int r1 = r4.f4162H
            int r3 = r5.f4162H
            if (r1 == r3) goto L3b
            return r2
        L3b:
            boolean r1 = r4.f4163L
            boolean r3 = r5.f4163L
            if (r1 == r3) goto L42
            return r2
        L42:
            boolean r1 = r4.f4165Q
            boolean r3 = r5.f4165Q
            if (r1 == r3) goto L49
            return r2
        L49:
            float r1 = r5.f4166T
            float r3 = r4.f4166T
            int r1 = java.lang.Float.compare(r1, r3)
            if (r1 == 0) goto L54
            return r2
        L54:
            java.lang.String r1 = r4.f4167U
            if (r1 == 0) goto L61
            java.lang.String r3 = r5.f4167U
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L66
            goto L65
        L61:
            java.lang.String r1 = r5.f4167U
            if (r1 == 0) goto L66
        L65:
            return r2
        L66:
            boolean r1 = r4.f4168V
            boolean r3 = r5.f4168V
            if (r1 == r3) goto L6d
            return r2
        L6d:
            java.lang.String r1 = r4.f4169W
            if (r1 == 0) goto L7a
            java.lang.String r3 = r5.f4169W
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L7f
            goto L7e
        L7a:
            java.lang.String r1 = r5.f4169W
            if (r1 == 0) goto L7f
        L7e:
            return r2
        L7f:
            boolean r4 = r4.f4170X
            boolean r5 = r5.f4170X
            if (r4 == r5) goto L86
            return r2
        L86:
            return r0
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
            r4 = this;
            int r0 = super.hashCode()
            int r0 = r0 * 31
            com.airbnb.epoxy.b0<Fa.g, Fa.c> r1 = r4.f4173Y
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
            java.lang.String r1 = r4.f4172y
            if (r1 == 0) goto L1c
            int r1 = r1.hashCode()
            goto L1d
        L1c:
            r1 = r2
        L1d:
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r4.f4162H
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r1 = r4.f4163L
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r1 = r4.f4165Q
            int r0 = r0 + r1
            int r0 = r0 * 31
            float r1 = r4.f4166T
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
            java.lang.String r1 = r4.f4167U
            if (r1 == 0) goto L48
            int r1 = r1.hashCode()
            goto L49
        L48:
            r1 = r2
        L49:
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r1 = r4.f4168V
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r1 = r4.f4169W
            if (r1 == 0) goto L59
            int r2 = r1.hashCode()
        L59:
            int r0 = r0 + r2
            int r0 = r0 * 31
            boolean r4 = r4.f4170X
            int r0 = r0 + r4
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
            java.lang.String r1 = "SearchTopResultModel_{entityId="
            r0.<init>(r1)
            java.lang.String r1 = r2.f4172y
            r0.append(r1)
            java.lang.String r1 = ", buttonState="
            r0.append(r1)
            int r1 = r2.f4162H
            r0.append(r1)
            java.lang.String r1 = ", isAddMusicMode="
            r0.append(r1)
            boolean r1 = r2.f4163L
            r0.append(r1)
            java.lang.String r1 = ", isSelected="
            r0.append(r1)
            boolean r1 = r2.f4165Q
            r0.append(r1)
            java.lang.String r1 = ", downloadProgress="
            r0.append(r1)
            float r1 = r2.f4166T
            r0.append(r1)
            java.lang.String r1 = ", pattern="
            r0.append(r1)
            java.lang.String r1 = r2.f4167U
            r0.append(r1)
            java.lang.String r1 = ", isFavorite="
            r0.append(r1)
            boolean r1 = r2.f4168V
            r0.append(r1)
            java.lang.String r1 = ", eyeBrow="
            r0.append(r1)
            java.lang.String r1 = r2.f4169W
            r0.append(r1)
            java.lang.String r1 = ", isNowPlaying="
            r0.append(r1)
            boolean r1 = r2.f4170X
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
