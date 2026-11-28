package p282N8;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.Log;
import com.apple.android.music.figarometrics.events.CarPlaybackEvent;
import com.apple.android.music.playback.model.PlaybackSource;
import java.io.File;
import java.util.Calendar;
import java.util.HashMap;
import java.util.concurrent.Callable;
import p038Bg.C0402g;
import p067D1.C0767v;
import p306Oc.C4446c;
import p935wg.C24705i;
import vg.C23763A;
import vg.C23802u;
import vg.C23807z;

/* JADX INFO: renamed from: N8.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class CallableC3937i implements Callable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f13436a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f13437b;

    public /* synthetic */ CallableC3937i(Object obj, int i10) {
        this.f13436a = i10;
        this.f13437b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0184  */
    @Override // java.util.concurrent.Callable
    public final Object call() {
        String subtypeName;
        NetworkInfo activeNetworkInfo;
        switch (this.f13436a) {
            case 0:
                C3938j c3938j = (C3938j) this.f13437b;
                c3938j.getClass();
                HashMap map = new HashMap();
                map.put("baseVersion", 1);
                map.put("app", C3938j.f13441k);
                map.put("appVersion", C3938j.f13442l);
                map.put("appBuildNumber", C3938j.f13443m);
                map.put("osVersion", Build.VERSION.RELEASE);
                map.put("osBuildNumber", Integer.valueOf(Build.VERSION.SDK_INT));
                map.put("xpSendMethod", "android_metrics");
                map.put("xpPostFrequency", Integer.valueOf(c3938j.f13449c.f13466b));
                DisplayMetrics displayMetrics = ((Context) C4446c.m6770h().m26776a().f2300a).getResources().getDisplayMetrics();
                map.put("screenWidth", Integer.valueOf(displayMetrics.widthPixels));
                map.put("screenHeight", Integer.valueOf(displayMetrics.heightPixels));
                map.put("windowInnerWidth", Integer.valueOf(displayMetrics.widthPixels));
                map.put("windowInnerHeight", Integer.valueOf(displayMetrics.heightPixels));
                map.put("windowOuterWidth", Integer.valueOf(displayMetrics.widthPixels));
                map.put("windowOuterHeight", Integer.valueOf(displayMetrics.heightPixels));
                if (C0767v.m1394e().m26791a().dsid() != 0) {
                    map.put(CarPlaybackEvent.KEY_DSID, Long.valueOf(C0767v.m1394e().m26791a().dsid()));
                }
                Calendar calendar = Calendar.getInstance();
                map.put(CarPlaybackEvent.KEY_TIMEZONE_OFFSET, Integer.valueOf((-(calendar.get(16) + calendar.get(15))) / 60000));
                map.put("isSignedIn", Boolean.valueOf(C0767v.m1394e().m26791a().isLoggedIn()));
                ConnectivityManager connectivityManager = (ConnectivityManager) ((Context) C4446c.m6770h().m26776a().f2300a).getSystemService("connectivity");
                if (connectivityManager == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null) {
                    subtypeName = PlaybackSource.UNKNOWN;
                } else {
                    int type = activeNetworkInfo.getType();
                    if (type == 0) {
                        subtypeName = activeNetworkInfo.getSubtypeName();
                    } else if (type != 1) {
                        subtypeName = PlaybackSource.UNKNOWN;
                    } else {
                        subtypeName = activeNetworkInfo.getTypeName();
                    }
                }
                map.put("connection", subtypeName);
                map.put("userType", C3938j.f13446p != null ? "subscribed" : "notSubscribed");
                map.put("os", "android");
                HashMap map2 = new HashMap();
                Boolean bool = Boolean.FALSE;
                map2.put("explicitEnabled", bool);
                map2.put("notificationsEnabled", Boolean.TRUE);
                map.put("displayCriteria", map2);
                map.put("isInternalInstall", bool);
                map.put(CarPlaybackEvent.KEY_HARDWARE_BRAND, Build.MANUFACTURER);
                String str = Build.MODEL;
                if (str != null) {
                    map.put(CarPlaybackEvent.KEY_HARDWARE_FAMILY, null);
                    map.put(CarPlaybackEvent.KEY_HARDWARE_MODEL, str);
                }
                return map;
            default:
                C23802u c23802u = ((C23807z) this.f13437b).f79635h;
                c23802u.getClass();
                C24705i.m30704a();
                C23763A c23763a = c23802u.f79602c;
                String str2 = c23763a.f79505a;
                C0402g c0402g = c23763a.f79506b;
                c0402g.getClass();
                boolean z10 = true;
                if (new File(c0402g.f1424c, str2).exists()) {
                    Log.isLoggable("FirebaseCrashlytics", 2);
                    String str3 = c23763a.f79505a;
                    c0402g.getClass();
                    new File(c0402g.f1424c, str3).delete();
                } else {
                    String strM30165e = c23802u.m30165e();
                    if (strM30165e == null || !c23802u.f79609j.mo2464d(strM30165e)) {
                        z10 = false;
                    }
                }
                return Boolean.valueOf(z10);
        }
    }
}
