package com.apple.android.music.playback.connectivity;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u000f\u0010\t\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\u0006J\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0010\u001a\u00020\r8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/apple/android/music/playback/connectivity/FuseConnectivityChecker;", "Lcom/apple/android/music/playback/connectivity/ConnectivityChecker;", "<init>", "()V", "", "isConnectedToInternet", "()Z", "isWifiConnected", "isMobileConnected", "isCellularAvailable", "", "getNetworkType", "()Ljava/lang/String;", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "context", "Lmb/a;", "getHelper", "()Lmb/a;", "helper", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FuseConnectivityChecker implements com.apple.android.music.playback.connectivity.ConnectivityChecker {
    public FuseConnectivityChecker() {
            r0 = this;
            r0.<init>()
            return
    }

    private final android.content.Context getContext() {
            r0 = this;
            lb.a r0 = Oc.c.h()
            Ck.b0 r0 = r0.a()
            java.lang.Object r0 = r0.f2301a
            android.content.Context r0 = (android.content.Context) r0
            return r0
    }

    private final p262mb.a getHelper() {
            r0 = this;
            lb.a r0 = Oc.c.h()
            mb.a r0 = r0.f()
            return r0
    }

    @Override // com.apple.android.music.playback.connectivity.ConnectivityChecker
    public java.lang.String getNetworkType() {
            r1 = this;
            mb.a r0 = r1.getHelper()
            android.content.Context r1 = r1.getContext()
            java.lang.String r1 = r0.d(r1)
            return r1
    }

    @Override // com.apple.android.music.playback.connectivity.ConnectivityChecker
    public boolean isCellularAvailable() {
            r1 = this;
            mb.a r0 = r1.getHelper()
            android.content.Context r1 = r1.getContext()
            boolean r1 = r0.b(r1)
            return r1
    }

    @Override // com.apple.android.music.playback.connectivity.ConnectivityChecker
    public boolean isConnectedToInternet() {
            r1 = this;
            mb.a r0 = r1.getHelper()
            android.content.Context r1 = r1.getContext()
            boolean r1 = r0.g(r1)
            return r1
    }

    @Override // com.apple.android.music.playback.connectivity.ConnectivityChecker
    public boolean isMobileConnected() {
            r1 = this;
            mb.a r0 = r1.getHelper()
            android.content.Context r1 = r1.getContext()
            boolean r1 = r0.e(r1)
            return r1
    }

    @Override // com.apple.android.music.playback.connectivity.ConnectivityChecker
    public boolean isWifiConnected() {
            r1 = this;
            mb.a r0 = r1.getHelper()
            android.content.Context r1 = r1.getContext()
            boolean r1 = r0.a(r1)
            return r1
    }
}
