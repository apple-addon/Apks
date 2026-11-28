package p703j1;

/* JADX INFO: renamed from: j1.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C19259b {

    /* JADX INFO: renamed from: a */
    public final C19261d f61552a;

    /* JADX INFO: renamed from: b */
    public final C19261d f61553b;

    /* JADX INFO: renamed from: c */
    public long f61554c;

    public C19259b() {
        C19261d.a aVar = C19261d.a.Lsq2;
        this.f61552a = new C19261d(false, aVar);
        this.f61553b = new C19261d(false, aVar);
    }

    /* JADX INFO: renamed from: a */
    public final void m25612a(long j10, long j11) {
        this.f61552a.m25616a(j10, Float.intBitsToFloat((int) (j11 >> 32)));
        this.f61553b.m25616a(j10, Float.intBitsToFloat((int) (j11 & 4294967295L)));
    }
}
