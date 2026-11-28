package A3;

import C3.C0996n;
import android.content.Context;
import android.media.AudioManager;
import android.view.View;
import com.apple.android.music.playback.queue.MediaQueueItemsFactory;
import com.apple.android.music.player.mediarouter.cast.CastRemoteClient;
import com.google.android.exoplayer2.util.MimeTypes;
import p113f2.x;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f193a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f194b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f195c;

    public /* synthetic */ i(Object obj, int i10, Object obj2) {
        this.f193a = i10;
        this.f194b = obj;
        this.f195c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f193a) {
            case 0:
                j.f196a = (AudioManager) ((Context) this.f194b).getSystemService(MimeTypes.BASE_TYPE_AUDIO);
                ((C0996n) this.f195c).d();
                break;
            case 1:
                ((CastRemoteClient) this.f194b).lambda$addMediaQueueItems$4((MediaQueueItemsFactory.MediaQueueItems) this.f195c);
                break;
            default:
                x xVar = (x) this.f194b;
                int i10 = xVar.f57821p;
                View[] viewArr = (View[]) this.f195c;
                if (i10 != -1) {
                    for (View view : viewArr) {
                        view.setTag(xVar.f57821p, Long.valueOf(System.nanoTime()));
                    }
                }
                if (xVar.f57822q != -1) {
                    for (View view2 : viewArr) {
                        view2.setTag(xVar.f57822q, null);
                    }
                }
                break;
        }
    }
}
