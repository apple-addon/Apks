package Ve;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class u implements B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f24210a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f24211b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InterfaceC2601d f24212c;

    public u(Executor executor, InterfaceC2601d interfaceC2601d) {
        this.f24210a = executor;
        this.f24212c = interfaceC2601d;
    }

    @Override // Ve.B
    public final void a(k kVar) {
        if (kVar.m()) {
            synchronized (this.f24211b) {
                try {
                    if (this.f24212c == null) {
                        return;
                    }
                    this.f24210a.execute(new t(this));
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }
}
