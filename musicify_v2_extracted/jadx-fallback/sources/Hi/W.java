package Hi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class W extends Hi.AbstractC1207f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Ei.InterfaceC1078k f6463c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Aj.C f6464d;

    public W(Ei.InterfaceC1078k r2, Aj.C r3, Fi.g r4) {
            r1 = this;
            r0 = 0
            if (r2 == 0) goto L10
            if (r4 == 0) goto Lb
            dj.f r0 = p087dj.h.f56912d
            r1.<init>(r2, r3, r4, r0)
            return
        Lb:
            r1 = 2
            I0(r1)
            throw r0
        L10:
            r1 = 0
            I0(r1)
            throw r0
    }

    public W(Ei.InterfaceC1078k r2, Aj.C r3, Fi.g r4, p087dj.f r5) {
            r1 = this;
            r0 = 0
            if (r2 == 0) goto L19
            if (r4 == 0) goto L14
            if (r5 == 0) goto Lf
            r1.<init>(r4, r5)
            r1.f6463c = r2
            r1.f6464d = r3
            return
        Lf:
            r1 = 6
            I0(r1)
            throw r0
        L14:
            r1 = 5
            I0(r1)
            throw r0
        L19:
            r1 = 3
            I0(r1)
            throw r0
    }

    public static /* synthetic */ void I0(int r8) {
            r0 = 8
            r1 = 7
            if (r8 == r1) goto La
            if (r8 == r0) goto La
            java.lang.String r2 = "Argument for @NotNull parameter '%s' of %s.%s must not be null"
            goto Lc
        La:
            java.lang.String r2 = "@NotNull method %s.%s must not return null"
        Lc:
            r3 = 2
            if (r8 == r1) goto L13
            if (r8 == r0) goto L13
            r4 = 3
            goto L14
        L13:
            r4 = r3
        L14:
            java.lang.Object[] r4 = new java.lang.Object[r4]
            java.lang.String r5 = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ReceiverParameterDescriptorImpl"
            r6 = 0
            switch(r8) {
                case 1: goto L38;
                case 2: goto L33;
                case 3: goto L1c;
                case 4: goto L38;
                case 5: goto L33;
                case 6: goto L2e;
                case 7: goto L2b;
                case 8: goto L2b;
                case 9: goto L26;
                case 10: goto L21;
                default: goto L1c;
            }
        L1c:
            java.lang.String r7 = "containingDeclaration"
            r4[r6] = r7
            goto L3c
        L21:
            java.lang.String r7 = "outType"
            r4[r6] = r7
            goto L3c
        L26:
            java.lang.String r7 = "newOwner"
            r4[r6] = r7
            goto L3c
        L2b:
            r4[r6] = r5
            goto L3c
        L2e:
            java.lang.String r7 = "name"
            r4[r6] = r7
            goto L3c
        L33:
            java.lang.String r7 = "annotations"
            r4[r6] = r7
            goto L3c
        L38:
            java.lang.String r7 = "value"
            r4[r6] = r7
        L3c:
            r6 = 1
            if (r8 == r1) goto L49
            if (r8 == r0) goto L44
            r4[r6] = r5
            goto L4d
        L44:
            java.lang.String r5 = "getContainingDeclaration"
            r4[r6] = r5
            goto L4d
        L49:
            java.lang.String r5 = "getValue"
            r4[r6] = r5
        L4d:
            switch(r8) {
                case 7: goto L5e;
                case 8: goto L5e;
                case 9: goto L5a;
                case 10: goto L55;
                default: goto L50;
            }
        L50:
            java.lang.String r5 = "<init>"
            r4[r3] = r5
            goto L5e
        L55:
            java.lang.String r5 = "setOutType"
            r4[r3] = r5
            goto L5e
        L5a:
            java.lang.String r5 = "copy"
            r4[r3] = r5
        L5e:
            java.lang.String r2 = java.lang.String.format(r2, r4)
            if (r8 == r1) goto L6c
            if (r8 == r0) goto L6c
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            r8.<init>(r2)
            goto L71
        L6c:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            r8.<init>(r2)
        L71:
            throw r8
    }

    @Override // Ei.InterfaceC1078k
    public final Ei.InterfaceC1078k d() {
            r0 = this;
            Ei.k r0 = r0.f6463c
            if (r0 == 0) goto L5
            return r0
        L5:
            r0 = 8
            I0(r0)
            r0 = 0
            throw r0
    }

    @Override // Ei.X
    public final p309oj.f getValue() {
            r0 = this;
            Aj.C r0 = r0.f6464d
            if (r0 == 0) goto L5
            return r0
        L5:
            r0 = 7
            I0(r0)
            r0 = 0
            throw r0
    }
}
