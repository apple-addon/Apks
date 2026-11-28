package p426uj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f0 extends p426uj.e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p426uj.p0 f77050a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p426uj.AbstractC6333z f77051b;

    public f0(p426uj.AbstractC6333z r2) {
            r1 = this;
            if (r2 == 0) goto L8
            uj.p0 r0 = p426uj.p0.INVARIANT
            r1.<init>(r2, r0)
            return
        L8:
            r1 = 2
            d(r1)
            r1 = 0
            throw r1
    }

    public f0(p426uj.AbstractC6333z r2, p426uj.p0 r3) {
            r1 = this;
            r0 = 0
            if (r3 == 0) goto L12
            if (r2 == 0) goto Ld
            r1.<init>()
            r1.f77050a = r3
            r1.f77051b = r2
            return
        Ld:
            r1 = 1
            d(r1)
            throw r0
        L12:
            r1 = 0
            d(r1)
            throw r0
    }

    public static /* synthetic */ void d(int r9) {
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
            java.lang.String r6 = "kotlin/reflect/jvm/internal/impl/types/TypeProjectionImpl"
            r7 = 0
            switch(r9) {
                case 1: goto L29;
                case 2: goto L29;
                case 3: goto L29;
                case 4: goto L26;
                case 5: goto L26;
                case 6: goto L21;
                default: goto L1c;
            }
        L1c:
            java.lang.String r8 = "projection"
            r5[r7] = r8
            goto L2d
        L21:
            java.lang.String r8 = "kotlinTypeRefiner"
            r5[r7] = r8
            goto L2d
        L26:
            r5[r7] = r6
            goto L2d
        L29:
            java.lang.String r8 = "type"
            r5[r7] = r8
        L2d:
            r7 = 1
            if (r9 == r1) goto L3a
            if (r9 == r0) goto L35
            r5[r7] = r6
            goto L3e
        L35:
            java.lang.String r6 = "getType"
            r5[r7] = r6
            goto L3e
        L3a:
            java.lang.String r6 = "getProjectionKind"
            r5[r7] = r6
        L3e:
            if (r9 == r3) goto L51
            if (r9 == r1) goto L55
            if (r9 == r0) goto L55
            r3 = 6
            if (r9 == r3) goto L4c
            java.lang.String r3 = "<init>"
            r5[r4] = r3
            goto L55
        L4c:
            java.lang.String r3 = "refine"
            r5[r4] = r3
            goto L55
        L51:
            java.lang.String r3 = "replaceType"
            r5[r4] = r3
        L55:
            java.lang.String r2 = java.lang.String.format(r2, r5)
            if (r9 == r1) goto L63
            if (r9 == r0) goto L63
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            r9.<init>(r2)
            goto L68
        L63:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            r9.<init>(r2)
        L68:
            throw r9
    }

    @Override // p426uj.d0
    public final p426uj.d0 a(vj.g r3) {
            r2 = this;
            if (r3 == 0) goto L10
            uj.f0 r0 = new uj.f0
            uj.z r1 = r2.f77051b
            uj.z r3 = r3.h(r1)
            uj.p0 r2 = r2.f77050a
            r0.<init>(r3, r2)
            return r0
        L10:
            r2 = 6
            d(r2)
            r2 = 0
            throw r2
    }

    @Override // p426uj.d0
    public final boolean b() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // p426uj.d0
    public final p426uj.p0 c() {
            r0 = this;
            uj.p0 r0 = r0.f77050a
            if (r0 == 0) goto L5
            return r0
        L5:
            r0 = 4
            d(r0)
            r0 = 0
            throw r0
    }

    @Override // p426uj.d0
    public final p426uj.AbstractC6333z getType() {
            r0 = this;
            uj.z r0 = r0.f77051b
            if (r0 == 0) goto L5
            return r0
        L5:
            r0 = 5
            d(r0)
            r0 = 0
            throw r0
    }
}
