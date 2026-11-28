package p371Re;

import com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection;

/* JADX INFO: renamed from: Re.D3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC5132D3 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ long f17450a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C5122B3 f17451b;

    public RunnableC5132D3(C5122B3 c5122b3, long j10) {
        this.f17450a = j10;
        this.f17451b = c5122b3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C5122B3 c5122b3 = this.f17451b;
        c5122b3.mo7517g();
        c5122b3.m7419p();
        C5315m0 c5315m0Mo7589j = c5122b3.mo7589j();
        long j10 = this.f17450a;
        c5315m0Mo7589j.f18220H.m7867a(Long.valueOf(j10), "Activity paused, time");
        C5127C3 c5127c3 = c5122b3.f17413g;
        C5122B3 c5122b4 = (C5122B3) c5127c3.f17430b;
        c5122b4.f18376a.f17800H.getClass();
        RunnableC5142F3 runnableC5142F3 = new RunnableC5142F3(c5127c3, System.currentTimeMillis(), j10);
        c5127c3.f17429a = runnableC5142F3;
        c5122b4.f17409c.postDelayed(runnableC5142F3, AdaptiveTrackSelection.DEFAULT_MIN_TIME_BETWEEN_BUFFER_REEVALUTATION_MS);
        if (c5122b3.f18376a.f17823g.m7747t()) {
            c5122b3.f17412f.f17515c.m7967a();
        }
    }
}
