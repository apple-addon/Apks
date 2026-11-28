package p174I3;

import android.os.Process;
import android.os.StrictMode;
import android.util.Pair;
import androidx.media3.exoplayer.C9231h;
import p195J3.InterfaceC2487a;
import p360R3.InterfaceC4999v;
import p835qg.ThreadFactoryC22812a;

/* JADX INFO: renamed from: I3.n0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC2233n0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f7183a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f7184b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f7185c;

    public /* synthetic */ RunnableC2233n0(Object obj, int i10, Object obj2) {
        this.f7183a = i10;
        this.f7184b = obj;
        this.f7185c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f7183a) {
            case 0:
                InterfaceC2487a interfaceC2487a = C9231h.this.f32492h;
                Pair pair = (Pair) this.f7185c;
                interfaceC2487a.onDrmKeysRestored(((Integer) pair.first).intValue(), (InterfaceC4999v.b) pair.second);
                break;
            default:
                ThreadFactoryC22812a threadFactoryC22812a = (ThreadFactoryC22812a) this.f7184b;
                Process.setThreadPriority(threadFactoryC22812a.f76044c);
                StrictMode.ThreadPolicy threadPolicy = threadFactoryC22812a.f76045d;
                if (threadPolicy != null) {
                    StrictMode.setThreadPolicy(threadPolicy);
                }
                ((Runnable) this.f7185c).run();
                break;
        }
    }
}
