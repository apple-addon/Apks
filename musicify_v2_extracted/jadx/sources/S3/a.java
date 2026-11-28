package S3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class a implements e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f19102b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f19103c = -1;

    public a(long j10) {
        this.f19102b = j10;
    }

    @Override // S3.e
    public final boolean next() {
        long j10 = this.f19103c + 1;
        this.f19103c = j10;
        return !(j10 > this.f19102b);
    }
}
