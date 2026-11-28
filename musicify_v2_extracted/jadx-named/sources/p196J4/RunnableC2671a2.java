package p196J4;

import p533Zf.InterfaceFutureC8297q;

/* JADX INFO: renamed from: J4.a2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC2671a2 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2677b2 f8476a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceFutureC8297q f8477b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C2767q2.e f8478c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f8479d;

    public /* synthetic */ RunnableC2671a2(C2677b2 c2677b2, InterfaceFutureC8297q interfaceFutureC8297q, C2767q2.e eVar, int i10) {
        this.f8476a = c2677b2;
        this.f8477b = interfaceFutureC8297q;
        this.f8478c = eVar;
        this.f8479d = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C2677b2 c2677b2 = this.f8476a;
        c2677b2.getClass();
        C2788u<?> c2788u = (C2788u) C2677b2.m4313J(this.f8477b);
        if (c2788u != null) {
            c2677b2.m4315E(this.f8478c, c2788u);
            C2677b2.m4314K(this.f8479d, c2788u);
        }
    }
}
