package p036bc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f35858a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f35859b;

    public s(long r1, long r3) {
            r0 = this;
            r0.<init>()
            r0.f35858a = r1
            r0.f35859b = r3
            return
    }

    public final long a(boolean r1) {
            r0 = this;
            if (r1 == 0) goto L5
            long r0 = r0.f35858a
            return r0
        L5:
            long r0 = r0.f35859b
            return r0
    }

    public final boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof p036bc.s
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            bc.s r8 = (p036bc.s) r8
            long r3 = r8.f35858a
            long r5 = r7.f35858a
            boolean r1 = V0.C2558y.c(r5, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            long r3 = r7.f35859b
            long r7 = r8.f35859b
            boolean r7 = V0.C2558y.c(r3, r7)
            if (r7 != 0) goto L22
            return r2
        L22:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            int r0 = V0.C2558y.f23312j
            long r0 = r3.f35858a
            int r0 = java.lang.Long.hashCode(r0)
            int r0 = r0 * 31
            long r1 = r3.f35859b
            int r3 = java.lang.Long.hashCode(r1)
            int r3 = r3 + r0
            return r3
    }

    public final java.lang.String toString() {
            r4 = this;
            long r0 = r4.f35858a
            java.lang.String r0 = V0.C2558y.i(r0)
            long r1 = r4.f35859b
            java.lang.String r4 = V0.C2558y.i(r1)
            java.lang.String r1 = "InteractiveColor(color="
            java.lang.String r2 = ", disabledColor="
            java.lang.String r3 = ")"
            java.lang.String r4 = J3.C1344j.e(r1, r0, r2, r4, r3)
            return r4
    }
}
