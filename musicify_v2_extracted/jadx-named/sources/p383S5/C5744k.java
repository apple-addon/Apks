package p383S5;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p258M5.AbstractC3639r;
import p341Q5.C4733f;

/* JADX INFO: renamed from: S5.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5744k extends ConnectivityManager.NetworkCallback {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C5745l f19379a;

    public C5744k(C5745l c5745l) {
        this.f19379a = c5745l;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onBlockedStatusChanged(Network network, boolean z10) {
        C19981l.m26525g(network, "network");
        if (network.equals(this.f19379a.f19380f.getActiveNetwork())) {
            AbstractC3639r abstractC3639rM5643a = AbstractC3639r.m5643a();
            int i10 = C5746m.f19384a;
            abstractC3639rM5643a.getClass();
            C5745l c5745l = this.f19379a;
            Object objMo8294a = c5745l.f19377e;
            if (objMo8294a == null) {
                objMo8294a = c5745l.mo8294a();
            }
            C4733f c4733f = (C4733f) objMo8294a;
            C5745l c5745l2 = this.f19379a;
            synchronized (c5745l2.f19381g) {
                if (c5745l2.f19382h == z10) {
                    return;
                }
                c5745l2.f19382h = z10;
                Unit unit = Unit.f64582a;
                this.f19379a.m8299b(new C4733f(c4733f.f15867a, c4733f.f15868b, c4733f.f15869c, c4733f.f15870d, z10));
            }
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onCapabilitiesChanged(Network network, NetworkCapabilities capabilities) {
        C19981l.m26525g(network, "network");
        C19981l.m26525g(capabilities, "capabilities");
        AbstractC3639r abstractC3639rM5643a = AbstractC3639r.m5643a();
        int i10 = C5746m.f19384a;
        capabilities.toString();
        abstractC3639rM5643a.getClass();
        C5745l c5745l = this.f19379a;
        c5745l.m8299b(C5746m.m8300a(capabilities, c5745l.f19382h));
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        C19981l.m26525g(network, "network");
        AbstractC3639r abstractC3639rM5643a = AbstractC3639r.m5643a();
        int i10 = C5746m.f19384a;
        abstractC3639rM5643a.getClass();
        this.f19379a.m8299b(new C4733f(false, false, false, false, false));
    }
}
