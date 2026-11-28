package p916vf;

/* JADX INFO: renamed from: vf.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23762q extends AbstractC23748c {

    /* JADX INFO: renamed from: h */
    public int f79501h;

    /* JADX INFO: renamed from: i */
    public int f79502i;

    /* JADX INFO: renamed from: j */
    public boolean f79503j;

    /* JADX INFO: renamed from: k */
    public int f79504k;

    @Override // p916vf.AbstractC23748c
    /* JADX INFO: renamed from: a */
    public final void mo30100a() {
        int i10 = this.f79446g;
        if (i10 < 0) {
            throw new IllegalArgumentException("indicatorTrackGapSize must be >= 0.");
        }
        if (this.f79504k < 0) {
            throw new IllegalArgumentException("Stop indicator size must be >= 0.");
        }
        if (this.f79501h == 0) {
            if (this.f79441b > 0 && i10 == 0) {
                throw new IllegalArgumentException("Rounded corners without gap are not supported in contiguous indeterminate animation.");
            }
            if (this.f79442c.length < 3) {
                throw new IllegalArgumentException("Contiguous indeterminate animation must be used with 3 or more indicator colors.");
            }
        }
    }
}
