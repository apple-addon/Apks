package J3;

import android.media.metrics.PlaybackMetrics;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicMarkableReference;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class N0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7910a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7911b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f7912c;

    public /* synthetic */ N0(Object obj, int i10, Object obj2) {
        this.f7910a = i10;
        this.f7911b = obj;
        this.f7912c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f7910a) {
            case 0:
                ((O0) this.f7911b).f7918d.reportPlaybackMetrics((PlaybackMetrics) this.f7912c);
                return;
            default:
                p443vg.z zVar = (p443vg.z) this.f7911b;
                HashMap map = (HashMap) this.f7912c;
                xg.o.a aVar = zVar.f77872h.f77841d.f83901d;
                synchronized (aVar) {
                    aVar.f83905a.getReference().c(map);
                    AtomicMarkableReference<p481xg.e> atomicMarkableReference = aVar.f83905a;
                    atomicMarkableReference.set(atomicMarkableReference.getReference(), true);
                    break;
                }
                aVar.a();
                return;
        }
    }
}
