package F3;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements Tf.r {
    @Override // Tf.r
    public final Object get() {
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        if (executorServiceNewSingleThreadExecutor instanceof Zf.r) {
            return (Zf.r) executorServiceNewSingleThreadExecutor;
        }
        return executorServiceNewSingleThreadExecutor instanceof ScheduledExecutorService ? new Zf.u((ScheduledExecutorService) executorServiceNewSingleThreadExecutor) : new Zf.t(executorServiceNewSingleThreadExecutor);
    }
}
