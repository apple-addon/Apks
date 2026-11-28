package p196J4;

import p237L3.C3454m;

/* JADX INFO: renamed from: J4.p4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC2763p4 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f9035a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f9036b;

    public /* synthetic */ RunnableC2763p4(Object obj, int i10) {
        this.f9035a = i10;
        this.f9036b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        switch (this.f9035a) {
            case 0:
                ((C2769q4) this.f9036b).m4608c();
                break;
            default:
                C3454m c3454m = (C3454m) this.f9036b;
                for (C3454m.b bVar : c3454m.f11625Y) {
                    bVar.m7231B(c3454m.f11662x0);
                }
                c3454m.f11638f0 = true;
                c3454m.m5377u();
                break;
        }
    }
}
