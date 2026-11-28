package p125fe;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f58117a;

    public b() {
            r0 = this;
            r0.<init>()
            return
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            if (r1 != r2) goto L3
            goto L13
        L3:
            boolean r0 = r2 instanceof p125fe.b
            if (r0 != 0) goto L8
            goto L15
        L8:
            fe.b r2 = (p125fe.b) r2
            r2.getClass()
            int r1 = r1.f58117a
            int r2 = r2.f58117a
            if (r1 != r2) goto L15
        L13:
            r1 = 1
            return r1
        L15:
            r1 = 0
            return r1
    }

    public final int hashCode() {
            r7 = this;
            r0 = 0
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            int r7 = r7.f58117a
            java.lang.Integer r2 = java.lang.Integer.valueOf(r7)
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
            r3 = r1
            r4 = r1
            r5 = r1
            java.lang.Object[] r7 = new java.lang.Object[]{r1, r2, r3, r4, r5, r6}
            int r7 = java.util.Arrays.hashCode(r7)
            return r7
    }
}
