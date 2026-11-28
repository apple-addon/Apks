package Vb;

/* JADX INFO: renamed from: Vb.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2590s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f24052a;

    public C2590s(float r1) {
            r0 = this;
            r0.<init>()
            r0.f24052a = r1
            return
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof Vb.C2590s
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            Vb.s r4 = (Vb.C2590s) r4
            float r3 = r3.f24052a
            float r4 = r4.f24052a
            int r3 = java.lang.Float.compare(r3, r4)
            if (r3 == 0) goto L17
            return r2
        L17:
            return r0
    }

    public final int hashCode() {
            r0 = this;
            float r0 = r0.f24052a
            int r0 = java.lang.Float.hashCode(r0)
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "DeterminateProgress(progress="
            r0.<init>(r1)
            float r2 = r2.f24052a
            r0.append(r2)
            java.lang.String r2 = ")"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
