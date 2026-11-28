package Ve;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class x implements B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f24218a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f24219b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InterfaceC2603f f24220c;

    public x(Executor executor, InterfaceC2603f interfaceC2603f) {
        this.f24218a = executor;
        this.f24220c = interfaceC2603f;
    }

    @Override // Ve.B
    public final void a(k kVar) {
        if (kVar.o() || kVar.m()) {
            return;
        }
        synchronized (this.f24219b) {
            try {
                if (this.f24220c == null) {
                    return;
                }
                this.f24218a.execute(new w(this, kVar));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
