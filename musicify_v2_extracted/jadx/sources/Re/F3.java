package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class F3 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f17256a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f17257b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C3 f17258c;

    public F3(C3 c10, long j10, long j11) {
        this.f17258c = c10;
        this.f17256a = j10;
        this.f17257b = j11;
    }

    @Override // java.lang.Runnable
    public final void run() {
        O0 o0K = ((B3) this.f17258c.f17211b).k();
        E3 e10 = new E3();
        e10.f17240a = this;
        o0K.r(e10);
    }
}
