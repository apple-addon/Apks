package S1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f18983a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f18984b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final S1.U f18985c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f18986d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f18987e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.lang.String f18988f;

    public H() {
            r7 = this;
            r4 = 0
            r5 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r6 = 63
            r0 = r7
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    public /* synthetic */ H(int r3, boolean r4, boolean r5) {
            r2 = this;
            r0 = r3 & 1
            r1 = 1
            if (r0 == 0) goto L6
            r4 = r1
        L6:
            r0 = r3 & 2
            if (r0 == 0) goto Lb
            r5 = r1
        Lb:
            r3 = r3 & 4
            if (r3 == 0) goto L10
            goto L11
        L10:
            r1 = 0
        L11:
            r2.<init>(r4, r5, r1)
            return
    }

    public H(boolean r3, boolean r4, S1.U r5, boolean r6, boolean r7, int r8) {
            r2 = this;
            r0 = r8 & 1
            r1 = 1
            if (r0 == 0) goto L6
            r3 = r1
        L6:
            r0 = r8 & 2
            if (r0 == 0) goto Lb
            r4 = r1
        Lb:
            r0 = r8 & 4
            if (r0 == 0) goto L11
            S1.U r5 = S1.U.Inherit
        L11:
            r0 = r8 & 8
            if (r0 == 0) goto L16
            r6 = r1
        L16:
            r8 = r8 & 16
            if (r8 == 0) goto L1b
            r7 = r1
        L1b:
            r2.<init>()
            r2.f18983a = r3
            r2.f18984b = r4
            r2.f18985c = r5
            r2.f18986d = r6
            r2.f18987e = r7
            java.lang.String r3 = ""
            r2.f18988f = r3
            return
    }

    public H(boolean r8, boolean r9, boolean r10) {
            r7 = this;
            S1.U r3 = S1.U.Inherit
            r6 = 32
            r5 = 1
            r0 = r7
            r1 = r8
            r2 = r9
            r4 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof S1.H
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            S1.H r5 = (S1.H) r5
            boolean r1 = r5.f18983a
            boolean r3 = r4.f18983a
            if (r3 == r1) goto L13
            return r2
        L13:
            boolean r1 = r4.f18984b
            boolean r3 = r5.f18984b
            if (r1 == r3) goto L1a
            return r2
        L1a:
            S1.U r1 = r4.f18985c
            S1.U r3 = r5.f18985c
            if (r1 == r3) goto L21
            return r2
        L21:
            boolean r1 = r4.f18986d
            boolean r3 = r5.f18986d
            if (r1 == r3) goto L28
            return r2
        L28:
            boolean r4 = r4.f18987e
            boolean r5 = r5.f18987e
            if (r4 == r5) goto L2f
            return r2
        L2f:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            boolean r0 = r3.f18983a
            int r0 = java.lang.Boolean.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            boolean r2 = r3.f18984b
            int r0 = F9.j.b(r0, r1, r2)
            S1.U r2 = r3.f18985c
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            boolean r0 = r3.f18986d
            int r0 = F9.j.b(r2, r1, r0)
            boolean r3 = r3.f18987e
            int r3 = java.lang.Boolean.hashCode(r3)
            int r3 = r3 + r0
            return r3
    }
}
