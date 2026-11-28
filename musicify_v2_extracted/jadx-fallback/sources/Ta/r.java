package Ta;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class r {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final float f21375j = 0.0f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final float f21376k = 0.0f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f21377a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f21378b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final kotlin.Pair<java.lang.Float, java.lang.Float> f21379c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f21380d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f21381e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f21382f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f21383g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final V0.C2548n f21384h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final V0.C2548n f21385i;

    static {
            r0 = 7
            float r0 = (float) r0
            Ta.r.f21375j = r0
            r0 = 65
            float r0 = (float) r0
            Ta.r.f21376k = r0
            return
    }

    public r(float r1, float r2, kotlin.Pair r3, float r4, float r5, float r6, float r7, V0.C2548n r8, V0.C2548n r9) {
            r0 = this;
            r0.<init>()
            r0.f21377a = r1
            r0.f21378b = r2
            r0.f21379c = r3
            r0.f21380d = r4
            r0.f21381e = r5
            r0.f21382f = r6
            r0.f21383g = r7
            r0.f21384h = r8
            r0.f21385i = r9
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L4
            goto L70
        L4:
            boolean r0 = r3 instanceof Ta.r
            if (r0 != 0) goto La
            goto L6e
        La:
            Ta.r r3 = (Ta.r) r3
            float r0 = r3.f21377a
            float r1 = r2.f21377a
            int r0 = java.lang.Float.compare(r1, r0)
            if (r0 == 0) goto L17
            goto L6e
        L17:
            float r0 = r2.f21378b
            float r1 = r3.f21378b
            int r0 = java.lang.Float.compare(r0, r1)
            if (r0 == 0) goto L22
            goto L6e
        L22:
            kotlin.Pair<java.lang.Float, java.lang.Float> r0 = r2.f21379c
            kotlin.Pair<java.lang.Float, java.lang.Float> r1 = r3.f21379c
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L2d
            goto L6e
        L2d:
            float r0 = r2.f21380d
            float r1 = r3.f21380d
            int r0 = java.lang.Float.compare(r0, r1)
            if (r0 == 0) goto L38
            goto L6e
        L38:
            float r0 = r2.f21381e
            float r1 = r3.f21381e
            int r0 = java.lang.Float.compare(r0, r1)
            if (r0 == 0) goto L43
            goto L6e
        L43:
            float r0 = r2.f21382f
            float r1 = r3.f21382f
            int r0 = java.lang.Float.compare(r0, r1)
            if (r0 == 0) goto L4e
            goto L6e
        L4e:
            float r0 = r2.f21383g
            float r1 = r3.f21383g
            int r0 = java.lang.Float.compare(r0, r1)
            if (r0 == 0) goto L59
            goto L6e
        L59:
            V0.n r0 = r2.f21384h
            V0.n r1 = r3.f21384h
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L64
            goto L6e
        L64:
            V0.n r2 = r2.f21385i
            V0.n r3 = r3.f21385i
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L70
        L6e:
            r2 = 0
            return r2
        L70:
            r2 = 1
            return r2
    }

    public final int hashCode() {
            r3 = this;
            float r0 = r3.f21377a
            int r0 = java.lang.Float.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            float r2 = r3.f21378b
            int r0 = F9.g.b(r2, r0, r1)
            kotlin.Pair<java.lang.Float, java.lang.Float> r2 = r3.f21379c
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            float r0 = r3.f21380d
            int r0 = F9.g.b(r0, r2, r1)
            float r2 = r3.f21381e
            int r0 = F9.g.b(r2, r0, r1)
            float r2 = r3.f21382f
            int r0 = F9.g.b(r2, r0, r1)
            float r2 = r3.f21383g
            int r0 = F9.g.b(r2, r0, r1)
            V0.n r2 = r3.f21384h
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            V0.n r3 = r3.f21385i
            int r3 = r3.hashCode()
            int r3 = r3 + r2
            return r3
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "InputBubbleParams(screenWidth="
            r0.<init>(r1)
            float r1 = r2.f21377a
            r0.append(r1)
            java.lang.String r1 = ", screenHeight="
            r0.append(r1)
            float r1 = r2.f21378b
            r0.append(r1)
            java.lang.String r1 = ", bubbleSizePx="
            r0.append(r1)
            kotlin.Pair<java.lang.Float, java.lang.Float> r1 = r2.f21379c
            r0.append(r1)
            java.lang.String r1 = ", yPosition="
            r0.append(r1)
            float r1 = r2.f21380d
            r0.append(r1)
            java.lang.String r1 = ", targetTranslateY="
            r0.append(r1)
            float r1 = r2.f21381e
            r0.append(r1)
            java.lang.String r1 = ", postProcessOpacity="
            r0.append(r1)
            float r1 = r2.f21382f
            r0.append(r1)
            java.lang.String r1 = ", haloOpacity="
            r0.append(r1)
            float r1 = r2.f21383g
            r0.append(r1)
            java.lang.String r1 = ", postBlurEffect="
            r0.append(r1)
            V0.n r1 = r2.f21384h
            r0.append(r1)
            java.lang.String r1 = ", colorBlobsBlurEffect="
            r0.append(r1)
            V0.n r2 = r2.f21385i
            r0.append(r2)
            java.lang.String r2 = ")"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
