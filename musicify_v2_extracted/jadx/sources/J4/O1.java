package J4;

import C3.C1005x;
import K4.C1624d;
import com.google.android.exoplayer2.audio.AudioRendererEventListener;
import com.google.android.exoplayer2.decoder.DecoderCounters;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8210a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8211b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f8212c;

    public /* synthetic */ O1(Object obj, int i10, Object obj2) {
        this.f8210a = i10;
        this.f8211b = obj;
        this.f8212c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f8210a) {
            case 0:
                Zf.v vVar = (Zf.v) this.f8211b;
                K4.g.C0092g c0092g = (K4.g.C0092g) this.f8212c;
                try {
                    c0092g.f((C1624d.h) vVar.get());
                } catch (InterruptedException | CancellationException | ExecutionException e10) {
                    C1005x.h("Library operation failed", e10);
                    c0092g.f(null);
                    return;
                }
                break;
            default:
                ((AudioRendererEventListener.EventDispatcher) this.f8211b).lambda$disabled$4((DecoderCounters) this.f8212c);
                break;
        }
    }
}
