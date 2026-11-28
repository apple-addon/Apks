package p381S3;

/* JADX INFO: renamed from: S3.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5727a implements InterfaceC5731e {

    /* JADX INFO: renamed from: b */
    public final long f19347b;

    /* JADX INFO: renamed from: c */
    public long f19348c = -1;

    public AbstractC5727a(long j10) {
        this.f19347b = j10;
    }

    @Override // p381S3.InterfaceC5731e
    public final boolean next() {
        long j10 = this.f19348c + 1;
        this.f19348c = j10;
        return !(j10 > this.f19347b);
    }
}
