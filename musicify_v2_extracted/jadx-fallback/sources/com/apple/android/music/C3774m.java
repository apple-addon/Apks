package com.apple.android.music;

/* JADX INFO: renamed from: com.apple.android.music.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3774m extends com.airbnb.epoxy.AbstractC3235l implements com.airbnb.epoxy.N<com.airbnb.epoxy.AbstractC3235l.a> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public java.lang.Boolean f45323H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public java.lang.String f45324L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public java.lang.String f45325M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public java.lang.Boolean f45326Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public com.airbnb.epoxy.q0 f45327T;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public I3.J f45328k;
    public java.lang.String l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public java.lang.String f45329x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public java.lang.String f45330y;

    public C3774m() {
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
            I3.J r0 = r1.f45328k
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
            if (r0 == 0) goto L9b
            r0 = 108(0x6c, float:1.51E-43)
            java.lang.String r1 = r2.f45329x
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L93
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r1 = 170(0xaa, float:2.38E-43)
            boolean r0 = r3.j0(r1, r0)
            if (r0 == 0) goto L8b
            r0 = 179(0xb3, float:2.51E-43)
            java.lang.String r1 = r2.f45330y
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L83
            r0 = 229(0xe5, float:3.21E-43)
            java.lang.Boolean r1 = r2.f45323H
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L7b
            r0 = 47
            java.lang.String r1 = r2.f45324L
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L73
            r0 = 152(0x98, float:2.13E-43)
            java.lang.String r1 = r2.f45325M
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L6b
            r0 = 221(0xdd, float:3.1E-43)
            java.lang.Boolean r1 = r2.f45326Q
            boolean r0 = r3.j0(r0, r1)
            if (r0 == 0) goto L63
            com.airbnb.epoxy.q0 r2 = r2.f45327T
            r0 = 134(0x86, float:1.88E-43)
            boolean r2 = r3.j0(r0, r2)
            if (r2 == 0) goto L5b
            return
        L5b:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute expandCollapseListener was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L63:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute isExpanded was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L6b:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute genre was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L73:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute bornDate was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L7b:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute isGroup was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L83:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute hometown was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L8b:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute hideEllipse was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L93:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute description was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
        L9b:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."
            r2.<init>(r3)
            throw r2
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(com.airbnb.epoxy.AbstractC3245w r4, androidx.databinding.ViewDataBinding r5) {
            r3 = this;
            boolean r0 = r4 instanceof com.apple.android.music.C3774m
            if (r0 != 0) goto L8
            r3.K(r5)
            return
        L8:
            com.apple.android.music.m r4 = (com.apple.android.music.C3774m) r4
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
            java.lang.String r0 = r3.f45329x
            if (r0 == 0) goto L2f
            java.lang.String r1 = r4.f45329x
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L3a
            goto L33
        L2f:
            java.lang.String r0 = r4.f45329x
            if (r0 == 0) goto L3a
        L33:
            r0 = 108(0x6c, float:1.51E-43)
            java.lang.String r1 = r3.f45329x
            r5.j0(r0, r1)
        L3a:
            java.lang.String r0 = r3.f45330y
            if (r0 == 0) goto L47
            java.lang.String r1 = r4.f45330y
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L52
            goto L4b
        L47:
            java.lang.String r0 = r4.f45330y
            if (r0 == 0) goto L52
        L4b:
            r0 = 179(0xb3, float:2.51E-43)
            java.lang.String r1 = r3.f45330y
            r5.j0(r0, r1)
        L52:
            java.lang.Boolean r0 = r3.f45323H
            if (r0 == 0) goto L5f
            java.lang.Boolean r1 = r4.f45323H
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L6a
            goto L63
        L5f:
            java.lang.Boolean r0 = r4.f45323H
            if (r0 == 0) goto L6a
        L63:
            r0 = 229(0xe5, float:3.21E-43)
            java.lang.Boolean r1 = r3.f45323H
            r5.j0(r0, r1)
        L6a:
            java.lang.String r0 = r3.f45324L
            if (r0 == 0) goto L77
            java.lang.String r1 = r4.f45324L
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L82
            goto L7b
        L77:
            java.lang.String r0 = r4.f45324L
            if (r0 == 0) goto L82
        L7b:
            r0 = 47
            java.lang.String r1 = r3.f45324L
            r5.j0(r0, r1)
        L82:
            java.lang.String r0 = r3.f45325M
            if (r0 == 0) goto L8f
            java.lang.String r1 = r4.f45325M
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L9a
            goto L93
        L8f:
            java.lang.String r0 = r4.f45325M
            if (r0 == 0) goto L9a
        L93:
            r0 = 152(0x98, float:2.13E-43)
            java.lang.String r1 = r3.f45325M
            r5.j0(r0, r1)
        L9a:
            java.lang.Boolean r0 = r3.f45326Q
            if (r0 == 0) goto La7
            java.lang.Boolean r1 = r4.f45326Q
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto Lb2
            goto Lab
        La7:
            java.lang.Boolean r0 = r4.f45326Q
            if (r0 == 0) goto Lb2
        Lab:
            r0 = 221(0xdd, float:3.1E-43)
            java.lang.Boolean r1 = r3.f45326Q
            r5.j0(r0, r1)
        Lb2:
            com.airbnb.epoxy.q0 r3 = r3.f45327T
            r0 = 0
            r1 = 1
            if (r3 != 0) goto Lba
            r2 = r1
            goto Lbb
        Lba:
            r2 = r0
        Lbb:
            com.airbnb.epoxy.q0 r4 = r4.f45327T
            if (r4 != 0) goto Lc0
            r0 = r1
        Lc0:
            if (r2 == r0) goto Lc7
            r4 = 134(0x86, float:1.88E-43)
            r5.j0(r4, r3)
        Lc7:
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
            goto Lc0
        L5:
            boolean r1 = r5 instanceof com.apple.android.music.C3774m
            r2 = 0
            if (r1 != 0) goto Lc
            goto Lbf
        Lc:
            boolean r1 = super.equals(r5)
            if (r1 != 0) goto L14
            goto Lbf
        L14:
            com.apple.android.music.m r5 = (com.apple.android.music.C3774m) r5
            r5.getClass()
            I3.J r1 = r4.f45328k
            if (r1 != 0) goto L1f
            r1 = r0
            goto L20
        L1f:
            r1 = r2
        L20:
            I3.J r3 = r5.f45328k
            if (r3 != 0) goto L26
            r3 = r0
            goto L27
        L26:
            r3 = r2
        L27:
            if (r1 == r3) goto L2b
            goto Lbf
        L2b:
            java.lang.String r1 = r4.l
            if (r1 == 0) goto L39
            java.lang.String r3 = r5.l
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L3f
            goto Lbf
        L39:
            java.lang.String r1 = r5.l
            if (r1 == 0) goto L3f
            goto Lbf
        L3f:
            java.lang.String r1 = r4.f45329x
            if (r1 == 0) goto L4d
            java.lang.String r3 = r5.f45329x
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L53
            goto Lbf
        L4d:
            java.lang.String r1 = r5.f45329x
            if (r1 == 0) goto L53
            goto Lbf
        L53:
            java.lang.String r1 = r4.f45330y
            if (r1 == 0) goto L61
            java.lang.String r3 = r5.f45330y
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L67
            goto Lbf
        L61:
            java.lang.String r1 = r5.f45330y
            if (r1 == 0) goto L67
            goto Lbf
        L67:
            java.lang.Boolean r1 = r4.f45323H
            if (r1 == 0) goto L74
            java.lang.Boolean r3 = r5.f45323H
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L79
            goto Lbf
        L74:
            java.lang.Boolean r1 = r5.f45323H
            if (r1 == 0) goto L79
            goto Lbf
        L79:
            java.lang.String r1 = r4.f45324L
            if (r1 == 0) goto L86
            java.lang.String r3 = r5.f45324L
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L8b
            goto Lbf
        L86:
            java.lang.String r1 = r5.f45324L
            if (r1 == 0) goto L8b
            goto Lbf
        L8b:
            java.lang.String r1 = r4.f45325M
            if (r1 == 0) goto L98
            java.lang.String r3 = r5.f45325M
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L9d
            goto Lbf
        L98:
            java.lang.String r1 = r5.f45325M
            if (r1 == 0) goto L9d
            goto Lbf
        L9d:
            java.lang.Boolean r1 = r4.f45326Q
            if (r1 == 0) goto Laa
            java.lang.Boolean r3 = r5.f45326Q
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto Laf
            goto Lbf
        Laa:
            java.lang.Boolean r1 = r5.f45326Q
            if (r1 == 0) goto Laf
            goto Lbf
        Laf:
            com.airbnb.epoxy.q0 r4 = r4.f45327T
            if (r4 != 0) goto Lb5
            r4 = r0
            goto Lb6
        Lb5:
            r4 = r2
        Lb6:
            com.airbnb.epoxy.q0 r5 = r5.f45327T
            if (r5 != 0) goto Lbc
            r5 = r0
            goto Lbd
        Lbc:
            r5 = r2
        Lbd:
            if (r4 == r5) goto Lc0
        Lbf:
            return r2
        Lc0:
            return r0
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
            r4 = this;
            int r0 = super.hashCode()
            int r0 = r0 * 29791
            I3.J r1 = r4.f45328k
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
            java.lang.String r1 = r4.l
            if (r1 == 0) goto L1b
            int r1 = r1.hashCode()
            goto L1c
        L1b:
            r1 = r3
        L1c:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r1 = r4.f45329x
            if (r1 == 0) goto L28
            int r1 = r1.hashCode()
            goto L29
        L28:
            r1 = r3
        L29:
            int r0 = r0 + r1
            int r0 = r0 * 961
            java.lang.String r1 = r4.f45330y
            if (r1 == 0) goto L35
            int r1 = r1.hashCode()
            goto L36
        L35:
            r1 = r3
        L36:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.Boolean r1 = r4.f45323H
            if (r1 == 0) goto L42
            int r1 = r1.hashCode()
            goto L43
        L42:
            r1 = r3
        L43:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r1 = r4.f45324L
            if (r1 == 0) goto L4f
            int r1 = r1.hashCode()
            goto L50
        L4f:
            r1 = r3
        L50:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r1 = r4.f45325M
            if (r1 == 0) goto L5c
            int r1 = r1.hashCode()
            goto L5d
        L5c:
            r1 = r3
        L5d:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.Boolean r1 = r4.f45326Q
            if (r1 == 0) goto L69
            int r1 = r1.hashCode()
            goto L6a
        L69:
            r1 = r3
        L6a:
            int r0 = r0 + r1
            int r0 = r0 * 31
            com.airbnb.epoxy.q0 r4 = r4.f45327T
            if (r4 == 0) goto L72
            goto L73
        L72:
            r2 = r3
        L73:
            int r0 = r0 + r2
            return r0
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
            r0 = this;
            r0 = 2131558429(0x7f0d001d, float:1.8742174E38)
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
            java.lang.String r1 = "AboutParagraphVerticalBindingModel_{title="
            r0.<init>(r1)
            java.lang.String r1 = r2.l
            r0.append(r1)
            java.lang.String r1 = ", description="
            r0.append(r1)
            java.lang.String r1 = r2.f45329x
            r0.append(r1)
            java.lang.String r1 = ", hideEllipse=false, hometown="
            r0.append(r1)
            java.lang.String r1 = r2.f45330y
            r0.append(r1)
            java.lang.String r1 = ", isGroup="
            r0.append(r1)
            java.lang.Boolean r1 = r2.f45323H
            r0.append(r1)
            java.lang.String r1 = ", bornDate="
            r0.append(r1)
            java.lang.String r1 = r2.f45324L
            r0.append(r1)
            java.lang.String r1 = ", genre="
            r0.append(r1)
            java.lang.String r1 = r2.f45325M
            r0.append(r1)
            java.lang.String r1 = ", isExpanded="
            r0.append(r1)
            java.lang.Boolean r1 = r2.f45326Q
            r0.append(r1)
            java.lang.String r1 = ", expandCollapseListener="
            r0.append(r1)
            com.airbnb.epoxy.q0 r1 = r2.f45327T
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
            I3.J r0 = r1.f45328k
            if (r0 == 0) goto L9
            r0.g(r1, r3, r2)
        L9:
            return
    }
}
