package N8;

import D1.v;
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
import p443vg.A;
import p443vg.u;
import p443vg.z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class i implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13267a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f13268b;

    public /* synthetic */ i(Object obj, int i10) {
        this.f13267a = i10;
        this.f13268b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0184  */
    @Override // java.util.concurrent.Callable
    public final Object call() {
        String subtypeName;
        NetworkInfo activeNetworkInfo;
        switch (this.f13267a) {
            case 0:
                j jVar = (j) this.f13268b;
                jVar.getClass();
                HashMap map = new HashMap();
                map.put("baseVersion", 1);
                map.put("app", j.f13272k);
                map.put("appVersion", j.l);
                map.put("appBuildNumber", j.f13273m);
                map.put("osVersion", Build.VERSION.RELEASE);
                map.put("osBuildNumber", Integer.valueOf(Build.VERSION.SDK_INT));
                map.put("xpSendMethod", "android_metrics");
                map.put("xpPostFrequency", Integer.valueOf(jVar.f13279c.f13296b));
                DisplayMetrics displayMetrics = ((Context) Oc.c.h().a().f2301a).getResources().getDisplayMetrics();
                map.put("screenWidth", Integer.valueOf(displayMetrics.widthPixels));
                map.put("screenHeight", Integer.valueOf(displayMetrics.heightPixels));
                map.put("windowInnerWidth", Integer.valueOf(displayMetrics.widthPixels));
                map.put("windowInnerHeight", Integer.valueOf(displayMetrics.heightPixels));
                map.put("windowOuterWidth", Integer.valueOf(displayMetrics.widthPixels));
                map.put("windowOuterHeight", Integer.valueOf(displayMetrics.heightPixels));
                if (v.e().a().dsid() != 0) {
                    map.put(CarPlaybackEvent.KEY_DSID, Long.valueOf(v.e().a().dsid()));
                }
                Calendar calendar = Calendar.getInstance();
                map.put(CarPlaybackEvent.KEY_TIMEZONE_OFFSET, Integer.valueOf((-(calendar.get(16) + calendar.get(15))) / 60000));
                map.put("isSignedIn", Boolean.valueOf(v.e().a().isLoggedIn()));
                ConnectivityManager connectivityManager = (ConnectivityManager) ((Context) Oc.c.h().a().f2301a).getSystemService("connectivity");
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
                map.put("userType", j.f13276p != null ? "subscribed" : "notSubscribed");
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
                u uVar = ((z) this.f13268b).f77872h;
                uVar.getClass();
                p462wg.i.a();
                A a10 = uVar.f77840c;
                String str2 = a10.f77743a;
                Bg.g gVar = a10.f77744b;
                gVar.getClass();
                boolean z10 = true;
                if (new File(gVar.f1436c, str2).exists()) {
                    Log.isLoggable("FirebaseCrashlytics", 2);
                    String str3 = a10.f77743a;
                    gVar.getClass();
                    new File(gVar.f1436c, str3).delete();
                } else {
                    String strE = uVar.e();
                    if (strE == null || !uVar.f77847j.d(strE)) {
                        z10 = false;
                    }
                }
                return Boolean.valueOf(z10);
        }
    }
}
