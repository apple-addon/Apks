package p312p1;

/* JADX INFO: renamed from: p1.q0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5679q0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p312p1.C5679q0 f68010c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f68011a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f68012b;

    static {
            p1.q0 r0 = new p1.q0
            r1 = 0
            r0.<init>(r1, r1)
            p312p1.C5679q0.f68010c = r0
            return
    }

    public C5679q0(long r1, long r3) {
            r0 = this;
            r0.<init>()
            r0.f68011a = r1
            r0.f68012b = r3
            return
    }

    public final boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof p312p1.C5679q0
            r2 = 0
            if (r1 != 0) goto La
            goto L16
        La:
            p1.q0 r8 = (p312p1.C5679q0) r8
            long r3 = r8.f68011a
            long r5 = r7.f68011a
            boolean r1 = O1.l.b(r5, r3)
            if (r1 != 0) goto L17
        L16:
            return r2
        L17:
            long r3 = r7.f68012b
            long r7 = r8.f68012b
            int r7 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r7 != 0) goto L20
            return r0
        L20:
            return r2
    }

    public final int hashCode() {
            r3 = this;
            long r0 = r3.f68011a
            int r0 = java.lang.Long.hashCode(r0)
            int r0 = r0 * 31
            long r1 = r3.f68012b
            int r3 = java.lang.Long.hashCode(r1)
            int r3 = r3 + r0
            return r3
    }
}
