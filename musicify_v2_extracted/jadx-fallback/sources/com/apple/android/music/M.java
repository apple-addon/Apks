package com.apple.android.music;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class M extends com.airbnb.epoxy.AbstractC3235l implements com.airbnb.epoxy.N<com.airbnb.epoxy.AbstractC3235l.a> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public com.airbnb.epoxy.q0 f38078H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public com.airbnb.epoxy.q0 f38079L;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f38080k;
    public java.lang.String l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public java.lang.String f38081x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public java.lang.String f38082y;

    public M() {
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
            float r0 = r2.f38080k
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            r1 = 180(0xb4, float:2.52E-43)
            boolean r0 = r3.j0(r1, r0)
            if (r0 == 0) goto L69
            r0 = 441(0x1b9, float:6.18E-43)
            java.lang.String r1 = r2.l
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L61
            r0 = 108(0x6c, float:1.51E-43)
            java.lang.String r1 = r2.f38081x
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L59
            r0 = 12
            java.lang.String r1 = r2.f38082y
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L51
            com.airbnb.epoxy.q0 r0 = r2.f38078H
            r1 = 8
            boolean r0 = r3.j0(r1, r0)
            if (r0 == 0) goto L49
            com.airbnb.epoxy.q0 r2 = r2.f38079L
            r0 = 112(0x70, float:1.57E-43)
            boolean r2 = r3.j0(r0, r2)
            if (r2 == 0) goto L41
            return
        L41:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute dismissClickListener was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L49:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute actionClickListener was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L51:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute actionText was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L59:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute description was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L61:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L69:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute horizontalMargin was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(com.airbnb.epoxy.AbstractC3245w r6, androidx.databinding.ViewDataBinding r7) {
            r5 = this;
            boolean r0 = r6 instanceof com.apple.android.music.M
            if (r0 != 0) goto L8
            r5.K(r7)
            return
        L8:
            com.apple.android.music.M r6 = (com.apple.android.music.M) r6
            float r0 = r6.f38080k
            float r1 = r5.f38080k
            int r0 = java.lang.Float.compare(r0, r1)
            if (r0 == 0) goto L1f
            float r0 = r5.f38080k
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            r1 = 180(0xb4, float:2.52E-43)
            r7.j0(r1, r0)
        L1f:
            java.lang.String r0 = r5.l
            if (r0 == 0) goto L2c
            java.lang.String r1 = r6.l
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L37
            goto L30
        L2c:
            java.lang.String r0 = r6.l
            if (r0 == 0) goto L37
        L30:
            r0 = 441(0x1b9, float:6.18E-43)
            java.lang.String r1 = r5.l
            r7.j0(r0, r1)
        L37:
            java.lang.String r0 = r5.f38081x
            if (r0 == 0) goto L44
            java.lang.String r1 = r6.f38081x
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L4f
            goto L48
        L44:
            java.lang.String r0 = r6.f38081x
            if (r0 == 0) goto L4f
        L48:
            r0 = 108(0x6c, float:1.51E-43)
            java.lang.String r1 = r5.f38081x
            r7.j0(r0, r1)
        L4f:
            java.lang.String r0 = r5.f38082y
            if (r0 == 0) goto L5c
            java.lang.String r1 = r6.f38082y
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L67
            goto L60
        L5c:
            java.lang.String r0 = r6.f38082y
            if (r0 == 0) goto L67
        L60:
            r0 = 12
            java.lang.String r1 = r5.f38082y
            r7.j0(r0, r1)
        L67:
            com.airbnb.epoxy.q0 r0 = r5.f38078H
            r1 = 0
            r2 = 1
            if (r0 != 0) goto L6f
            r3 = r2
            goto L70
        L6f:
            r3 = r1
        L70:
            com.airbnb.epoxy.q0 r4 = r6.f38078H
            if (r4 != 0) goto L76
            r4 = r2
            goto L77
        L76:
            r4 = r1
        L77:
            if (r3 == r4) goto L7e
            r3 = 8
            r7.j0(r3, r0)
        L7e:
            com.airbnb.epoxy.q0 r5 = r5.f38079L
            if (r5 != 0) goto L84
            r0 = r2
            goto L85
        L84:
            r0 = r1
        L85:
            com.airbnb.epoxy.q0 r6 = r6.f38079L
            if (r6 != 0) goto L8a
            r1 = r2
        L8a:
            if (r0 == r1) goto L91
            r6 = 112(0x70, float:1.57E-43)
            r7.j0(r6, r5)
        L91:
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
            goto L7d
        L5:
            boolean r1 = r5 instanceof com.apple.android.music.M
            r2 = 0
            if (r1 != 0) goto Lc
            goto L7c
        Lc:
            boolean r1 = super.equals(r5)
            if (r1 != 0) goto L14
            goto L7c
        L14:
            com.apple.android.music.M r5 = (com.apple.android.music.M) r5
            r5.getClass()
            float r1 = r5.f38080k
            float r3 = r4.f38080k
            int r1 = java.lang.Float.compare(r1, r3)
            if (r1 == 0) goto L25
            goto L7c
        L25:
            java.lang.String r1 = r4.l
            if (r1 == 0) goto L32
            java.lang.String r3 = r5.l
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L37
            goto L7c
        L32:
            java.lang.String r1 = r5.l
            if (r1 == 0) goto L37
            goto L7c
        L37:
            java.lang.String r1 = r4.f38081x
            if (r1 == 0) goto L44
            java.lang.String r3 = r5.f38081x
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L49
            goto L7c
        L44:
            java.lang.String r1 = r5.f38081x
            if (r1 == 0) goto L49
            goto L7c
        L49:
            java.lang.String r1 = r4.f38082y
            if (r1 == 0) goto L56
            java.lang.String r3 = r5.f38082y
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L5b
            goto L7c
        L56:
            java.lang.String r1 = r5.f38082y
            if (r1 == 0) goto L5b
            goto L7c
        L5b:
            com.airbnb.epoxy.q0 r1 = r4.f38078H
            if (r1 != 0) goto L61
            r1 = r0
            goto L62
        L61:
            r1 = r2
        L62:
            com.airbnb.epoxy.q0 r3 = r5.f38078H
            if (r3 != 0) goto L68
            r3 = r0
            goto L69
        L68:
            r3 = r2
        L69:
            if (r1 == r3) goto L6c
            goto L7c
        L6c:
            com.airbnb.epoxy.q0 r4 = r4.f38079L
            if (r4 != 0) goto L72
            r4 = r0
            goto L73
        L72:
            r4 = r2
        L73:
            com.airbnb.epoxy.q0 r5 = r5.f38079L
            if (r5 != 0) goto L79
            r5 = r0
            goto L7a
        L79:
            r5 = r2
        L7a:
            if (r4 == r5) goto L7d
        L7c:
            return r2
        L7d:
            return r0
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
            r4 = this;
            int r0 = super.hashCode()
            r1 = 28629151(0x1b4d89f, float:6.6432393E-38)
            int r0 = r0 * r1
            float r1 = r4.f38080k
            r2 = 0
            int r2 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            r3 = 0
            if (r2 == 0) goto L15
            int r1 = java.lang.Float.floatToIntBits(r1)
            goto L16
        L15:
            r1 = r3
        L16:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r1 = r4.l
            if (r1 == 0) goto L22
            int r1 = r1.hashCode()
            goto L23
        L22:
            r1 = r3
        L23:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r1 = r4.f38081x
            if (r1 == 0) goto L2f
            int r1 = r1.hashCode()
            goto L30
        L2f:
            r1 = r3
        L30:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r1 = r4.f38082y
            if (r1 == 0) goto L3c
            int r1 = r1.hashCode()
            goto L3d
        L3c:
            r1 = r3
        L3d:
            int r0 = r0 + r1
            int r0 = r0 * 31
            com.airbnb.epoxy.q0 r1 = r4.f38078H
            r2 = 1
            if (r1 == 0) goto L47
            r1 = r2
            goto L48
        L47:
            r1 = r3
        L48:
            int r0 = r0 + r1
            int r0 = r0 * 31
            com.airbnb.epoxy.q0 r4 = r4.f38079L
            if (r4 == 0) goto L50
            r3 = r2
        L50:
            int r0 = r0 + r3
            return r0
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
            r0 = this;
            r0 = 2131558848(0x7f0d01c0, float:1.8743023E38)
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
            java.lang.String r1 = "CompletionBannerBindingModel_{horizontalMargin="
            r0.<init>(r1)
            float r1 = r2.f38080k
            r0.append(r1)
            java.lang.String r1 = ", title="
            r0.append(r1)
            java.lang.String r1 = r2.l
            r0.append(r1)
            java.lang.String r1 = ", description="
            r0.append(r1)
            java.lang.String r1 = r2.f38081x
            r0.append(r1)
            java.lang.String r1 = ", actionText="
            r0.append(r1)
            java.lang.String r1 = r2.f38082y
            r0.append(r1)
            java.lang.String r1 = ", actionClickListener="
            r0.append(r1)
            com.airbnb.epoxy.q0 r1 = r2.f38078H
            r0.append(r1)
            java.lang.String r1 = ", dismissClickListener="
            r0.append(r1)
            com.airbnb.epoxy.q0 r1 = r2.f38079L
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
