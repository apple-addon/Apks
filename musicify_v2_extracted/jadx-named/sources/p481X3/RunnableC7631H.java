package p481X3;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import androidx.media3.exoplayer.C9200c;
import java.util.Iterator;
import p047C3.C0519d0;
import p174I3.C2214e;
import p501Y3.C7914j;

/* JADX INFO: renamed from: X3.H */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC7631H implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f25914a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f25915b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f25916c;

    public /* synthetic */ RunnableC7631H(Object obj, int i10, Object obj2) {
        this.f25914a = i10;
        this.f25915b = obj;
        this.f25916c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f25914a) {
            case 0:
                C7632I c7632i = (C7632I) this.f25915b;
                C2214e c2214e = (C2214e) this.f25916c;
                c7632i.getClass();
                synchronized (c2214e) {
                }
                C9200c.b bVar = c7632i.f25918b;
                int i10 = C0519d0.f1713a;
                C9200c.this.f32213s.mo3891a(c2214e);
                break;
            default:
                C7914j c7914j = (C7914j) this.f25915b;
                SurfaceTexture surfaceTexture = c7914j.f27024g;
                Surface surface = c7914j.f27025h;
                SurfaceTexture surfaceTexture2 = (SurfaceTexture) this.f25916c;
                Surface surface2 = new Surface(surfaceTexture2);
                c7914j.f27024g = surfaceTexture2;
                c7914j.f27025h = surface2;
                Iterator<C7914j.b> it = c7914j.f27018a.iterator();
                while (it.hasNext()) {
                    it.next().mo10377a(surface2);
                }
                if (surfaceTexture != null) {
                    surfaceTexture.release();
                }
                if (surface != null) {
                    surface.release();
                }
                break;
        }
    }
}
