package p196J4;

import androidx.media3.exoplayer.C9200c;
import com.apple.android.music.playback.queue.MediaQueueItemsFactory;
import com.apple.android.music.player.mediarouter.cast.CastRemoteClient;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import kotlin.Unit;
import p047C3.C0519d0;
import p047C3.C0550x;
import p174I3.C2208b;
import p216K3.C3192q;
import p217K4.AbstractServiceC3214g;
import p481X3.C7638e;
import p516Yj.C8020b;
import p516Yj.InterfaceC8024f;
import p533Zf.C8302v;
import p987z3.C25721W;
import vg.C23802u;

/* JADX INFO: renamed from: J4.P1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC2616P1 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8315a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f8316b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f8317c;

    public /* synthetic */ RunnableC2616P1(Object obj, int i10, Object obj2) {
        this.f8315a = i10;
        this.f8316b = obj;
        this.f8317c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.f8317c;
        Object obj2 = this.f8316b;
        switch (this.f8315a) {
            case 0:
                AbstractServiceC3214g.g gVar = (AbstractServiceC3214g.g) obj;
                try {
                    List list = (List) ((C8302v) obj2).get();
                    gVar.m5076f(list == null ? null : C2733k4.m4491g(list));
                } catch (InterruptedException | CancellationException | ExecutionException e10) {
                    C0550x.m1063h("Library operation failed", e10);
                    gVar.m5076f(null);
                    return;
                }
                break;
            case 1:
                C3192q c3192q = (C3192q) obj2;
                c3192q.getClass();
                int i10 = C0519d0.f1713a;
                C9200c.a.m12875a(C9200c.this.f32158F, (C2208b) obj);
                break;
            case 2:
                C7638e.this.f25932h.onVideoSizeChanged((C25721W) obj);
                break;
            case 3:
                ((InterfaceC8024f) obj2).mo10550d((C8020b) obj, Unit.f64582a);
                break;
            case 4:
                ((CastRemoteClient) obj2).lambda$loadMediaQueueItems$2((MediaQueueItemsFactory.MediaQueueItems) obj);
                break;
            default:
                ((C23802u) obj2).m30163c((String) obj, Boolean.FALSE);
                break;
        }
    }
}
