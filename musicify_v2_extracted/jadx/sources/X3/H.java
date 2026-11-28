package X3;

import C3.d0;
import I3.C1284e;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import java.util.Iterator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class H implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25569a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f25570b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f25571c;

    public /* synthetic */ H(Object obj, int i10, Object obj2) {
        this.f25569a = i10;
        this.f25570b = obj;
        this.f25571c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f25569a) {
            case 0:
                I i10 = (I) this.f25570b;
                C1284e c1284e = (C1284e) this.f25571c;
                i10.getClass();
                synchronized (c1284e) {
                }
                androidx.media3.exoplayer.c.b bVar = i10.f25573b;
                int i11 = d0.f1720a;
                androidx.media3.exoplayer.c.this.f31743s.a(c1284e);
                break;
            default:
                Y3.j jVar = (Y3.j) this.f25570b;
                SurfaceTexture surfaceTexture = jVar.f26665g;
                Surface surface = jVar.f26666h;
                SurfaceTexture surfaceTexture2 = (SurfaceTexture) this.f25571c;
                Surface surface2 = new Surface(surfaceTexture2);
                jVar.f26665g = surfaceTexture2;
                jVar.f26666h = surface2;
                Iterator<Y3.j.b> it = jVar.f26659a.iterator();
                while (it.hasNext()) {
                    it.next().a(surface2);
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
