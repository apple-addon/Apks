package Xe;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f26369a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f26370b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public android.animation.TimeInterpolator f26371c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f26372d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f26373e;

    public i(long r2) {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.f26371c = r0
            r0 = 0
            r1.f26372d = r0
            r0 = 1
            r1.f26373e = r0
            r1.f26369a = r2
            r2 = 150(0x96, double:7.4E-322)
            r1.f26370b = r2
            return
    }

    public final void a(android.animation.Animator r3) {
            r2 = this;
            long r0 = r2.f26369a
            r3.setStartDelay(r0)
            long r0 = r2.f26370b
            r3.setDuration(r0)
            android.animation.TimeInterpolator r0 = r2.b()
            r3.setInterpolator(r0)
            boolean r0 = r3 instanceof android.animation.ValueAnimator
            if (r0 == 0) goto L21
            android.animation.ValueAnimator r3 = (android.animation.ValueAnimator) r3
            int r0 = r2.f26372d
            r3.setRepeatCount(r0)
            int r2 = r2.f26373e
            r3.setRepeatMode(r2)
        L21:
            return
    }

    public final android.animation.TimeInterpolator b() {
            r0 = this;
            android.animation.TimeInterpolator r0 = r0.f26371c
            if (r0 == 0) goto L5
            return r0
        L5:
            o3.b r0 = Xe.b.f26356b
            return r0
    }

    public final boolean equals(java.lang.Object r7) {
            r6 = this;
            if (r6 != r7) goto L4
            r6 = 1
            return r6
        L4:
            boolean r0 = r7 instanceof Xe.i
            r1 = 0
            if (r0 != 0) goto La
            return r1
        La:
            Xe.i r7 = (Xe.i) r7
            long r2 = r7.f26369a
            long r4 = r6.f26369a
            int r0 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r0 == 0) goto L15
            return r1
        L15:
            long r2 = r6.f26370b
            long r4 = r7.f26370b
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 == 0) goto L1e
            return r1
        L1e:
            int r0 = r6.f26372d
            int r2 = r7.f26372d
            if (r0 == r2) goto L25
            return r1
        L25:
            int r0 = r6.f26373e
            int r2 = r7.f26373e
            if (r0 == r2) goto L2c
            return r1
        L2c:
            android.animation.TimeInterpolator r6 = r6.b()
            java.lang.Class r6 = r6.getClass()
            android.animation.TimeInterpolator r7 = r7.b()
            java.lang.Class r7 = r7.getClass()
            boolean r6 = r6.equals(r7)
            return r6
    }

    public final int hashCode() {
            r5 = this;
            long r0 = r5.f26369a
            r2 = 32
            long r3 = r0 >>> r2
            long r0 = r0 ^ r3
            int r0 = (int) r0
            int r0 = r0 * 31
            long r3 = r5.f26370b
            long r1 = r3 >>> r2
            long r1 = r1 ^ r3
            int r1 = (int) r1
            int r0 = r0 + r1
            int r0 = r0 * 31
            android.animation.TimeInterpolator r1 = r5.b()
            java.lang.Class r1 = r1.getClass()
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            int r1 = r1 * 31
            int r0 = r5.f26372d
            int r1 = r1 + r0
            int r1 = r1 * 31
            int r5 = r5.f26373e
            int r1 = r1 + r5
            return r1
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "\n"
            r0.<init>(r1)
            java.lang.Class<Xe.i> r1 = Xe.i.class
            java.lang.String r1 = r1.getName()
            r0.append(r1)
            r1 = 123(0x7b, float:1.72E-43)
            r0.append(r1)
            int r1 = java.lang.System.identityHashCode(r3)
            java.lang.String r1 = java.lang.Integer.toHexString(r1)
            r0.append(r1)
            java.lang.String r1 = " delay: "
            r0.append(r1)
            long r1 = r3.f26369a
            r0.append(r1)
            java.lang.String r1 = " duration: "
            r0.append(r1)
            long r1 = r3.f26370b
            r0.append(r1)
            java.lang.String r1 = " interpolator: "
            r0.append(r1)
            android.animation.TimeInterpolator r1 = r3.b()
            java.lang.Class r1 = r1.getClass()
            r0.append(r1)
            java.lang.String r1 = " repeatCount: "
            r0.append(r1)
            int r1 = r3.f26372d
            r0.append(r1)
            java.lang.String r1 = " repeatMode: "
            r0.append(r1)
            int r3 = r3.f26373e
            java.lang.String r1 = "}\n"
            java.lang.String r3 = G8.m.b(r3, r1, r0)
            return r3
    }
}
