package p667h6;

import android.net.ConnectivityManager;
import android.net.Network;

/* JADX INFO: renamed from: h6.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18881g extends ConnectivityManager.NetworkCallback {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C18882h f60638a;

    public C18881g(C18882h c18882h) {
        this.f60638a = c18882h;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network network) {
        C18882h.m25111a(this.f60638a, network, true);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        C18882h.m25111a(this.f60638a, network, false);
    }
}
