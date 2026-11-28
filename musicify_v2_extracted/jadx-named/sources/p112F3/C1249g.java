package p112F3;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import p413Tf.InterfaceC6476r;
import p533Zf.C8300t;
import p533Zf.InterfaceExecutorServiceC8298r;
import p533Zf.ScheduledExecutorServiceC8301u;

/* JADX INFO: renamed from: F3.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1249g implements InterfaceC6476r {
    @Override // p413Tf.InterfaceC6476r
    public final Object get() {
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        if (executorServiceNewSingleThreadExecutor instanceof InterfaceExecutorServiceC8298r) {
            return (InterfaceExecutorServiceC8298r) executorServiceNewSingleThreadExecutor;
        }
        return executorServiceNewSingleThreadExecutor instanceof ScheduledExecutorService ? new ScheduledExecutorServiceC8301u((ScheduledExecutorService) executorServiceNewSingleThreadExecutor) : new C8300t(executorServiceNewSingleThreadExecutor);
    }
}
