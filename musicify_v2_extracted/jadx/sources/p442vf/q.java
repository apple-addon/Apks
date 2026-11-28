package p442vf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class q extends c {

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
        int i10 = this.f77686g;
        if (i10 < 0) {
            throw new IllegalArgumentException("indicatorTrackGapSize must be >= 0.");
        }
        if (this.f77742k < 0) {
            throw new IllegalArgumentException("Stop indicator size must be >= 0.");
        }
        if (this.f77739h == 0) {
            if (this.f77681b > 0 && i10 == 0) {
                throw new IllegalArgumentException("Rounded corners without gap are not supported in contiguous indeterminate animation.");
            }
            if (this.f77682c.length < 3) {
                throw new IllegalArgumentException("Contiguous indeterminate animation must be used with 3 or more indicator colors.");
            }
        }
    }
}
