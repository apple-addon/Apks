package p375s4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a extends Z3.C2801i implements p375s4.f {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f75182i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f75183j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f75184k;
    public final boolean l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final long f75185m;

    public a(long r1, long r3, int r5, int r6, boolean r7, boolean r8) {
            r0 = this;
            r0.<init>(r1, r3, r5, r6, r7, r8)
            r0.f75182i = r3
            r0.f75183j = r5
            r0.f75184k = r6
            r0.l = r7
            r3 = -1
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 == 0) goto L12
            goto L13
        L12:
            r1 = r3
        L13:
            r0.f75185m = r1
            return
    }

    @Override // p375s4.f
    public final int b() {
            r0 = this;
            int r0 = r0.f75183j
            return r0
    }

    @Override // p375s4.f
    public final long getDataEndPosition() {
            r2 = this;
            long r0 = r2.f75185m
            return r0
    }

    @Override // p375s4.f
    public final long getTimeUs(long r3) {
            r2 = this;
            long r0 = r2.f28082b
            long r3 = r3 - r0
            r0 = 0
            long r3 = java.lang.Math.max(r0, r3)
            r0 = 8000000(0x7a1200, double:3.952525E-317)
            long r3 = r3 * r0
            int r2 = r2.f28085e
            long r0 = (long) r2
            long r3 = r3 / r0
            return r3
    }
}
