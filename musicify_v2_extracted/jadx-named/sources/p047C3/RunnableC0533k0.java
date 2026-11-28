package p047C3;

import com.google.android.exoplayer2.audio.AudioRendererEventListener;
import com.google.android.exoplayer2.decoder.DecoderCounters;
import java.util.concurrent.atomic.AtomicBoolean;
import p196J4.BinderC2721i4;
import p196J4.C2767q2;

/* JADX INFO: renamed from: C3.k0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0533k0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1766a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f1767b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f1768c;

    public /* synthetic */ RunnableC0533k0(Object obj, int i10, Object obj2) {
        this.f1766a = i10;
        this.f1767b = obj;
        this.f1768c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1766a) {
            case 0:
                C0539n0.a aVar = ((C0539n0) this.f1767b).f1785a;
                aVar.getClass();
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.f1768c;
                if (atomicBoolean.get()) {
                    new Thread(new RunnableC0537m0(aVar, 0, atomicBoolean), "ExoPlayer:WifiLockManager").start();
                }
                break;
            case 1:
                ((BinderC2721i4) this.f1767b).f8724h.m4462d((C2767q2.e) this.f1768c);
                break;
            default:
                ((AudioRendererEventListener.EventDispatcher) this.f1767b).lambda$enabled$0((DecoderCounters) this.f1768c);
                break;
        }
    }
}
