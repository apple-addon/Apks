package U3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class c implements U3.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p509z3.N f21909a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f21910b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int[] f21911c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p509z3.r[] f21912d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long[] f21913e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f21914f;

    public c(p509z3.N r6, int[] r7) {
            r5 = this;
            r5.<init>()
            int r0 = r7.length
            r1 = 0
            if (r0 <= 0) goto L9
            r0 = 1
            goto La
        L9:
            r0 = r1
        La:
            F3.m.y(r0)
            r6.getClass()
            r5.f21909a = r6
            int r0 = r7.length
            r5.f21910b = r0
            z3.r[] r0 = new p509z3.r[r0]
            r5.f21912d = r0
            r0 = r1
        L1a:
            int r2 = r7.length
            if (r0 >= r2) goto L2a
            z3.r[] r2 = r5.f21912d
            r3 = r7[r0]
            z3.r[] r4 = r6.f86553d
            r3 = r4[r3]
            r2[r0] = r3
            int r0 = r0 + 1
            goto L1a
        L2a:
            z3.r[] r7 = r5.f21912d
            U3.b r0 = new U3.b
            r0.<init>()
            java.util.Arrays.sort(r7, r0)
            int r7 = r5.f21910b
            int[] r7 = new int[r7]
            r5.f21911c = r7
        L3a:
            int r7 = r5.f21910b
            if (r1 >= r7) goto L4d
            int[] r7 = r5.f21911c
            z3.r[] r0 = r5.f21912d
            r0 = r0[r1]
            int r0 = r6.b(r0)
            r7[r1] = r0
            int r1 = r1 + 1
            goto L3a
        L4d:
            long[] r6 = new long[r7]
            r5.f21913e = r6
            return
    }

    @Override // U3.q
    public final boolean a(int r1, long r2) {
            r0 = this;
            long[] r0 = r0.f21913e
            r0 = r0[r1]
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 <= 0) goto La
            r0 = 1
            return r0
        La:
            r0 = 0
            return r0
    }

    @Override // U3.q
    public final boolean c(int r8, long r9) {
            r7 = this;
            long r0 = android.os.SystemClock.elapsedRealtime()
            boolean r2 = r7.a(r8, r0)
            r3 = 0
            r4 = r3
        La:
            int r5 = r7.f21910b
            r6 = 1
            if (r4 >= r5) goto L1f
            if (r2 != 0) goto L1f
            if (r4 == r8) goto L1b
            boolean r2 = r7.a(r4, r0)
            if (r2 != 0) goto L1b
            r2 = r6
            goto L1c
        L1b:
            r2 = r3
        L1c:
            int r4 = r4 + 1
            goto La
        L1f:
            if (r2 != 0) goto L22
            return r3
        L22:
            long[] r7 = r7.f21913e
            r2 = r7[r8]
            long r9 = C3.d0.a(r0, r9)
            long r9 = java.lang.Math.max(r2, r9)
            r7[r8] = r9
            return r6
    }

    @Override // U3.q
    public void disable() {
            r0 = this;
            return
    }

    @Override // U3.q
    public final void e(boolean r1) {
            r0 = this;
            return
    }

    @Override // U3.q
    public void enable() {
            r0 = this;
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            r1 = 0
            if (r5 == 0) goto L29
            java.lang.Class r2 = r4.getClass()
            java.lang.Class r3 = r5.getClass()
            if (r2 == r3) goto L12
            goto L29
        L12:
            U3.c r5 = (U3.c) r5
            z3.N r2 = r4.f21909a
            z3.N r3 = r5.f21909a
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L29
            int[] r4 = r4.f21911c
            int[] r5 = r5.f21911c
            boolean r4 = java.util.Arrays.equals(r4, r5)
            if (r4 == 0) goto L29
            return r0
        L29:
            return r1
    }

    @Override // U3.q
    public int evaluateQueueSize(long r1, java.util.List<? extends S3.d> r3) {
            r0 = this;
            int r0 = r3.size()
            return r0
    }

    @Override // U3.u
    public final p509z3.r getFormat(int r1) {
            r0 = this;
            z3.r[] r0 = r0.f21912d
            r0 = r0[r1]
            return r0
    }

    @Override // U3.u
    public final int getIndexInTrackGroup(int r1) {
            r0 = this;
            int[] r0 = r0.f21911c
            r0 = r0[r1]
            return r0
    }

    @Override // U3.q
    public final p509z3.r getSelectedFormat() {
            r1 = this;
            z3.r[] r0 = r1.f21912d
            int r1 = r1.getSelectedIndex()
            r1 = r0[r1]
            return r1
    }

    @Override // U3.q
    public final int getSelectedIndexInTrackGroup() {
            r1 = this;
            int[] r0 = r1.f21911c
            int r1 = r1.getSelectedIndex()
            r1 = r0[r1]
            return r1
    }

    @Override // U3.u
    public final p509z3.N getTrackGroup() {
            r0 = this;
            z3.N r0 = r0.f21909a
            return r0
    }

    public final int hashCode() {
            r2 = this;
            int r0 = r2.f21914f
            if (r0 != 0) goto L15
            z3.N r0 = r2.f21909a
            int r0 = java.lang.System.identityHashCode(r0)
            int r0 = r0 * 31
            int[] r1 = r2.f21911c
            int r1 = java.util.Arrays.hashCode(r1)
            int r1 = r1 + r0
            r2.f21914f = r1
        L15:
            int r2 = r2.f21914f
            return r2
    }

    @Override // U3.u
    public final int indexOf(int r3) {
            r2 = this;
            r0 = 0
        L1:
            int r1 = r2.f21910b
            if (r0 >= r1) goto Lf
            int[] r1 = r2.f21911c
            r1 = r1[r0]
            if (r1 != r3) goto Lc
            return r0
        Lc:
            int r0 = r0 + 1
            goto L1
        Lf:
            r2 = -1
            return r2
    }

    @Override // U3.u
    public final int length() {
            r0 = this;
            int[] r0 = r0.f21911c
            int r0 = r0.length
            return r0
    }

    @Override // U3.q
    public void onPlaybackSpeed(float r1) {
            r0 = this;
            return
    }
}
