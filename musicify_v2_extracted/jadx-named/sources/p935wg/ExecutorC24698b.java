package p935wg;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import p174I3.C2256z;
import p452Ve.AbstractC7201k;
import p452Ve.C7204n;

/* JADX INFO: renamed from: wg.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class ExecutorC24698b implements Executor {

    /* JADX INFO: renamed from: a */
    public final ExecutorService f84175a;

    /* JADX INFO: renamed from: b */
    public final Object f84176b = new Object();

    /* JADX INFO: renamed from: c */
    public AbstractC7201k<?> f84177c = C7204n.m9693e(null);

    public ExecutorC24698b(ExecutorService executorService) {
        this.f84175a = executorService;
    }

    /* JADX INFO: renamed from: a */
    public final AbstractC7201k<Void> m30703a(Runnable runnable) {
        AbstractC7201k abstractC7201kMo9669i;
        synchronized (this.f84176b) {
            abstractC7201kMo9669i = this.f84177c.mo9669i(this.f84175a, new C2256z(runnable));
            this.f84177c = abstractC7201kMo9669i;
        }
        return abstractC7201kMo9669i;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f84175a.execute(runnable);
    }
}
