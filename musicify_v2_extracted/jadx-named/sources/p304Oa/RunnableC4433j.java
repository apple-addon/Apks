package p304Oa;

import androidx.fragment.app.ActivityC9033t;
import com.google.android.gms.internal.cast.C16726d0;
import java.io.IOException;

/* JADX INFO: renamed from: Oa.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class RunnableC4433j implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f15095a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f15096b;

    public /* synthetic */ RunnableC4433j(Object obj, int i10) {
        this.f15095a = i10;
        this.f15096b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() throws IOException {
        switch (this.f15095a) {
            case 0:
                ActivityC9033t activityC9033t = (ActivityC9033t) this.f15096b;
                C4438o.m6756g(activityC9033t);
                C4438o.f15101a++;
                C4438o.m6754e(activityC9033t);
                break;
            default:
                C16726d0 c16726d0 = (C16726d0) this.f15096b;
                C16726d0.f54539j.m24858c("transfer with type = %d has timed out", Integer.valueOf(c16726d0.f54544e));
                c16726d0.m20517c(101);
                break;
        }
    }
}
