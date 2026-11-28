package p125fe;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            r0 = 1
            if (r1 != r2) goto L4
            return r0
        L4:
            boolean r1 = r2 instanceof p125fe.a
            if (r1 != 0) goto La
            r1 = 0
            return r1
        La:
            fe.a r2 = (p125fe.a) r2
            r2.getClass()
            return r0
    }

    public final int hashCode() {
            r0 = this;
            r0 = 0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            int r0 = r0.hashCode()
            return r0
    }
}
