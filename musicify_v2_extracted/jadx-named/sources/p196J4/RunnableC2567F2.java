package p196J4;

import p835qg.ScheduledFutureC22821j;

/* JADX INFO: renamed from: J4.F2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC2567F2 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8147a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f8148b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f8149c;

    public /* synthetic */ RunnableC2567F2(Object obj, int i10, Object obj2) {
        this.f8147a = i10;
        this.f8148b = obj;
        this.f8149c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f8147a) {
            case 0:
                ((C2572G2) this.f8148b).f8174g.m4407N3((C2767q2.e) this.f8149c, Integer.MIN_VALUE);
                break;
            default:
                try {
                    ((Runnable) this.f8148b).run();
                } catch (Exception e10) {
                    ScheduledFutureC22821j.this.mo8598v(e10);
                }
                break;
        }
    }
}
