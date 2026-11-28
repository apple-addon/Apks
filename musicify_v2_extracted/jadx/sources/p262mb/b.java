package p262mb;

import H1.n;
import Oc.c;
import Pb.f;
import Qj.z0;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;
import com.apple.android.music.playback.preferences.MediaPlaybackPreferences;
import java.util.Objects;
import kotlin.jvm.internal.l;
import p144gc.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class b implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f65188a;

    public b() {
        a aVar = a.f58706a;
        z0.a(c.f65189a);
        this.f65188a = aVar;
    }

    @Override // p262mb.a
    public final boolean a(Context context) {
        ConnectivityManager connectivityManager;
        Network activeNetwork;
        NetworkCapabilities networkCapabilities;
        if (context == null || (connectivityManager = (ConnectivityManager) context.getSystemService("connectivity")) == null || (activeNetwork = connectivityManager.getActiveNetwork()) == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) == null) {
            return false;
        }
        networkCapabilities.hasTransport(1);
        return i(context, networkCapabilities) && networkCapabilities.hasTransport(1);
    }

    @Override // p262mb.a
    public final boolean b(Context context) {
        TelephonyManager telephonyManagerC;
        int simState;
        return (context == null || (telephonyManagerC = a.c(context)) == null || (simState = telephonyManagerC.getSimState()) == 0 || simState == 1) ? false : true;
    }

    @Override // p262mb.a
    public final String d(Context context) {
        NetworkInfo activeNetworkInfo;
        if (context != null) {
            if (a(context)) {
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
            if (e(context) && (activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo()) != null && activeNetworkInfo.isConnected()) {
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

    @Override // p262mb.a
    public final boolean e(Context context) {
        ConnectivityManager connectivityManager;
        Network activeNetwork;
        NetworkCapabilities networkCapabilities;
        Objects.toString(context);
        if (context == null || (connectivityManager = (ConnectivityManager) context.getSystemService("connectivity")) == null || (activeNetwork = connectivityManager.getActiveNetwork()) == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) == null) {
            return false;
        }
        return i(context, networkCapabilities) && networkCapabilities.hasTransport(0);
    }

    @Override // p262mb.a
    public final boolean g(Context context) {
        Network activeNetwork;
        NetworkCapabilities networkCapabilities;
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (connectivityManager == null || (activeNetwork = connectivityManager.getActiveNetwork()) == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) == null) {
            return false;
        }
        return i(context, networkCapabilities) && (networkCapabilities.hasTransport(0) || networkCapabilities.hasTransport(1) || networkCapabilities.hasTransport(3));
    }

    @Override // p262mb.a
    public final boolean h(Context context) {
        this.f65188a.getClass();
        l.g(context, "context");
        return (MediaPlaybackPreferences.getInstance().getUseCellularData(context) && e(context)) || a(context);
    }

    public final boolean i(Context context, NetworkCapabilities networkCapabilities) {
        n.e();
        if (f.a()) {
            return networkCapabilities.hasCapability(12);
        }
        this.f65188a.getClass();
        l.g(context, "context");
        c.h().n();
        c.h().m();
        boolean zHasCapability = networkCapabilities.hasCapability(16);
        networkCapabilities.hasCapability(12);
        networkCapabilities.hasCapability(19);
        return zHasCapability && networkCapabilities.hasCapability(12) && networkCapabilities.hasCapability(19);
    }
}
