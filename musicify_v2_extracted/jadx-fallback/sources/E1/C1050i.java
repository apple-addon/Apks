package E1;

/* JADX INFO: renamed from: E1.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1050i implements E1.InterfaceC1051j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3130a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3131b;

    public C1050i(int r2, int r3) {
            r1 = this;
            r1.<init>()
            r1.f3130a = r2
            r1.f3131b = r3
            if (r2 < 0) goto Ld
            if (r3 < 0) goto Ld
            r1 = 1
            goto Le
        Ld:
            r1 = 0
        Le:
            if (r1 != 0) goto L2e
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were "
            r1.<init>(r0)
            r1.append(r2)
            java.lang.String r2 = " and "
            r1.append(r2)
            r1.append(r3)
            java.lang.String r2 = " respectively."
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            F1.a.a(r1)
        L2e:
            return
    }

    @Override // E1.InterfaceC1051j
    public final void a(E1.C1054m r8) {
            r7 = this;
            r0 = 0
            r1 = r0
            r2 = r1
        L3:
            int r3 = r7.f3130a
            if (r1 >= r3) goto L2f
            int r3 = r2 + 1
            int r4 = r8.f3138b
            if (r4 <= r3) goto L2e
            int r4 = r4 - r3
            int r4 = r4 + (-1)
            char r4 = r8.b(r4)
            int r5 = r8.f3138b
            int r5 = r5 - r3
            char r5 = r8.b(r5)
            boolean r4 = java.lang.Character.isHighSurrogate(r4)
            if (r4 == 0) goto L2a
            boolean r4 = java.lang.Character.isLowSurrogate(r5)
            if (r4 == 0) goto L2a
            int r2 = r2 + 2
            goto L2b
        L2a:
            r2 = r3
        L2b:
            int r1 = r1 + 1
            goto L3
        L2e:
            r2 = r4
        L2f:
            r1 = r0
        L30:
            int r3 = r7.f3131b
            if (r0 >= r3) goto L6c
            int r3 = r1 + 1
            int r4 = r8.f3139c
            int r4 = r4 + r3
            E1.C r5 = r8.f3137a
            int r6 = r5.a()
            if (r4 >= r6) goto L64
            int r4 = r8.f3139c
            int r4 = r4 + r3
            int r4 = r4 + (-1)
            char r4 = r8.b(r4)
            int r5 = r8.f3139c
            int r5 = r5 + r3
            char r5 = r8.b(r5)
            boolean r4 = java.lang.Character.isHighSurrogate(r4)
            if (r4 == 0) goto L60
            boolean r4 = java.lang.Character.isLowSurrogate(r5)
            if (r4 == 0) goto L60
            int r1 = r1 + 2
            goto L61
        L60:
            r1 = r3
        L61:
            int r0 = r0 + 1
            goto L30
        L64:
            int r7 = r5.a()
            int r0 = r8.f3139c
            int r1 = r7 - r0
        L6c:
            int r7 = r8.f3139c
            int r1 = r1 + r7
            r8.a(r7, r1)
            int r7 = r8.f3138b
            int r0 = r7 - r2
            r8.a(r0, r7)
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof E1.C1050i
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            E1.i r5 = (E1.C1050i) r5
            int r1 = r5.f3130a
            int r3 = r4.f3130a
            if (r3 == r1) goto L13
            return r2
        L13:
            int r4 = r4.f3131b
            int r5 = r5.f3131b
            if (r4 == r5) goto L1a
            return r2
        L1a:
            return r0
    }

    public final int hashCode() {
            r1 = this;
            int r0 = r1.f3130a
            int r0 = r0 * 31
            int r1 = r1.f3131b
            int r0 = r0 + r1
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "DeleteSurroundingTextInCodePointsCommand(lengthBeforeCursor="
            r0.<init>(r1)
            int r1 = r2.f3130a
            r0.append(r1)
            java.lang.String r1 = ", lengthAfterCursor="
            r0.append(r1)
            int r2 = r2.f3131b
            r1 = 41
            java.lang.String r2 = J3.C1366x.d(r0, r2, r1)
            return r2
    }
}
