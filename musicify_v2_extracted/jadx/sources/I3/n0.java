package I3;

import J3.InterfaceC1326a;
import R3.InterfaceC1871v;
import android.os.Process;
import android.os.StrictMode;
import android.util.Pair;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7111a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7112b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f7113c;

    public /* synthetic */ n0(Object obj, int i10, Object obj2) {
        this.f7111a = i10;
        this.f7112b = obj;
        this.f7113c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f7111a) {
            case 0:
                InterfaceC1326a interfaceC1326a = androidx.media3.exoplayer.h.this.f32015h;
                Pair pair = (Pair) this.f7113c;
                interfaceC1326a.onDrmKeysRestored(((Integer) pair.first).intValue(), (InterfaceC1871v.b) pair.second);
                break;
            default:
                p345qg.a aVar = (p345qg.a) this.f7112b;
                Process.setThreadPriority(aVar.f74330c);
                StrictMode.ThreadPolicy threadPolicy = aVar.f74331d;
                if (threadPolicy != null) {
                    StrictMode.setThreadPolicy(threadPolicy);
                }
                ((Runnable) this.f7113c).run();
                break;
        }
    }
}
