package p443vg;

/* JADX INFO: renamed from: vg.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class CallableC6364t implements java.util.concurrent.Callable<java.lang.Void> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f77835a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p443vg.u f77836b;

    public CallableC6364t(p443vg.u r1, long r2) {
            r0 = this;
            r0.<init>()
            r0.f77836b = r1
            r0.f77835a = r2
            return
    }

    @Override // java.util.concurrent.Callable
    public final java.lang.Void call() throws java.lang.Exception {
            r4 = this;
            java.lang.String r0 = "fatal"
            r1 = 1
            android.os.Bundle r0 = F9.f.b(r1, r0)
            java.lang.String r1 = "timestamp"
            long r2 = r4.f77835a
            r0.putLong(r1, r2)
            vg.u r4 = r4.f77836b
            J4.P0 r4 = r4.f77848k
            r4.a(r0)
            r4 = 0
            return r4
    }
}
