package H;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class V0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f5703a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f5704b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final I.E<java.lang.Float> f5705c;

    public V0() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public V0(float r1, long r2, I.E r4) {
            r0 = this;
            r0.<init>()
            r0.f5703a = r1
            r0.f5704b = r2
            r0.f5705c = r4
            return
    }

    public final boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof H.V0
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            H.V0 r8 = (H.V0) r8
            float r1 = r8.f5703a
            float r3 = r7.f5703a
            int r1 = java.lang.Float.compare(r3, r1)
            if (r1 == 0) goto L17
            return r2
        L17:
            long r3 = r7.f5704b
            long r5 = r8.f5704b
            boolean r1 = V0.l0.a(r3, r5)
            if (r1 != 0) goto L22
            return r2
        L22:
            I.E<java.lang.Float> r7 = r7.f5705c
            I.E<java.lang.Float> r8 = r8.f5705c
            boolean r7 = kotlin.jvm.internal.l.c(r7, r8)
            if (r7 != 0) goto L2d
            return r2
        L2d:
            return r0
    }

    public final int hashCode() {
            r4 = this;
            float r0 = r4.f5703a
            int r0 = java.lang.Float.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            int r2 = V0.l0.f23289c
            long r2 = r4.f5704b
            int r0 = F9.h.b(r0, r1, r2)
            I.E<java.lang.Float> r4 = r4.f5705c
            int r4 = r4.hashCode()
            int r4 = r4 + r0
            return r4
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Scale(scale="
            r0.<init>(r1)
            float r1 = r3.f5703a
            r0.append(r1)
            java.lang.String r1 = ", transformOrigin="
            r0.append(r1)
            long r1 = r3.f5704b
            java.lang.String r1 = V0.l0.d(r1)
            r0.append(r1)
            java.lang.String r1 = ", animationSpec="
            r0.append(r1)
            I.E<java.lang.Float> r3 = r3.f5705c
            r0.append(r3)
            r3 = 41
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }
}
