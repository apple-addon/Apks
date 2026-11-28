package K3;

import J4.A1;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import com.apple.android.music.player.MediaPlaybackService;
import java.util.Iterator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class L implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10187a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f10188b;

    public /* synthetic */ L(Object obj, int i10) {
        this.f10187a = i10;
        this.f10188b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        p509z3.F fC;
        switch (this.f10187a) {
            case 0:
                M m10 = (M) this.f10188b;
                if (m10.f10217a0 >= 300000) {
                    Q.this.f10280v1 = true;
                    m10.f10217a0 = 0L;
                }
                break;
            case 1:
                Y3.j jVar = (Y3.j) this.f10188b;
                Surface surface = jVar.f26666h;
                if (surface != null) {
                    Iterator<Y3.j.b> it = jVar.f26659a.iterator();
                    while (it.hasNext()) {
                        it.next().c();
                    }
                }
                SurfaceTexture surfaceTexture = jVar.f26665g;
                if (surfaceTexture != null) {
                    surfaceTexture.release();
                }
                if (surface != null) {
                    surface.release();
                }
                jVar.f26665g = null;
                jVar.f26666h = null;
                break;
            default:
                MediaPlaybackService mediaPlaybackService = (MediaPlaybackService) this.f10188b;
                A1.b bVar = mediaPlaybackService.f46076y;
                if (bVar != null && (fC = bVar.c()) != null) {
                    fC.pause();
                }
                mediaPlaybackService.stopSelf();
                break;
        }
    }
}
