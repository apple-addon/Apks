package Hi;

/* JADX INFO: renamed from: Hi.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC1220t extends Hi.AbstractC1219s implements Ei.InterfaceC1079l {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Ei.InterfaceC1078k f6535c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Ei.b0 f6536d;

    public AbstractC1220t(Ei.InterfaceC1078k r2, Fi.g r3, p087dj.f r4, Ei.b0 r5) {
            r1 = this;
            r0 = 0
            if (r2 == 0) goto L20
            if (r3 == 0) goto L1b
            if (r4 == 0) goto L16
            if (r5 == 0) goto L11
            r1.<init>(r3, r4)
            r1.f6535c = r2
            r1.f6536d = r5
            return
        L11:
            r1 = 3
            I0(r1)
            throw r0
        L16:
            r1 = 2
            I0(r1)
            throw r0
        L1b:
            r1 = 1
            I0(r1)
            throw r0
        L20:
            r1 = 0
            I0(r1)
            throw r0
    }

    public static /* synthetic */ void I0(int r9) {
            r0 = 6
            r1 = 5
            r2 = 4
            if (r9 == r2) goto Lc
            if (r9 == r1) goto Lc
            if (r9 == r0) goto Lc
            java.lang.String r3 = "Argument for @NotNull parameter '%s' of %s.%s must not be null"
            goto Le
        Lc:
            java.lang.String r3 = "@NotNull method %s.%s must not return null"
        Le:
            r4 = 2
            if (r9 == r2) goto L17
            if (r9 == r1) goto L17
            if (r9 == r0) goto L17
            r5 = 3
            goto L18
        L17:
            r5 = r4
        L18:
            java.lang.Object[] r5 = new java.lang.Object[r5]
            java.lang.String r6 = "kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorNonRootImpl"
            r7 = 0
            switch(r9) {
                case 1: goto L32;
                case 2: goto L2d;
                case 3: goto L28;
                case 4: goto L25;
                case 5: goto L25;
                case 6: goto L25;
                default: goto L20;
            }
        L20:
            java.lang.String r8 = "containingDeclaration"
            r5[r7] = r8
            goto L36
        L25:
            r5[r7] = r6
            goto L36
        L28:
            java.lang.String r8 = "source"
            r5[r7] = r8
            goto L36
        L2d:
            java.lang.String r8 = "name"
            r5[r7] = r8
            goto L36
        L32:
            java.lang.String r8 = "annotations"
            r5[r7] = r8
        L36:
            r7 = 1
            if (r9 == r2) goto L4a
            if (r9 == r1) goto L45
            if (r9 == r0) goto L40
            r5[r7] = r6
            goto L4e
        L40:
            java.lang.String r6 = "getSource"
            r5[r7] = r6
            goto L4e
        L45:
            java.lang.String r6 = "getContainingDeclaration"
            r5[r7] = r6
            goto L4e
        L4a:
            java.lang.String r6 = "getOriginal"
            r5[r7] = r6
        L4e:
            if (r9 == r2) goto L58
            if (r9 == r1) goto L58
            if (r9 == r0) goto L58
            java.lang.String r6 = "<init>"
            r5[r4] = r6
        L58:
            java.lang.String r3 = java.lang.String.format(r3, r5)
            if (r9 == r2) goto L68
            if (r9 == r1) goto L68
            if (r9 == r0) goto L68
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            r9.<init>(r3)
            goto L6d
        L68:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            r9.<init>(r3)
        L6d:
            throw r9
    }

    public Ei.InterfaceC1081n L0() {
            r0 = this;
            return r0
    }

    @Override // Hi.AbstractC1219s, Ei.InterfaceC1078k
    public /* bridge */ /* synthetic */ Ei.InterfaceC1078k a() {
            r0 = this;
            Ei.n r0 = r0.L0()
            return r0
    }

    public Ei.InterfaceC1078k d() {
            r0 = this;
            Ei.k r0 = r0.f6535c
            if (r0 == 0) goto L5
            return r0
        L5:
            r0 = 5
            I0(r0)
            r0 = 0
            throw r0
    }

    public Ei.b0 h() {
            r0 = this;
            Ei.b0 r0 = r0.f6536d
            if (r0 == 0) goto L5
            return r0
        L5:
            r0 = 6
            I0(r0)
            r0 = 0
            throw r0
    }
}
