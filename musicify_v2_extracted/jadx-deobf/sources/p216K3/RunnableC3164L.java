package p216K3;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import com.apple.android.music.player.MediaPlaybackService;
import java.util.Iterator;
import p196J4.AbstractServiceC2541A1;
import p501Y3.C7914j;
import p987z3.InterfaceC25705F;

/* JADX INFO: renamed from: K3.L */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC3164L implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f10302a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f10303b;

    public /* synthetic */ RunnableC3164L(Object obj, int i10) {
        this.f10302a = i10;
        this.f10303b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC25705F interfaceC25705FM4590c;
        switch (this.f10302a) {
            case 0:
                C3165M c3165m = (C3165M) this.f10303b;
                if (c3165m.f10332a0 >= 300000) {
                    C3169Q.this.f10397v1 = true;
                    c3165m.f10332a0 = 0L;
                }
                break;
            case 1:
                C7914j c7914j = (C7914j) this.f10303b;
                Surface surface = c7914j.f27025h;
                if (surface != null) {
                    Iterator<C7914j.b> it = c7914j.f27018a.iterator();
                    while (it.hasNext()) {
                        it.next().mo10378c();
                    }
                }
                SurfaceTexture surfaceTexture = c7914j.f27024g;
                if (surfaceTexture != null) {
                    surfaceTexture.release();
                }
                if (surface != null) {
                    surface.release();
                }
                c7914j.f27024g = null;
                c7914j.f27025h = null;
                break;
            default:
                MediaPlaybackService mediaPlaybackService = (MediaPlaybackService) this.f10303b;
                AbstractServiceC2541A1.b bVar = mediaPlaybackService.f47344y;
                if (bVar != null && (interfaceC25705FM4590c = bVar.m4590c()) != null) {
                    interfaceC25705FM4590c.pause();
                }
                mediaPlaybackService.stopSelf();
                break;
        }
    }
}
