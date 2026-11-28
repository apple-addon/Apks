package com.apple.android.music;

/* JADX INFO: renamed from: com.apple.android.music.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3615l extends com.airbnb.epoxy.AbstractC3235l implements com.airbnb.epoxy.N<com.airbnb.epoxy.AbstractC3235l.a> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public java.lang.Boolean f43608H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public java.lang.String f43609L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public java.lang.String f43610M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public float f43611Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public java.lang.Boolean f43612T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public com.airbnb.epoxy.q0 f43613U;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public A6.k f43614k;
    public java.lang.String l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public java.lang.String f43615x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public java.lang.String f43616y;

    public C3615l() {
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
            A6.k r0 = r1.f43614k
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
            r0 = 441(0x1b9, float:6.18E-43)
            java.lang.String r1 = r2.l
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto Lb1
            r0 = 108(0x6c, float:1.51E-43)
            java.lang.String r1 = r2.f43615x
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto La9
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r1 = 170(0xaa, float:2.38E-43)
            boolean r0 = r3.j0(r1, r0)
            if (r0 == 0) goto La1
            r0 = 179(0xb3, float:2.51E-43)
            java.lang.String r1 = r2.f43616y
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L99
            r0 = 229(0xe5, float:3.21E-43)
            java.lang.Boolean r1 = r2.f43608H
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L91
            r0 = 47
            java.lang.String r1 = r2.f43609L
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L89
            r0 = 152(0x98, float:2.13E-43)
            java.lang.String r1 = r2.f43610M
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L81
            float r0 = r2.f43611Q
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            r1 = 462(0x1ce, float:6.47E-43)
            boolean r0 = r3.j0(r1, r0)
            if (r0 == 0) goto L79
            r0 = 221(0xdd, float:3.1E-43)
            java.lang.Boolean r1 = r2.f43612T
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L71
            com.airbnb.epoxy.q0 r2 = r2.f43613U
            r0 = 134(0x86, float:1.88E-43)
            boolean r2 = r3.j0(r0, r2)
            if (r2 == 0) goto L69
            return
        L69:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute expandCollapseListener was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L71:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute isExpanded was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L79:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute widthPercent was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L81:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute genre was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L89:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute bornDate was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L91:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute isGroup was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L99:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute hometown was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        La1:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute hideEllipse was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        La9:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute description was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        Lb1:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(com.airbnb.epoxy.AbstractC3245w r4, androidx.databinding.ViewDataBinding r5) {
            r3 = this;
            boolean r0 = r4 instanceof com.apple.android.music.C3615l
            if (r0 != 0) goto L8
            r3.K(r5)
            return
        L8:
            com.apple.android.music.l r4 = (com.apple.android.music.C3615l) r4
            java.lang.String r0 = r3.l
            if (r0 == 0) goto L17
            java.lang.String r1 = r4.l
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L22
            goto L1b
        L17:
            java.lang.String r0 = r4.l
            if (r0 == 0) goto L22
        L1b:
            r0 = 441(0x1b9, float:6.18E-43)
            java.lang.String r1 = r3.l
            r5.j0(r0, r1)
        L22:
            java.lang.String r0 = r3.f43615x
            if (r0 == 0) goto L2f
            java.lang.String r1 = r4.f43615x
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L3a
            goto L33
        L2f:
            java.lang.String r0 = r4.f43615x
            if (r0 == 0) goto L3a
        L33:
            r0 = 108(0x6c, float:1.51E-43)
            java.lang.String r1 = r3.f43615x
            r5.j0(r0, r1)
        L3a:
            java.lang.String r0 = r3.f43616y
            if (r0 == 0) goto L47
            java.lang.String r1 = r4.f43616y
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L52
            goto L4b
        L47:
            java.lang.String r0 = r4.f43616y
            if (r0 == 0) goto L52
        L4b:
            r0 = 179(0xb3, float:2.51E-43)
            java.lang.String r1 = r3.f43616y
            r5.j0(r0, r1)
        L52:
            java.lang.Boolean r0 = r3.f43608H
            if (r0 == 0) goto L5f
            java.lang.Boolean r1 = r4.f43608H
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L6a
            goto L63
        L5f:
            java.lang.Boolean r0 = r4.f43608H
            if (r0 == 0) goto L6a
        L63:
            r0 = 229(0xe5, float:3.21E-43)
            java.lang.Boolean r1 = r3.f43608H
            r5.j0(r0, r1)
        L6a:
            java.lang.String r0 = r3.f43609L
            if (r0 == 0) goto L77
            java.lang.String r1 = r4.f43609L
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L82
            goto L7b
        L77:
            java.lang.String r0 = r4.f43609L
            if (r0 == 0) goto L82
        L7b:
            r0 = 47
            java.lang.String r1 = r3.f43609L
            r5.j0(r0, r1)
        L82:
            java.lang.String r0 = r3.f43610M
            if (r0 == 0) goto L8f
            java.lang.String r1 = r4.f43610M
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L9a
            goto L93
        L8f:
            java.lang.String r0 = r4.f43610M
            if (r0 == 0) goto L9a
        L93:
            r0 = 152(0x98, float:2.13E-43)
            java.lang.String r1 = r3.f43610M
            r5.j0(r0, r1)
        L9a:
            float r0 = r4.f43611Q
            float r1 = r3.f43611Q
            int r0 = java.lang.Float.compare(r0, r1)
            if (r0 == 0) goto Laf
            float r0 = r3.f43611Q
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            r1 = 462(0x1ce, float:6.47E-43)
            r5.j0(r1, r0)
        Laf:
            java.lang.Boolean r0 = r3.f43612T
            if (r0 == 0) goto Lbc
            java.lang.Boolean r1 = r4.f43612T
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto Lc7
            goto Lc0
        Lbc:
            java.lang.Boolean r0 = r4.f43612T
            if (r0 == 0) goto Lc7
        Lc0:
            r0 = 221(0xdd, float:3.1E-43)
            java.lang.Boolean r1 = r3.f43612T
            r5.j0(r0, r1)
        Lc7:
            com.airbnb.epoxy.q0 r3 = r3.f43613U
            r0 = 0
            r1 = 1
            if (r3 != 0) goto Lcf
            r2 = r1
            goto Ld0
        Lcf:
            r2 = r0
        Ld0:
            com.airbnb.epoxy.q0 r4 = r4.f43613U
            if (r4 != 0) goto Ld5
            r0 = r1
        Ld5:
            if (r2 == r0) goto Ldc
            r4 = 134(0x86, float:1.88E-43)
            r5.j0(r4, r3)
        Ldc:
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
            goto Lcc
        L5:
            boolean r1 = r5 instanceof com.apple.android.music.C3615l
            r2 = 0
            if (r1 != 0) goto Lc
            goto Lcb
        Lc:
            boolean r1 = super.equals(r5)
            if (r1 != 0) goto L14
            goto Lcb
        L14:
            com.apple.android.music.l r5 = (com.apple.android.music.C3615l) r5
            r5.getClass()
            A6.k r1 = r4.f43614k
            if (r1 != 0) goto L1f
            r1 = r0
            goto L20
        L1f:
            r1 = r2
        L20:
            A6.k r3 = r5.f43614k
            if (r3 != 0) goto L26
            r3 = r0
            goto L27
        L26:
            r3 = r2
        L27:
            if (r1 == r3) goto L2b
            goto Lcb
        L2b:
            java.lang.String r1 = r4.l
            if (r1 == 0) goto L39
            java.lang.String r3 = r5.l
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L3f
            goto Lcb
        L39:
            java.lang.String r1 = r5.l
            if (r1 == 0) goto L3f
            goto Lcb
        L3f:
            java.lang.String r1 = r4.f43615x
            if (r1 == 0) goto L4d
            java.lang.String r3 = r5.f43615x
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L53
            goto Lcb
        L4d:
            java.lang.String r1 = r5.f43615x
            if (r1 == 0) goto L53
            goto Lcb
        L53:
            java.lang.String r1 = r4.f43616y
            if (r1 == 0) goto L61
            java.lang.String r3 = r5.f43616y
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L67
            goto Lcb
        L61:
            java.lang.String r1 = r5.f43616y
            if (r1 == 0) goto L67
            goto Lcb
        L67:
            java.lang.Boolean r1 = r4.f43608H
            if (r1 == 0) goto L75
            java.lang.Boolean r3 = r5.f43608H
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L7a
            goto Lcb
        L75:
            java.lang.Boolean r1 = r5.f43608H
            if (r1 == 0) goto L7a
            goto Lcb
        L7a:
            java.lang.String r1 = r4.f43609L
            if (r1 == 0) goto L87
            java.lang.String r3 = r5.f43609L
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L8c
            goto Lcb
        L87:
            java.lang.String r1 = r5.f43609L
            if (r1 == 0) goto L8c
            goto Lcb
        L8c:
            java.lang.String r1 = r4.f43610M
            if (r1 == 0) goto L99
            java.lang.String r3 = r5.f43610M
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L9e
            goto Lcb
        L99:
            java.lang.String r1 = r5.f43610M
            if (r1 == 0) goto L9e
            goto Lcb
        L9e:
            float r1 = r5.f43611Q
            float r3 = r4.f43611Q
            int r1 = java.lang.Float.compare(r1, r3)
            if (r1 == 0) goto La9
            goto Lcb
        La9:
            java.lang.Boolean r1 = r4.f43612T
            if (r1 == 0) goto Lb6
            java.lang.Boolean r3 = r5.f43612T
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto Lbb
            goto Lcb
        Lb6:
            java.lang.Boolean r1 = r5.f43612T
            if (r1 == 0) goto Lbb
            goto Lcb
        Lbb:
            com.airbnb.epoxy.q0 r4 = r4.f43613U
            if (r4 != 0) goto Lc1
            r4 = r0
            goto Lc2
        Lc1:
            r4 = r2
        Lc2:
            com.airbnb.epoxy.q0 r5 = r5.f43613U
            if (r5 != 0) goto Lc8
            r5 = r0
            goto Lc9
        Lc8:
            r5 = r2
        Lc9:
            if (r4 == r5) goto Lcc
        Lcb:
            return r2
        Lcc:
            return r0
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
            r5 = this;
            int r0 = super.hashCode()
            int r0 = r0 * 29791
            A6.k r1 = r5.f43614k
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
            java.lang.String r1 = r5.l
            if (r1 == 0) goto L1b
            int r1 = r1.hashCode()
            goto L1c
        L1b:
            r1 = r3
        L1c:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r1 = r5.f43615x
            if (r1 == 0) goto L28
            int r1 = r1.hashCode()
            goto L29
        L28:
            r1 = r3
        L29:
            int r0 = r0 + r1
            int r0 = r0 * 961
            java.lang.String r1 = r5.f43616y
            if (r1 == 0) goto L35
            int r1 = r1.hashCode()
            goto L36
        L35:
            r1 = r3
        L36:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.Boolean r1 = r5.f43608H
            if (r1 == 0) goto L42
            int r1 = r1.hashCode()
            goto L43
        L42:
            r1 = r3
        L43:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r1 = r5.f43609L
            if (r1 == 0) goto L4f
            int r1 = r1.hashCode()
            goto L50
        L4f:
            r1 = r3
        L50:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r1 = r5.f43610M
            if (r1 == 0) goto L5c
            int r1 = r1.hashCode()
            goto L5d
        L5c:
            r1 = r3
        L5d:
            int r0 = r0 + r1
            int r0 = r0 * 31
            float r1 = r5.f43611Q
            r4 = 0
            int r4 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r4 == 0) goto L6c
            int r1 = java.lang.Float.floatToIntBits(r1)
            goto L6d
        L6c:
            r1 = r3
        L6d:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.Boolean r1 = r5.f43612T
            if (r1 == 0) goto L79
            int r1 = r1.hashCode()
            goto L7a
        L79:
            r1 = r3
        L7a:
            int r0 = r0 + r1
            int r0 = r0 * 31
            com.airbnb.epoxy.q0 r5 = r5.f43613U
            if (r5 == 0) goto L82
            goto L83
        L82:
            r2 = r3
        L83:
            int r0 = r0 + r2
            return r0
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
            r0 = this;
            r0 = 2131558428(0x7f0d001c, float:1.8742172E38)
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
            java.lang.String r1 = "AboutParagraphHorizontalBindingModel_{title="
            r0.<init>(r1)
            java.lang.String r1 = r2.l
            r0.append(r1)
            java.lang.String r1 = ", description="
            r0.append(r1)
            java.lang.String r1 = r2.f43615x
            r0.append(r1)
            java.lang.String r1 = ", hideEllipse=false, hometown="
            r0.append(r1)
            java.lang.String r1 = r2.f43616y
            r0.append(r1)
            java.lang.String r1 = ", isGroup="
            r0.append(r1)
            java.lang.Boolean r1 = r2.f43608H
            r0.append(r1)
            java.lang.String r1 = ", bornDate="
            r0.append(r1)
            java.lang.String r1 = r2.f43609L
            r0.append(r1)
            java.lang.String r1 = ", genre="
            r0.append(r1)
            java.lang.String r1 = r2.f43610M
            r0.append(r1)
            java.lang.String r1 = ", widthPercent="
            r0.append(r1)
            float r1 = r2.f43611Q
            r0.append(r1)
            java.lang.String r1 = ", isExpanded="
            r0.append(r1)
            java.lang.Boolean r1 = r2.f43612T
            r0.append(r1)
            java.lang.String r1 = ", expandCollapseListener="
            r0.append(r1)
            com.airbnb.epoxy.q0 r1 = r2.f43613U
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
            A6.k r0 = r1.f43614k
            if (r0 == 0) goto L9
            r0.g(r1, r3, r2)
        L9:
            return
    }
}
