package p195J3;

import android.media.metrics.PlaybackMetrics;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicMarkableReference;
import p957xg.C25124e;
import p957xg.C25134o;
import vg.C23807z;

/* JADX INFO: renamed from: J3.N0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC2471N0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f7999a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f8000b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f8001c;

    public /* synthetic */ RunnableC2471N0(Object obj, int i10, Object obj2) {
        this.f7999a = i10;
        this.f8000b = obj;
        this.f8001c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f7999a) {
            case 0:
                ((C2473O0) this.f8000b).f8007d.reportPlaybackMetrics((PlaybackMetrics) this.f8001c);
                return;
            default:
                C23807z c23807z = (C23807z) this.f8000b;
                HashMap map = (HashMap) this.f8001c;
                C25134o.a aVar = c23807z.f79635h.f79603d.f85758d;
                synchronized (aVar) {
                    aVar.f85762a.getReference().m31257c(map);
                    AtomicMarkableReference<C25124e> atomicMarkableReference = aVar.f85762a;
                    atomicMarkableReference.set(atomicMarkableReference.getReference(), true);
                    break;
                }
                aVar.m31281a();
                return;
        }
    }
}
