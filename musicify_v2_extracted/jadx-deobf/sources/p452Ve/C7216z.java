package p452Ve;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: Ve.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7216z implements InterfaceC7186B {

    /* JADX INFO: renamed from: a */
    public final Executor f24543a;

    /* JADX INFO: renamed from: b */
    public final Object f24544b = new Object();

    /* JADX INFO: renamed from: c */
    public final InterfaceC7197g f24545c;

    public C7216z(Executor executor, InterfaceC7197g interfaceC7197g) {
        this.f24543a = executor;
        this.f24545c = interfaceC7197g;
    }

    @Override // p452Ve.InterfaceC7186B
    /* JADX INFO: renamed from: a */
    public final void mo9658a(AbstractC7201k abstractC7201k) {
        if (abstractC7201k.mo9675o()) {
            synchronized (this.f24544b) {
                try {
                    if (this.f24545c == null) {
                        return;
                    }
                    this.f24543a.execute(new RunnableC7215y(this, abstractC7201k));
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }
}
