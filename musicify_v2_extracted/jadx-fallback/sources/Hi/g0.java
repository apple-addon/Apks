package Hi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class g0 extends Hi.f0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f6498f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public p408tj.j<p190ij.g<?>> f6499g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public p308oi.a<p408tj.j<p190ij.g<?>>> f6500h;

    public g0(Ei.InterfaceC1078k r8, Fi.g r9, p087dj.f r10, boolean r11, Ei.b0 r12) {
            r7 = this;
            r0 = 0
            if (r8 == 0) goto L24
            if (r9 == 0) goto L1f
            if (r10 == 0) goto L1a
            if (r12 == 0) goto L15
            r5 = 0
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r10
            r6 = r12
            r1.<init>(r2, r3, r4, r5, r6)
            r1.f6498f = r11
            return
        L15:
            r7 = 3
            I0(r7)
            throw r0
        L1a:
            r7 = 2
            I0(r7)
            throw r0
        L1f:
            r7 = 1
            I0(r7)
            throw r0
        L24:
            r7 = 0
            I0(r7)
            throw r0
    }

    public static /* synthetic */ void I0(int r7) {
            r0 = 3
            java.lang.Object[] r1 = new java.lang.Object[r0]
            r2 = 5
            r3 = 4
            r4 = 1
            r5 = 2
            r6 = 0
            if (r7 == r4) goto L26
            if (r7 == r5) goto L21
            if (r7 == r0) goto L1c
            if (r7 == r3) goto L17
            if (r7 == r2) goto L17
            java.lang.String r0 = "containingDeclaration"
            r1[r6] = r0
            goto L2a
        L17:
            java.lang.String r0 = "compileTimeInitializerFactory"
            r1[r6] = r0
            goto L2a
        L1c:
            java.lang.String r0 = "source"
            r1[r6] = r0
            goto L2a
        L21:
            java.lang.String r0 = "name"
            r1[r6] = r0
            goto L2a
        L26:
            java.lang.String r0 = "annotations"
            r1[r6] = r0
        L2a:
            java.lang.String r0 = "kotlin/reflect/jvm/internal/impl/descriptors/impl/VariableDescriptorWithInitializerImpl"
            r1[r4] = r0
            if (r7 == r3) goto L3c
            if (r7 == r2) goto L37
            java.lang.String r7 = "<init>"
            r1[r5] = r7
            goto L40
        L37:
            java.lang.String r7 = "setCompileTimeInitializer"
            r1[r5] = r7
            goto L40
        L3c:
            java.lang.String r7 = "setCompileTimeInitializerFactory"
            r1[r5] = r7
        L40:
            java.lang.String r7 = "Argument for @NotNull parameter '%s' of %s.%s must not be null"
            java.lang.String r7 = java.lang.String.format(r7, r1)
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r7)
            throw r0
    }

    public final void M0(p408tj.j<p190ij.g<?>> r1, p308oi.a<p408tj.j<p190ij.g<?>>> r2) {
            r0 = this;
            if (r2 == 0) goto L10
            r0.f6500h = r2
            if (r1 == 0) goto L7
            goto Ld
        L7:
            java.lang.Object r1 = r2.invoke()
            tj.j r1 = (p408tj.j) r1
        Ld:
            r0.f6499g = r1
            return
        L10:
            r0 = 5
            I0(r0)
            r0 = 0
            throw r0
    }

    @Override // Ei.o0
    public final boolean N() {
            r0 = this;
            boolean r0 = r0.f6498f
            return r0
    }

    @Override // Ei.o0
    public final p190ij.g<?> l0() {
            r0 = this;
            tj.j<ij.g<?>> r0 = r0.f6499g
            if (r0 == 0) goto Lb
            java.lang.Object r0 = r0.invoke()
            ij.g r0 = (p190ij.g) r0
            return r0
        Lb:
            r0 = 0
            return r0
    }
}
