package D7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p506z0.InterfaceC7000t0 f2740a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p506z0.InterfaceC7000t0 f2741b;

    public r(p506z0.InterfaceC7000t0 r2, p506z0.InterfaceC7000t0 r3) {
            r1 = this;
            java.lang.String r0 = "isAddMusicMode"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "selectedTrackIds"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.f2740a = r2
            r1.f2741b = r3
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L21
        L3:
            boolean r0 = r3 instanceof D7.r
            if (r0 != 0) goto L8
            goto L1f
        L8:
            D7.r r3 = (D7.r) r3
            z0.t0 r0 = r3.f2740a
            z0.t0 r1 = r2.f2740a
            boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
            if (r0 != 0) goto L15
            goto L1f
        L15:
            z0.t0 r2 = r2.f2741b
            z0.t0 r3 = r3.f2741b
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 != 0) goto L21
        L1f:
            r2 = 0
            return r2
        L21:
            r2 = 1
            return r2
    }

    public final int hashCode() {
            r1 = this;
            z0.t0 r0 = r1.f2740a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            z0.t0 r1 = r1.f2741b
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "TrackListSelectionSignals(isAddMusicMode="
            r0.<init>(r1)
            z0.t0 r1 = r2.f2740a
            r0.append(r1)
            java.lang.String r1 = ", selectedTrackIds="
            r0.append(r1)
            z0.t0 r2 = r2.f2741b
            r0.append(r2)
            java.lang.String r2 = ")"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
