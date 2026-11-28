package p435v7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p507z1.X f77455a;

    public J(p507z1.X r1) {
            r0 = this;
            r0.<init>()
            r0.f77455a = r1
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            r0 = 1
            if (r2 != r3) goto L4
            return r0
        L4:
            boolean r1 = r3 instanceof p435v7.J
            if (r1 != 0) goto L9
            goto L15
        L9:
            v7.J r3 = (p435v7.J) r3
            z1.X r3 = r3.f77455a
            z1.X r2 = r2.f77455a
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L17
        L15:
            r2 = 0
            return r2
        L17:
            return r0
    }

    public final int hashCode() {
            r1 = this;
            z1.X r1 = r1.f77455a
            int r1 = r1.hashCode()
            int r1 = r1 * 31
            r0 = 2
            int r0 = java.lang.Integer.hashCode(r0)
            int r0 = r0 + r1
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "CollectionHeaderTitleConfig(style="
            r0.<init>(r1)
            z1.X r2 = r2.f77455a
            r0.append(r2)
            java.lang.String r2 = ", maxLines=2)"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
