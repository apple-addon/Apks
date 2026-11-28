package p493y7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class u {
    public u() {
            r0 = this;
            r0.<init>()
            return
    }

    public final boolean equals(java.lang.Object r1) {
            r0 = this;
            if (r0 != r1) goto L3
            goto L16
        L3:
            boolean r0 = r1 instanceof p493y7.u
            if (r0 != 0) goto L8
            goto L14
        L8:
            y7.u r1 = (p493y7.u) r1
            r1.getClass()
            r0 = 0
            int r0 = java.lang.Float.compare(r0, r0)
            if (r0 == 0) goto L16
        L14:
            r0 = 0
            return r0
        L16:
            r0 = 1
            return r0
    }

    public final int hashCode() {
            r1 = this;
            r1 = 0
            int r1 = java.lang.Boolean.hashCode(r1)
            int r1 = r1 * 31
            r0 = 0
            int r0 = java.lang.Float.hashCode(r0)
            int r0 = r0 + r1
            return r0
    }

    public final java.lang.String toString() {
            r0 = this;
            java.lang.String r0 = "PreviewState(isPlaying=false, progress=0.0)"
            return r0
    }
}
