package p254m3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c implements p254m3.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f65082a;

    public c(long r1) {
            r0 = this;
            r0.<init>()
            r0.f65082a = r1
            return
    }

    @Override // p254m3.a
    public final long a(android.content.Context r1) {
            r0 = this;
            long r0 = r0.f65082a
            return r0
    }

    public final boolean equals(java.lang.Object r6) {
            r5 = this;
            r0 = 1
            if (r5 != r6) goto L4
            return r0
        L4:
            boolean r1 = r6 instanceof p254m3.c
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            m3.c r6 = (p254m3.c) r6
            long r3 = r5.f65082a
            long r5 = r6.f65082a
            boolean r5 = V0.C2558y.c(r3, r5)
            if (r5 != 0) goto L17
            return r2
        L17:
            return r0
    }

    public final int hashCode() {
            r2 = this;
            int r0 = V0.C2558y.f23312j
            long r0 = r2.f65082a
            int r2 = java.lang.Long.hashCode(r0)
            return r2
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "FixedColorProvider(color="
            r0.<init>(r1)
            long r1 = r3.f65082a
            java.lang.String r3 = V0.C2558y.i(r1)
            r0.append(r3)
            r3 = 41
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }
}
