package com.apple.android.music;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Y0 extends com.airbnb.epoxy.AbstractC3235l implements com.airbnb.epoxy.N<com.airbnb.epoxy.AbstractC3235l.a> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public float f38258H;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public com.apple.android.music.search2.h f38259k;
    public J4.X0 l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public java.util.ArrayList f38260x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public java.util.ArrayList f38261y;

    public Y0() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // com.airbnb.epoxy.AbstractC3235l, com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void A(java.lang.Object r1) {
            r0 = this;
            com.airbnb.epoxy.l$a r1 = (com.airbnb.epoxy.AbstractC3235l.a) r1
            r0.M(r1)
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
    public final /* bridge */ /* synthetic */ void I(com.airbnb.epoxy.AbstractC3243u r1) {
            r0 = this;
            com.airbnb.epoxy.l$a r1 = (com.airbnb.epoxy.AbstractC3235l.a) r1
            r0.M(r1)
            return
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void K(androidx.databinding.ViewDataBinding r3) {
            r2 = this;
            java.util.ArrayList r0 = r2.f38260x
            r1 = 367(0x16f, float:5.14E-43)
            boolean r0 = r3.j0(r1, r0)
            if (r0 == 0) goto L33
            java.util.ArrayList r0 = r2.f38261y
            r1 = 194(0xc2, float:2.72E-43)
            boolean r0 = r3.j0(r1, r0)
            if (r0 == 0) goto L2b
            float r2 = r2.f38258H
            java.lang.Float r2 = java.lang.Float.valueOf(r2)
            r0 = 281(0x119, float:3.94E-43)
            boolean r2 = r3.j0(r0, r2)
            if (r2 == 0) goto L23
            return
        L23:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute marginTop was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L2b:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute impressionIds was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L33:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute searchTileViews was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(com.airbnb.epoxy.AbstractC3245w r6, androidx.databinding.ViewDataBinding r7) {
            r5 = this;
            boolean r0 = r6 instanceof com.apple.android.music.Y0
            if (r0 != 0) goto L8
            r5.K(r7)
            return
        L8:
            com.apple.android.music.Y0 r6 = (com.apple.android.music.Y0) r6
            java.util.ArrayList r0 = r5.f38260x
            r1 = 0
            r2 = 1
            if (r0 != 0) goto L12
            r3 = r2
            goto L13
        L12:
            r3 = r1
        L13:
            java.util.ArrayList r4 = r6.f38260x
            if (r4 != 0) goto L18
            r1 = r2
        L18:
            if (r3 == r1) goto L1f
            r1 = 367(0x16f, float:5.14E-43)
            r7.j0(r1, r0)
        L1f:
            java.util.ArrayList r0 = r5.f38261y
            if (r0 == 0) goto L2c
            java.util.ArrayList r1 = r6.f38261y
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L37
            goto L30
        L2c:
            java.util.ArrayList r0 = r6.f38261y
            if (r0 == 0) goto L37
        L30:
            java.util.ArrayList r0 = r5.f38261y
            r1 = 194(0xc2, float:2.72E-43)
            r7.j0(r1, r0)
        L37:
            float r6 = r6.f38258H
            float r0 = r5.f38258H
            int r6 = java.lang.Float.compare(r6, r0)
            if (r6 == 0) goto L4c
            float r5 = r5.f38258H
            java.lang.Float r5 = java.lang.Float.valueOf(r5)
            r6 = 281(0x119, float:3.94E-43)
            r7.j0(r6, r5)
        L4c:
            return
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void M(com.airbnb.epoxy.AbstractC3235l.a r2) {
            r1 = this;
            super.M(r2)
            J4.X0 r0 = r1.l
            if (r0 == 0) goto La
            r0.d(r1, r2)
        La:
            return
    }

    @Override // com.airbnb.epoxy.N
    public final void b(int r2, java.lang.Object r3) {
            r1 = this;
            com.airbnb.epoxy.l$a r3 = (com.airbnb.epoxy.AbstractC3235l.a) r3
            com.apple.android.music.search2.h r0 = r1.f38259k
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
            goto L66
        L5:
            boolean r1 = r5 instanceof com.apple.android.music.Y0
            r2 = 0
            if (r1 != 0) goto Lc
            goto L65
        Lc:
            boolean r1 = super.equals(r5)
            if (r1 != 0) goto L14
            goto L65
        L14:
            com.apple.android.music.Y0 r5 = (com.apple.android.music.Y0) r5
            com.apple.android.music.search2.h r1 = r4.f38259k
            if (r1 != 0) goto L1c
            r1 = r0
            goto L1d
        L1c:
            r1 = r2
        L1d:
            com.apple.android.music.search2.h r3 = r5.f38259k
            if (r3 != 0) goto L23
            r3 = r0
            goto L24
        L23:
            r3 = r2
        L24:
            if (r1 == r3) goto L27
            goto L65
        L27:
            J4.X0 r1 = r4.l
            if (r1 != 0) goto L2d
            r1 = r0
            goto L2e
        L2d:
            r1 = r2
        L2e:
            J4.X0 r3 = r5.l
            if (r3 != 0) goto L34
            r3 = r0
            goto L35
        L34:
            r3 = r2
        L35:
            if (r1 == r3) goto L38
            goto L65
        L38:
            java.util.ArrayList r1 = r4.f38260x
            if (r1 != 0) goto L3e
            r1 = r0
            goto L3f
        L3e:
            r1 = r2
        L3f:
            java.util.ArrayList r3 = r5.f38260x
            if (r3 != 0) goto L45
            r3 = r0
            goto L46
        L45:
            r3 = r2
        L46:
            if (r1 == r3) goto L49
            goto L65
        L49:
            java.util.ArrayList r1 = r4.f38261y
            if (r1 == 0) goto L56
            java.util.ArrayList r3 = r5.f38261y
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L5b
            goto L65
        L56:
            java.util.ArrayList r1 = r5.f38261y
            if (r1 == 0) goto L5b
            goto L65
        L5b:
            float r5 = r5.f38258H
            float r4 = r4.f38258H
            int r4 = java.lang.Float.compare(r5, r4)
            if (r4 == 0) goto L66
        L65:
            return r2
        L66:
            return r0
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
            r4 = this;
            int r0 = super.hashCode()
            int r0 = r0 * 31
            com.apple.android.music.search2.h r1 = r4.f38259k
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
            J4.X0 r1 = r4.l
            if (r1 == 0) goto L18
            r1 = r2
            goto L19
        L18:
            r1 = r3
        L19:
            int r0 = r0 + r1
            int r0 = r0 * 29791
            java.util.ArrayList r1 = r4.f38260x
            if (r1 == 0) goto L21
            goto L22
        L21:
            r2 = r3
        L22:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.util.ArrayList r1 = r4.f38261y
            if (r1 == 0) goto L2e
            int r1 = r1.hashCode()
            goto L2f
        L2e:
            r1 = r3
        L2f:
            int r0 = r0 + r1
            int r0 = r0 * 31
            float r4 = r4.f38258H
            r1 = 0
            int r1 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r1 == 0) goto L3d
            int r3 = java.lang.Float.floatToIntBits(r4)
        L3d:
            int r0 = r0 + r3
            return r0
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
            r0 = this;
            r0 = 2131560212(0x7f0d0714, float:1.874579E38)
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
            java.lang.String r1 = "SearchLandingRowBindingModel_{searchTileViews="
            r0.<init>(r1)
            java.util.ArrayList r1 = r2.f38260x
            r0.append(r1)
            java.lang.String r1 = ", impressionIds="
            r0.append(r1)
            java.util.ArrayList r1 = r2.f38261y
            r0.append(r1)
            java.lang.String r1 = ", marginTop="
            r0.append(r1)
            float r1 = r2.f38258H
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
