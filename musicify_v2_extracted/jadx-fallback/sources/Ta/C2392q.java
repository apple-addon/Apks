package Ta;

/* JADX INFO: renamed from: Ta.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2392q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p425ui.a f21369a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f21370b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f21371c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f21372d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f21373e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final V0.C2548n f21374f;

    public C2392q(p425ui.a r1, int r2, float r3, float r4, float r5, V0.C2548n r6) {
            r0 = this;
            r0.<init>()
            r0.f21369a = r1
            r0.f21370b = r2
            r0.f21371c = r3
            r0.f21372d = r4
            r0.f21373e = r5
            r0.f21374f = r6
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L49
        L3:
            boolean r0 = r3 instanceof Ta.C2392q
            if (r0 != 0) goto L8
            goto L47
        L8:
            Ta.q r3 = (Ta.C2392q) r3
            ui.a r0 = r3.f21369a
            ui.a r1 = r2.f21369a
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L15
            goto L47
        L15:
            int r0 = r2.f21370b
            int r1 = r3.f21370b
            if (r0 == r1) goto L1c
            goto L47
        L1c:
            float r0 = r2.f21371c
            float r1 = r3.f21371c
            int r0 = java.lang.Float.compare(r0, r1)
            if (r0 == 0) goto L27
            goto L47
        L27:
            float r0 = r2.f21372d
            float r1 = r3.f21372d
            int r0 = java.lang.Float.compare(r0, r1)
            if (r0 == 0) goto L32
            goto L47
        L32:
            float r0 = r2.f21373e
            float r1 = r3.f21373e
            int r0 = java.lang.Float.compare(r0, r1)
            if (r0 == 0) goto L3d
            goto L47
        L3d:
            V0.n r2 = r2.f21374f
            V0.n r3 = r3.f21374f
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L49
        L47:
            r2 = 0
            return r2
        L49:
            r2 = 1
            return r2
    }

    public final int hashCode() {
            r3 = this;
            ui.a r0 = r3.f21369a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            int r2 = r3.f21370b
            int r0 = I.W.a(r2, r0, r1)
            float r2 = r3.f21371c
            int r0 = F9.g.b(r2, r0, r1)
            float r2 = r3.f21372d
            int r0 = F9.g.b(r2, r0, r1)
            float r2 = r3.f21373e
            int r0 = F9.g.b(r2, r0, r1)
            V0.n r3 = r3.f21374f
            int r3 = r3.hashCode()
            int r3 = r3 + r0
            return r3
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "IdleBackgroundParams(amplitudeRange="
            r0.<init>(r1)
            ui.a r1 = r2.f21369a
            r0.append(r1)
            java.lang.String r1 = ", waveFrequency="
            r0.append(r1)
            int r1 = r2.f21370b
            r0.append(r1)
            java.lang.String r1 = ", waveSizeScale="
            r0.append(r1)
            float r1 = r2.f21371c
            r0.append(r1)
            java.lang.String r1 = ", yPosition="
            r0.append(r1)
            float r1 = r2.f21372d
            r0.append(r1)
            java.lang.String r1 = ", gradientScale="
            r0.append(r1)
            float r1 = r2.f21373e
            r0.append(r1)
            java.lang.String r1 = ", blurEffect="
            r0.append(r1)
            V0.n r2 = r2.f21374f
            r0.append(r2)
            java.lang.String r2 = ")"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
