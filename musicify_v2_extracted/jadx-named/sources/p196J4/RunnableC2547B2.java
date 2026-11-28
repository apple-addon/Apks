package p196J4;

import com.apple.android.music.common.SwipingAddDownloadStateButton;
import p297O3.C4324g;

/* JADX INFO: renamed from: J4.B2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC2547B2 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8100a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f8101b;

    public /* synthetic */ RunnableC2547B2(Object obj, int i10) {
        this.f8100a = i10;
        this.f8101b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f8100a;
        Object obj = this.f8101b;
        switch (i10) {
            case 0:
                C2572G2.m4208a((C2572G2) obj);
                return;
            case 1:
                C4324g c4324g = (C4324g) obj;
                synchronized (c4324g.f14641a) {
                    try {
                        if (c4324g.f14653m) {
                            return;
                        }
                        long j10 = c4324g.f14652l - 1;
                        c4324g.f14652l = j10;
                        if (j10 > 0) {
                            return;
                        }
                        if (j10 >= 0) {
                            c4324g.m6587a();
                            return;
                        }
                        IllegalStateException illegalStateException = new IllegalStateException();
                        synchronized (c4324g.f14641a) {
                            c4324g.f14654n = illegalStateException;
                            break;
                        }
                        return;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            default:
                SwipingAddDownloadStateButton.setBindingComponent$lambda$0((SwipingAddDownloadStateButton) obj);
                return;
        }
    }
}
