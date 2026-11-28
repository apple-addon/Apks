package p294o4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c implements z3.z.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f66844a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f66845b;

    public c(float r1, int r2) {
            r0 = this;
            r0.<init>()
            r0.f66844a = r1
            r0.f66845b = r2
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            r1 = 0
            if (r5 == 0) goto L21
            java.lang.Class r2 = r5.getClass()
            java.lang.Class<o4.c> r3 = p294o4.c.class
            if (r3 == r2) goto L10
            goto L21
        L10:
            o4.c r5 = (p294o4.c) r5
            float r2 = r4.f66844a
            float r3 = r5.f66844a
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 != 0) goto L21
            int r4 = r4.f66845b
            int r5 = r5.f66845b
            if (r4 != r5) goto L21
            return r0
        L21:
            return r1
    }

    public final int hashCode() {
            r1 = this;
            float r0 = r1.f66844a
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            int r0 = r0.hashCode()
            int r0 = r0 + 527
            int r0 = r0 * 31
            int r1 = r1.f66845b
            int r0 = r0 + r1
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "smta: captureFrameRate="
            r0.<init>(r1)
            float r1 = r2.f66844a
            r0.append(r1)
            java.lang.String r1 = ", svcTemporalLayerCount="
            r0.append(r1)
            int r2 = r2.f66845b
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
