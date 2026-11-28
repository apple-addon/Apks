package p193j1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f59982a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f59983b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f59984c;

    public b() {
        d.a aVar = d.a.Lsq2;
        this.f59982a = new d(false, aVar);
        this.f59983b = new d(false, aVar);
    }

    public final void a(long j10, long j11) {
        this.f59982a.a(j10, Float.intBitsToFloat((int) (j11 >> 32)));
        this.f59983b.a(j10, Float.intBitsToFloat((int) (j11 & 4294967295L)));
    }
}
