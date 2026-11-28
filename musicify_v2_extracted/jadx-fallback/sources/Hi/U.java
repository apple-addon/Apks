package Hi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class U extends Hi.S implements Ei.V {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final Ei.V f6459H;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public p426uj.AbstractC6333z f6460y;

    public U(Ei.U r13, Fi.g r14, Ei.B r15, Ei.r r16, boolean r17, boolean r18, boolean r19, Ei.InterfaceC1069b.a r20, Ei.V r21, Ei.b0 r22) {
            r12 = this;
            r0 = 0
            if (r14 == 0) goto L56
            if (r15 == 0) goto L51
            if (r16 == 0) goto L4c
            if (r20 == 0) goto L47
            if (r22 == 0) goto L42
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "<get-"
            r0.<init>(r1)
            dj.f r1 = r13.getName()
            r0.append(r1)
            java.lang.String r1 = ">"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            dj.f r6 = p087dj.f.q(r0)
            r1 = r12
            r4 = r13
            r5 = r14
            r2 = r15
            r3 = r16
            r7 = r17
            r8 = r18
            r9 = r19
            r10 = r20
            r11 = r22
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            if (r21 == 0) goto L3e
            r13 = r21
            goto L3f
        L3e:
            r13 = r12
        L3f:
            r12.f6459H = r13
            return
        L42:
            r12 = 5
            I0(r12)
            throw r0
        L47:
            r12 = 4
            I0(r12)
            throw r0
        L4c:
            r12 = 3
            I0(r12)
            throw r0
        L51:
            r12 = 2
            I0(r12)
            throw r0
        L56:
            r12 = 1
            I0(r12)
            throw r0
    }

    public static /* synthetic */ void I0(int r9) {
            r0 = 8
            r1 = 7
            r2 = 6
            if (r9 == r2) goto Ld
            if (r9 == r1) goto Ld
            if (r9 == r0) goto Ld
            java.lang.String r3 = "Argument for @NotNull parameter '%s' of %s.%s must not be null"
            goto Lf
        Ld:
            java.lang.String r3 = "@NotNull method %s.%s must not return null"
        Lf:
            r4 = 2
            if (r9 == r2) goto L18
            if (r9 == r1) goto L18
            if (r9 == r0) goto L18
            r5 = 3
            goto L19
        L18:
            r5 = r4
        L19:
            java.lang.Object[] r5 = new java.lang.Object[r5]
            java.lang.String r6 = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyGetterDescriptorImpl"
            r7 = 0
            switch(r9) {
                case 1: goto L3d;
                case 2: goto L38;
                case 3: goto L33;
                case 4: goto L2e;
                case 5: goto L29;
                case 6: goto L26;
                case 7: goto L26;
                case 8: goto L26;
                default: goto L21;
            }
        L21:
            java.lang.String r8 = "correspondingProperty"
            r5[r7] = r8
            goto L41
        L26:
            r5[r7] = r6
            goto L41
        L29:
            java.lang.String r8 = "source"
            r5[r7] = r8
            goto L41
        L2e:
            java.lang.String r8 = "kind"
            r5[r7] = r8
            goto L41
        L33:
            java.lang.String r8 = "visibility"
            r5[r7] = r8
            goto L41
        L38:
            java.lang.String r8 = "modality"
            r5[r7] = r8
            goto L41
        L3d:
            java.lang.String r8 = "annotations"
            r5[r7] = r8
        L41:
            r7 = 1
            if (r9 == r2) goto L55
            if (r9 == r1) goto L50
            if (r9 == r0) goto L4b
            r5[r7] = r6
            goto L59
        L4b:
            java.lang.String r6 = "getOriginal"
            r5[r7] = r6
            goto L59
        L50:
            java.lang.String r6 = "getValueParameters"
            r5[r7] = r6
            goto L59
        L55:
            java.lang.String r6 = "getOverriddenDescriptors"
            r5[r7] = r6
        L59:
            if (r9 == r2) goto L63
            if (r9 == r1) goto L63
            if (r9 == r0) goto L63
            java.lang.String r6 = "<init>"
            r5[r4] = r6
        L63:
            java.lang.String r3 = java.lang.String.format(r3, r5)
            if (r9 == r2) goto L73
            if (r9 == r1) goto L73
            if (r9 == r0) goto L73
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            r9.<init>(r3)
            goto L78
        L73:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            r9.<init>(r3)
        L78:
            throw r9
    }

    @Override // Ei.InterfaceC1078k
    public final <R, D> R D0(Ei.InterfaceC1080m<R, D> r1, D r2) {
            r0 = this;
            java.lang.Object r0 = r1.j(r0, r2)
            return r0
    }

    @Override // Hi.S, Hi.AbstractC1220t
    public final /* bridge */ /* synthetic */ Ei.InterfaceC1081n L0() {
            r0 = this;
            Ei.V r0 = r0.O0()
            return r0
    }

    @Override // Hi.S
    public final /* bridge */ /* synthetic */ Ei.T M0() {
            r0 = this;
            Ei.V r0 = r0.O0()
            return r0
    }

    public final Ei.V O0() {
            r0 = this;
            Ei.V r0 = r0.f6459H
            if (r0 == 0) goto L5
            return r0
        L5:
            r0 = 8
            I0(r0)
            r0 = 0
            throw r0
    }

    public final void P0(p426uj.AbstractC6333z r1) {
            r0 = this;
            if (r1 != 0) goto La
            Ei.U r1 = r0.V()
            uj.z r1 = r1.getType()
        La:
            r0.f6460y = r1
            return
    }

    @Override // Hi.S, Hi.AbstractC1220t, Hi.AbstractC1219s, Ei.InterfaceC1078k
    public final /* bridge */ /* synthetic */ Ei.InterfaceC1068a a() {
            r0 = this;
            Ei.V r0 = r0.O0()
            return r0
    }

    @Override // Hi.S, Hi.AbstractC1220t, Hi.AbstractC1219s, Ei.InterfaceC1078k
    public final /* bridge */ /* synthetic */ Ei.InterfaceC1069b a() {
            r0 = this;
            Ei.V r0 = r0.O0()
            return r0
    }

    @Override // Hi.S, Hi.AbstractC1220t, Hi.AbstractC1219s, Ei.InterfaceC1078k
    public final /* bridge */ /* synthetic */ Ei.InterfaceC1078k a() {
            r0 = this;
            Ei.V r0 = r0.O0()
            return r0
    }

    @Override // Hi.S, Hi.AbstractC1220t, Hi.AbstractC1219s, Ei.InterfaceC1078k
    public final /* bridge */ /* synthetic */ Ei.InterfaceC1088v a() {
            r0 = this;
            Ei.V r0 = r0.O0()
            return r0
    }

    @Override // Ei.InterfaceC1068a
    public final java.util.List<Ei.n0> g() {
            r0 = this;
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            if (r0 == 0) goto L5
            return r0
        L5:
            r0 = 7
            I0(r0)
            r0 = 0
            throw r0
    }

    @Override // Ei.InterfaceC1068a
    public final p426uj.AbstractC6333z getReturnType() {
            r0 = this;
            uj.z r0 = r0.f6460y
            return r0
    }

    @Override // Ei.InterfaceC1069b, Ei.InterfaceC1068a
    public final java.util.Collection<? extends Ei.V> k() {
            r1 = this;
            r0 = 1
            java.util.ArrayList r1 = r1.N0(r0)
            return r1
    }
}
