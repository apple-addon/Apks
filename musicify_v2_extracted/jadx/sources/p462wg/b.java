package p462wg;

import I3.C1304z;
import Ve.k;
import Ve.n;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ExecutorService f82331a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f82332b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public k<?> f82333c = n.e(null);

    public b(ExecutorService executorService) {
        this.f82331a = executorService;
    }

    public final k<Void> a(Runnable runnable) {
        k kVarI;
        synchronized (this.f82332b) {
            kVarI = this.f82333c.i(this.f82331a, new C1304z(runnable));
            this.f82333c = kVarI;
        }
        return kVarI;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f82331a.execute(runnable);
    }
}
