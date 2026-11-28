package p158h6;

import D1.v;
import X5.n;
import android.annotation.SuppressLint;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import kotlin.Unit;
import p276n6.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"MissingPermission"})
public final class h implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConnectivityManager f59079a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l f59080b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g f59081c;

    public h(ConnectivityManager connectivityManager, l lVar) {
        this.f59079a = connectivityManager;
        this.f59080b = lVar;
        g gVar = new g(this);
        this.f59081c = gVar;
        connectivityManager.registerNetworkCallback(new NetworkRequest.Builder().addCapability(12).build(), gVar);
    }

    public static final void a(h hVar, Network network, boolean z10) {
        boolean z11;
        boolean z12 = false;
        for (Network network2 : hVar.f59079a.getAllNetworks()) {
            if (kotlin.jvm.internal.l.c(network2, network)) {
                z11 = z10;
            } else {
                NetworkCapabilities networkCapabilities = hVar.f59079a.getNetworkCapabilities(network2);
                z11 = networkCapabilities != null && networkCapabilities.hasCapability(12);
            }
            if (z11) {
                z12 = true;
                break;
            }
        }
        l lVar = hVar.f59080b;
        synchronized (lVar) {
            try {
                n nVar = lVar.f65756a.get();
                Unit unit = null;
                if (nVar != null) {
                    v vVar = nVar.f25838e;
                    if (vVar != null) {
                        vVar.h("NetworkObserver", 4, z12 ? "ONLINE" : "OFFLINE", null);
                    }
                    lVar.f65760e = z12;
                    unit = Unit.f62964a;
                }
                if (unit == null) {
                    lVar.b();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p158h6.f
    public final boolean b() {
        ConnectivityManager connectivityManager = this.f59079a;
        for (Network network : connectivityManager.getAllNetworks()) {
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(network);
            if (networkCapabilities != null && networkCapabilities.hasCapability(12)) {
                return true;
            }
        }
        return false;
    }

    @Override // p158h6.f
    public final void shutdown() {
        this.f59079a.unregisterNetworkCallback(this.f59081c);
    }
}
