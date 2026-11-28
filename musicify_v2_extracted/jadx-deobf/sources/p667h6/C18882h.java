package p667h6;

import android.annotation.SuppressLint;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p067D1.C0767v;
import p483X5.C7675n;
import p775n6.ComponentCallbacks2C20763l;

/* JADX INFO: renamed from: h6.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"MissingPermission"})
public final class C18882h implements InterfaceC18880f {

    /* JADX INFO: renamed from: a */
    public final ConnectivityManager f60639a;

    /* JADX INFO: renamed from: b */
    public final ComponentCallbacks2C20763l f60640b;

    /* JADX INFO: renamed from: c */
    public final C18881g f60641c;

    public C18882h(ConnectivityManager connectivityManager, ComponentCallbacks2C20763l componentCallbacks2C20763l) {
        this.f60639a = connectivityManager;
        this.f60640b = componentCallbacks2C20763l;
        C18881g c18881g = new C18881g(this);
        this.f60641c = c18881g;
        connectivityManager.registerNetworkCallback(new NetworkRequest.Builder().addCapability(12).build(), c18881g);
    }

    /* JADX INFO: renamed from: a */
    public static final void m25111a(C18882h c18882h, Network network, boolean z10) {
        boolean z11;
        boolean z12 = false;
        for (Network network2 : c18882h.f60639a.getAllNetworks()) {
            if (C19981l.m26521c(network2, network)) {
                z11 = z10;
            } else {
                NetworkCapabilities networkCapabilities = c18882h.f60639a.getNetworkCapabilities(network2);
                z11 = networkCapabilities != null && networkCapabilities.hasCapability(12);
            }
            if (z11) {
                z12 = true;
                break;
            }
        }
        ComponentCallbacks2C20763l componentCallbacks2C20763l = c18882h.f60640b;
        synchronized (componentCallbacks2C20763l) {
            try {
                C7675n c7675n = componentCallbacks2C20763l.f67412a.get();
                Unit unit = null;
                if (c7675n != null) {
                    C0767v c0767v = c7675n.f26187e;
                    if (c0767v != null) {
                        c0767v.m1402h("NetworkObserver", 4, z12 ? "ONLINE" : "OFFLINE", null);
                    }
                    componentCallbacks2C20763l.f67416e = z12;
                    unit = Unit.f64582a;
                }
                if (unit == null) {
                    componentCallbacks2C20763l.m27356b();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p667h6.InterfaceC18880f
    /* JADX INFO: renamed from: b */
    public final boolean mo3127b() {
        ConnectivityManager connectivityManager = this.f60639a;
        for (Network network : connectivityManager.getAllNetworks()) {
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(network);
            if (networkCapabilities != null && networkCapabilities.hasCapability(12)) {
                return true;
            }
        }
        return false;
    }

    @Override // p667h6.InterfaceC18880f
    public final void shutdown() {
        this.f60639a.unregisterNetworkCallback(this.f60641c);
    }
}
