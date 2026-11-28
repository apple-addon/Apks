package p426uj;

/* JADX INFO: renamed from: uj.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6318j extends p426uj.AbstractC6310b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Hi.J f77057c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.List<Ei.g0> f77058d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.util.Collection<p426uj.AbstractC6333z> f77059e;

    public C6318j(Hi.J r2, java.util.List r3, java.util.Collection r4, p408tj.c r5) {
            r1 = this;
            r0 = 0
            if (r3 == 0) goto L28
            if (r4 == 0) goto L23
            if (r5 == 0) goto L1e
            r1.<init>(r5)
            r1.f77057c = r2
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>(r3)
            java.util.List r2 = java.util.Collections.unmodifiableList(r2)
            r1.f77058d = r2
            java.util.Collection r2 = java.util.Collections.unmodifiableCollection(r4)
            r1.f77059e = r2
            return
        L1e:
            r1 = 3
            o(r1)
            throw r0
        L23:
            r1 = 2
            o(r1)
            throw r0
        L28:
            r1 = 1
            o(r1)
            throw r0
    }

    public static /* synthetic */ void o(int r10) {
            r0 = 7
            r1 = 6
            r2 = 5
            r3 = 4
            if (r10 == r3) goto Lf
            if (r10 == r2) goto Lf
            if (r10 == r1) goto Lf
            if (r10 == r0) goto Lf
            java.lang.String r4 = "Argument for @NotNull parameter '%s' of %s.%s must not be null"
            goto L11
        Lf:
            java.lang.String r4 = "@NotNull method %s.%s must not return null"
        L11:
            r5 = 2
            if (r10 == r3) goto L1c
            if (r10 == r2) goto L1c
            if (r10 == r1) goto L1c
            if (r10 == r0) goto L1c
            r6 = 3
            goto L1d
        L1c:
            r6 = r5
        L1d:
            java.lang.Object[] r6 = new java.lang.Object[r6]
            java.lang.String r7 = "kotlin/reflect/jvm/internal/impl/types/ClassTypeConstructorImpl"
            r8 = 0
            switch(r10) {
                case 1: goto L37;
                case 2: goto L32;
                case 3: goto L2d;
                case 4: goto L2a;
                case 5: goto L2a;
                case 6: goto L2a;
                case 7: goto L2a;
                default: goto L25;
            }
        L25:
            java.lang.String r9 = "classDescriptor"
            r6[r8] = r9
            goto L3b
        L2a:
            r6[r8] = r7
            goto L3b
        L2d:
            java.lang.String r9 = "storageManager"
            r6[r8] = r9
            goto L3b
        L32:
            java.lang.String r9 = "supertypes"
            r6[r8] = r9
            goto L3b
        L37:
            java.lang.String r9 = "parameters"
            r6[r8] = r9
        L3b:
            r8 = 1
            if (r10 == r3) goto L56
            if (r10 == r2) goto L51
            if (r10 == r1) goto L4c
            if (r10 == r0) goto L47
            r6[r8] = r7
            goto L5a
        L47:
            java.lang.String r7 = "getSupertypeLoopChecker"
            r6[r8] = r7
            goto L5a
        L4c:
            java.lang.String r7 = "computeSupertypes"
            r6[r8] = r7
            goto L5a
        L51:
            java.lang.String r7 = "getDeclarationDescriptor"
            r6[r8] = r7
            goto L5a
        L56:
            java.lang.String r7 = "getParameters"
            r6[r8] = r7
        L5a:
            if (r10 == r3) goto L66
            if (r10 == r2) goto L66
            if (r10 == r1) goto L66
            if (r10 == r0) goto L66
            java.lang.String r7 = "<init>"
            r6[r5] = r7
        L66:
            java.lang.String r4 = java.lang.String.format(r4, r6)
            if (r10 == r3) goto L78
            if (r10 == r2) goto L78
            if (r10 == r1) goto L78
            if (r10 == r0) goto L78
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            r10.<init>(r4)
            goto L7d
        L78:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            r10.<init>(r4)
        L7d:
            throw r10
    }

    @Override // p426uj.Y
    public final boolean e() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // p426uj.AbstractC6314f
    public final java.util.Collection<p426uj.AbstractC6333z> g() {
            r0 = this;
            java.util.Collection<uj.z> r0 = r0.f77059e
            if (r0 == 0) goto L5
            return r0
        L5:
            r0 = 6
            o(r0)
            r0 = 0
            throw r0
    }

    @Override // p426uj.Y
    public final java.util.List<Ei.g0> getParameters() {
            r0 = this;
            java.util.List<Ei.g0> r0 = r0.f77058d
            if (r0 == 0) goto L5
            return r0
        L5:
            r0 = 4
            o(r0)
            r0 = 0
            throw r0
    }

    @Override // p426uj.AbstractC6314f
    public final Ei.e0 k() {
            r0 = this;
            Ei.e0$a r0 = Ei.e0.a.f3436a
            return r0
    }

    @Override // p426uj.AbstractC6310b
    public final Ei.InterfaceC1072e p() {
            r0 = this;
            Hi.J r0 = r0.f77057c
            if (r0 == 0) goto L5
            return r0
        L5:
            r0 = 5
            o(r0)
            r0 = 0
            throw r0
    }

    public final java.lang.String toString() {
            r0 = this;
            Hi.J r0 = r0.f77057c
            dj.d r0 = p151gj.h.g(r0)
            java.lang.String r0 = r0.f56900a
            return r0
    }
}
