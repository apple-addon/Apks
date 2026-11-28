package H;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final I.E<java.lang.Float> f5690a;

    public Q0(I.E r1) {
            r0 = this;
            r0.<init>()
            r0.f5690a = r1
            return
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            if (r1 != r2) goto L3
            goto L21
        L3:
            boolean r0 = r2 instanceof H.Q0
            if (r0 != 0) goto L8
            goto L1f
        L8:
            H.Q0 r2 = (H.Q0) r2
            r2.getClass()
            r0 = 0
            int r0 = java.lang.Float.compare(r0, r0)
            if (r0 == 0) goto L15
            goto L1f
        L15:
            I.E<java.lang.Float> r1 = r1.f5690a
            I.E<java.lang.Float> r2 = r2.f5690a
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            if (r1 != 0) goto L21
        L1f:
            r1 = 0
            return r1
        L21:
            r1 = 1
            return r1
    }

    public final int hashCode() {
            r1 = this;
            r0 = 0
            int r0 = java.lang.Float.hashCode(r0)
            int r0 = r0 * 31
            I.E<java.lang.Float> r1 = r1.f5690a
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Fade(alpha=0.0, animationSpec="
            r0.<init>(r1)
            I.E<java.lang.Float> r2 = r2.f5690a
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
