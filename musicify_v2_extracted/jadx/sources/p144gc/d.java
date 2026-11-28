package p144gc;

import I6.P;
import M9.p;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.text.Html;
import android.text.Spanned;
import android.view.View;
import androidx.fragment.app.ActivityC2871t;
import androidx.fragment.app.H;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.amplify.AmplifyRedeemCodeFragment;
import com.apple.android.music.commerce.fragments.C3368b;
import com.apple.android.music.utils.ExtensionsKt;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;
import p202ja.C5143u0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class d {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static d f58709g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f58710a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f58711b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f58712c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f58713d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AtomicReference<c> f58714e = new AtomicReference<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AtomicReference<c> f58715f = new AtomicReference<>();

    /* JADX INFO: compiled from: MusicApp */
    public class a implements View.OnClickListener {
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            C5143u0.m(null);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Context f58716a;

        public b(Context context) {
            this.f58716a = context;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            C5143u0.m(null);
            p.a(this.f58716a, R.id.settings_cellular_data);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f58717a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f58718b;

        public c(long j10, boolean z10) {
            this.f58717a = z10;
            this.f58718b = j10;
        }
    }

    public d() {
        e eVar = new e();
        eVar.f58719a = false;
        this.f58710a = eVar;
    }

    public static String a(Context context) {
        if (p262mb.a.c(context) == null || p262mb.a.c(context).getNetworkOperator() == null || p262mb.a.c(context).getNetworkOperator().isEmpty()) {
            return null;
        }
        p262mb.a.c(context).getNetworkOperator();
        return p262mb.a.c(context).getNetworkOperator();
    }

    public static WifiInfo b(Context context) {
        WifiManager wifiManager = (WifiManager) context.getApplicationContext().getSystemService("wifi");
        if (wifiManager == null || !wifiManager.isWifiEnabled()) {
            return null;
        }
        return wifiManager.getConnectionInfo();
    }

    public static boolean c(Context context) {
        return ((p262mb.b) p262mb.a.f()).h(context);
    }

    public static synchronized d d() {
        try {
            if (f58709g == null) {
                f58709g = new d();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f58709g;
    }

    public static boolean e(Context context) {
        return ((p262mb.b) p262mb.a.f()).e(context);
    }

    public static boolean f(Context context) {
        return ((p262mb.b) p262mb.a.f()).g(context);
    }

    public static boolean g() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        return ((p262mb.b) p262mb.a.f()).a(AppleMusicApplication.a.a());
    }

    public static boolean h(Context context) {
        if (!((p262mb.b) p262mb.a.f()).b(context)) {
            return false;
        }
        int restrictBackgroundStatus = ((ConnectivityManager) context.getSystemService("connectivity")).getRestrictBackgroundStatus();
        return restrictBackgroundStatus == 2 || restrictBackgroundStatus == 3;
    }

    public static void i(Context context) {
        j(context, -1, null);
    }

    public static void j(Context context, int i10, AmplifyRedeemCodeFragment.a aVar) {
        String str;
        if (context instanceof ActivityC2871t) {
            ActivityC2871t activityC2871t = (ActivityC2871t) context;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(activityC2871t.getString(R.string.no_internet_dialog_generic));
            if (i10 >= 0) {
                str = "<br><br> " + activityC2871t.getString(R.string.subscription_drm_error_body, Integer.valueOf(i10));
            } else {
                str = "";
            }
            sb2.append(str);
            Spanned spannedFromHtml = Html.fromHtml(sb2.toString());
            String string = activityC2871t.getString(R.string.no_internet_dialog_title);
            ArrayList<C3368b.d> arrayList = new ArrayList<>(1);
            C3368b.c cVarD = P.d(arrayList, new C3368b.d(context.getString(R.string.ok), new p144gc.b(aVar)));
            cVarD.f40224b = spannedFromHtml.toString();
            cVarD.f40225c = arrayList;
            cVarD.f40226d = true;
            cVarD.f40223a = string;
            C3368b c3368bE1 = C3368b.e1(cVarD);
            if (aVar != null) {
                c3368bE1.f40216a = new p144gc.c(aVar);
            }
            H hM = activityC2871t.M();
            C3368b c3368b = (C3368b) hM.E("b");
            if (hM.Q()) {
                return;
            }
            if (c3368b != null) {
                ExtensionsKt.w(c3368b);
            }
            c3368bE1.show(hM, "b");
            C5143u0.m(null);
        }
    }

    public static void k(Context context) {
        if (context instanceof ActivityC2871t) {
            ActivityC2871t activityC2871t = (ActivityC2871t) context;
            String string = activityC2871t.getString(R.string.connect_to_wifi_title);
            String string2 = activityC2871t.getString(R.string.connect_to_wifi_description);
            ArrayList<C3368b.d> arrayList = new ArrayList<>(2);
            arrayList.add(new C3368b.d(activityC2871t.getString(R.string.ok), new a()));
            C3368b.c cVarD = P.d(arrayList, new C3368b.d(activityC2871t.getString(R.string.settings), new b(context)));
            cVarD.f40223a = string;
            cVarD.f40224b = string2;
            cVarD.f40225c = arrayList;
            cVarD.f40226d = true;
            C3368b.e1(cVarD).show(activityC2871t.M(), "b");
        }
        C5143u0.m(null);
    }
}
