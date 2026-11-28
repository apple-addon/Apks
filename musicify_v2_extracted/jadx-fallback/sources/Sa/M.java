package Sa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class M {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f19218a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f19219b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f19220c;

    public M(java.lang.String r1, float r2, boolean r3) {
            r0 = this;
            r0.<init>()
            r0.f19218a = r1
            r0.f19219b = r2
            r0.f19220c = r3
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof Sa.M
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            Sa.M r5 = (Sa.M) r5
            java.lang.String r1 = r5.f19218a
            java.lang.String r3 = r4.f19218a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            float r1 = r4.f19219b
            float r3 = r5.f19219b
            int r1 = java.lang.Float.compare(r1, r3)
            if (r1 == 0) goto L22
            return r2
        L22:
            boolean r4 = r4.f19220c
            boolean r5 = r5.f19220c
            if (r4 == r5) goto L29
            return r2
        L29:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            java.lang.String r0 = r3.f19218a
            if (r0 != 0) goto L6
            r0 = 0
            goto La
        L6:
            int r0 = r0.hashCode()
        La:
            r1 = 31
            int r0 = r0 * r1
            float r2 = r3.f19219b
            int r0 = F9.g.b(r2, r0, r1)
            boolean r3 = r3.f19220c
            int r3 = java.lang.Boolean.hashCode(r3)
            int r3 = r3 + r0
            return r3
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "PreferenceArtwork(url="
            r0.<init>(r1)
            java.lang.String r1 = r2.f19218a
            r0.append(r1)
            java.lang.String r1 = ", aspectRatio="
            r0.append(r1)
            float r1 = r2.f19219b
            r0.append(r1)
            java.lang.String r1 = ", isCircular="
            r0.append(r1)
            boolean r2 = r2.f19220c
            java.lang.String r1 = ")"
            java.lang.String r2 = J3.C1340h.b(r0, r2, r1)
            return r2
    }
}
