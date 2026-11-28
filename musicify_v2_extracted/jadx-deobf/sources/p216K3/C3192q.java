package p216K3;

import android.os.Handler;
import androidx.media3.exoplayer.C9200c;
import p174I3.C2214e;
import p196J4.RunnableC2561E1;

/* JADX INFO: renamed from: K3.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3192q {

    /* JADX INFO: renamed from: a */
    public final Handler f10537a;

    /* JADX INFO: renamed from: b */
    public final C9200c.b f10538b;

    public C3192q(Handler handler, C9200c.b bVar) {
        this.f10537a = handler;
        this.f10538b = bVar;
    }

    /* JADX INFO: renamed from: a */
    public final void m5038a(C2214e c2214e) {
        synchronized (c2214e) {
        }
        Handler handler = this.f10537a;
        if (handler != null) {
            handler.post(new RunnableC2561E1(this, 1, c2214e));
        }
    }
}
