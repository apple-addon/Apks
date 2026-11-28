package S;

/* JADX INFO: renamed from: S.z0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2104z0 implements S.t1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final S.t1 f18902a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f18903b;

    public C2104z0(S.t1 r1, int r2) {
            r0 = this;
            r0.<init>()
            r0.f18902a = r1
            r0.f18903b = r2
            return
    }

    @Override // S.t1
    public final int a(O1.c r2) {
            r1 = this;
            int r0 = r1.f18903b
            r0 = r0 & 32
            if (r0 == 0) goto Ld
            S.t1 r1 = r1.f18902a
            int r1 = r1.a(r2)
            return r1
        Ld:
            r1 = 0
            return r1
    }

    @Override // S.t1
    public final int b(O1.c r3, O1.n r4) {
            r2 = this;
            O1.n r0 = O1.n.Ltr
            if (r4 != r0) goto L6
            r0 = 4
            goto L7
        L6:
            r0 = 1
        L7:
            int r1 = r2.f18903b
            r0 = r0 & r1
            if (r0 == 0) goto L13
            S.t1 r2 = r2.f18902a
            int r2 = r2.b(r3, r4)
            return r2
        L13:
            r2 = 0
            return r2
    }

    @Override // S.t1
    public final int c(O1.c r3, O1.n r4) {
            r2 = this;
            O1.n r0 = O1.n.Ltr
            if (r4 != r0) goto L7
            r0 = 8
            goto L8
        L7:
            r0 = 2
        L8:
            int r1 = r2.f18903b
            r0 = r0 & r1
            if (r0 == 0) goto L14
            S.t1 r2 = r2.f18902a
            int r2 = r2.c(r3, r4)
            return r2
        L14:
            r2 = 0
            return r2
    }

    @Override // S.t1
    public final int d(O1.c r2) {
            r1 = this;
            int r0 = r1.f18903b
            r0 = r0 & 16
            if (r0 == 0) goto Ld
            S.t1 r1 = r1.f18902a
            int r1 = r1.d(r2)
            return r1
        Ld:
            r1 = 0
            return r1
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof S.C2104z0
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            S.z0 r5 = (S.C2104z0) r5
            S.t1 r1 = r5.f18902a
            S.t1 r3 = r4.f18902a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 == 0) goto L1d
            int r5 = r5.f18903b
            int r4 = r4.f18903b
            if (r4 != r5) goto L1d
            return r0
        L1d:
            return r2
    }

    public final int hashCode() {
            r1 = this;
            S.t1 r0 = r1.f18902a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            int r1 = r1.f18903b
            int r1 = java.lang.Integer.hashCode(r1)
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r5 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "("
            r0.<init>(r1)
            S.t1 r1 = r5.f18902a
            r0.append(r1)
            java.lang.String r1 = " only "
            r0.append(r1)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "WindowInsetsSides("
            r1.<init>(r2)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            int r5 = r5.f18903b
            int r3 = S.B1.f18552a
            r4 = r5 & r3
            if (r4 != r3) goto L2a
            java.lang.String r3 = "Start"
            S.B1.a(r3, r2)
        L2a:
            int r3 = S.B1.f18554c
            r4 = r5 & r3
            if (r4 != r3) goto L35
            java.lang.String r3 = "Left"
            S.B1.a(r3, r2)
        L35:
            r3 = r5 & 16
            r4 = 16
            if (r3 != r4) goto L40
            java.lang.String r3 = "Top"
            S.B1.a(r3, r2)
        L40:
            int r3 = S.B1.f18553b
            r4 = r5 & r3
            if (r4 != r3) goto L4b
            java.lang.String r3 = "End"
            S.B1.a(r3, r2)
        L4b:
            int r3 = S.B1.f18555d
            r4 = r5 & r3
            if (r4 != r3) goto L56
            java.lang.String r3 = "Right"
            S.B1.a(r3, r2)
        L56:
            r3 = 32
            r5 = r5 & r3
            if (r5 != r3) goto L60
            java.lang.String r5 = "Bottom"
            S.B1.a(r5, r2)
        L60:
            java.lang.String r5 = r2.toString()
            java.lang.String r2 = "toString(...)"
            kotlin.jvm.internal.l.f(r5, r2)
            r1.append(r5)
            r5 = 41
            r1.append(r5)
            java.lang.String r1 = r1.toString()
            r0.append(r1)
            r0.append(r5)
            java.lang.String r5 = r0.toString()
            return r5
    }
}
