package p341Q5;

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
import kotlin.jvm.internal.C19981l;
import p258M5.AbstractC3639r;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: Q5.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4735h extends ConnectivityManager.NetworkCallback {

    /* JADX INFO: renamed from: a */
    public static final C4735h f15872a = new C4735h();

    /* JADX INFO: renamed from: b */
    public static final Object f15873b = new Object();

    /* JADX INFO: renamed from: c */
    public static final LinkedHashMap f15874c = new LinkedHashMap();

    /* JADX INFO: renamed from: d */
    public static NetworkCapabilities f15875d;

    /* JADX INFO: renamed from: e */
    public static boolean f15876e;

    /* JADX INFO: renamed from: f */
    public static boolean f15877f;

    /* JADX INFO: renamed from: a */
    public static void m7026a() {
        ArrayList<Pair> arrayList = new ArrayList();
        synchronized (f15873b) {
            try {
                for (Map.Entry entry : f15874c.entrySet()) {
                    InterfaceC21233l interfaceC21233l = (InterfaceC21233l) entry.getKey();
                    NetworkRequest networkRequest = (NetworkRequest) entry.getValue();
                    C4735h c4735h = f15872a;
                    NetworkCapabilities networkCapabilities = f15875d;
                    c4735h.getClass();
                    arrayList.add(new Pair(interfaceC21233l, !f15877f && networkRequest.canBeSatisfiedBy(networkCapabilities) ? AbstractC4729b.a.f15854a : new AbstractC4729b.b(7)));
                }
                Unit unit = Unit.f64582a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        for (Pair pair : arrayList) {
            ((InterfaceC21233l) pair.component1()).invoke((AbstractC4729b) pair.component2());
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onBlockedStatusChanged(Network network, boolean z10) {
        C19981l.m26525g(network, "network");
        AbstractC3639r abstractC3639rM5643a = AbstractC3639r.m5643a();
        int i10 = C4738k.f15890a;
        abstractC3639rM5643a.getClass();
        synchronized (f15873b) {
            if (f15877f == z10) {
                return;
            }
            f15877f = z10;
            Unit unit = Unit.f64582a;
            m7026a();
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        C19981l.m26525g(network, "network");
        C19981l.m26525g(networkCapabilities, "networkCapabilities");
        AbstractC3639r abstractC3639rM5643a = AbstractC3639r.m5643a();
        int i10 = C4738k.f15890a;
        abstractC3639rM5643a.getClass();
        synchronized (f15873b) {
            f15875d = networkCapabilities;
            Unit unit = Unit.f64582a;
        }
        m7026a();
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        C19981l.m26525g(network, "network");
        AbstractC3639r abstractC3639rM5643a = AbstractC3639r.m5643a();
        int i10 = C4738k.f15890a;
        abstractC3639rM5643a.getClass();
        synchronized (f15873b) {
            try {
                f15875d = null;
                Iterator it = f15874c.keySet().iterator();
                while (it.hasNext()) {
                    ((InterfaceC21233l) it.next()).invoke(new AbstractC4729b.b(7));
                }
                Unit unit = Unit.f64582a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
