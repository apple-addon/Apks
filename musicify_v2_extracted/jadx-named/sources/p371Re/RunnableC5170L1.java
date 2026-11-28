package p371Re;

import android.os.Bundle;
import java.util.concurrent.atomic.AtomicReference;
import p195J3.C2505j;

/* JADX INFO: renamed from: Re.L1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class RunnableC5170L1 implements Runnable {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ C5155I1 f17696a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ AtomicReference f17697b;

    @Override // java.lang.Runnable
    public final void run() {
        C5155I1 c5155i1 = this.f17696a;
        Bundle bundleM8018a = c5155i1.m7964d().f18420L.m8018a();
        C5166K2 c5166k2M3998d = C2505j.m3998d(c5155i1.f18376a);
        C5307k4 c5307k4M7489B = c5166k2M3998d.m7489B(false);
        boolean zM7745r = c5166k2M3998d.f18376a.f17823g.m7745r(null, C5153I.f17595i1);
        AtomicReference atomicReference = this.f17697b;
        if (!zM7745r) {
            c5166k2M3998d.m7494t(new RunnableC5210T2(c5166k2M3998d, atomicReference, c5307k4M7489B, bundleM8018a));
            return;
        }
        RunnableC5186O2 runnableC5186O2 = new RunnableC5186O2();
        runnableC5186O2.f17726a = c5166k2M3998d;
        runnableC5186O2.f17727b = atomicReference;
        runnableC5186O2.f17728c = c5307k4M7489B;
        runnableC5186O2.f17729d = bundleM8018a;
        c5166k2M3998d.m7494t(runnableC5186O2);
    }
}
