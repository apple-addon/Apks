package p216K3;

import android.os.Handler;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: K3.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ExecutorC3153A implements Executor {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Handler f10251a;

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f10251a.post(runnable);
    }
}
