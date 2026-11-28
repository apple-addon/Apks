package Ve;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class z implements B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f24224a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f24225b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g f24226c;

    public z(Executor executor, g gVar) {
        this.f24224a = executor;
        this.f24226c = gVar;
    }

    @Override // Ve.B
    public final void a(k kVar) {
        if (kVar.o()) {
            synchronized (this.f24225b) {
                try {
                    if (this.f24226c == null) {
                        return;
                    }
                    this.f24224a.execute(new y(this, kVar));
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }
}
