package p443V5;

import android.os.Handler;
import android.os.Looper;
import androidx.work.impl.utils.C9569m;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import p106Ei.C1118N;
import p292Nj.AbstractC4044C;

/* JADX INFO: renamed from: V5.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7046c implements InterfaceC7045b {

    /* JADX INFO: renamed from: a */
    public final C9569m f23803a;

    /* JADX INFO: renamed from: b */
    public final AbstractC4044C f23804b;

    /* JADX INFO: renamed from: c */
    public final Handler f23805c = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: d */
    public final a f23806d = new a();

    /* JADX INFO: renamed from: V5.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements Executor {
        public a() {
        }

        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            C7046c.this.f23805c.post(runnable);
        }
    }

    public C7046c(ExecutorService executorService) {
        C9569m c9569m = new C9569m(executorService);
        this.f23803a = c9569m;
        this.f23804b = C1118N.m1831d(c9569m);
    }

    @Override // p443V5.InterfaceC7045b
    /* JADX INFO: renamed from: a */
    public final AbstractC4044C mo9552a() {
        return this.f23804b;
    }

    @Override // p443V5.InterfaceC7045b
    /* JADX INFO: renamed from: b */
    public final C9569m mo9553b() {
        return this.f23803a;
    }
}
