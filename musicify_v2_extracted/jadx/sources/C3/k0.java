package C3;

import J4.C1452q2;
import J4.i4;
import com.google.android.exoplayer2.audio.AudioRendererEventListener;
import com.google.android.exoplayer2.decoder.DecoderCounters;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1772a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1773b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1774c;

    public /* synthetic */ k0(Object obj, int i10, Object obj2) {
        this.f1772a = i10;
        this.f1773b = obj;
        this.f1774c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1772a) {
            case 0:
                n0.a aVar = ((n0) this.f1773b).f1791a;
                aVar.getClass();
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.f1774c;
                if (atomicBoolean.get()) {
                    new Thread(new m0(aVar, 0, atomicBoolean), "ExoPlayer:WifiLockManager").start();
                }
                break;
            case 1:
                ((i4) this.f1773b).f8626h.d((C1452q2.e) this.f1774c);
                break;
            default:
                ((AudioRendererEventListener.EventDispatcher) this.f1773b).lambda$enabled$0((DecoderCounters) this.f1774c);
                break;
        }
    }
}
