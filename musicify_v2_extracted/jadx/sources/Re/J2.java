package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class J2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f17441a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ F2 f17442b;

    public J2(F2 f10, long j10) {
        this.f17441a = j10;
        this.f17442b = f10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        F2 f10 = this.f17442b;
        C1995w c1995w = f10.f18141a.f17575Q;
        R0.d(c1995w);
        c1995w.m(this.f17441a);
        f10.f17249e = null;
    }
}
