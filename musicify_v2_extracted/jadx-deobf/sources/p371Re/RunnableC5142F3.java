package p371Re;

/* JADX INFO: renamed from: Re.F3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC5142F3 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final long f17476a;

    /* JADX INFO: renamed from: b */
    public final long f17477b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C5127C3 f17478c;

    public RunnableC5142F3(C5127C3 c5127c3, long j10, long j11) {
        this.f17478c = c5127c3;
        this.f17476a = j10;
        this.f17477b = j11;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C5184O0 c5184o0Mo7590k = ((C5122B3) this.f17478c.f17430b).mo7590k();
        RunnableC5137E3 runnableC5137E3 = new RunnableC5137E3();
        runnableC5137E3.f17459a = this;
        c5184o0Mo7590k.m7526r(runnableC5137E3);
    }
}
