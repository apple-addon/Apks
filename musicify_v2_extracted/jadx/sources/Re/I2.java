package Re;

import J3.C1344j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class I2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ D2 f17435a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f17436b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ F2 f17437c;

    public I2(F2 f10, D2 d10, long j10) {
        this.f17435a = d10;
        this.f17436b = j10;
        this.f17437c = f10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        F2 f10 = this.f17437c;
        f10.r(this.f17435a, false, this.f17436b);
        f10.f17249e = null;
        K2 k2D = C1344j.d(f10.f18141a);
        k2D.t(new RunnableC1910e3(k2D, null));
    }
}
