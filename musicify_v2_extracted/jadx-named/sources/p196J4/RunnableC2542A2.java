package p196J4;

import p297O3.C4322e;
import p297O3.C4324g;
import p297O3.RunnableC4337t;

/* JADX INFO: renamed from: J4.A2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC2542A2 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8081a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f8082b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Runnable f8083c;

    public /* synthetic */ RunnableC2542A2(C2572G2 c2572g2, C2767q2.e eVar, Runnable runnable) {
        this.f8082b = c2572g2;
        this.f8083c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f8081a) {
            case 0:
                ((C2572G2) this.f8082b).getClass();
                this.f8083c.run();
                return;
            default:
                C4322e c4322e = (C4322e) this.f8082b;
                c4322e.f14620c.mo6579d();
                C4324g c4324g = c4322e.f14619b;
                RunnableC4337t runnableC4337t = (RunnableC4337t) this.f8083c;
                synchronized (c4324g.f14641a) {
                    c4324g.m6588b();
                    runnableC4337t.run();
                    break;
                }
                return;
        }
    }

    public /* synthetic */ RunnableC2542A2(C4322e c4322e, RunnableC4337t runnableC4337t) {
        this.f8082b = c4322e;
        this.f8083c = runnableC4337t;
    }
}
