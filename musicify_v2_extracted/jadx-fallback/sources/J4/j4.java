package J4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j4 extends p215k2.o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final J4.C1452q2 f8649b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int[] f8650c;

    public j4(J4.C1452q2 r1) {
            r0 = this;
            r0.<init>()
            r0.f8649b = r1
            return
    }

    @Override // p215k2.o
    public final void b(p215k2.p r4) {
            r3 = this;
            android.app.Notification$MediaStyle r0 = new android.app.Notification$MediaStyle
            r0.<init>()
            J4.q2 r1 = r3.f8649b
            J4.G2 r2 = r1.f8937a
            android.media.session.MediaSession$Token r2 = r2.j()
            android.app.Notification$MediaStyle r0 = r0.setMediaSession(r2)
            int[] r3 = r3.f8650c
            if (r3 == 0) goto L18
            r0.setShowActionsInCompactView(r3)
        L18:
            android.app.Notification$Builder r3 = r4.f61808a
            r3.setStyle(r0)
            android.os.Bundle r4 = new android.os.Bundle
            r4.<init>()
            J4.G2 r0 = r1.f8937a
            J4.w4 r0 = r0.f8086j
            android.os.Bundle r0 = r0.b()
            java.lang.String r1 = "androidx.media3.session"
            r4.putBundle(r1, r0)
            r3.addExtras(r4)
            return
    }
}
