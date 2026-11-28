package C3;

import K3.C1614q;
import com.apple.android.music.mli.MLIViewModel;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1747a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1748b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1749c;

    public /* synthetic */ f0(Object obj, int i10, Object obj2) {
        this.f1747a = i10;
        this.f1748b = obj;
        this.f1749c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.f1749c;
        Object obj2 = this.f1748b;
        switch (this.f1747a) {
            case 0:
                i0.a aVar = ((i0) obj2).f1761a;
                aVar.getClass();
                AtomicBoolean atomicBoolean = (AtomicBoolean) obj;
                if (atomicBoolean.get()) {
                    new Thread(new h0(aVar, 0, atomicBoolean), "ExoPlayer:WakeLockManager").start();
                }
                break;
            case 1:
                C1614q c1614q = (C1614q) obj2;
                c1614q.getClass();
                int i10 = d0.f1720a;
                androidx.media3.exoplayer.c.this.f31743s.f((String) obj);
                break;
            default:
                MLIViewModel mLIViewModel = (MLIViewModel) obj2;
                mLIViewModel.setCallLog(mLIViewModel.getCallLog() + 1);
                String unused = MLIViewModel.TAG;
                mLIViewModel.getCallLog();
                String unused2 = MLIViewModel.TAG;
                mLIViewModel.startMli((MLIViewModel.a) obj);
                break;
        }
    }
}
