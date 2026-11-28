package p371Re;

import p195J3.C2505j;

/* JADX INFO: renamed from: Re.I2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC5156I2 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C5131D2 f17659a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ long f17660b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C5141F2 f17661c;

    public RunnableC5156I2(C5141F2 c5141f2, C5131D2 c5131d2, long j10) {
        this.f17659a = c5131d2;
        this.f17660b = j10;
        this.f17661c = c5141f2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C5141F2 c5141f2 = this.f17661c;
        c5141f2.m7430r(this.f17659a, false, this.f17660b);
        c5141f2.f17468e = null;
        C5166K2 c5166k2M3998d = C2505j.m3998d(c5141f2.f18376a);
        c5166k2M3998d.m7494t(new RunnableC5270e3(c5166k2M3998d, null));
    }
}
