package com.google.android.gms.internal.cast;

import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.o0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4465o0 extends ConnectivityManager.NetworkCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C4488r0 f53223a;

    public C4465o0(C4488r0 c4488r0) {
        Objects.requireNonNull(c4488r0);
        this.f53223a = c4488r0;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
        this.f53223a.a(network, linkProperties);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        C4488r0 c4488r0 = this.f53223a;
        synchronized (c4488r0.f53265h) {
            try {
                C4488r0.l.a("the network is lost", new Object[0]);
                if (c4488r0.f53262e.remove(network)) {
                    c4488r0.f53261d.remove(network);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        c4488r0.b();
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onUnavailable() {
        C4488r0 c4488r0 = this.f53223a;
        synchronized (c4488r0.f53265h) {
            C4488r0.l.a("all networks are unavailable.", new Object[0]);
            c4488r0.f53261d.clear();
            c4488r0.f53262e.clear();
        }
        c4488r0.b();
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network network) {
    }
}
