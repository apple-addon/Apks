package p452Ve;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: Ve.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7214x implements InterfaceC7186B {

    /* JADX INFO: renamed from: a */
    public final Executor f24537a;

    /* JADX INFO: renamed from: b */
    public final Object f24538b = new Object();

    /* JADX INFO: renamed from: c */
    public final InterfaceC7196f f24539c;

    public C7214x(Executor executor, InterfaceC7196f interfaceC7196f) {
        this.f24537a = executor;
        this.f24539c = interfaceC7196f;
    }

    @Override // p452Ve.InterfaceC7186B
    /* JADX INFO: renamed from: a */
    public final void mo9658a(AbstractC7201k abstractC7201k) {
        if (abstractC7201k.mo9675o() || abstractC7201k.mo9673m()) {
            return;
        }
        synchronized (this.f24538b) {
            try {
                if (this.f24539c == null) {
                    return;
                }
                this.f24537a.execute(new RunnableC7213w(this, abstractC7201k));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
