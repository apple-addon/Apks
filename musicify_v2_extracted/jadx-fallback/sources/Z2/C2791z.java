package Z2;

/* JADX INFO: renamed from: Z2.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2791z implements X2.s.b {
    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            r0 = 1
            if (r1 != r2) goto L4
            return r0
        L4:
            boolean r1 = r2 instanceof Z2.C2791z
            if (r1 != 0) goto La
            r1 = 0
            return r1
        La:
            Z2.z r2 = (Z2.C2791z) r2
            r2.getClass()
            return r0
    }

    public final int hashCode() {
            r0 = this;
            r0 = 0
            int r0 = java.lang.Boolean.hashCode(r0)
            return r0
    }

    public final java.lang.String toString() {
            r0 = this;
            java.lang.String r0 = "ClipToOutlineModifier(clip=false)"
            return r0
    }
}
