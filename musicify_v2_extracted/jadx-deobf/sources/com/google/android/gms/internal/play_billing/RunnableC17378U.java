package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.U */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC17378U<V> implements Runnable {

    /* JADX INFO: renamed from: a */
    public final AbstractC17394Y<V> f55482a;

    /* JADX INFO: renamed from: b */
    public final InterfaceFutureC17478p0<? extends V> f55483b;

    public RunnableC17378U(AbstractC17394Y abstractC17394Y, InterfaceFutureC17478p0 interfaceFutureC17478p0) {
        this.f55482a = abstractC17394Y;
        this.f55483b = interfaceFutureC17478p0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f55482a.f55542a != this) {
            return;
        }
        InterfaceFutureC17478p0<? extends V> interfaceFutureC17478p0 = this.f55483b;
        if (AbstractC17423e0.f55541g.mo22015f(this.f55482a, this, AbstractC17394Y.m22000g(interfaceFutureC17478p0))) {
            AbstractC17394Y.m22002j(this.f55482a);
        }
    }
}
