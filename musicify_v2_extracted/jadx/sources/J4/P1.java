package J4;

import C3.C1005x;
import I3.C1280b;
import K3.C1614q;
import X3.C2711e;
import com.apple.android.music.playback.queue.MediaQueueItemsFactory;
import com.apple.android.music.player.mediarouter.cast.CastRemoteClient;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class P1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8222a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8223b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f8224c;

    public /* synthetic */ P1(Object obj, int i10, Object obj2) {
        this.f8222a = i10;
        this.f8223b = obj;
        this.f8224c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.f8224c;
        Object obj2 = this.f8223b;
        switch (this.f8222a) {
            case 0:
                K4.g.C0092g c0092g = (K4.g.C0092g) obj;
                try {
                    List list = (List) ((Zf.v) obj2).get();
                    c0092g.f(list == null ? null : k4.g(list));
                } catch (InterruptedException | CancellationException | ExecutionException e10) {
                    C1005x.h("Library operation failed", e10);
                    c0092g.f(null);
                    return;
                }
                break;
            case 1:
                C1614q c1614q = (C1614q) obj2;
                c1614q.getClass();
                int i10 = C3.d0.f1720a;
                androidx.media3.exoplayer.c.a.a(androidx.media3.exoplayer.c.this.f31689F, (C1280b) obj);
                break;
            case 2:
                C2711e.this.f25587h.onVideoSizeChanged((p509z3.W) obj);
                break;
            case 3:
                ((Yj.f) obj2).d((Yj.b) obj, Unit.f62964a);
                break;
            case 4:
                ((CastRemoteClient) obj2).lambda$loadMediaQueueItems$2((MediaQueueItemsFactory.MediaQueueItems) obj);
                break;
            default:
                ((p443vg.u) obj2).c((String) obj, Boolean.FALSE);
                break;
        }
    }
}
