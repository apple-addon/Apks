package Fa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class p extends Fa.o implements com.airbnb.epoxy.N<Fa.o.a> {
    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void A(java.lang.Object r1) {
            r0 = this;
            Fa.o$a r1 = (Fa.o.a) r1
            return
    }

    @Override // com.airbnb.epoxy.D
    public final com.airbnb.epoxy.AbstractC3243u D(android.view.ViewGroup r1) {
            r0 = this;
            Fa.o$a r0 = new Fa.o$a
            r0.<init>()
            return r0
    }

    @Override // com.airbnb.epoxy.D
    public final /* bridge */ /* synthetic */ void G(float r1, float r2, int r3, int r4, com.airbnb.epoxy.AbstractC3243u r5) {
            r0 = this;
            Fa.o$a r5 = (Fa.o.a) r5
            return
    }

    @Override // com.airbnb.epoxy.D
    public final /* bridge */ /* synthetic */ void H(int r1, com.airbnb.epoxy.AbstractC3243u r2) {
            r0 = this;
            Fa.o$a r2 = (Fa.o.a) r2
            return
    }

    @Override // com.airbnb.epoxy.D
    public final /* bridge */ /* synthetic */ void I(com.airbnb.epoxy.AbstractC3243u r1) {
            r0 = this;
            Fa.o$a r1 = (Fa.o.a) r1
            return
    }

    @Override // com.airbnb.epoxy.N
    public final void b(int r1, java.lang.Object r2) {
            r0 = this;
            Fa.o$a r2 = (Fa.o.a) r2
            java.lang.String r2 = "The model was changed during the bind call."
            r0.B(r1, r2)
            return
    }

    @Override // com.airbnb.epoxy.N
    public final void c(int r1, java.lang.Object r2) {
            r0 = this;
            Fa.o$a r2 = (Fa.o.a) r2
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
    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r3 != r2) goto L3
            goto L2c
        L3:
            boolean r0 = r3 instanceof Fa.p
            if (r0 != 0) goto L8
            goto L2a
        L8:
            boolean r0 = super.equals(r3)
            if (r0 != 0) goto Lf
            goto L2a
        Lf:
            Fa.p r3 = (Fa.p) r3
            r3.getClass()
            com.apple.android.music.mediaapi.models.Album r0 = r3.f4203k
            com.apple.android.music.mediaapi.models.Album r1 = r2.f4203k
            if (r1 == 0) goto L21
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L24
            goto L2a
        L21:
            if (r0 == 0) goto L24
            goto L2a
        L24:
            boolean r2 = r2.l
            boolean r3 = r3.l
            if (r2 == r3) goto L2c
        L2a:
            r2 = 0
            return r2
        L2c:
            r2 = 1
            return r2
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
            r2 = this;
            int r0 = super.hashCode()
            r1 = 28629151(0x1b4d89f, float:6.6432393E-38)
            int r0 = r0 * r1
            com.apple.android.music.mediaapi.models.Album r1 = r2.f4203k
            if (r1 == 0) goto L11
            int r1 = r1.hashCode()
            goto L12
        L11:
            r1 = 0
        L12:
            int r0 = r0 + r1
            int r0 = r0 * 961
            boolean r2 = r2.l
            int r0 = r0 + r2
            return r0
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
            r0 = this;
            r0 = 2131560214(0x7f0d0716, float:1.8745794E38)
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
            java.lang.String r1 = "SingleSearchViewModel_{searchResult="
            r0.<init>(r1)
            com.apple.android.music.mediaapi.models.Album r1 = r2.f4203k
            r0.append(r1)
            java.lang.String r1 = ", backgroundColor=null, isVisible="
            r0.append(r1)
            boolean r1 = r2.l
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
            Fa.o$a r5 = (Fa.o.a) r5
            return
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void x(int r1, java.lang.Object r2) {
            r0 = this;
            Fa.o$a r2 = (Fa.o.a) r2
            return
    }
}
