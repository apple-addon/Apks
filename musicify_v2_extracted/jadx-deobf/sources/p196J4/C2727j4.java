package p196J4;

import android.app.Notification;
import android.os.Bundle;
import p725k2.AbstractC19655o;
import p725k2.C19656p;

/* JADX INFO: renamed from: J4.j4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2727j4 extends AbstractC19655o {

    /* JADX INFO: renamed from: b */
    public final C2767q2 f8748b;

    /* JADX INFO: renamed from: c */
    public int[] f8749c;

    public C2727j4(C2767q2 c2767q2) {
        this.f8748b = c2767q2;
    }

    @Override // p725k2.AbstractC19655o
    /* JADX INFO: renamed from: b */
    public final void mo4458b(C19656p c19656p) {
        Notification.MediaStyle mediaStyle = new Notification.MediaStyle();
        C2767q2 c2767q2 = this.f8748b;
        Notification.MediaStyle mediaSession = mediaStyle.setMediaSession(c2767q2.f9044a.m4220j());
        int[] iArr = this.f8749c;
        if (iArr != null) {
            mediaSession.setShowActionsInCompactView(iArr);
        }
        Notification.Builder builder = c19656p.f63412a;
        builder.setStyle(mediaSession);
        Bundle bundle = new Bundle();
        bundle.putBundle("androidx.media3.session", c2767q2.f9044a.f8177j.m4657b());
        builder.addExtras(bundle);
    }
}
