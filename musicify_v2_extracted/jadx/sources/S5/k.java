package S5;

import M5.r;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k extends ConnectivityManager.NetworkCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f19134a;

    public k(l lVar) {
        this.f19134a = lVar;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onBlockedStatusChanged(Network network, boolean z10) {
        kotlin.jvm.internal.l.g(network, "network");
        if (network.equals(this.f19134a.f19135f.getActiveNetwork())) {
            r rVarA = r.a();
            int i10 = m.f19139a;
            rVarA.getClass();
            l lVar = this.f19134a;
            Object objA = lVar.f19132e;
            if (objA == null) {
                objA = lVar.a();
            }
            Q5.f fVar = (Q5.f) objA;
            l lVar2 = this.f19134a;
            synchronized (lVar2.f19136g) {
                if (lVar2.f19137h == z10) {
                    return;
                }
                lVar2.f19137h = z10;
                Unit unit = Unit.f62964a;
                this.f19134a.b(new Q5.f(fVar.f15671a, fVar.f15672b, fVar.f15673c, fVar.f15674d, z10));
            }
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onCapabilitiesChanged(Network network, NetworkCapabilities capabilities) {
        kotlin.jvm.internal.l.g(network, "network");
        kotlin.jvm.internal.l.g(capabilities, "capabilities");
        r rVarA = r.a();
        int i10 = m.f19139a;
        capabilities.toString();
        rVarA.getClass();
        l lVar = this.f19134a;
        lVar.b(m.a(capabilities, lVar.f19137h));
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        kotlin.jvm.internal.l.g(network, "network");
        r rVarA = r.a();
        int i10 = m.f19139a;
        rVarA.getClass();
        this.f19134a.b(new Q5.f(false, false, false, false, false));
    }
}
