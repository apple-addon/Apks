package J4;

import com.apple.android.music.common.SwipingAddDownloadStateButton;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class B2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8009a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8010b;

    public /* synthetic */ B2(Object obj, int i10) {
        this.f8009a = i10;
        this.f8010b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f8009a;
        Object obj = this.f8010b;
        switch (i10) {
            case 0:
                G2.a((G2) obj);
                return;
            case 1:
                O3.g gVar = (O3.g) obj;
                synchronized (gVar.f14458a) {
                    try {
                        if (gVar.f14469m) {
                            return;
                        }
                        long j10 = gVar.l - 1;
                        gVar.l = j10;
                        if (j10 > 0) {
                            return;
                        }
                        if (j10 >= 0) {
                            gVar.a();
                            return;
                        }
                        IllegalStateException illegalStateException = new IllegalStateException();
                        synchronized (gVar.f14458a) {
                            gVar.f14470n = illegalStateException;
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
