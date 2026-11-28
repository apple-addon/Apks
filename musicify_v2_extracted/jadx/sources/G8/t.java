package G8;

import C3.C1004w;
import I3.s0;
import J4.C1391e1;
import J4.m4;
import android.os.RemoteException;
import com.apple.android.music.utils.C4184y;
import java.util.concurrent.Semaphore;
import p506z0.InterfaceC7000t0;
import p509z3.F;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class t implements Dh.e, C1004w.a, G6.c, C1391e1.c, p152h.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5121a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f5122b;

    public /* synthetic */ t(Object obj, int i10) {
        this.f5121a = i10;
        this.f5122b = obj;
    }

    @Override // Dh.e
    public void accept(Object obj) {
        Throwable it = (Throwable) obj;
        switch (this.f5121a) {
            case 0:
                kotlin.jvm.internal.l.g(it, "it");
                ((x) this.f5122b).k("removeDownloadablePlaylist query operation resulted in ERROR " + it.getMessage() + " ");
                break;
            case 1:
                kotlin.jvm.internal.l.g(it, "it");
                ((Semaphore) this.f5122b).release();
                break;
            default:
                ((C4184y) this.f5122b).d(C4184y.c.STATUS_UNKNOWN);
                break;
        }
    }

    @Override // p152h.b
    public void c(Object obj) {
        ((p308oi.l) ((InterfaceC7000t0) this.f5122b).getValue()).invoke(obj);
    }

    @Override // J4.C1391e1.c
    public void e(J4.r rVar, int i10) throws RemoteException {
        rVar.e3(((C1391e1) this.f5122b).f8499c, i10);
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        F.c cVar = (F.c) obj;
        switch (this.f5121a) {
            case 2:
                cVar.onPlaybackStateChanged(((s0) this.f5122b).f7144e);
                break;
            default:
                cVar.onPlaybackStateChanged(((m4) this.f5122b).f8790A);
                break;
        }
    }
}
