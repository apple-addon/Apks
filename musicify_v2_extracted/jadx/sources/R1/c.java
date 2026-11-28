package R1;

import K3.RunnableC1599b;
import android.content.Context;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16367a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f16368b;

    public /* synthetic */ c(Object obj, int i10) {
        this.f16367a = i10;
        this.f16368b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f16367a) {
            case 0:
                ((b.q) this.f16368b).invoke();
                break;
            default:
                new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new RunnableC1599b((Context) this.f16368b, 1));
                break;
        }
    }
}
