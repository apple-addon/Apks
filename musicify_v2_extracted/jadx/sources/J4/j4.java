package J4;

import android.app.Notification;
import android.os.Bundle;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j4 extends p215k2.o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C1452q2 f8649b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int[] f8650c;

    public j4(C1452q2 c1452q2) {
        this.f8649b = c1452q2;
    }

    @Override // p215k2.o
    public final void b(p215k2.p pVar) {
        Notification.MediaStyle mediaStyle = new Notification.MediaStyle();
        C1452q2 c1452q2 = this.f8649b;
        Notification.MediaStyle mediaSession = mediaStyle.setMediaSession(c1452q2.f8937a.j());
        int[] iArr = this.f8650c;
        if (iArr != null) {
            mediaSession.setShowActionsInCompactView(iArr);
        }
        Notification.Builder builder = pVar.f61808a;
        builder.setStyle(mediaSession);
        Bundle bundle = new Bundle();
        bundle.putBundle("androidx.media3.session", c1452q2.f8937a.f8086j.b());
        builder.addExtras(bundle);
    }
}
