package p371Re;

/* JADX INFO: renamed from: Re.A3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC5117A3 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ long f17396a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C5122B3 f17397b;

    public RunnableC5117A3(C5122B3 c5122b3, long j10) {
        this.f17396a = j10;
        this.f17397b = c5122b3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C5122B3 c5122b3 = this.f17397b;
        c5122b3.mo7517g();
        c5122b3.m7419p();
        C5315m0 c5315m0Mo7589j = c5122b3.mo7589j();
        long j10 = this.f17396a;
        c5315m0Mo7589j.f18220H.m7867a(Long.valueOf(j10), "Activity resumed, time");
        C5198R0 c5198r0 = c5122b3.f18376a;
        boolean zM7745r = c5198r0.f17823g.m7745r(null, C5153I.f17571a1);
        C5296j c5296j = c5198r0.f17823g;
        C5152H3 c5152h3 = c5122b3.f17412f;
        if (zM7745r) {
            if (c5296j.m7747t() || c5122b3.f17410d) {
                c5152h3.f17516d.mo7517g();
                c5152h3.f17515c.m7967a();
                c5152h3.f17513a = j10;
                c5152h3.f17514b = j10;
            }
        } else if (c5296j.m7747t() || c5122b3.m7964d().f18425V.m7979b()) {
            c5152h3.f17516d.mo7517g();
            c5152h3.f17515c.m7967a();
            c5152h3.f17513a = j10;
            c5152h3.f17514b = j10;
        }
        C5127C3 c5127c3 = c5122b3.f17413g;
        C5122B3 c5122b4 = (C5122B3) c5127c3.f17430b;
        c5122b4.mo7517g();
        RunnableC5142F3 runnableC5142F3 = (RunnableC5142F3) c5127c3.f17429a;
        if (runnableC5142F3 != null) {
            c5122b4.f17409c.removeCallbacks(runnableC5142F3);
        }
        c5122b4.m7964d().f18425V.m7978a(false);
        c5122b4.mo7517g();
        c5122b4.f17410d = false;
        if (c5122b4.f18376a.f17823g.m7745r(null, C5153I.f17566Y0) && c5122b4.m7518h().f17638H) {
            c5122b4.mo7589j().f18220H.m7868b("Retrying trigger URI registration in foreground");
            c5122b4.m7518h().m7466H();
        }
        C5162J3 c5162j3 = c5122b3.f17411e;
        c5162j3.f17667a.mo7517g();
        C5122B3 c5122b5 = c5162j3.f17667a;
        if (c5122b5.f18376a.m7588i()) {
            c5122b5.f18376a.f17800H.getClass();
            c5162j3.m7486b(System.currentTimeMillis());
        }
    }
}
