package p304Oa;

import androidx.fragment.app.ActivityC9033t;
import java.io.IOException;

/* JADX INFO: renamed from: Oa.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class RunnableC4437n implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ActivityC9033t f15100a;

    public RunnableC4437n(ActivityC9033t activityC9033t) {
        this.f15100a = activityC9033t;
    }

    @Override // java.lang.Runnable
    public final void run() throws IOException {
        ActivityC9033t activityC9033t = this.f15100a;
        C4438o.m6753d(activityC9033t);
        C4438o.m6750a(activityC9033t);
        C4438o.m6751b(activityC9033t);
        new Thread(new RunnableC4433j(activityC9033t, 0)).start();
    }
}
