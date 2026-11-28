package p371Re;

import android.content.Context;
import p195J3.C2505j;

/* JADX INFO: renamed from: Re.E3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class RunnableC5137E3 implements Runnable {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ RunnableC5142F3 f17459a;

    @Override // java.lang.Runnable
    public final void run() {
        RunnableC5142F3 runnableC5142F3 = this.f17459a;
        C5127C3 c5127c3 = runnableC5142F3.f17478c;
        ((C5122B3) c5127c3.f17430b).mo7517g();
        C5122B3 c5122b3 = (C5122B3) c5127c3.f17430b;
        c5122b3.mo7589j().f18231y.m7868b("Application going to the background");
        c5122b3.m7964d().f18425V.m7978a(true);
        c5122b3.mo7517g();
        c5122b3.f17410d = true;
        C5198R0 c5198r0 = c5122b3.f18376a;
        if (!c5198r0.f17823g.m7747t()) {
            long j10 = runnableC5142F3.f17477b;
            C5152H3 c5152h3 = c5122b3.f17412f;
            c5152h3.m7456a(j10, false, false);
            c5152h3.f17515c.m7967a();
        }
        c5122b3.mo7589j().f18230x.m7867a(Long.valueOf(runnableC5142F3.f17476a), "Application backgrounded at: timestamp_millis");
        C5155I1 c5155i1M7518h = c5122b3.m7518h();
        c5155i1M7518h.mo7517g();
        c5155i1M7518h.m7749n();
        C5198R0 c5198r1 = c5155i1M7518h.f18376a;
        C5166K2 c5166k2M3998d = C2505j.m3998d(c5198r1);
        if (!c5166k2M3998d.m7499y() || c5166k2M3998d.m7965e().m7920n0() >= 242600) {
            C5166K2 c5166k2M3998d2 = C2505j.m3998d(c5198r1);
            c5166k2M3998d2.m7494t(new RunnableC5252b3(c5166k2M3998d2, c5166k2M3998d2.m7489B(true)));
        }
        C5202S<Boolean> c5202s = C5153I.f17552R0;
        C5296j c5296j = c5198r0.f17823g;
        if (c5296j.m7745r(null, c5202s)) {
            C5331o4 c5331o4M7965e = c5122b3.m7965e();
            Context context = c5198r0.f17811a;
            long jM7741n = c5331o4M7965e.m7916k0(context.getPackageName(), c5296j.f18129c) ? 1000L : c5296j.m7741n(context.getPackageName(), C5153I.f17525E);
            c5122b3.mo7589j().f18220H.m7867a(Long.valueOf(jM7741n), "[sgtm] Scheduling batch upload with minimum latency in millis");
            c5198r0.m7597r().m8022p(jM7741n);
        }
    }
}
