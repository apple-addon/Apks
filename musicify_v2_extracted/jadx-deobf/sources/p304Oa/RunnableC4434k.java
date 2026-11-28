package p304Oa;

import android.os.Process;
import androidx.fragment.app.ActivityC9033t;
import java.io.IOException;

/* JADX INFO: renamed from: Oa.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class RunnableC4434k implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f15097a;

    /* JADX INFO: renamed from: b */
    public final Object f15098b;

    public /* synthetic */ RunnableC4434k(Object obj, int i10) {
        this.f15097a = i10;
        this.f15098b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() throws IOException {
        switch (this.f15097a) {
            case 0:
                C4438o.m6750a((ActivityC9033t) this.f15098b);
                break;
            default:
                Process.setThreadPriority(0);
                ((Runnable) this.f15098b).run();
                break;
        }
    }
}
