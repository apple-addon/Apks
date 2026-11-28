package V5;

import Ei.N;
import Nj.C;
import android.os.Handler;
import android.os.Looper;
import androidx.work.impl.utils.m;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m f23499a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C f23500b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Handler f23501c = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f23502d = new a();

    /* JADX INFO: compiled from: MusicApp */
    public class a implements Executor {
        public a() {
        }

        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            c.this.f23501c.post(runnable);
        }
    }

    public c(ExecutorService executorService) {
        m mVar = new m(executorService);
        this.f23499a = mVar;
        this.f23500b = N.d(mVar);
    }

    @Override // V5.b
    public final C a() {
        return this.f23500b;
    }

    @Override // V5.b
    public final m b() {
        return this.f23499a;
    }
}
