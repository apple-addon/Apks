package E1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class G implements E1.InterfaceC1051j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3063a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3064b;

    public G(int r1, int r2) {
            r0 = this;
            r0.<init>()
            r0.f3063a = r1
            r0.f3064b = r2
            return
    }

    @Override // E1.InterfaceC1051j
    public final void a(E1.C1054m r5) {
            r4 = this;
            boolean r0 = r5.e()
            if (r0 == 0) goto Lb
            r0 = -1
            r5.f3140d = r0
            r5.f3141e = r0
        Lb:
            E1.C r0 = r5.f3137a
            int r1 = r0.a()
            int r2 = r4.f3063a
            r3 = 0
            int r1 = p425ui.j.h(r2, r3, r1)
            int r0 = r0.a()
            int r4 = r4.f3064b
            int r4 = p425ui.j.h(r4, r3, r0)
            if (r1 == r4) goto L2d
            if (r1 >= r4) goto L2a
            r5.g(r1, r4)
            return
        L2a:
            r5.g(r4, r1)
        L2d:
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof E1.G
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            E1.G r5 = (E1.G) r5
            int r1 = r5.f3063a
            int r3 = r4.f3063a
            if (r3 == r1) goto L13
            return r2
        L13:
            int r4 = r4.f3064b
            int r5 = r5.f3064b
            if (r4 == r5) goto L1a
            return r2
        L1a:
            return r0
    }

    public final int hashCode() {
            r1 = this;
            int r0 = r1.f3063a
            int r0 = r0 * 31
            int r1 = r1.f3064b
            int r0 = r0 + r1
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "SetComposingRegionCommand(start="
            r0.<init>(r1)
            int r1 = r2.f3063a
            r0.append(r1)
            java.lang.String r1 = ", end="
            r0.append(r1)
            int r2 = r2.f3064b
            r1 = 41
            java.lang.String r2 = J3.C1366x.d(r0, r2, r1)
            return r2
    }
}
