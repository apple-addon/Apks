package p766mb;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;
import com.apple.android.music.playback.preferences.MediaPlaybackPreferences;
import java.util.Objects;
import kotlin.jvm.internal.C19981l;
import p152H1.C1878n;
import p306Oc.C4446c;
import p326Pb.C4604f;
import p355Qj.C4903z0;
import p658gc.C18712a;

/* JADX INFO: renamed from: mb.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C20602b implements InterfaceC20601a {

    /* JADX INFO: renamed from: a */
    public final C18712a f66840a;

    public C20602b() {
        C18712a c18712a = C18712a.f60263a;
        C4903z0.m7132a(C20603c.f66841a);
        this.f66840a = c18712a;
    }

    @Override // p766mb.InterfaceC20601a
    /* JADX INFO: renamed from: a */
    public final boolean mo27160a(Context context) {
        ConnectivityManager connectivityManager;
        Network activeNetwork;
        NetworkCapabilities networkCapabilities;
        if (context == null || (connectivityManager = (ConnectivityManager) context.getSystemService("connectivity")) == null || (activeNetwork = connectivityManager.getActiveNetwork()) == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) == null) {
            return false;
        }
        networkCapabilities.hasTransport(1);
        return m27166i(context, networkCapabilities) && networkCapabilities.hasTransport(1);
    }

    @Override // p766mb.InterfaceC20601a
    /* JADX INFO: renamed from: b */
    public final boolean mo27161b(Context context) {
        TelephonyManager telephonyManagerM27158c;
        int simState;
        return (context == null || (telephonyManagerM27158c = InterfaceC20601a.m27158c(context)) == null || (simState = telephonyManagerM27158c.getSimState()) == 0 || simState == 1) ? false : true;
    }

    @Override // p766mb.InterfaceC20601a
    /* JADX INFO: renamed from: d */
    public final String mo27162d(Context context) {
        NetworkInfo activeNetworkInfo;
        if (context != null) {
            if (mo27160a(context)) {
                return "WiFi";
            }
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            Network activeNetwork = connectivityManager.getActiveNetwork();
            NetworkCapabilities networkCapabilities = activeNetwork != null ? connectivityManager.getNetworkCapabilities(activeNetwork) : null;
            if (networkCapabilities != null && networkCapabilities.hasTransport(4)) {
                return "VPN";
            }
            ConnectivityManager connectivityManager2 = (ConnectivityManager) context.getSystemService("connectivity");
            Network activeNetwork2 = connectivityManager2.getActiveNetwork();
            NetworkCapabilities networkCapabilities2 = activeNetwork2 != null ? connectivityManager2.getNetworkCapabilities(activeNetwork2) : null;
            if (networkCapabilities2 != null && networkCapabilities2.hasTransport(3)) {
                return "Ethernet";
            }
            if (mo27163e(context) && (activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo()) != null && activeNetworkInfo.isConnected()) {
                int subtype = activeNetworkInfo.getSubtype();
                if (subtype == 20) {
                    return "5G";
                }
                switch (subtype) {
                    case 1:
                    case 2:
                    case 4:
                    case 7:
                    case 11:
                        return "2G";
                    case 3:
                    case 5:
                    case 6:
                    case 8:
                    case 9:
                    case 10:
                    case 12:
                    case 14:
                    case 15:
                        return "3G";
                    case 13:
                        return "4G";
                    default:
                        return "";
                }
            }
        }
        return "";
    }

    @Override // p766mb.InterfaceC20601a
    /* JADX INFO: renamed from: e */
    public final boolean mo27163e(Context context) {
        ConnectivityManager connectivityManager;
        Network activeNetwork;
        NetworkCapabilities networkCapabilities;
        Objects.toString(context);
        if (context == null || (connectivityManager = (ConnectivityManager) context.getSystemService("connectivity")) == null || (activeNetwork = connectivityManager.getActiveNetwork()) == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) == null) {
            return false;
        }
        return m27166i(context, networkCapabilities) && networkCapabilities.hasTransport(0);
    }

    @Override // p766mb.InterfaceC20601a
    /* JADX INFO: renamed from: g */
    public final boolean mo27164g(Context context) {
        Network activeNetwork;
        NetworkCapabilities networkCapabilities;
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (connectivityManager == null || (activeNetwork = connectivityManager.getActiveNetwork()) == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) == null) {
            return false;
        }
        return m27166i(context, networkCapabilities) && (networkCapabilities.hasTransport(0) || networkCapabilities.hasTransport(1) || networkCapabilities.hasTransport(3));
    }

    @Override // p766mb.InterfaceC20601a
    /* JADX INFO: renamed from: h */
    public final boolean mo27165h(Context context) {
        this.f66840a.getClass();
        C19981l.m26525g(context, "context");
        return (MediaPlaybackPreferences.getInstance().getUseCellularData(context) && mo27163e(context)) || mo27160a(context);
    }

    /* JADX INFO: renamed from: i */
    public final boolean m27166i(Context context, NetworkCapabilities networkCapabilities) {
        C1878n.m3122e();
        if (C4604f.m6906a()) {
            return networkCapabilities.hasCapability(12);
        }
        this.f66840a.getClass();
        C19981l.m26525g(context, "context");
        C4446c.m6770h().m26788n();
        C4446c.m6770h().m26787m();
        boolean zHasCapability = networkCapabilities.hasCapability(16);
        networkCapabilities.hasCapability(12);
        networkCapabilities.hasCapability(19);
        return zHasCapability && networkCapabilities.hasCapability(12) && networkCapabilities.hasCapability(19);
    }
}
