package E1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class I implements E1.InterfaceC1051j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3067a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3068b;

    public I(int r1, int r2) {
            r0 = this;
            r0.<init>()
            r0.f3067a = r1
            r0.f3068b = r2
            return
    }

    @Override // E1.InterfaceC1051j
    public final void a(E1.C1054m r4) {
            r3 = this;
            E1.C r0 = r4.f3137a
            int r0 = r0.a()
            int r1 = r3.f3067a
            r2 = 0
            int r0 = p425ui.j.h(r1, r2, r0)
            E1.C r1 = r4.f3137a
            int r1 = r1.a()
            int r3 = r3.f3068b
            int r3 = p425ui.j.h(r3, r2, r1)
            if (r0 >= r3) goto L1f
            r4.h(r0, r3)
            return
        L1f:
            r4.h(r3, r0)
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof E1.I
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            E1.I r5 = (E1.I) r5
            int r1 = r5.f3067a
            int r3 = r4.f3067a
            if (r3 == r1) goto L13
            return r2
        L13:
            int r4 = r4.f3068b
            int r5 = r5.f3068b
            if (r4 == r5) goto L1a
            return r2
        L1a:
            return r0
    }

    public final int hashCode() {
            r1 = this;
            int r0 = r1.f3067a
            int r0 = r0 * 31
            int r1 = r1.f3068b
            int r0 = r0 + r1
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "SetSelectionCommand(start="
            r0.<init>(r1)
            int r1 = r2.f3067a
            r0.append(r1)
            java.lang.String r1 = ", end="
            r0.append(r1)
            int r2 = r2.f3068b
            r1 = 41
            java.lang.String r2 = J3.C1366x.d(r0, r2, r1)
            return r2
    }
}
