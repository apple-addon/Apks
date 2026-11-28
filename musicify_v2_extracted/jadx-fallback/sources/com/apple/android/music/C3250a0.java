package com.apple.android.music;

/* JADX INFO: renamed from: com.apple.android.music.a0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3250a0 extends com.airbnb.epoxy.AbstractC3235l implements com.airbnb.epoxy.N<com.airbnb.epoxy.AbstractC3235l.a> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public java.lang.String f38281H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public java.lang.Integer f38282L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public java.lang.String f38283M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public float f38284Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public boolean f38285T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public boolean f38286U;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public com.apple.android.music.profiles.C4033z f38287k;
    public com.apple.android.music.profiles.C4013e l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public java.lang.String f38288x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public java.lang.String f38289y;

    public C3250a0() {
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
    public final void H(int r2, com.airbnb.epoxy.AbstractC3243u r3) {
            r1 = this;
            com.airbnb.epoxy.l$a r3 = (com.airbnb.epoxy.AbstractC3235l.a) r3
            com.apple.android.music.profiles.e r0 = r1.l
            if (r0 == 0) goto L9
            r0.g(r1, r3, r2)
        L9:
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
            r0 = 0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1 = 336(0x150, float:4.71E-43)
            boolean r0 = r3.j0(r1, r0)
            if (r0 == 0) goto Laa
            r0 = 441(0x1b9, float:6.18E-43)
            java.lang.String r1 = r2.f38288x
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto La2
            r0 = 424(0x1a8, float:5.94E-43)
            java.lang.String r1 = r2.f38289y
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L9a
            r0 = 108(0x6c, float:1.51E-43)
            java.lang.String r1 = r2.f38281H
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L92
            r0 = 131(0x83, float:1.84E-43)
            java.lang.Integer r1 = r2.f38282L
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L8a
            r0 = 190(0xbe, float:2.66E-43)
            java.lang.String r1 = r2.f38283M
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L82
            float r0 = r2.f38284Q
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            r1 = 186(0xba, float:2.6E-43)
            boolean r0 = r3.j0(r1, r0)
            if (r0 == 0) goto L7a
            boolean r0 = r2.f38285T
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r1 = 224(0xe0, float:3.14E-43)
            boolean r0 = r3.j0(r1, r0)
            if (r0 == 0) goto L72
            boolean r2 = r2.f38286U
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r0 = 223(0xdf, float:3.12E-43)
            boolean r2 = r3.j0(r0, r2)
            if (r2 == 0) goto L6a
            return
        L6a:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute isExplicit was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L72:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute isFavorite was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L7a:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute imageAspectRatio was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L82:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute imageUrl was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L8a:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute entityType was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L92:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute description was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L9a:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute subtitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        La2:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        Laa:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute position was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(com.airbnb.epoxy.AbstractC3245w r3, androidx.databinding.ViewDataBinding r4) {
            r2 = this;
            boolean r0 = r3 instanceof com.apple.android.music.C3250a0
            if (r0 != 0) goto L8
            r2.K(r4)
            return
        L8:
            com.apple.android.music.a0 r3 = (com.apple.android.music.C3250a0) r3
            java.lang.String r0 = r2.f38288x
            if (r0 == 0) goto L17
            java.lang.String r1 = r3.f38288x
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L22
            goto L1b
        L17:
            java.lang.String r0 = r3.f38288x
            if (r0 == 0) goto L22
        L1b:
            r0 = 441(0x1b9, float:6.18E-43)
            java.lang.String r1 = r2.f38288x
            r4.j0(r0, r1)
        L22:
            java.lang.String r0 = r2.f38289y
            if (r0 == 0) goto L2f
            java.lang.String r1 = r3.f38289y
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L3a
            goto L33
        L2f:
            java.lang.String r0 = r3.f38289y
            if (r0 == 0) goto L3a
        L33:
            r0 = 424(0x1a8, float:5.94E-43)
            java.lang.String r1 = r2.f38289y
            r4.j0(r0, r1)
        L3a:
            java.lang.String r0 = r2.f38281H
            if (r0 == 0) goto L47
            java.lang.String r1 = r3.f38281H
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L52
            goto L4b
        L47:
            java.lang.String r0 = r3.f38281H
            if (r0 == 0) goto L52
        L4b:
            r0 = 108(0x6c, float:1.51E-43)
            java.lang.String r1 = r2.f38281H
            r4.j0(r0, r1)
        L52:
            java.lang.Integer r0 = r2.f38282L
            if (r0 == 0) goto L5f
            java.lang.Integer r1 = r3.f38282L
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L6a
            goto L63
        L5f:
            java.lang.Integer r0 = r3.f38282L
            if (r0 == 0) goto L6a
        L63:
            r0 = 131(0x83, float:1.84E-43)
            java.lang.Integer r1 = r2.f38282L
            r4.j0(r0, r1)
        L6a:
            java.lang.String r0 = r2.f38283M
            if (r0 == 0) goto L77
            java.lang.String r1 = r3.f38283M
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L82
            goto L7b
        L77:
            java.lang.String r0 = r3.f38283M
            if (r0 == 0) goto L82
        L7b:
            r0 = 190(0xbe, float:2.66E-43)
            java.lang.String r1 = r2.f38283M
            r4.j0(r0, r1)
        L82:
            float r0 = r3.f38284Q
            float r1 = r2.f38284Q
            int r0 = java.lang.Float.compare(r0, r1)
            if (r0 == 0) goto L97
            float r0 = r2.f38284Q
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            r1 = 186(0xba, float:2.6E-43)
            r4.j0(r1, r0)
        L97:
            boolean r0 = r2.f38285T
            boolean r1 = r3.f38285T
            if (r0 == r1) goto La6
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r1 = 224(0xe0, float:3.14E-43)
            r4.j0(r1, r0)
        La6:
            boolean r2 = r2.f38286U
            boolean r3 = r3.f38286U
            if (r2 == r3) goto Lb5
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r3 = 223(0xdf, float:3.12E-43)
            r4.j0(r3, r2)
        Lb5:
            return
    }

    @Override // com.airbnb.epoxy.N
    public final void b(int r2, java.lang.Object r3) {
            r1 = this;
            com.airbnb.epoxy.l$a r3 = (com.airbnb.epoxy.AbstractC3235l.a) r3
            com.apple.android.music.profiles.z r0 = r1.f38287k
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
            goto Laf
        L5:
            boolean r1 = r5 instanceof com.apple.android.music.C3250a0
            r2 = 0
            if (r1 != 0) goto Lc
            goto Lae
        Lc:
            boolean r1 = super.equals(r5)
            if (r1 != 0) goto L14
            goto Lae
        L14:
            com.apple.android.music.a0 r5 = (com.apple.android.music.C3250a0) r5
            com.apple.android.music.profiles.z r1 = r4.f38287k
            if (r1 != 0) goto L1c
            r1 = r0
            goto L1d
        L1c:
            r1 = r2
        L1d:
            com.apple.android.music.profiles.z r3 = r5.f38287k
            if (r3 != 0) goto L23
            r3 = r0
            goto L24
        L23:
            r3 = r2
        L24:
            if (r1 == r3) goto L28
            goto Lae
        L28:
            com.apple.android.music.profiles.e r1 = r4.l
            if (r1 != 0) goto L2e
            r1 = r0
            goto L2f
        L2e:
            r1 = r2
        L2f:
            com.apple.android.music.profiles.e r3 = r5.l
            if (r3 != 0) goto L35
            r3 = r0
            goto L36
        L35:
            r3 = r2
        L36:
            if (r1 == r3) goto L3a
            goto Lae
        L3a:
            java.lang.String r1 = r4.f38288x
            if (r1 == 0) goto L48
            java.lang.String r3 = r5.f38288x
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L4e
            goto Lae
        L48:
            java.lang.String r1 = r5.f38288x
            if (r1 == 0) goto L4e
            goto Lae
        L4e:
            java.lang.String r1 = r4.f38289y
            if (r1 == 0) goto L5b
            java.lang.String r3 = r5.f38289y
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L60
            goto Lae
        L5b:
            java.lang.String r1 = r5.f38289y
            if (r1 == 0) goto L60
            goto Lae
        L60:
            java.lang.String r1 = r4.f38281H
            if (r1 == 0) goto L6d
            java.lang.String r3 = r5.f38281H
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L72
            goto Lae
        L6d:
            java.lang.String r1 = r5.f38281H
            if (r1 == 0) goto L72
            goto Lae
        L72:
            java.lang.Integer r1 = r4.f38282L
            if (r1 == 0) goto L7f
            java.lang.Integer r3 = r5.f38282L
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L84
            goto Lae
        L7f:
            java.lang.Integer r1 = r5.f38282L
            if (r1 == 0) goto L84
            goto Lae
        L84:
            java.lang.String r1 = r4.f38283M
            if (r1 == 0) goto L91
            java.lang.String r3 = r5.f38283M
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L96
            goto Lae
        L91:
            java.lang.String r1 = r5.f38283M
            if (r1 == 0) goto L96
            goto Lae
        L96:
            float r1 = r5.f38284Q
            float r3 = r4.f38284Q
            int r1 = java.lang.Float.compare(r1, r3)
            if (r1 == 0) goto La1
            goto Lae
        La1:
            boolean r1 = r4.f38285T
            boolean r3 = r5.f38285T
            if (r1 == r3) goto La8
            goto Lae
        La8:
            boolean r4 = r4.f38286U
            boolean r5 = r5.f38286U
            if (r4 == r5) goto Laf
        Lae:
            return r2
        Laf:
            return r0
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
            r4 = this;
            int r0 = super.hashCode()
            int r0 = r0 * 31
            com.apple.android.music.profiles.z r1 = r4.f38287k
            r2 = 1
            r3 = 0
            if (r1 == 0) goto Le
            r1 = r2
            goto Lf
        Le:
            r1 = r3
        Lf:
            int r0 = r0 + r1
            int r0 = r0 * 961
            com.apple.android.music.profiles.e r1 = r4.l
            if (r1 == 0) goto L17
            goto L18
        L17:
            r2 = r3
        L18:
            int r0 = r0 + r2
            int r0 = r0 * 29791
            java.lang.String r1 = r4.f38288x
            if (r1 == 0) goto L24
            int r1 = r1.hashCode()
            goto L25
        L24:
            r1 = r3
        L25:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r1 = r4.f38289y
            if (r1 == 0) goto L31
            int r1 = r1.hashCode()
            goto L32
        L31:
            r1 = r3
        L32:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r1 = r4.f38281H
            if (r1 == 0) goto L3e
            int r1 = r1.hashCode()
            goto L3f
        L3e:
            r1 = r3
        L3f:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.Integer r1 = r4.f38282L
            if (r1 == 0) goto L4b
            int r1 = r1.hashCode()
            goto L4c
        L4b:
            r1 = r3
        L4c:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r1 = r4.f38283M
            if (r1 == 0) goto L58
            int r1 = r1.hashCode()
            goto L59
        L58:
            r1 = r3
        L59:
            int r0 = r0 + r1
            int r0 = r0 * 31
            float r1 = r4.f38284Q
            r2 = 0
            int r2 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r2 == 0) goto L67
            int r3 = java.lang.Float.floatToIntBits(r1)
        L67:
            int r0 = r0 + r3
            int r0 = r0 * 31
            boolean r1 = r4.f38285T
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r4 = r4.f38286U
            int r0 = r0 + r4
            return r0
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
            r0 = this;
            r0 = 2131558962(0x7f0d0232, float:1.8743255E38)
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
            java.lang.String r1 = "FeatureListBBindingModel_{position=0, title="
            r0.<init>(r1)
            java.lang.String r1 = r2.f38288x
            r0.append(r1)
            java.lang.String r1 = ", subtitle="
            r0.append(r1)
            java.lang.String r1 = r2.f38289y
            r0.append(r1)
            java.lang.String r1 = ", description="
            r0.append(r1)
            java.lang.String r1 = r2.f38281H
            r0.append(r1)
            java.lang.String r1 = ", entityType="
            r0.append(r1)
            java.lang.Integer r1 = r2.f38282L
            r0.append(r1)
            java.lang.String r1 = ", imageUrl="
            r0.append(r1)
            java.lang.String r1 = r2.f38283M
            r0.append(r1)
            java.lang.String r1 = ", imageAspectRatio="
            r0.append(r1)
            float r1 = r2.f38284Q
            r0.append(r1)
            java.lang.String r1 = ", isFavorite="
            r0.append(r1)
            boolean r1 = r2.f38285T
            r0.append(r1)
            java.lang.String r1 = ", isExplicit="
            r0.append(r1)
            boolean r1 = r2.f38286U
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
    public final void x(int r2, java.lang.Object r3) {
            r1 = this;
            com.airbnb.epoxy.l$a r3 = (com.airbnb.epoxy.AbstractC3235l.a) r3
            com.apple.android.music.profiles.e r0 = r1.l
            if (r0 == 0) goto L9
            r0.g(r1, r3, r2)
        L9:
            return
    }
}
