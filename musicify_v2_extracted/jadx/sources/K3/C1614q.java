package K3;

import I3.C1284e;
import J4.E1;
import android.os.Handler;

/* JADX INFO: renamed from: K3.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1614q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Handler f10418a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.media3.exoplayer.c.b f10419b;

    public C1614q(Handler handler, androidx.media3.exoplayer.c.b bVar) {
        this.f10418a = handler;
        this.f10419b = bVar;
    }

    public final void a(C1284e c1284e) {
        synchronized (c1284e) {
        }
        Handler handler = this.f10418a;
        if (handler != null) {
            handler.post(new E1(this, 1, c1284e));
        }
    }
}
