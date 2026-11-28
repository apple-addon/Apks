package p658gc;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.text.Html;
import android.text.Spanned;
import android.view.View;
import androidx.fragment.app.ActivityC9033t;
import androidx.fragment.app.C8990H;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.amplify.AmplifyRedeemCodeFragment;
import com.apple.android.music.commerce.fragments.C11378b;
import com.apple.android.music.utils.ExtensionsKt;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;
import p177I6.C2282P;
import p262M9.C3671p;
import p712ja.C19465u0;
import p766mb.C20602b;
import p766mb.InterfaceC20601a;

/* JADX INFO: renamed from: gc.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C18715d {

    /* JADX INFO: renamed from: g */
    public static C18715d f60266g;

    /* JADX INFO: renamed from: a */
    public final C18716e f60267a;

    /* JADX INFO: renamed from: b */
    public final Object f60268b = new Object();

    /* JADX INFO: renamed from: c */
    public final Object f60269c = new Object();

    /* JADX INFO: renamed from: d */
    public final Object f60270d = new Object();

    /* JADX INFO: renamed from: e */
    public final AtomicReference<c> f60271e = new AtomicReference<>();

    /* JADX INFO: renamed from: f */
    public final AtomicReference<c> f60272f = new AtomicReference<>();

    /* JADX INFO: renamed from: gc.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements View.OnClickListener {
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            C19465u0.m25831m(null);
        }
    }

    /* JADX INFO: renamed from: gc.d$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Context f60273a;

        public b(Context context) {
            this.f60273a = context;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            C19465u0.m25831m(null);
            C3671p.m5684a(this.f60273a, R.id.settings_cellular_data);
        }
    }

    /* JADX INFO: renamed from: gc.d$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public final boolean f60274a;

        /* JADX INFO: renamed from: b */
        public final long f60275b;

        public c(long j10, boolean z10) {
            this.f60274a = z10;
            this.f60275b = j10;
        }
    }

    public C18715d() {
        C18716e c18716e = new C18716e();
        c18716e.f60276a = false;
        this.f60267a = c18716e;
    }

    /* JADX INFO: renamed from: a */
    public static String m24826a(Context context) {
        if (InterfaceC20601a.m27158c(context) == null || InterfaceC20601a.m27158c(context).getNetworkOperator() == null || InterfaceC20601a.m27158c(context).getNetworkOperator().isEmpty()) {
            return null;
        }
        InterfaceC20601a.m27158c(context).getNetworkOperator();
        return InterfaceC20601a.m27158c(context).getNetworkOperator();
    }

    /* JADX INFO: renamed from: b */
    public static WifiInfo m24827b(Context context) {
        WifiManager wifiManager = (WifiManager) context.getApplicationContext().getSystemService("wifi");
        if (wifiManager == null || !wifiManager.isWifiEnabled()) {
            return null;
        }
        return wifiManager.getConnectionInfo();
    }

    /* JADX INFO: renamed from: c */
    public static boolean m24828c(Context context) {
        return ((C20602b) InterfaceC20601a.m27159f()).mo27165h(context);
    }

    /* JADX INFO: renamed from: d */
    public static synchronized C18715d m24829d() {
        try {
            if (f60266g == null) {
                f60266g = new C18715d();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f60266g;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m24830e(Context context) {
        return ((C20602b) InterfaceC20601a.m27159f()).mo27163e(context);
    }

    /* JADX INFO: renamed from: f */
    public static boolean m24831f(Context context) {
        return ((C20602b) InterfaceC20601a.m27159f()).mo27164g(context);
    }

    /* JADX INFO: renamed from: g */
    public static boolean m24832g() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        return ((C20602b) InterfaceC20601a.m27159f()).mo27160a(AppleMusicApplication.C10541a.m15193a());
    }

    /* JADX INFO: renamed from: h */
    public static boolean m24833h(Context context) {
        if (!((C20602b) InterfaceC20601a.m27159f()).mo27161b(context)) {
            return false;
        }
        int restrictBackgroundStatus = ((ConnectivityManager) context.getSystemService("connectivity")).getRestrictBackgroundStatus();
        return restrictBackgroundStatus == 2 || restrictBackgroundStatus == 3;
    }

    /* JADX INFO: renamed from: i */
    public static void m24834i(Context context) {
        m24835j(context, -1, null);
    }

    /* JADX INFO: renamed from: j */
    public static void m24835j(Context context, int i10, AmplifyRedeemCodeFragment.C10619a c10619a) {
        String str;
        if (context instanceof ActivityC9033t) {
            ActivityC9033t activityC9033t = (ActivityC9033t) context;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(activityC9033t.getString(R.string.no_internet_dialog_generic));
            if (i10 >= 0) {
                str = "<br><br> " + activityC9033t.getString(R.string.subscription_drm_error_body, Integer.valueOf(i10));
            } else {
                str = "";
            }
            sb2.append(str);
            Spanned spannedFromHtml = Html.fromHtml(sb2.toString());
            String string = activityC9033t.getString(R.string.no_internet_dialog_title);
            ArrayList<C11378b.d> arrayList = new ArrayList<>(1);
            C11378b.c cVarM3638d = C2282P.m3638d(arrayList, new C11378b.d(context.getString(R.string.ok), new ViewOnClickListenerC18713b(c10619a)));
            cVarM3638d.f41407b = spannedFromHtml.toString();
            cVarM3638d.f41408c = arrayList;
            cVarM3638d.f41409d = true;
            cVarM3638d.f41406a = string;
            C11378b c11378bM15723e1 = C11378b.m15723e1(cVarM3638d);
            if (c10619a != null) {
                c11378bM15723e1.f41399a = new DialogInterfaceOnDismissListenerC18714c(c10619a);
            }
            C8990H c8990hM12337M = activityC9033t.m12337M();
            C11378b c11378b = (C11378b) c8990hM12337M.m12158E("b");
            if (c8990hM12337M.m12166Q()) {
                return;
            }
            if (c11378b != null) {
                ExtensionsKt.m19317w(c11378b);
            }
            c11378bM15723e1.show(c8990hM12337M, "b");
            C19465u0.m25831m(null);
        }
    }

    /* JADX INFO: renamed from: k */
    public static void m24836k(Context context) {
        if (context instanceof ActivityC9033t) {
            ActivityC9033t activityC9033t = (ActivityC9033t) context;
            String string = activityC9033t.getString(R.string.connect_to_wifi_title);
            String string2 = activityC9033t.getString(R.string.connect_to_wifi_description);
            ArrayList<C11378b.d> arrayList = new ArrayList<>(2);
            arrayList.add(new C11378b.d(activityC9033t.getString(R.string.ok), new a()));
            C11378b.c cVarM3638d = C2282P.m3638d(arrayList, new C11378b.d(activityC9033t.getString(R.string.settings), new b(context)));
            cVarM3638d.f41406a = string;
            cVarM3638d.f41407b = string2;
            cVarM3638d.f41408c = arrayList;
            cVarM3638d.f41409d = true;
            C11378b.m15723e1(cVarM3638d).show(activityC9033t.m12337M(), "b");
        }
        C19465u0.m25831m(null);
    }
}
