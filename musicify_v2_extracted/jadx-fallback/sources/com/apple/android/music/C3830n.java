package com.apple.android.music;

/* JADX INFO: renamed from: com.apple.android.music.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3830n extends com.airbnb.epoxy.AbstractC3235l implements com.airbnb.epoxy.N<com.airbnb.epoxy.AbstractC3235l.a> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public java.lang.Integer f45544H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public java.lang.String f45545L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public java.lang.String f45546M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public java.lang.String f45547Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public com.airbnb.epoxy.q0 f45548T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public com.airbnb.epoxy.q0 f45549U;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f45550k;
    public float l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public float f45551x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public android.graphics.drawable.Drawable f45552y;

    public C3830n() {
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
            float r0 = r2.f45550k
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            r1 = 180(0xb4, float:2.52E-43)
            boolean r0 = r3.j0(r1, r0)
            if (r0 == 0) goto Lb9
            float r0 = r2.l
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            r1 = 193(0xc1, float:2.7E-43)
            boolean r0 = r3.j0(r1, r0)
            if (r0 == 0) goto Lb1
            float r0 = r2.f45551x
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            r1 = 187(0xbb, float:2.62E-43)
            boolean r0 = r3.j0(r1, r0)
            if (r0 == 0) goto La9
            r0 = 188(0xbc, float:2.63E-43)
            android.graphics.drawable.Drawable r1 = r2.f45552y
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto La1
            r0 = 189(0xbd, float:2.65E-43)
            java.lang.Integer r1 = r2.f45544H
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L99
            r0 = 441(0x1b9, float:6.18E-43)
            java.lang.String r1 = r2.f45545L
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L91
            r0 = 108(0x6c, float:1.51E-43)
            java.lang.String r1 = r2.f45546M
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L89
            r0 = 12
            java.lang.String r1 = r2.f45547Q
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L81
            com.airbnb.epoxy.q0 r0 = r2.f45548T
            r1 = 8
            boolean r0 = r3.j0(r1, r0)
            if (r0 == 0) goto L79
            com.airbnb.epoxy.q0 r2 = r2.f45549U
            r0 = 112(0x70, float:1.57E-43)
            boolean r2 = r3.j0(r0, r2)
            if (r2 == 0) goto L71
            return
        L71:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute dismissClickListener was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L79:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute actionClickListener was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L81:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute actionText was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L89:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute description was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L91:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L99:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute imageTint was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        La1:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute imageSrc was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        La9:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute imageHeight was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        Lb1:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute imageWidth was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        Lb9:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute horizontalMargin was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(com.airbnb.epoxy.AbstractC3245w r6, androidx.databinding.ViewDataBinding r7) {
            r5 = this;
            boolean r0 = r6 instanceof com.apple.android.music.C3830n
            if (r0 != 0) goto L8
            r5.K(r7)
            return
        L8:
            com.apple.android.music.n r6 = (com.apple.android.music.C3830n) r6
            float r0 = r6.f45550k
            float r1 = r5.f45550k
            int r0 = java.lang.Float.compare(r0, r1)
            if (r0 == 0) goto L1f
            float r0 = r5.f45550k
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            r1 = 180(0xb4, float:2.52E-43)
            r7.j0(r1, r0)
        L1f:
            float r0 = r6.l
            float r1 = r5.l
            int r0 = java.lang.Float.compare(r0, r1)
            if (r0 == 0) goto L34
            float r0 = r5.l
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            r1 = 193(0xc1, float:2.7E-43)
            r7.j0(r1, r0)
        L34:
            float r0 = r6.f45551x
            float r1 = r5.f45551x
            int r0 = java.lang.Float.compare(r0, r1)
            if (r0 == 0) goto L49
            float r0 = r5.f45551x
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            r1 = 187(0xbb, float:2.62E-43)
            r7.j0(r1, r0)
        L49:
            android.graphics.drawable.Drawable r0 = r5.f45552y
            if (r0 == 0) goto L56
            android.graphics.drawable.Drawable r1 = r6.f45552y
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L61
            goto L5a
        L56:
            android.graphics.drawable.Drawable r0 = r6.f45552y
            if (r0 == 0) goto L61
        L5a:
            r0 = 188(0xbc, float:2.63E-43)
            android.graphics.drawable.Drawable r1 = r5.f45552y
            r7.j0(r0, r1)
        L61:
            java.lang.Integer r0 = r5.f45544H
            if (r0 == 0) goto L6e
            java.lang.Integer r1 = r6.f45544H
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L79
            goto L72
        L6e:
            java.lang.Integer r0 = r6.f45544H
            if (r0 == 0) goto L79
        L72:
            r0 = 189(0xbd, float:2.65E-43)
            java.lang.Integer r1 = r5.f45544H
            r7.j0(r0, r1)
        L79:
            java.lang.String r0 = r5.f45545L
            if (r0 == 0) goto L86
            java.lang.String r1 = r6.f45545L
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L91
            goto L8a
        L86:
            java.lang.String r0 = r6.f45545L
            if (r0 == 0) goto L91
        L8a:
            r0 = 441(0x1b9, float:6.18E-43)
            java.lang.String r1 = r5.f45545L
            r7.j0(r0, r1)
        L91:
            java.lang.String r0 = r5.f45546M
            if (r0 == 0) goto L9e
            java.lang.String r1 = r6.f45546M
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto La9
            goto La2
        L9e:
            java.lang.String r0 = r6.f45546M
            if (r0 == 0) goto La9
        La2:
            r0 = 108(0x6c, float:1.51E-43)
            java.lang.String r1 = r5.f45546M
            r7.j0(r0, r1)
        La9:
            java.lang.String r0 = r5.f45547Q
            if (r0 == 0) goto Lb6
            java.lang.String r1 = r6.f45547Q
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto Lc1
            goto Lba
        Lb6:
            java.lang.String r0 = r6.f45547Q
            if (r0 == 0) goto Lc1
        Lba:
            r0 = 12
            java.lang.String r1 = r5.f45547Q
            r7.j0(r0, r1)
        Lc1:
            com.airbnb.epoxy.q0 r0 = r5.f45548T
            r1 = 0
            r2 = 1
            if (r0 != 0) goto Lc9
            r3 = r2
            goto Lca
        Lc9:
            r3 = r1
        Lca:
            com.airbnb.epoxy.q0 r4 = r6.f45548T
            if (r4 != 0) goto Ld0
            r4 = r2
            goto Ld1
        Ld0:
            r4 = r1
        Ld1:
            if (r3 == r4) goto Ld8
            r3 = 8
            r7.j0(r3, r0)
        Ld8:
            com.airbnb.epoxy.q0 r5 = r5.f45549U
            if (r5 != 0) goto Lde
            r0 = r2
            goto Ldf
        Lde:
            r0 = r1
        Ldf:
            com.airbnb.epoxy.q0 r6 = r6.f45549U
            if (r6 != 0) goto Le4
            r1 = r2
        Le4:
            if (r0 == r1) goto Leb
            r6 = 112(0x70, float:1.57E-43)
            r7.j0(r6, r5)
        Leb:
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
            goto Lbd
        L5:
            boolean r1 = r5 instanceof com.apple.android.music.C3830n
            r2 = 0
            if (r1 != 0) goto Lc
            goto Lbc
        Lc:
            boolean r1 = super.equals(r5)
            if (r1 != 0) goto L14
            goto Lbc
        L14:
            com.apple.android.music.n r5 = (com.apple.android.music.C3830n) r5
            r5.getClass()
            float r1 = r5.f45550k
            float r3 = r4.f45550k
            int r1 = java.lang.Float.compare(r1, r3)
            if (r1 == 0) goto L25
            goto Lbc
        L25:
            float r1 = r5.l
            float r3 = r4.l
            int r1 = java.lang.Float.compare(r1, r3)
            if (r1 == 0) goto L31
            goto Lbc
        L31:
            float r1 = r5.f45551x
            float r3 = r4.f45551x
            int r1 = java.lang.Float.compare(r1, r3)
            if (r1 == 0) goto L3d
            goto Lbc
        L3d:
            android.graphics.drawable.Drawable r1 = r4.f45552y
            if (r1 == 0) goto L4b
            android.graphics.drawable.Drawable r3 = r5.f45552y
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L51
            goto Lbc
        L4b:
            android.graphics.drawable.Drawable r1 = r5.f45552y
            if (r1 == 0) goto L51
            goto Lbc
        L51:
            java.lang.Integer r1 = r4.f45544H
            if (r1 == 0) goto L5f
            java.lang.Integer r3 = r5.f45544H
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L65
            goto Lbc
        L5f:
            java.lang.Integer r1 = r5.f45544H
            if (r1 == 0) goto L65
            goto Lbc
        L65:
            java.lang.String r1 = r4.f45545L
            if (r1 == 0) goto L72
            java.lang.String r3 = r5.f45545L
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L77
            goto Lbc
        L72:
            java.lang.String r1 = r5.f45545L
            if (r1 == 0) goto L77
            goto Lbc
        L77:
            java.lang.String r1 = r4.f45546M
            if (r1 == 0) goto L84
            java.lang.String r3 = r5.f45546M
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L89
            goto Lbc
        L84:
            java.lang.String r1 = r5.f45546M
            if (r1 == 0) goto L89
            goto Lbc
        L89:
            java.lang.String r1 = r4.f45547Q
            if (r1 == 0) goto L96
            java.lang.String r3 = r5.f45547Q
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L9b
            goto Lbc
        L96:
            java.lang.String r1 = r5.f45547Q
            if (r1 == 0) goto L9b
            goto Lbc
        L9b:
            com.airbnb.epoxy.q0 r1 = r4.f45548T
            if (r1 != 0) goto La1
            r1 = r0
            goto La2
        La1:
            r1 = r2
        La2:
            com.airbnb.epoxy.q0 r3 = r5.f45548T
            if (r3 != 0) goto La8
            r3 = r0
            goto La9
        La8:
            r3 = r2
        La9:
            if (r1 == r3) goto Lac
            goto Lbc
        Lac:
            com.airbnb.epoxy.q0 r4 = r4.f45549U
            if (r4 != 0) goto Lb2
            r4 = r0
            goto Lb3
        Lb2:
            r4 = r2
        Lb3:
            com.airbnb.epoxy.q0 r5 = r5.f45549U
            if (r5 != 0) goto Lb9
            r5 = r0
            goto Lba
        Lb9:
            r5 = r2
        Lba:
            if (r4 == r5) goto Lbd
        Lbc:
            return r2
        Lbd:
            return r0
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
            r5 = this;
            int r0 = super.hashCode()
            r1 = 28629151(0x1b4d89f, float:6.6432393E-38)
            int r0 = r0 * r1
            float r1 = r5.f45550k
            r2 = 0
            int r3 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            r4 = 0
            if (r3 == 0) goto L15
            int r1 = java.lang.Float.floatToIntBits(r1)
            goto L16
        L15:
            r1 = r4
        L16:
            int r0 = r0 + r1
            int r0 = r0 * 31
            float r1 = r5.l
            int r3 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r3 == 0) goto L24
            int r1 = java.lang.Float.floatToIntBits(r1)
            goto L25
        L24:
            r1 = r4
        L25:
            int r0 = r0 + r1
            int r0 = r0 * 31
            float r1 = r5.f45551x
            int r2 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r2 == 0) goto L33
            int r1 = java.lang.Float.floatToIntBits(r1)
            goto L34
        L33:
            r1 = r4
        L34:
            int r0 = r0 + r1
            int r0 = r0 * 31
            android.graphics.drawable.Drawable r1 = r5.f45552y
            if (r1 == 0) goto L40
            int r1 = r1.hashCode()
            goto L41
        L40:
            r1 = r4
        L41:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.Integer r1 = r5.f45544H
            if (r1 == 0) goto L4d
            int r1 = r1.hashCode()
            goto L4e
        L4d:
            r1 = r4
        L4e:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r1 = r5.f45545L
            if (r1 == 0) goto L5a
            int r1 = r1.hashCode()
            goto L5b
        L5a:
            r1 = r4
        L5b:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r1 = r5.f45546M
            if (r1 == 0) goto L67
            int r1 = r1.hashCode()
            goto L68
        L67:
            r1 = r4
        L68:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r1 = r5.f45547Q
            if (r1 == 0) goto L74
            int r1 = r1.hashCode()
            goto L75
        L74:
            r1 = r4
        L75:
            int r0 = r0 + r1
            int r0 = r0 * 31
            com.airbnb.epoxy.q0 r1 = r5.f45548T
            r2 = 1
            if (r1 == 0) goto L7f
            r1 = r2
            goto L80
        L7f:
            r1 = r4
        L80:
            int r0 = r0 + r1
            int r0 = r0 * 31
            com.airbnb.epoxy.q0 r5 = r5.f45549U
            if (r5 == 0) goto L88
            r4 = r2
        L88:
            int r0 = r0 + r4
            return r0
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
            r0 = this;
            r0 = 2131558430(0x7f0d001e, float:1.8742176E38)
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
            java.lang.String r1 = "ActionBannerBindingModel_{horizontalMargin="
            r0.<init>(r1)
            float r1 = r2.f45550k
            r0.append(r1)
            java.lang.String r1 = ", imageWidth="
            r0.append(r1)
            float r1 = r2.l
            r0.append(r1)
            java.lang.String r1 = ", imageHeight="
            r0.append(r1)
            float r1 = r2.f45551x
            r0.append(r1)
            java.lang.String r1 = ", imageSrc="
            r0.append(r1)
            android.graphics.drawable.Drawable r1 = r2.f45552y
            r0.append(r1)
            java.lang.String r1 = ", imageTint="
            r0.append(r1)
            java.lang.Integer r1 = r2.f45544H
            r0.append(r1)
            java.lang.String r1 = ", title="
            r0.append(r1)
            java.lang.String r1 = r2.f45545L
            r0.append(r1)
            java.lang.String r1 = ", description="
            r0.append(r1)
            java.lang.String r1 = r2.f45546M
            r0.append(r1)
            java.lang.String r1 = ", actionText="
            r0.append(r1)
            java.lang.String r1 = r2.f45547Q
            r0.append(r1)
            java.lang.String r1 = ", actionClickListener="
            r0.append(r1)
            com.airbnb.epoxy.q0 r1 = r2.f45548T
            r0.append(r1)
            java.lang.String r1 = ", dismissClickListener="
            r0.append(r1)
            com.airbnb.epoxy.q0 r1 = r2.f45549U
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
