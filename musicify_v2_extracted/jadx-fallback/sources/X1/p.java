package X1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f25485a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f25486b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f25487c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[] f25488d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float[] f25489e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f25490f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int[] f25491g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public java.lang.String[] f25492h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f25493i;

    public final void a(float r4, int r5) {
            r3 = this;
            int r0 = r3.f25490f
            int[] r1 = r3.f25488d
            int r2 = r1.length
            if (r0 < r2) goto L1b
            int r0 = r1.length
            int r0 = r0 * 2
            int[] r0 = java.util.Arrays.copyOf(r1, r0)
            r3.f25488d = r0
            float[] r0 = r3.f25489e
            int r1 = r0.length
            int r1 = r1 * 2
            float[] r0 = java.util.Arrays.copyOf(r0, r1)
            r3.f25489e = r0
        L1b:
            int[] r0 = r3.f25488d
            int r1 = r3.f25490f
            r0[r1] = r5
            float[] r5 = r3.f25489e
            int r0 = r1 + 1
            r3.f25490f = r0
            r5[r1] = r4
            return
    }

    public final void b(int r4, int r5) {
            r3 = this;
            int r0 = r3.f25487c
            int[] r1 = r3.f25485a
            int r2 = r1.length
            if (r0 < r2) goto L1b
            int r0 = r1.length
            int r0 = r0 * 2
            int[] r0 = java.util.Arrays.copyOf(r1, r0)
            r3.f25485a = r0
            int[] r0 = r3.f25486b
            int r1 = r0.length
            int r1 = r1 * 2
            int[] r0 = java.util.Arrays.copyOf(r0, r1)
            r3.f25486b = r0
        L1b:
            int[] r0 = r3.f25485a
            int r1 = r3.f25487c
            r0[r1] = r4
            int[] r4 = r3.f25486b
            int r0 = r1 + 1
            r3.f25487c = r0
            r4[r1] = r5
            return
    }

    public final void c(int r4, java.lang.String r5) {
            r3 = this;
            int r0 = r3.f25493i
            int[] r1 = r3.f25491g
            int r2 = r1.length
            if (r0 < r2) goto L1d
            int r0 = r1.length
            int r0 = r0 * 2
            int[] r0 = java.util.Arrays.copyOf(r1, r0)
            r3.f25491g = r0
            java.lang.String[] r0 = r3.f25492h
            int r1 = r0.length
            int r1 = r1 * 2
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r0, r1)
            java.lang.String[] r0 = (java.lang.String[]) r0
            r3.f25492h = r0
        L1d:
            int[] r0 = r3.f25491g
            int r1 = r3.f25493i
            r0[r1] = r4
            java.lang.String[] r4 = r3.f25492h
            int r0 = r1 + 1
            r3.f25493i = r0
            r4[r1] = r5
            return
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "TypedBundle{mCountInt="
            r0.<init>(r1)
            int r1 = r2.f25487c
            r0.append(r1)
            java.lang.String r1 = ", mCountFloat="
            r0.append(r1)
            int r1 = r2.f25490f
            r0.append(r1)
            java.lang.String r1 = ", mCountString="
            r0.append(r1)
            int r2 = r2.f25493i
            java.lang.String r1 = ", mCountBoolean=0}"
            java.lang.String r2 = G8.m.b(r2, r1, r0)
            return r2
    }
}
