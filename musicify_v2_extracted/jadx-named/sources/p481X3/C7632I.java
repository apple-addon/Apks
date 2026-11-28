package p481X3;

import android.os.Handler;
import androidx.media3.exoplayer.C9200c;
import p383S5.RunnableC5741h;
import p987z3.C25721W;

/* JADX INFO: renamed from: X3.I */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7632I {

    /* JADX INFO: renamed from: a */
    public final Handler f25917a;

    /* JADX INFO: renamed from: b */
    public final C9200c.b f25918b;

    public C7632I(Handler handler, C9200c.b bVar) {
        if (bVar != null) {
            handler.getClass();
        } else {
            handler = null;
        }
        this.f25917a = handler;
        this.f25918b = bVar;
    }

    /* JADX INFO: renamed from: a */
    public final void m10111a(C25721W c25721w) {
        Handler handler = this.f25917a;
        if (handler != null) {
            handler.post(new RunnableC5741h(this, 1, c25721w));
        }
    }
}
