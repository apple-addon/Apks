package p003a0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f implements p003a0.b {
    public f() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // p003a0.b
    public final float a(long r1, O1.c r3) {
            r0 = this;
            r0 = 0
            return r0
    }

    public final boolean equals(java.lang.Object r1) {
            r0 = this;
            if (r0 != r1) goto L3
            goto L16
        L3:
            boolean r0 = r1 instanceof p003a0.f
            if (r0 != 0) goto L8
            goto L14
        L8:
            a0.f r1 = (p003a0.f) r1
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
            r0 = this;
            r0 = 0
            int r0 = java.lang.Float.hashCode(r0)
            return r0
    }

    public final java.lang.String toString() {
            r0 = this;
            java.lang.String r0 = "CornerSize(size = 0.0.px)"
            return r0
    }
}
