package p397t7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final p397t7.b f76109e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f76110a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f76111b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f76112c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f76113d;

    static {
            t7.b r0 = new t7.b
            r1 = 0
            r2 = 1065353216(0x3f800000, float:1.0)
            r0.<init>(r1, r2, r2, r1)
            p397t7.b.f76109e = r0
            return
    }

    public b(float r1, float r2, float r3, float r4) {
            r0 = this;
            r0.<init>()
            r0.f76110a = r1
            r0.f76111b = r2
            r0.f76112c = r3
            r0.f76113d = r4
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof p397t7.b
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            t7.b r5 = (p397t7.b) r5
            float r1 = r5.f76110a
            float r3 = r4.f76110a
            int r1 = java.lang.Float.compare(r3, r1)
            if (r1 == 0) goto L17
            return r2
        L17:
            float r1 = r4.f76111b
            float r3 = r5.f76111b
            int r1 = java.lang.Float.compare(r1, r3)
            if (r1 == 0) goto L22
            return r2
        L22:
            float r1 = r4.f76112c
            float r3 = r5.f76112c
            int r1 = java.lang.Float.compare(r1, r3)
            if (r1 == 0) goto L2d
            return r2
        L2d:
            float r4 = r4.f76113d
            float r5 = r5.f76113d
            int r4 = java.lang.Float.compare(r4, r5)
            if (r4 == 0) goto L38
            return r2
        L38:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            float r0 = r3.f76110a
            int r0 = java.lang.Float.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            float r2 = r3.f76111b
            int r0 = F9.g.b(r2, r0, r1)
            float r2 = r3.f76112c
            int r0 = F9.g.b(r2, r0, r1)
            float r3 = r3.f76113d
            int r3 = java.lang.Float.hashCode(r3)
            int r3 = r3 + r0
            return r3
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ArtworkScrollEffect(translationY="
            r0.<init>(r1)
            float r1 = r2.f76110a
            r0.append(r1)
            java.lang.String r1 = ", scale="
            r0.append(r1)
            float r1 = r2.f76111b
            r0.append(r1)
            java.lang.String r1 = ", alpha="
            r0.append(r1)
            float r1 = r2.f76112c
            r0.append(r1)
            java.lang.String r1 = ", progress="
            r0.append(r1)
            float r2 = r2.f76113d
            r0.append(r2)
            java.lang.String r2 = ")"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
