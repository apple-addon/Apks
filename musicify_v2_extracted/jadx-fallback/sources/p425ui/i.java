package p425ui;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class i extends p425ui.g implements p425ui.c<java.lang.Long> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final p425ui.i f76991d = null;

    static {
            ui.i r0 = new ui.i
            r1 = 1
            r3 = 0
            r0.<init>(r1, r3)
            p425ui.i.f76991d = r0
            return
    }

    @Override // p425ui.c
    public final java.lang.Comparable e() {
            r2 = this;
            long r0 = r2.f76984a
            java.lang.Long r2 = java.lang.Long.valueOf(r0)
            return r2
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            boolean r0 = r5 instanceof p425ui.i
            if (r0 == 0) goto L27
            boolean r0 = r4.isEmpty()
            if (r0 == 0) goto L13
            r0 = r5
            ui.i r0 = (p425ui.i) r0
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L25
        L13:
            ui.i r5 = (p425ui.i) r5
            long r0 = r5.f76984a
            long r2 = r4.f76984a
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 != 0) goto L27
            long r0 = r5.f76985b
            long r4 = r4.f76985b
            int r4 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r4 != 0) goto L27
        L25:
            r4 = 1
            return r4
        L27:
            r4 = 0
            return r4
    }

    @Override // p425ui.c
    public final java.lang.Comparable f() {
            r2 = this;
            long r0 = r2.f76985b
            java.lang.Long r2 = java.lang.Long.valueOf(r0)
            return r2
    }

    public final int hashCode() {
            r7 = this;
            boolean r0 = r7.isEmpty()
            if (r0 == 0) goto L8
            r7 = -1
            return r7
        L8:
            r0 = 31
            long r0 = (long) r0
            long r2 = r7.f76984a
            r4 = 32
            long r5 = r2 >>> r4
            long r2 = r2 ^ r5
            long r0 = r0 * r2
            long r2 = r7.f76985b
            long r4 = r2 >>> r4
            long r2 = r2 ^ r4
            long r0 = r0 + r2
            int r7 = (int) r0
            return r7
    }

    @Override // p425ui.c
    public final boolean isEmpty() {
            r4 = this;
            long r0 = r4.f76984a
            long r2 = r4.f76985b
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 <= 0) goto La
            r4 = 1
            return r4
        La:
            r4 = 0
            return r4
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            long r1 = r3.f76984a
            r0.append(r1)
            java.lang.String r1 = ".."
            r0.append(r1)
            long r1 = r3.f76985b
            r0.append(r1)
            java.lang.String r3 = r0.toString()
            return r3
    }
}
