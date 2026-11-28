package K4;

/* JADX INFO: renamed from: K4.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC1626f implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ J4.C1493z f10563a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ android.os.Bundle f10564b;

    public RunnableC1626f(J4.C1493z r1, java.lang.String r2, android.os.Bundle r3) {
            r0 = this;
            r0.<init>()
            r0.f10563a = r1
            r0.f10564b = r3
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r2 = this;
            J4.z r0 = r2.f10563a
            android.os.Bundle r2 = r2.f10564b
            r1 = 0
            r0.a(r2, r1)
            return
    }
}
