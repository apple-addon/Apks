package K3;

import android.os.Handler;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class A implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Handler f10138a;

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f10138a.post(runnable);
    }
}
