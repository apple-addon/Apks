package E1;

/* JADX INFO: renamed from: E1.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1049h implements E1.InterfaceC1051j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3128a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3129b;

    public C1049h(int r2, int r3) {
            r1 = this;
            r1.<init>()
            r1.f3128a = r2
            r1.f3129b = r3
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
    public final void a(E1.C1054m r4) {
            r3 = this;
            int r0 = r4.f3139c
            int r1 = r3.f3129b
            int r2 = r0 + r1
            r0 = r0 ^ r2
            r1 = r1 ^ r2
            r0 = r0 & r1
            E1.C r1 = r4.f3137a
            if (r0 >= 0) goto L11
            int r2 = r1.a()
        L11:
            int r0 = r4.f3139c
            int r1 = r1.a()
            int r1 = java.lang.Math.min(r2, r1)
            r4.a(r0, r1)
            int r0 = r4.f3138b
            int r3 = r3.f3128a
            int r1 = r0 - r3
            r3 = r3 ^ r0
            r0 = r0 ^ r1
            r3 = r3 & r0
            r0 = 0
            if (r3 >= 0) goto L2b
            r1 = r0
        L2b:
            int r3 = java.lang.Math.max(r0, r1)
            int r0 = r4.f3138b
            r4.a(r3, r0)
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof E1.C1049h
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            E1.h r5 = (E1.C1049h) r5
            int r1 = r5.f3128a
            int r3 = r4.f3128a
            if (r3 == r1) goto L13
            return r2
        L13:
            int r4 = r4.f3129b
            int r5 = r5.f3129b
            if (r4 == r5) goto L1a
            return r2
        L1a:
            return r0
    }

    public final int hashCode() {
            r1 = this;
            int r0 = r1.f3128a
            int r0 = r0 * 31
            int r1 = r1.f3129b
            int r0 = r0 + r1
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "DeleteSurroundingTextCommand(lengthBeforeCursor="
            r0.<init>(r1)
            int r1 = r2.f3128a
            r0.append(r1)
            java.lang.String r1 = ", lengthAfterCursor="
            r0.append(r1)
            int r2 = r2.f3129b
            r1 = 41
            java.lang.String r2 = J3.C1366x.d(r0, r2, r1)
            return r2
    }
}
