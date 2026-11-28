package E1;

/* JADX INFO: renamed from: E1.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1043b implements E1.InterfaceC1051j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p507z1.C7015c f3107a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3108b;

    public C1043b(java.lang.String r2, int r3) {
            r1 = this;
            z1.c r0 = new z1.c
            r0.<init>(r2)
            r1.<init>(r0, r3)
            return
    }

    public C1043b(p507z1.C7015c r1, int r2) {
            r0 = this;
            r0.<init>()
            r0.f3107a = r1
            r0.f3108b = r2
            return
    }

    @Override // E1.InterfaceC1051j
    public final void a(E1.C1054m r5) {
            r4 = this;
            boolean r0 = r5.e()
            z1.c r1 = r4.f3107a
            if (r0 == 0) goto L12
            int r0 = r5.f3140d
            int r2 = r5.f3141e
            java.lang.String r3 = r1.f86347b
            r5.f(r0, r2, r3)
            goto L1b
        L12:
            int r0 = r5.f3138b
            int r2 = r5.f3139c
            java.lang.String r3 = r1.f86347b
            r5.f(r0, r2, r3)
        L1b:
            int r0 = r5.d()
            int r4 = r4.f3108b
            if (r4 <= 0) goto L27
            int r0 = r0 + r4
            int r0 = r0 + (-1)
            goto L2f
        L27:
            int r0 = r0 + r4
            java.lang.String r4 = r1.f86347b
            int r4 = r4.length()
            int r0 = r0 - r4
        L2f:
            E1.C r4 = r5.f3137a
            int r4 = r4.a()
            r1 = 0
            int r4 = p425ui.j.h(r0, r1, r4)
            r5.h(r4, r4)
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof E1.C1043b
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            z1.c r1 = r4.f3107a
            java.lang.String r1 = r1.f86347b
            E1.b r5 = (E1.C1043b) r5
            z1.c r3 = r5.f3107a
            java.lang.String r3 = r3.f86347b
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L1b
            return r2
        L1b:
            int r4 = r4.f3108b
            int r5 = r5.f3108b
            if (r4 == r5) goto L22
            return r2
        L22:
            return r0
    }

    public final int hashCode() {
            r1 = this;
            z1.c r0 = r1.f3107a
            java.lang.String r0 = r0.f86347b
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            int r1 = r1.f3108b
            int r0 = r0 + r1
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "CommitTextCommand(text='"
            r0.<init>(r1)
            z1.c r1 = r2.f3107a
            java.lang.String r1 = r1.f86347b
            r0.append(r1)
            java.lang.String r1 = "', newCursorPosition="
            r0.append(r1)
            int r2 = r2.f3108b
            r1 = 41
            java.lang.String r2 = J3.C1366x.d(r0, r2, r1)
            return r2
    }
}
