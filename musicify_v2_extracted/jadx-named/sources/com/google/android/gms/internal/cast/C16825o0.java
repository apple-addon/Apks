package com.google.android.gms.internal.cast;

import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.o0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16825o0 extends ConnectivityManager.NetworkCallback {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C16852r0 f54662a;

    public C16825o0(C16852r0 c16852r0) {
        Objects.requireNonNull(c16852r0);
        this.f54662a = c16852r0;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
        this.f54662a.m20643a(network, linkProperties);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        C16852r0 c16852r0 = this.f54662a;
        synchronized (c16852r0.f54705h) {
            try {
                C16852r0.f54697l.m24856a("the network is lost", new Object[0]);
                if (c16852r0.f54702e.remove(network)) {
                    c16852r0.f54701d.remove(network);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        c16852r0.m20644b();
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onUnavailable() {
        C16852r0 c16852r0 = this.f54662a;
        synchronized (c16852r0.f54705h) {
            C16852r0.f54697l.m24856a("all networks are unavailable.", new Object[0]);
            c16852r0.f54701d.clear();
            c16852r0.f54702e.clear();
        }
        c16852r0.m20644b();
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network network) {
    }
}
