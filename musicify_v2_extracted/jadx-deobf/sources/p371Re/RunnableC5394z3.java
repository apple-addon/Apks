package p371Re;

import java.util.ArrayList;

/* JADX INFO: renamed from: Re.z3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC5394z3 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C5259c4 f18481a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Runnable f18482b;

    public RunnableC5394z3(C5259c4 c5259c4, Runnable runnable) {
        this.f18481a = c5259c4;
        this.f18482b = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C5259c4 c5259c4 = this.f18481a;
        c5259c4.m7696i0();
        c5259c4.mo7590k().mo7517g();
        if (c5259c4.f17977M == null) {
            c5259c4.f17977M = new ArrayList();
        }
        c5259c4.f17977M.add(this.f18482b);
        c5259c4.m7698k0();
    }
}
