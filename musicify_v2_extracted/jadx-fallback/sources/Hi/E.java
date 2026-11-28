package Hi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class E extends Hi.AbstractC1207f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Ei.InterfaceC1072e f6382c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p309oj.d f6383d;

    public E(Ei.InterfaceC1072e r3) {
            r2 = this;
            if (r3 == 0) goto L13
            Fi.g$a$a r0 = Fi.g.a.f4448a
            dj.f r1 = p087dj.h.f56912d
            r2.<init>(r0, r1)
            r2.f6382c = r3
            oj.d r0 = new oj.d
            r0.<init>(r3)
            r2.f6383d = r0
            return
        L13:
            r2 = 0
            I0(r2)
            r2 = 0
            throw r2
    }

    public static /* synthetic */ void I0(int r8) {
            r0 = 2
            r1 = 1
            if (r8 == r1) goto L9
            if (r8 == r0) goto L9
            java.lang.String r2 = "Argument for @NotNull parameter '%s' of %s.%s must not be null"
            goto Lb
        L9:
            java.lang.String r2 = "@NotNull method %s.%s must not return null"
        Lb:
            r3 = 3
            if (r8 == r1) goto L12
            if (r8 == r0) goto L12
            r4 = r3
            goto L13
        L12:
            r4 = r0
        L13:
            java.lang.Object[] r4 = new java.lang.Object[r4]
            java.lang.String r5 = "kotlin/reflect/jvm/internal/impl/descriptors/impl/LazyClassReceiverParameterDescriptor"
            r6 = 0
            if (r8 == r1) goto L28
            if (r8 == r0) goto L28
            if (r8 == r3) goto L23
            java.lang.String r7 = "descriptor"
            r4[r6] = r7
            goto L2a
        L23:
            java.lang.String r7 = "newOwner"
            r4[r6] = r7
            goto L2a
        L28:
            r4[r6] = r5
        L2a:
            if (r8 == r1) goto L36
            if (r8 == r0) goto L31
            r4[r1] = r5
            goto L3a
        L31:
            java.lang.String r5 = "getContainingDeclaration"
            r4[r1] = r5
            goto L3a
        L36:
            java.lang.String r5 = "getValue"
            r4[r1] = r5
        L3a:
            if (r8 == r1) goto L49
            if (r8 == r0) goto L49
            if (r8 == r3) goto L45
            java.lang.String r3 = "<init>"
            r4[r0] = r3
            goto L49
        L45:
            java.lang.String r3 = "copy"
            r4[r0] = r3
        L49:
            java.lang.String r2 = java.lang.String.format(r2, r4)
            if (r8 == r1) goto L57
            if (r8 == r0) goto L57
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            r8.<init>(r2)
            goto L5c
        L57:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            r8.<init>(r2)
        L5c:
            throw r8
    }

    @Override // Ei.InterfaceC1078k
    public final Ei.InterfaceC1078k d() {
            r0 = this;
            Ei.e r0 = r0.f6382c
            if (r0 == 0) goto L5
            return r0
        L5:
            r0 = 2
            I0(r0)
            r0 = 0
            throw r0
    }

    @Override // Ei.X
    public final p309oj.f getValue() {
            r0 = this;
            oj.d r0 = r0.f6383d
            if (r0 == 0) goto L5
            return r0
        L5:
            r0 = 1
            I0(r0)
            r0 = 0
            throw r0
    }

    @Override // Hi.AbstractC1219s
    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "class "
            r0.<init>(r1)
            Ei.e r2 = r2.f6382c
            dj.f r2 = r2.getName()
            r0.append(r2)
            java.lang.String r2 = "::this"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
