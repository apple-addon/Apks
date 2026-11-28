package p371Re;

import android.os.SystemClock;
import android.text.TextUtils;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: Re.i2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC5293i2 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ long f18114a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C5155I1 f18115b;

    public RunnableC5293i2(C5155I1 c5155i1, long j10) {
        this.f18114a = j10;
        this.f18115b = c5155i1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C5155I1 c5155i1 = this.f18115b;
        c5155i1.mo7517g();
        c5155i1.m7749n();
        c5155i1.mo7589j().f18231y.m7868b("Resetting analytics data (FE)");
        C5122B3 c5122b3M7520l = c5155i1.m7520l();
        c5122b3M7520l.mo7517g();
        C5152H3 c5152h3 = c5122b3M7520l.f17412f;
        c5152h3.f17515c.m7967a();
        C5122B3 c5122b3 = c5152h3.f17516d;
        if (c5122b3.f18376a.f17823g.m7745r(null, C5153I.f17574b1)) {
            c5122b3.f18376a.f17800H.getClass();
            c5152h3.f17513a = SystemClock.elapsedRealtime();
        } else {
            c5152h3.f17513a = 0L;
        }
        c5152h3.f17514b = c5152h3.f17513a;
        C5198R0 c5198r0 = c5155i1.f18376a;
        c5198r0.m7594o().m7644r();
        boolean zM7588i = c5198r0.m7588i();
        C5381x0 c5381x0M7964d = c5155i1.m7964d();
        c5381x0M7964d.f18436g.m8000b(this.f18114a);
        if (!TextUtils.isEmpty(c5381x0M7964d.m7964d().f18428Y.m7413a())) {
            c5381x0M7964d.f18428Y.m7414b(null);
        }
        c5381x0M7964d.f18422Q.m8000b(0L);
        c5381x0M7964d.f18423T.m8000b(0L);
        Boolean boolM7744q = c5381x0M7964d.f18376a.f17823g.m7744q("firebase_analytics_collection_deactivated");
        if (boolM7744q == null || !boolM7744q.booleanValue()) {
            c5381x0M7964d.m7987o(!zM7588i);
        }
        c5381x0M7964d.f18429Z.m7414b(null);
        c5381x0M7964d.f18430a0.m8000b(0L);
        c5381x0M7964d.f18431b0.m8019b(null);
        C5166K2 c5166k2M7598s = c5198r0.m7598s();
        c5166k2M7598s.mo7517g();
        c5166k2M7598s.m7749n();
        C5307k4 c5307k4M7489B = c5166k2M7598s.m7489B(false);
        c5166k2M7598s.f18376a.m7595p().m7726r();
        c5166k2M7598s.m7494t(new RunnableC5240Z2(c5166k2M7598s, c5307k4M7489B));
        c5155i1.m7520l().f17411e.m7485a();
        c5155i1.f17643U = !zM7588i;
        c5198r0.m7598s().m7493s(new AtomicReference<>());
    }
}
