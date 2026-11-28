package p337q7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class g extends p337q7.f implements com.airbnb.epoxy.N<q7.f.a> {

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public p297o7.I f69504U;

    @Override // p054c8.h, com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final void A(java.lang.Object r1) {
            r0 = this;
            q7.f$a r1 = (q7.f.a) r1
            super.I(r1)
            return
    }

    @Override // com.airbnb.epoxy.D
    public final com.airbnb.epoxy.AbstractC3243u D(android.view.ViewGroup r1) {
            r0 = this;
            q7.f$a r0 = new q7.f$a
            r0.<init>()
            return r0
    }

    @Override // com.airbnb.epoxy.D
    public final /* bridge */ /* synthetic */ void G(float r1, float r2, int r3, int r4, com.airbnb.epoxy.AbstractC3243u r5) {
            r0 = this;
            q7.f$a r5 = (q7.f.a) r5
            return
    }

    @Override // p054c8.h, com.airbnb.epoxy.D
    public final void H(int r1, com.airbnb.epoxy.AbstractC3243u r2) {
            r0 = this;
            q7.f$a r2 = (q7.f.a) r2
            super.H(r1, r2)
            return
    }

    @Override // p054c8.h, com.airbnb.epoxy.D
    public final void I(com.airbnb.epoxy.AbstractC3243u r1) {
            r0 = this;
            q7.f$a r1 = (q7.f.a) r1
            super.I(r1)
            return
    }

    @Override // p337q7.f
    public final boolean L() {
            r0 = this;
            boolean r0 = r0.f69492Q
            return r0
    }

    @Override // com.airbnb.epoxy.N
    public final void b(int r2, java.lang.Object r3) {
            r1 = this;
            q7.f$a r3 = (q7.f.a) r3
            o7.I r0 = r1.f69504U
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
            q7.f$a r2 = (q7.f.a) r2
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
            goto L5e
        L5:
            boolean r1 = r5 instanceof p337q7.g
            r2 = 0
            if (r1 != 0) goto Lb
            goto L5d
        Lb:
            boolean r1 = super.equals(r5)
            if (r1 != 0) goto L12
            goto L5d
        L12:
            q7.g r5 = (p337q7.g) r5
            o7.I r1 = r4.f69504U
            if (r1 != 0) goto L1a
            r1 = r0
            goto L1b
        L1a:
            r1 = r2
        L1b:
            o7.I r3 = r5.f69504U
            if (r3 != 0) goto L21
            r3 = r0
            goto L22
        L21:
            r3 = r2
        L22:
            if (r1 == r3) goto L25
            goto L5d
        L25:
            java.lang.String r1 = r4.f69495y
            if (r1 == 0) goto L32
            java.lang.String r3 = r5.f69495y
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L37
            goto L5d
        L32:
            java.lang.String r1 = r5.f69495y
            if (r1 == 0) goto L37
            goto L5d
        L37:
            java.lang.String r1 = r4.f69489H
            if (r1 == 0) goto L44
            java.lang.String r3 = r5.f69489H
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L49
            goto L5d
        L44:
            java.lang.String r1 = r5.f69489H
            if (r1 == 0) goto L49
            goto L5d
        L49:
            boolean r1 = r4.f69490L
            boolean r3 = r5.f69490L
            if (r1 == r3) goto L50
            goto L5d
        L50:
            int r1 = r4.f69491M
            int r3 = r5.f69491M
            if (r1 == r3) goto L57
            goto L5d
        L57:
            boolean r4 = r4.f69492Q
            boolean r5 = r5.f69492Q
            if (r4 == r5) goto L5e
        L5d:
            return r2
        L5e:
            return r0
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
            r3 = this;
            int r0 = super.hashCode()
            int r0 = r0 * 31
            o7.I r1 = r3.f69504U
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
            java.lang.String r1 = r3.f69495y
            if (r1 == 0) goto L1c
            int r1 = r1.hashCode()
            goto L1d
        L1c:
            r1 = r2
        L1d:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r1 = r3.f69489H
            if (r1 == 0) goto L28
            int r2 = r1.hashCode()
        L28:
            int r0 = r0 + r2
            int r0 = r0 * 31
            boolean r1 = r3.f69490L
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r3.f69491M
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r3 = r3.f69492Q
            int r0 = r0 + r3
            return r0
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
            r0 = this;
            r0 = 2131558922(0x7f0d020a, float:1.8743173E38)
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
            java.lang.String r1 = "EditPlaylistItemViewHolder_{itemTitle="
            r0.<init>(r1)
            java.lang.String r1 = r2.f69495y
            r0.append(r1)
            java.lang.String r1 = ", itemSubTitle="
            r0.append(r1)
            java.lang.String r1 = r2.f69489H
            r0.append(r1)
            java.lang.String r1 = ", isExplicit="
            r0.append(r1)
            boolean r1 = r2.f69490L
            r0.append(r1)
            java.lang.String r1 = ", position="
            r0.append(r1)
            int r1 = r2.f69491M
            r0.append(r1)
            java.lang.String r1 = ", isSelected="
            r0.append(r1)
            boolean r1 = r2.f69492Q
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
            q7.f$a r5 = (q7.f.a) r5
            return
    }

    @Override // p054c8.h, com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final void x(int r1, java.lang.Object r2) {
            r0 = this;
            q7.f$a r2 = (q7.f.a) r2
            super.H(r1, r2)
            return
    }
}
