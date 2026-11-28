package K4;

/* JADX INFO: renamed from: K4.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC1625e implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ J4.C1493z f10561a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ android.os.Bundle f10562b;

    public RunnableC1625e(J4.C1493z r1, java.lang.String r2, android.os.Bundle r3) {
            r0 = this;
            r0.<init>()
            r0.f10561a = r1
            r0.f10562b = r3
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r2 = this;
            J4.z r0 = r2.f10561a
            android.os.Bundle r2 = r2.f10562b
            r1 = 0
            r0.a(r2, r1)
            return
    }
}
