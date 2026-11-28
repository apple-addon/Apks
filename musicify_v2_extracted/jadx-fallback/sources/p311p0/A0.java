package p311p0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class A0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f67489a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f67490b;

    public A0(long r1, long r3) {
            r0 = this;
            r0.<init>()
            r0.f67489a = r1
            r0.f67490b = r3
            return
    }

    public final boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof p311p0.A0
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            p0.A0 r8 = (p311p0.A0) r8
            long r3 = r8.f67489a
            long r5 = r7.f67489a
            boolean r1 = V0.C2558y.c(r5, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            long r3 = r7.f67490b
            long r7 = r8.f67490b
            boolean r7 = V0.C2558y.c(r3, r7)
            if (r7 != 0) goto L22
            return r2
        L22:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            int r0 = V0.C2558y.f23312j
            long r0 = r3.f67489a
            int r0 = java.lang.Long.hashCode(r0)
            int r0 = r0 * 31
            long r1 = r3.f67490b
            int r3 = java.lang.Long.hashCode(r1)
            int r3 = r3 + r0
            return r3
    }

    public final java.lang.String toString() {
            r4 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "SelectionColors(selectionHandleColor="
            r0.<init>(r1)
            long r1 = r4.f67489a
            java.lang.String r3 = ", selectionBackgroundColor="
            G4.C1135c.f(r1, r3, r0)
            long r1 = r4.f67490b
            java.lang.String r4 = V0.C2558y.i(r1)
            r0.append(r4)
            r4 = 41
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            return r4
    }
}
