package K4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ K4.A.h f10608a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ K4.g.d f10609b;

    public k(K4.g.d r1, K4.A.h r2) {
            r0 = this;
            r0.<init>()
            r0.f10609b = r1
            r0.f10608a = r2
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r7 = this;
            K4.g$d r0 = r7.f10609b
            java.util.ArrayList r1 = r0.f10588a
            boolean r2 = r1.isEmpty()
            K4.A$h r7 = r7.f10608a
            if (r2 != 0) goto L2f
            K4.b r2 = r7.a()
            if (r2 == 0) goto L2c
            java.util.Iterator r3 = r1.iterator()
        L16:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L2c
            java.lang.Object r4 = r3.next()
            android.os.Bundle r4 = (android.os.Bundle) r4
            java.lang.String r5 = "extra_session_binder"
            android.os.IBinder r6 = r2.asBinder()
            r4.putBinder(r5, r6)
            goto L16
        L2c:
            r1.clear()
        L2f:
            K4.g$d$a r0 = r0.f10589b
            r0.getClass()
            android.media.session.MediaSession$Token r7 = r7.f10495b
            r0.setSessionToken(r7)
            return
    }
}
