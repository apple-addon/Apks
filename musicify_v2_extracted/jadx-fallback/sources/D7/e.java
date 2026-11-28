package D7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.Set<D7.s> f2685a;

    public e(java.util.Set<D7.s> r2) {
            r1 = this;
            java.lang.String r0 = "playingRowIds"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f2685a = r2
            return
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof D7.e
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            D7.e r4 = (D7.e) r4
            java.util.Set<D7.s> r3 = r3.f2685a
            java.util.Set<D7.s> r4 = r4.f2685a
            boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
            if (r3 != 0) goto L17
            return r2
        L17:
            return r0
    }

    public final int hashCode() {
            r0 = this;
            java.util.Set<D7.s> r0 = r0.f2685a
            int r0 = r0.hashCode()
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "NowPlaying(playingRowIds="
            r0.<init>(r1)
            java.util.Set<D7.s> r2 = r2.f2685a
            r0.append(r2)
            java.lang.String r2 = ")"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
