package p442vf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class q extends p442vf.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f77739h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f77740i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f77741j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f77742k;

    @Override // p442vf.c
    public final void a() {
            r2 = this;
            int r0 = r2.f77686g
            if (r0 < 0) goto L33
            int r1 = r2.f77742k
            if (r1 < 0) goto L2b
            int r1 = r2.f77739h
            if (r1 != 0) goto L2a
            int r1 = r2.f77681b
            if (r1 <= 0) goto L1b
            if (r0 == 0) goto L13
            goto L1b
        L13:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Rounded corners without gap are not supported in contiguous indeterminate animation."
            r2.<init>(r0)
            throw r2
        L1b:
            int[] r2 = r2.f77682c
            int r2 = r2.length
            r0 = 3
            if (r2 < r0) goto L22
            goto L2a
        L22:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Contiguous indeterminate animation must be used with 3 or more indicator colors."
            r2.<init>(r0)
            throw r2
        L2a:
            return
        L2b:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Stop indicator size must be >= 0."
            r2.<init>(r0)
            throw r2
        L33:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "indicatorTrackGapSize must be >= 0."
            r2.<init>(r0)
            throw r2
    }
}
