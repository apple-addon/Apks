package S3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class a implements S3.e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f19102b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f19103c;

    public a(long r1) {
            r0 = this;
            r0.<init>()
            r0.f19102b = r1
            r1 = -1
            r0.f19103c = r1
            return
    }

    @Override // S3.e
    public final boolean next() {
            r4 = this;
            long r0 = r4.f19103c
            r2 = 1
            long r0 = r0 + r2
            r4.f19103c = r0
            long r2 = r4.f19102b
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r0 = 1
            if (r4 <= 0) goto L10
            r4 = r0
            goto L11
        L10:
            r4 = 0
        L11:
            r4 = r4 ^ r0
            return r4
    }
}
