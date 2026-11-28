package Q5;

import M5.r;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h extends ConnectivityManager.NetworkCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f15676a = new h();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f15677b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final LinkedHashMap f15678c = new LinkedHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static NetworkCapabilities f15679d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static boolean f15680e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f15681f;

    public static void a() {
        ArrayList<Pair> arrayList = new ArrayList();
        synchronized (f15677b) {
            try {
                for (Map.Entry entry : f15678c.entrySet()) {
                    l lVar = (l) entry.getKey();
                    NetworkRequest networkRequest = (NetworkRequest) entry.getValue();
                    h hVar = f15676a;
                    NetworkCapabilities networkCapabilities = f15679d;
                    hVar.getClass();
                    arrayList.add(new Pair(lVar, !f15681f && networkRequest.canBeSatisfiedBy(networkCapabilities) ? b.a.f15658a : new b.C0167b(7)));
                }
                Unit unit = Unit.f62964a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        for (Pair pair : arrayList) {
            ((l) pair.component1()).invoke((b) pair.component2());
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onBlockedStatusChanged(Network network, boolean z10) {
        kotlin.jvm.internal.l.g(network, "network");
        r rVarA = r.a();
        int i10 = k.f15694a;
        rVarA.getClass();
        synchronized (f15677b) {
            if (f15681f == z10) {
                return;
            }
            f15681f = z10;
            Unit unit = Unit.f62964a;
            a();
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        kotlin.jvm.internal.l.g(network, "network");
        kotlin.jvm.internal.l.g(networkCapabilities, "networkCapabilities");
        r rVarA = r.a();
        int i10 = k.f15694a;
        rVarA.getClass();
        synchronized (f15677b) {
            f15679d = networkCapabilities;
            Unit unit = Unit.f62964a;
        }
        a();
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        kotlin.jvm.internal.l.g(network, "network");
        r rVarA = r.a();
        int i10 = k.f15694a;
        rVarA.getClass();
        synchronized (f15677b) {
            try {
                f15679d = null;
                Iterator it = f15678c.keySet().iterator();
                while (it.hasNext()) {
                    ((l) it.next()).invoke(new b.C0167b(7));
                }
                Unit unit = Unit.f62964a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
