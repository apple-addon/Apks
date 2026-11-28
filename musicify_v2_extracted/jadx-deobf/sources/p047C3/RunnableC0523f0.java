package p047C3;

import androidx.media3.exoplayer.C9200c;
import com.apple.android.music.mli.MLIViewModel;
import java.util.concurrent.atomic.AtomicBoolean;
import p216K3.C3192q;

/* JADX INFO: renamed from: C3.f0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0523f0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1741a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f1742b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f1743c;

    public /* synthetic */ RunnableC0523f0(Object obj, int i10, Object obj2) {
        this.f1741a = i10;
        this.f1742b = obj;
        this.f1743c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.f1743c;
        Object obj2 = this.f1742b;
        switch (this.f1741a) {
            case 0:
                C0529i0.a aVar = ((C0529i0) obj2).f1755a;
                aVar.getClass();
                AtomicBoolean atomicBoolean = (AtomicBoolean) obj;
                if (atomicBoolean.get()) {
                    new Thread(new RunnableC0527h0(aVar, 0, atomicBoolean), "ExoPlayer:WakeLockManager").start();
                }
                break;
            case 1:
                C3192q c3192q = (C3192q) obj2;
                c3192q.getClass();
                int i10 = C0519d0.f1713a;
                C9200c.this.f32213s.mo3896f((String) obj);
                break;
            default:
                MLIViewModel mLIViewModel = (MLIViewModel) obj2;
                mLIViewModel.setCallLog(mLIViewModel.getCallLog() + 1);
                String unused = MLIViewModel.TAG;
                mLIViewModel.getCallLog();
                String unused2 = MLIViewModel.TAG;
                mLIViewModel.startMli((MLIViewModel.InterfaceC13342a) obj);
                break;
        }
    }
}
