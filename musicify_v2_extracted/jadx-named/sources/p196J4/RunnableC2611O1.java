package p196J4;

import com.google.android.exoplayer2.audio.AudioRendererEventListener;
import com.google.android.exoplayer2.decoder.DecoderCounters;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import p047C3.C0550x;
import p217K4.AbstractServiceC3214g;
import p217K4.C3211d;
import p533Zf.C8302v;

/* JADX INFO: renamed from: J4.O1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC2611O1 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8303a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f8304b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f8305c;

    public /* synthetic */ RunnableC2611O1(Object obj, int i10, Object obj2) {
        this.f8303a = i10;
        this.f8304b = obj;
        this.f8305c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f8303a) {
            case 0:
                C8302v c8302v = (C8302v) this.f8304b;
                AbstractServiceC3214g.g gVar = (AbstractServiceC3214g.g) this.f8305c;
                try {
                    gVar.m5076f((C3211d.h) c8302v.get());
                } catch (InterruptedException | CancellationException | ExecutionException e10) {
                    C0550x.m1063h("Library operation failed", e10);
                    gVar.m5076f(null);
                    return;
                }
                break;
            default:
                ((AudioRendererEventListener.EventDispatcher) this.f8304b).lambda$disabled$4((DecoderCounters) this.f8305c);
                break;
        }
    }
}
