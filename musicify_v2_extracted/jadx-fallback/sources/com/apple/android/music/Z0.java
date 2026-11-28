package com.apple.android.music;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Z0 extends com.airbnb.epoxy.AbstractC3235l implements com.airbnb.epoxy.N<com.airbnb.epoxy.AbstractC3235l.a> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public java.lang.String f38265H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public boolean f38266L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public java.lang.Integer f38267M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public java.lang.String f38268Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public java.lang.String f38269T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public com.airbnb.epoxy.q0 f38270U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public java.lang.Boolean f38271V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public boolean f38272W;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public p297o7.t0 f38273k;
    public androidx.lifecycle.MutableLiveData l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public java.lang.String f38274x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public java.lang.Integer f38275y;

    public Z0() {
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
            androidx.lifecycle.MutableLiveData r0 = r2.l
            r1 = 191(0xbf, float:2.68E-43)
            boolean r0 = r3.j0(r1, r0)
            if (r0 == 0) goto Lc7
            r0 = 26
            java.lang.String r1 = r2.f38274x
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto Lbf
            r0 = 323(0x143, float:4.53E-43)
            java.lang.Integer r1 = r2.f38275y
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto Lb7
            r0 = 80
            java.lang.String r1 = r2.f38265H
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto Laf
            boolean r0 = r2.f38266L
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r1 = 209(0xd1, float:2.93E-43)
            boolean r0 = r3.j0(r1, r0)
            if (r0 == 0) goto La7
            r0 = 131(0x83, float:1.84E-43)
            java.lang.Integer r1 = r2.f38267M
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L9f
            r0 = 441(0x1b9, float:6.18E-43)
            java.lang.String r1 = r2.f38268Q
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L97
            r0 = 424(0x1a8, float:5.94E-43)
            java.lang.String r1 = r2.f38269T
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L8f
            com.airbnb.epoxy.q0 r0 = r2.f38270U
            r1 = 79
            boolean r0 = r3.j0(r1, r0)
            if (r0 == 0) goto L87
            r0 = 155(0x9b, float:2.17E-43)
            java.lang.Boolean r1 = r2.f38271V
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L7f
            boolean r2 = r2.f38272W
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r0 = 224(0xe0, float:3.14E-43)
            boolean r2 = r3.j0(r0, r2)
            if (r2 == 0) goto L77
            return
        L77:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute isFavorite was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L7f:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute hasCollab was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L87:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute clickListener was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L8f:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute subtitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L97:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L9f:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute entityType was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        La7:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute isCloudIdUniversal was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        Laf:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute cloudLibraryId was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        Lb7:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute placeholderId was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        Lbf:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute artworkBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        Lc7:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute imageUrls was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(com.airbnb.epoxy.AbstractC3245w r6, androidx.databinding.ViewDataBinding r7) {
            r5 = this;
            boolean r0 = r6 instanceof com.apple.android.music.Z0
            if (r0 != 0) goto L8
            r5.K(r7)
            return
        L8:
            com.apple.android.music.Z0 r6 = (com.apple.android.music.Z0) r6
            androidx.lifecycle.MutableLiveData r0 = r5.l
            if (r0 == 0) goto L17
            androidx.lifecycle.MutableLiveData r1 = r6.l
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L22
            goto L1b
        L17:
            androidx.lifecycle.MutableLiveData r0 = r6.l
            if (r0 == 0) goto L22
        L1b:
            androidx.lifecycle.MutableLiveData r0 = r5.l
            r1 = 191(0xbf, float:2.68E-43)
            r7.j0(r1, r0)
        L22:
            java.lang.String r0 = r5.f38274x
            if (r0 == 0) goto L2f
            java.lang.String r1 = r6.f38274x
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L3a
            goto L33
        L2f:
            java.lang.String r0 = r6.f38274x
            if (r0 == 0) goto L3a
        L33:
            r0 = 26
            java.lang.String r1 = r5.f38274x
            r7.j0(r0, r1)
        L3a:
            java.lang.Integer r0 = r5.f38275y
            if (r0 == 0) goto L47
            java.lang.Integer r1 = r6.f38275y
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L52
            goto L4b
        L47:
            java.lang.Integer r0 = r6.f38275y
            if (r0 == 0) goto L52
        L4b:
            r0 = 323(0x143, float:4.53E-43)
            java.lang.Integer r1 = r5.f38275y
            r7.j0(r0, r1)
        L52:
            java.lang.String r0 = r5.f38265H
            if (r0 == 0) goto L5f
            java.lang.String r1 = r6.f38265H
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L6a
            goto L63
        L5f:
            java.lang.String r0 = r6.f38265H
            if (r0 == 0) goto L6a
        L63:
            r0 = 80
            java.lang.String r1 = r5.f38265H
            r7.j0(r0, r1)
        L6a:
            boolean r0 = r5.f38266L
            boolean r1 = r6.f38266L
            if (r0 == r1) goto L79
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r1 = 209(0xd1, float:2.93E-43)
            r7.j0(r1, r0)
        L79:
            java.lang.Integer r0 = r5.f38267M
            if (r0 == 0) goto L86
            java.lang.Integer r1 = r6.f38267M
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L91
            goto L8a
        L86:
            java.lang.Integer r0 = r6.f38267M
            if (r0 == 0) goto L91
        L8a:
            r0 = 131(0x83, float:1.84E-43)
            java.lang.Integer r1 = r5.f38267M
            r7.j0(r0, r1)
        L91:
            java.lang.String r0 = r5.f38268Q
            if (r0 == 0) goto L9e
            java.lang.String r1 = r6.f38268Q
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto La9
            goto La2
        L9e:
            java.lang.String r0 = r6.f38268Q
            if (r0 == 0) goto La9
        La2:
            r0 = 441(0x1b9, float:6.18E-43)
            java.lang.String r1 = r5.f38268Q
            r7.j0(r0, r1)
        La9:
            java.lang.String r0 = r5.f38269T
            if (r0 == 0) goto Lb6
            java.lang.String r1 = r6.f38269T
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto Lc1
            goto Lba
        Lb6:
            java.lang.String r0 = r6.f38269T
            if (r0 == 0) goto Lc1
        Lba:
            r0 = 424(0x1a8, float:5.94E-43)
            java.lang.String r1 = r5.f38269T
            r7.j0(r0, r1)
        Lc1:
            com.airbnb.epoxy.q0 r0 = r5.f38270U
            r1 = 0
            r2 = 1
            if (r0 != 0) goto Lc9
            r3 = r2
            goto Lca
        Lc9:
            r3 = r1
        Lca:
            com.airbnb.epoxy.q0 r4 = r6.f38270U
            if (r4 != 0) goto Lcf
            r1 = r2
        Lcf:
            if (r3 == r1) goto Ld6
            r1 = 79
            r7.j0(r1, r0)
        Ld6:
            java.lang.Boolean r0 = r5.f38271V
            if (r0 == 0) goto Le3
            java.lang.Boolean r1 = r6.f38271V
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto Lee
            goto Le7
        Le3:
            java.lang.Boolean r0 = r6.f38271V
            if (r0 == 0) goto Lee
        Le7:
            r0 = 155(0x9b, float:2.17E-43)
            java.lang.Boolean r1 = r5.f38271V
            r7.j0(r0, r1)
        Lee:
            boolean r5 = r5.f38272W
            boolean r6 = r6.f38272W
            if (r5 == r6) goto Lfd
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            r6 = 224(0xe0, float:3.14E-43)
            r7.j0(r6, r5)
        Lfd:
            return
    }

    @Override // com.airbnb.epoxy.N
    public final void b(int r2, java.lang.Object r3) {
            r1 = this;
            com.airbnb.epoxy.l$a r3 = (com.airbnb.epoxy.AbstractC3235l.a) r3
            o7.t0 r0 = r1.f38273k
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
            goto Le0
        L5:
            boolean r1 = r5 instanceof com.apple.android.music.Z0
            r2 = 0
            if (r1 != 0) goto Lc
            goto Ldf
        Lc:
            boolean r1 = super.equals(r5)
            if (r1 != 0) goto L14
            goto Ldf
        L14:
            com.apple.android.music.Z0 r5 = (com.apple.android.music.Z0) r5
            o7.t0 r1 = r4.f38273k
            if (r1 != 0) goto L1c
            r1 = r0
            goto L1d
        L1c:
            r1 = r2
        L1d:
            o7.t0 r3 = r5.f38273k
            if (r3 != 0) goto L23
            r3 = r0
            goto L24
        L23:
            r3 = r2
        L24:
            if (r1 == r3) goto L28
            goto Ldf
        L28:
            androidx.lifecycle.MutableLiveData r1 = r4.l
            if (r1 == 0) goto L36
            androidx.lifecycle.MutableLiveData r3 = r5.l
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L3c
            goto Ldf
        L36:
            androidx.lifecycle.MutableLiveData r1 = r5.l
            if (r1 == 0) goto L3c
            goto Ldf
        L3c:
            java.lang.String r1 = r4.f38274x
            if (r1 == 0) goto L4a
            java.lang.String r3 = r5.f38274x
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L50
            goto Ldf
        L4a:
            java.lang.String r1 = r5.f38274x
            if (r1 == 0) goto L50
            goto Ldf
        L50:
            java.lang.Integer r1 = r4.f38275y
            if (r1 == 0) goto L5e
            java.lang.Integer r3 = r5.f38275y
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L64
            goto Ldf
        L5e:
            java.lang.Integer r1 = r5.f38275y
            if (r1 == 0) goto L64
            goto Ldf
        L64:
            java.lang.String r1 = r4.f38265H
            if (r1 == 0) goto L72
            java.lang.String r3 = r5.f38265H
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L78
            goto Ldf
        L72:
            java.lang.String r1 = r5.f38265H
            if (r1 == 0) goto L78
            goto Ldf
        L78:
            boolean r1 = r4.f38266L
            boolean r3 = r5.f38266L
            if (r1 == r3) goto L80
            goto Ldf
        L80:
            java.lang.Integer r1 = r4.f38267M
            if (r1 == 0) goto L8d
            java.lang.Integer r3 = r5.f38267M
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L92
            goto Ldf
        L8d:
            java.lang.Integer r1 = r5.f38267M
            if (r1 == 0) goto L92
            goto Ldf
        L92:
            java.lang.String r1 = r4.f38268Q
            if (r1 == 0) goto L9f
            java.lang.String r3 = r5.f38268Q
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto La4
            goto Ldf
        L9f:
            java.lang.String r1 = r5.f38268Q
            if (r1 == 0) goto La4
            goto Ldf
        La4:
            java.lang.String r1 = r4.f38269T
            if (r1 == 0) goto Lb1
            java.lang.String r3 = r5.f38269T
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto Lb6
            goto Ldf
        Lb1:
            java.lang.String r1 = r5.f38269T
            if (r1 == 0) goto Lb6
            goto Ldf
        Lb6:
            com.airbnb.epoxy.q0 r1 = r4.f38270U
            if (r1 != 0) goto Lbc
            r1 = r0
            goto Lbd
        Lbc:
            r1 = r2
        Lbd:
            com.airbnb.epoxy.q0 r3 = r5.f38270U
            if (r3 != 0) goto Lc3
            r3 = r0
            goto Lc4
        Lc3:
            r3 = r2
        Lc4:
            if (r1 == r3) goto Lc7
            goto Ldf
        Lc7:
            java.lang.Boolean r1 = r4.f38271V
            if (r1 == 0) goto Ld4
            java.lang.Boolean r3 = r5.f38271V
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto Ld9
            goto Ldf
        Ld4:
            java.lang.Boolean r1 = r5.f38271V
            if (r1 == 0) goto Ld9
            goto Ldf
        Ld9:
            boolean r4 = r4.f38272W
            boolean r5 = r5.f38272W
            if (r4 == r5) goto Le0
        Ldf:
            return r2
        Le0:
            return r0
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
            r4 = this;
            int r0 = super.hashCode()
            int r0 = r0 * 31
            o7.t0 r1 = r4.f38273k
            r2 = 1
            r3 = 0
            if (r1 == 0) goto Le
            r1 = r2
            goto Lf
        Le:
            r1 = r3
        Lf:
            int r0 = r0 + r1
            r1 = 923521(0xe1781, float:1.294129E-39)
            int r0 = r0 * r1
            androidx.lifecycle.MutableLiveData r1 = r4.l
            if (r1 == 0) goto L1d
            int r1 = r1.hashCode()
            goto L1e
        L1d:
            r1 = r3
        L1e:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r1 = r4.f38274x
            if (r1 == 0) goto L2a
            int r1 = r1.hashCode()
            goto L2b
        L2a:
            r1 = r3
        L2b:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.Integer r1 = r4.f38275y
            if (r1 == 0) goto L37
            int r1 = r1.hashCode()
            goto L38
        L37:
            r1 = r3
        L38:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r1 = r4.f38265H
            if (r1 == 0) goto L44
            int r1 = r1.hashCode()
            goto L45
        L44:
            r1 = r3
        L45:
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r1 = r4.f38266L
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.Integer r1 = r4.f38267M
            if (r1 == 0) goto L56
            int r1 = r1.hashCode()
            goto L57
        L56:
            r1 = r3
        L57:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r1 = r4.f38268Q
            if (r1 == 0) goto L63
            int r1 = r1.hashCode()
            goto L64
        L63:
            r1 = r3
        L64:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r1 = r4.f38269T
            if (r1 == 0) goto L70
            int r1 = r1.hashCode()
            goto L71
        L70:
            r1 = r3
        L71:
            int r0 = r0 + r1
            int r0 = r0 * 31
            com.airbnb.epoxy.q0 r1 = r4.f38270U
            if (r1 == 0) goto L79
            goto L7a
        L79:
            r2 = r3
        L7a:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.Boolean r1 = r4.f38271V
            if (r1 == 0) goto L85
            int r3 = r1.hashCode()
        L85:
            int r0 = r0 + r3
            int r0 = r0 * 31
            boolean r4 = r4.f38272W
            int r0 = r0 + r4
            return r0
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
            r0 = this;
            r0 = 2131560223(0x7f0d071f, float:1.8745812E38)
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
            java.lang.String r1 = "SelectPlaylistListItemBindingModel_{imageUrls="
            r0.<init>(r1)
            androidx.lifecycle.MutableLiveData r1 = r2.l
            r0.append(r1)
            java.lang.String r1 = ", artworkBGColor="
            r0.append(r1)
            java.lang.String r1 = r2.f38274x
            r0.append(r1)
            java.lang.String r1 = ", placeholderId="
            r0.append(r1)
            java.lang.Integer r1 = r2.f38275y
            r0.append(r1)
            java.lang.String r1 = ", cloudLibraryId="
            r0.append(r1)
            java.lang.String r1 = r2.f38265H
            r0.append(r1)
            java.lang.String r1 = ", isCloudIdUniversal="
            r0.append(r1)
            boolean r1 = r2.f38266L
            r0.append(r1)
            java.lang.String r1 = ", entityType="
            r0.append(r1)
            java.lang.Integer r1 = r2.f38267M
            r0.append(r1)
            java.lang.String r1 = ", title="
            r0.append(r1)
            java.lang.String r1 = r2.f38268Q
            r0.append(r1)
            java.lang.String r1 = ", subtitle="
            r0.append(r1)
            java.lang.String r1 = r2.f38269T
            r0.append(r1)
            java.lang.String r1 = ", clickListener="
            r0.append(r1)
            com.airbnb.epoxy.q0 r1 = r2.f38270U
            r0.append(r1)
            java.lang.String r1 = ", hasCollab="
            r0.append(r1)
            java.lang.Boolean r1 = r2.f38271V
            r0.append(r1)
            java.lang.String r1 = ", isFavorite="
            r0.append(r1)
            boolean r1 = r2.f38272W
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
