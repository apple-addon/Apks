package Ve;

import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class E implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Oe.a f24178a;

    public E() {
        Oe.a aVar = new Oe.a(Looper.getMainLooper());
        Looper.getMainLooper();
        this.f24178a = aVar;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f24178a.post(runnable);
    }
}
