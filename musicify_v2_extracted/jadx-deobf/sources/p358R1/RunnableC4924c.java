package p358R1;

import android.content.Context;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p216K3.RunnableC3177b;

/* JADX INFO: renamed from: R1.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC4924c implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f16568a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f16569b;

    public /* synthetic */ RunnableC4924c(Object obj, int i10) {
        this.f16568a = i10;
        this.f16569b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f16568a) {
            case 0:
                ((C4923b.q) this.f16569b).invoke();
                break;
            default:
                new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new RunnableC3177b((Context) this.f16569b, 1));
                break;
        }
    }
}
