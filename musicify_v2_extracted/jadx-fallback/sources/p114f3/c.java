package p114f3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c implements p254m3.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f57869a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f57870b;

    public c(long r1, long r3) {
            r0 = this;
            r0.<init>()
            r0.f57869a = r1
            r0.f57870b = r3
            return
    }

    @Override // p254m3.a
    public final long a(android.content.Context r2) {
            r1 = this;
            android.content.res.Resources r2 = r2.getResources()
            android.content.res.Configuration r2 = r2.getConfiguration()
            int r2 = r2.uiMode
            r2 = r2 & 48
            r0 = 32
            if (r2 != r0) goto L13
            long r1 = r1.f57870b
            return r1
        L13:
            long r1 = r1.f57869a
            return r1
    }

    public final boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof p114f3.c
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            f3.c r8 = (p114f3.c) r8
            long r3 = r8.f57869a
            long r5 = r7.f57869a
            boolean r1 = V0.C2558y.c(r5, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            long r3 = r7.f57870b
            long r7 = r8.f57870b
            boolean r7 = V0.C2558y.c(r3, r7)
            if (r7 != 0) goto L22
            return r2
        L22:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            int r0 = V0.C2558y.f23312j
            long r0 = r3.f57869a
            int r0 = java.lang.Long.hashCode(r0)
            int r0 = r0 * 31
            long r1 = r3.f57870b
            int r3 = java.lang.Long.hashCode(r1)
            int r3 = r3 + r0
            return r3
    }

    public final java.lang.String toString() {
            r4 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "DayNightColorProvider(day="
            r0.<init>(r1)
            long r1 = r4.f57869a
            java.lang.String r3 = ", night="
            G4.C1135c.f(r1, r3, r0)
            long r1 = r4.f57870b
            java.lang.String r4 = V0.C2558y.i(r1)
            r0.append(r4)
            r4 = 41
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            return r4
    }
}
