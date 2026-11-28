package p452Ve;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: Ve.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7211u implements InterfaceC7186B {

    /* JADX INFO: renamed from: a */
    public final Executor f24529a;

    /* JADX INFO: renamed from: b */
    public final Object f24530b = new Object();

    /* JADX INFO: renamed from: c */
    public final InterfaceC7194d f24531c;

    public C7211u(Executor executor, InterfaceC7194d interfaceC7194d) {
        this.f24529a = executor;
        this.f24531c = interfaceC7194d;
    }

    @Override // p452Ve.InterfaceC7186B
    /* JADX INFO: renamed from: a */
    public final void mo9658a(AbstractC7201k abstractC7201k) {
        if (abstractC7201k.mo9673m()) {
            synchronized (this.f24530b) {
                try {
                    if (this.f24531c == null) {
                        return;
                    }
                    this.f24529a.execute(new RunnableC7210t(this));
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }
}
