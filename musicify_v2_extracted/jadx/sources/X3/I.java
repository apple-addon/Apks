package X3;

import android.os.Handler;
import p509z3.W;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Handler f25572a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.media3.exoplayer.c.b f25573b;

    public I(Handler handler, androidx.media3.exoplayer.c.b bVar) {
        if (bVar != null) {
            handler.getClass();
        } else {
            handler = null;
        }
        this.f25572a = handler;
        this.f25573b = bVar;
    }

    public final void a(W w) {
        Handler handler = this.f25572a;
        if (handler != null) {
            handler.post(new S5.h(this, 1, w));
        }
    }
}
