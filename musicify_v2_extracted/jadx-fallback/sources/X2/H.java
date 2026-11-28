package X2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class H implements X2.s.b {
    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            r0 = 1
            if (r1 != r2) goto L4
            return r0
        L4:
            boolean r1 = r2 instanceof X2.H
            if (r1 != 0) goto La
            r1 = 0
            return r1
        La:
            X2.H r2 = (X2.H) r2
            r2.getClass()
            return r0
    }

    public final int hashCode() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public final java.lang.String toString() {
            r0 = this;
            java.lang.String r0 = "VisibilityModifier(visibility=null)"
            return r0
    }
}
