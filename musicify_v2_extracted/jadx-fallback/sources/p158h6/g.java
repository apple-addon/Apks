package p158h6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g extends android.net.ConnectivityManager.NetworkCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p158h6.h f59078a;

    public g(p158h6.h r1) {
            r0 = this;
            r0.f59078a = r1
            r0.<init>()
            return
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(android.net.Network r2) {
            r1 = this;
            h6.h r1 = r1.f59078a
            r0 = 1
            p158h6.h.a(r1, r2, r0)
            return
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(android.net.Network r2) {
            r1 = this;
            h6.h r1 = r1.f59078a
            r0 = 0
            p158h6.h.a(r1, r2, r0)
            return
    }
}
