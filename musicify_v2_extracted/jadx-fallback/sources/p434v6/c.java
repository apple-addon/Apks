package p434v6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f77402a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f77403b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p434v6.d f77404c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public java.util.List<java.lang.Long> f77405d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public java.util.List<java.lang.Long> f77406e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f77407f;

    public c() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public final boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof p434v6.c
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            v6.c r8 = (p434v6.c) r8
            long r3 = r8.f77402a
            long r5 = r7.f77402a
            int r1 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r1 == 0) goto L15
            return r2
        L15:
            int r1 = r7.f77403b
            int r3 = r8.f77403b
            if (r1 == r3) goto L1c
            return r2
        L1c:
            v6.d r1 = r7.f77404c
            v6.d r3 = r8.f77404c
            if (r1 == r3) goto L23
            return r2
        L23:
            java.util.List<java.lang.Long> r1 = r7.f77405d
            java.util.List<java.lang.Long> r3 = r8.f77405d
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L2e
            return r2
        L2e:
            java.util.List<java.lang.Long> r1 = r7.f77406e
            java.util.List<java.lang.Long> r3 = r8.f77406e
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L39
            return r2
        L39:
            long r3 = r7.f77407f
            long r7 = r8.f77407f
            int r7 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r7 == 0) goto L42
            return r2
        L42:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            long r0 = r3.f77402a
            int r0 = java.lang.Long.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            int r2 = r3.f77403b
            int r0 = I.W.a(r2, r0, r1)
            v6.d r2 = r3.f77404c
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            java.util.List<java.lang.Long> r0 = r3.f77405d
            int r0 = F9.i.d(r2, r1, r0)
            java.util.List<java.lang.Long> r2 = r3.f77406e
            int r0 = F9.i.d(r0, r1, r2)
            long r1 = r3.f77407f
            int r3 = java.lang.Long.hashCode(r1)
            int r3 = r3 + r0
            return r3
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "LibraryEntityChangedEvent(entityPid="
            r0.<init>(r1)
            long r1 = r3.f77402a
            r0.append(r1)
            java.lang.String r1 = ", contentType="
            r0.append(r1)
            int r1 = r3.f77403b
            r0.append(r1)
            java.lang.String r1 = ", playlistEventType="
            r0.append(r1)
            v6.d r1 = r3.f77404c
            r0.append(r1)
            java.lang.String r1 = ", added="
            r0.append(r1)
            java.util.List<java.lang.Long> r1 = r3.f77405d
            r0.append(r1)
            java.lang.String r1 = ", removed="
            r0.append(r1)
            java.util.List<java.lang.Long> r1 = r3.f77406e
            r0.append(r1)
            java.lang.String r1 = ", entityNewPid="
            r0.append(r1)
            long r1 = r3.f77407f
            java.lang.String r3 = ")"
            java.lang.String r3 = F9.k.b(r1, r3, r0)
            return r3
    }
}
