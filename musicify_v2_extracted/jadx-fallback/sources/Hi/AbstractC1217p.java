package Hi;

/* JADX INFO: renamed from: Hi.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC1217p extends Hi.AbstractC1205d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Ei.InterfaceC1078k f6525e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Ei.b0 f6526f;

    public AbstractC1217p(p408tj.c r2, Ei.InterfaceC1078k r3, p087dj.f r4, Ei.b0 r5) {
            r1 = this;
            r0 = 0
            if (r2 == 0) goto L20
            if (r3 == 0) goto L1b
            if (r4 == 0) goto L16
            if (r5 == 0) goto L11
            r1.<init>(r2, r4)
            r1.f6525e = r3
            r1.f6526f = r5
            return
        L11:
            r1 = 3
            u(r1)
            throw r0
        L16:
            r1 = 2
            u(r1)
            throw r0
        L1b:
            r1 = 1
            u(r1)
            throw r0
        L20:
            r1 = 0
            u(r1)
            throw r0
    }

    public static /* synthetic */ void u(int r9) {
            r0 = 5
            r1 = 4
            if (r9 == r1) goto L9
            if (r9 == r0) goto L9
            java.lang.String r2 = "Argument for @NotNull parameter '%s' of %s.%s must not be null"
            goto Lb
        L9:
            java.lang.String r2 = "@NotNull method %s.%s must not return null"
        Lb:
            r3 = 3
            r4 = 2
            if (r9 == r1) goto L13
            if (r9 == r0) goto L13
            r5 = r3
            goto L14
        L13:
            r5 = r4
        L14:
            java.lang.Object[] r5 = new java.lang.Object[r5]
            java.lang.String r6 = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassDescriptorBase"
            r7 = 1
            r8 = 0
            if (r9 == r7) goto L36
            if (r9 == r4) goto L31
            if (r9 == r3) goto L2c
            if (r9 == r1) goto L29
            if (r9 == r0) goto L29
            java.lang.String r3 = "storageManager"
            r5[r8] = r3
            goto L3a
        L29:
            r5[r8] = r6
            goto L3a
        L2c:
            java.lang.String r3 = "source"
            r5[r8] = r3
            goto L3a
        L31:
            java.lang.String r3 = "name"
            r5[r8] = r3
            goto L3a
        L36:
            java.lang.String r3 = "containingDeclaration"
            r5[r8] = r3
        L3a:
            if (r9 == r1) goto L46
            if (r9 == r0) goto L41
            r5[r7] = r6
            goto L4a
        L41:
            java.lang.String r3 = "getSource"
            r5[r7] = r3
            goto L4a
        L46:
            java.lang.String r3 = "getContainingDeclaration"
            r5[r7] = r3
        L4a:
            if (r9 == r1) goto L52
            if (r9 == r0) goto L52
            java.lang.String r3 = "<init>"
            r5[r4] = r3
        L52:
            java.lang.String r2 = java.lang.String.format(r2, r5)
            if (r9 == r1) goto L60
            if (r9 == r0) goto L60
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            r9.<init>(r2)
            goto L65
        L60:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            r9.<init>(r2)
        L65:
            throw r9
    }

    @Override // Ei.InterfaceC1078k
    public final Ei.InterfaceC1078k d() {
            r0 = this;
            Ei.k r0 = r0.f6525e
            if (r0 == 0) goto L5
            return r0
        L5:
            r0 = 4
            u(r0)
            r0 = 0
            throw r0
    }

    @Override // Ei.InterfaceC1081n
    public final Ei.b0 h() {
            r0 = this;
            Ei.b0 r0 = r0.f6526f
            if (r0 == 0) goto L5
            return r0
        L5:
            r0 = 5
            u(r0)
            r0 = 0
            throw r0
    }

    public boolean isExternal() {
            r0 = this;
            r0 = 0
            return r0
    }
}
