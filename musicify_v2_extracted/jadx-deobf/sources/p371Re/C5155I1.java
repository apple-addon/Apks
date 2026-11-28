package p371Re;

import android.annotation.TargetApi;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.gms.internal.measurement.C16931A0;
import com.google.android.gms.internal.measurement.C17256t5;
import com.google.android.gms.internal.measurement.EnumC17031O2;
import com.google.android.gms.internal.measurement.EnumC17038P2;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import com.google.firebase.messaging.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.PriorityQueue;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import ne.C20856m;
import p025B3.C0236h;
import p127Fi.C1443i;
import p135G5.C1557m;
import p195J3.C2505j;
import p299O5.RunnableC4394a;
import p434Uf.AbstractC6767G;
import p434Uf.C6811m0;
import p522Z4.AbstractC8213a;
import p533Zf.C8293m;
import p533Zf.InterfaceFutureC8297q;
import se.C23187a;
import se.C23193g;

/* JADX INFO: renamed from: Re.I1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5155I1 extends AbstractC5297j0 {

    /* JADX INFO: renamed from: H */
    public boolean f17638H;

    /* JADX INFO: renamed from: L */
    public C5387y1 f17639L;

    /* JADX INFO: renamed from: M */
    public final AtomicLong f17640M;

    /* JADX INFO: renamed from: Q */
    public long f17641Q;

    /* JADX INFO: renamed from: T */
    public final C5361t4 f17642T;

    /* JADX INFO: renamed from: U */
    public boolean f17643U;

    /* JADX INFO: renamed from: V */
    public C5281g2 f17644V;

    /* JADX INFO: renamed from: W */
    public SharedPreferencesOnSharedPreferenceChangeListenerC5214U1 f17645W;

    /* JADX INFO: renamed from: X */
    public C5263d2 f17646X;

    /* JADX INFO: renamed from: Y */
    public final C1557m f17647Y;

    /* JADX INFO: renamed from: c */
    public C5347r2 f17648c;

    /* JADX INFO: renamed from: d */
    public InterfaceC5135E1 f17649d;

    /* JADX INFO: renamed from: e */
    public final CopyOnWriteArraySet f17650e;

    /* JADX INFO: renamed from: f */
    public boolean f17651f;

    /* JADX INFO: renamed from: g */
    public final AtomicReference<String> f17652g;

    /* JADX INFO: renamed from: h */
    public final Object f17653h;

    /* JADX INFO: renamed from: j */
    public boolean f17654j;

    /* JADX INFO: renamed from: k */
    public int f17655k;

    /* JADX INFO: renamed from: l */
    public C5245a2 f17656l;

    /* JADX INFO: renamed from: x */
    public C5224W1 f17657x;

    /* JADX INFO: renamed from: y */
    public PriorityQueue<C5187O3> f17658y;

    public C5155I1(C5198R0 c5198r0) {
        super(c5198r0);
        this.f17650e = new CopyOnWriteArraySet();
        this.f17653h = new Object();
        this.f17654j = false;
        this.f17655k = 1;
        this.f17643U = true;
        this.f17647Y = new C1557m(this);
        this.f17652g = new AtomicReference<>();
        this.f17639L = C5387y1.f18464c;
        this.f17641Q = -1L;
        this.f17640M = new AtomicLong(0L);
        this.f17642T = new C5361t4(c5198r0);
    }

    /* JADX INFO: renamed from: u */
    public static void m7458u(C5155I1 c5155i1, C5387y1 c5387y1, long j10, boolean z10, boolean z11) {
        c5155i1.mo7517g();
        c5155i1.m7749n();
        C5387y1 c5387y1M7991s = c5155i1.m7964d().m7991s();
        long j11 = c5155i1.f17641Q;
        int i10 = c5387y1.f18466b;
        if (j10 <= j11 && C5387y1.m8007h(c5387y1M7991s.f18466b, i10)) {
            c5155i1.mo7589j().f18230x.m7867a(c5387y1, "Dropped out-of-date consent setting, proposed settings");
            return;
        }
        C5381x0 c5381x0M7964d = c5155i1.m7964d();
        c5381x0M7964d.mo7517g();
        if (!C5387y1.m8007h(i10, c5381x0M7964d.m7989q().getInt("consent_source", 100))) {
            C5315m0 c5315m0Mo7589j = c5155i1.mo7589j();
            c5315m0Mo7589j.f18230x.m7867a(Integer.valueOf(i10), "Lower precedence consent source ignored, proposed source");
            return;
        }
        SharedPreferences.Editor editorEdit = c5381x0M7964d.m7989q().edit();
        editorEdit.putString("consent_settings", c5387y1.m8012l());
        editorEdit.putInt("consent_source", i10);
        editorEdit.apply();
        c5155i1.mo7589j().f18220H.m7867a(c5387y1, "Setting storage consent(FE)");
        c5155i1.f17641Q = j10;
        C5198R0 c5198r0 = c5155i1.f18376a;
        C5166K2 c5166k2M3998d = C2505j.m3998d(c5198r0);
        if (c5166k2M3998d.m7499y() && c5166k2M3998d.m7965e().m7920n0() < 241200) {
            C5166K2 c5166k2M3998d2 = C2505j.m3998d(c5198r0);
            if (c5166k2M3998d2.m7498x()) {
                c5166k2M3998d2.m7494t(new RunnableC5180N1(c5166k2M3998d2, 1, c5166k2M3998d2.m7489B(false)));
            }
        } else {
            C5166K2 c5166k2M3998d3 = C2505j.m3998d(c5198r0);
            RunnableC5181N2 runnableC5181N2 = new RunnableC5181N2();
            runnableC5181N2.f17714a = c5166k2M3998d3;
            c5166k2M3998d3.m7494t(runnableC5181N2);
        }
        if (z11) {
            c5198r0.m7598s().m7493s(new AtomicReference<>());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0052, code lost:
    
        if (r1 > 500) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0082, code lost:
    
        if (r2 > 500) goto L34;
     */
    /* JADX INFO: renamed from: A */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m7459A(String str, String str2, Bundle bundle, boolean z10, boolean z11, long j10) {
        if (str == null) {
            str = "app";
        }
        String str3 = str;
        Bundle bundle2 = bundle == null ? new Bundle() : bundle;
        if (!Objects.equals(str2, "screen_view")) {
            boolean z12 = !z11 || this.f17649d == null || C5331o4.m7883m0(str2);
            Bundle bundle3 = new Bundle(bundle2);
            for (String str4 : bundle3.keySet()) {
                Object obj = bundle3.get(str4);
                if (obj instanceof Bundle) {
                    bundle3.putBundle(str4, new Bundle((Bundle) obj));
                } else if (obj instanceof Parcelable[]) {
                    Parcelable[] parcelableArr = (Parcelable[]) obj;
                    for (int i10 = 0; i10 < parcelableArr.length; i10++) {
                        if (parcelableArr[i10] instanceof Bundle) {
                            parcelableArr[i10] = new Bundle((Bundle) parcelableArr[i10]);
                        }
                    }
                } else if (obj instanceof List) {
                    List list = (List) obj;
                    for (int i11 = 0; i11 < list.size(); i11++) {
                        Object obj2 = list.get(i11);
                        if (obj2 instanceof Bundle) {
                            list.set(i11, new Bundle((Bundle) obj2));
                        }
                    }
                }
            }
            mo7590k().m7526r(new RunnableC5257c2(this, str3, str2, j10, bundle3, z11, z12, z10));
            return;
        }
        C5141F2 c5141f2M7519i = m7519i();
        synchronized (c5141f2M7519i.f17475x) {
            try {
                if (!c5141f2M7519i.f17474l) {
                    c5141f2M7519i.mo7589j().f18229l.m7868b("Cannot log screen view event when the app is in the background.");
                    return;
                }
                String string = bundle2.getString("screen_name");
                if (string != null) {
                    if (string.length() > 0) {
                        int length = string.length();
                        c5141f2M7519i.f18376a.f17823g.getClass();
                    }
                    c5141f2M7519i.mo7589j().f18229l.m7867a(Integer.valueOf(string.length()), "Invalid screen name length for screen view. Length");
                    return;
                }
                String string2 = bundle2.getString("screen_class");
                if (string2 != null) {
                    if (string2.length() > 0) {
                        int length2 = string2.length();
                        c5141f2M7519i.f18376a.f17823g.getClass();
                    }
                    c5141f2M7519i.mo7589j().f18229l.m7867a(Integer.valueOf(string2.length()), "Invalid screen class length for screen view. Length");
                    return;
                }
                if (string2 == null) {
                    C16931A0 c16931a0 = c5141f2M7519i.f17470g;
                    string2 = c16931a0 != null ? c5141f2M7519i.m7433u(c16931a0.f54825b) : "Activity";
                }
                String str5 = string2;
                C5131D2 c5131d2 = c5141f2M7519i.f17466c;
                if (c5141f2M7519i.f17471h && c5131d2 != null) {
                    c5141f2M7519i.f17471h = false;
                    boolean zEquals = Objects.equals(c5131d2.f17445b, str5);
                    boolean zEquals2 = Objects.equals(c5131d2.f17444a, string);
                    if (zEquals && zEquals2) {
                        c5141f2M7519i.mo7589j().f18229l.m7868b("Ignoring call to log screen view event with duplicate parameters.");
                        return;
                    }
                }
                c5141f2M7519i.mo7589j().f18220H.m7869c("Logging screen view with name, class", string == null ? "null" : string, str5 == null ? "null" : str5);
                C5131D2 c5131d3 = c5141f2M7519i.f17466c == null ? c5141f2M7519i.f17467d : c5141f2M7519i.f17466c;
                C5131D2 c5131d4 = new C5131D2(string, str5, c5141f2M7519i.m7965e().m7924r0(), true, j10);
                c5141f2M7519i.f17466c = c5131d4;
                c5141f2M7519i.f17467d = c5131d3;
                c5141f2M7519i.f17472j = c5131d4;
                c5141f2M7519i.f18376a.f17800H.getClass();
                c5141f2M7519i.mo7590k().m7526r(new RunnableC5136E2(c5141f2M7519i, bundle2, c5131d4, c5131d3, SystemClock.elapsedRealtime()));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0021  */
    /* JADX INFO: renamed from: B */
    public final void m7460B(String str, String str2, Object obj, boolean z10, long j10) {
        int iM7910a0;
        int length;
        String str3 = str == null ? "app" : str;
        if (z10) {
            iM7910a0 = m7965e().m7910a0(str2);
        } else {
            C5331o4 c5331o4M7965e = m7965e();
            if (!c5331o4M7965e.m7915i0("user property", str2)) {
                iM7910a0 = 6;
            } else if (!c5331o4M7965e.m7908X("user property", C5140F1.f17463b, null, str2)) {
                iM7910a0 = 15;
            } else if (c5331o4M7965e.m7906Q(24, "user property", str2)) {
                iM7910a0 = 0;
            } else {
                iM7910a0 = 6;
            }
        }
        C1557m c1557m = this.f17647Y;
        C5198R0 c5198r0 = this.f18376a;
        if (iM7910a0 != 0) {
            m7965e();
            String strM7890x = C5331o4.m7890x(24, str2, true);
            length = str2 != null ? str2.length() : 0;
            c5198r0.m7599t();
            C5331o4.m7871A(c1557m, null, iM7910a0, "_ev", strM7890x, length);
            return;
        }
        if (obj == null) {
            mo7590k().m7526r(new RunnableC5275f2(this, str3, str2, null, j10));
            return;
        }
        int iM7918m = m7965e().m7918m(obj, str2);
        if (iM7918m == 0) {
            Object objM7913g0 = m7965e().m7913g0(obj, str2);
            if (objM7913g0 != null) {
                mo7590k().m7526r(new RunnableC5275f2(this, str3, str2, objM7913g0, j10));
                return;
            }
            return;
        }
        m7965e();
        String strM7890x2 = C5331o4.m7890x(24, str2, true);
        length = ((obj instanceof String) || (obj instanceof CharSequence)) ? String.valueOf(obj).length() : 0;
        c5198r0.m7599t();
        C5331o4.m7871A(c1557m, null, iM7918m, "_ev", strM7890x2, length);
    }

    @TargetApi(30)
    /* JADX INFO: renamed from: C */
    public final PriorityQueue<C5187O3> m7461C() {
        if (this.f17658y == null) {
            this.f17658y = new PriorityQueue<>(Comparator.comparing(new C5165K1(), new C5160J1(0)));
        }
        return this.f17658y;
    }

    /* JADX INFO: renamed from: D */
    public final void m7462D() {
        mo7517g();
        m7749n();
        C5198R0 c5198r0 = this.f18376a;
        if (c5198r0.m7591l()) {
            Boolean boolM7744q = c5198r0.f17823g.m7744q("google_analytics_deferred_deep_link_enabled");
            if (boolM7744q != null && boolM7744q.booleanValue()) {
                mo7589j().f18231y.m7868b("Deferred Deep Link feature enabled.");
                C5184O0 c5184o0Mo7590k = mo7590k();
                RunnableC5199R1 runnableC5199R1 = new RunnableC5199R1();
                runnableC5199R1.f17833a = this;
                c5184o0Mo7590k.m7526r(runnableC5199R1);
            }
            C5166K2 c5166k2M3998d = C2505j.m3998d(c5198r0);
            C5307k4 c5307k4M7489B = c5166k2M3998d.m7489B(true);
            c5166k2M3998d.f18376a.m7595p().m7725q(3, new byte[0]);
            c5166k2M3998d.m7494t(new RunnableC5125C1(c5166k2M3998d, 1, c5307k4M7489B));
            this.f17643U = false;
            C5381x0 c5381x0M7964d = m7964d();
            c5381x0M7964d.mo7517g();
            String string = c5381x0M7964d.m7989q().getString("previous_os_version", null);
            c5381x0M7964d.f18376a.m7593n().m7992h();
            String str = Build.VERSION.RELEASE;
            if (!TextUtils.isEmpty(str) && !str.equals(string)) {
                SharedPreferences.Editor editorEdit = c5381x0M7964d.m7989q().edit();
                editorEdit.putString("previous_os_version", str);
                editorEdit.apply();
            }
            if (TextUtils.isEmpty(string)) {
                return;
            }
            c5198r0.m7593n().m7992h();
            if (string.equals(str)) {
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("_po", string);
            m7469K("auto", "_ou", bundle);
        }
    }

    /* JADX INFO: renamed from: E */
    public final void m7463E() {
        C5198R0 c5198r0 = this.f18376a;
        if (!(c5198r0.f17811a.getApplicationContext() instanceof Application) || this.f17648c == null) {
            return;
        }
        ((Application) c5198r0.f17811a.getApplicationContext()).unregisterActivityLifecycleCallbacks(this.f17648c);
    }

    /* JADX INFO: renamed from: F */
    public final void m7464F() {
        C17256t5.m21730a();
        if (this.f18376a.f17823g.m7745r(null, C5153I.f17560V0)) {
            if (mo7590k().m7528t()) {
                mo7589j().f18224f.m7868b("Cannot get trigger URIs from analytics worker thread");
                return;
            }
            if (C5266e.m7722g()) {
                mo7589j().f18224f.m7868b("Cannot get trigger URIs from main thread");
                return;
            }
            m7749n();
            mo7589j().f18220H.m7868b("Getting trigger URIs (FE)");
            AtomicReference atomicReference = new AtomicReference();
            C5184O0 c5184o0Mo7590k = mo7590k();
            RunnableC5170L1 runnableC5170L1 = new RunnableC5170L1();
            runnableC5170L1.f17696a = this;
            runnableC5170L1.f17697b = atomicReference;
            c5184o0Mo7590k.m7522n(atomicReference, 10000L, "get trigger URIs", runnableC5170L1);
            List list = (List) atomicReference.get();
            if (list == null) {
                mo7589j().f18224f.m7868b("Timed out waiting for get trigger URIs");
                return;
            }
            C5184O0 c5184o0Mo7590k2 = mo7590k();
            RunnableC5185O1 runnableC5185O1 = new RunnableC5185O1();
            runnableC5185O1.f17724a = this;
            runnableC5185O1.f17725b = list;
            c5184o0Mo7590k2.m7526r(runnableC5185O1);
        }
    }

    /* JADX INFO: renamed from: G */
    public final void m7465G() {
        String str;
        String str2;
        C5157I3 c5157i3;
        C5157I3 c5157i4;
        mo7517g();
        mo7589j().f18231y.m7868b("Handle tcf update.");
        SharedPreferences sharedPreferencesM7988p = m7964d().m7988p();
        HashMap map = new HashMap();
        C5202S<Boolean> c5202s = C5153I.f17601k1;
        if (c5202s.m7600a(null).booleanValue()) {
            C5167K3 c5167k3 = new C5167K3(sharedPreferencesM7988p);
            EnumC17038P2 enumC17038P2 = EnumC17038P2.IAB_TCF_PURPOSE_STORE_AND_ACCESS_INFORMATION_ON_A_DEVICE;
            C6811m0 c6811m0 = c5167k3.f17679b;
            EnumC17031O2 enumC17031O2 = (EnumC17031O2) c6811m0.get(enumC17038P2);
            EnumC17038P2 enumC17038P3 = EnumC17038P2.IAB_TCF_PURPOSE_CREATE_A_PERSONALISED_ADS_PROFILE;
            EnumC17031O2 enumC17031O3 = (EnumC17031O2) c6811m0.get(enumC17038P3);
            EnumC17038P2 enumC17038P4 = EnumC17038P2.IAB_TCF_PURPOSE_SELECT_PERSONALISED_ADS;
            EnumC17031O2 enumC17031O4 = (EnumC17031O2) c6811m0.get(enumC17038P4);
            str = "1";
            EnumC17038P2 enumC17038P5 = EnumC17038P2.IAB_TCF_PURPOSE_MEASURE_AD_PERFORMANCE;
            EnumC17031O2 enumC17031O5 = (EnumC17031O2) c6811m0.get(enumC17038P5);
            str2 = "0";
            AbstractC6767G.a aVarM9131a = AbstractC6767G.m9131a();
            aVarM9131a.mo9098d("Version", "2");
            aVarM9131a.mo9098d("VendorConsent", c5167k3.f17690m ? str : str2);
            aVarM9131a.mo9098d("VendorLegitimateInterest", c5167k3.f17691n ? str : str2);
            aVarM9131a.mo9098d("gdprApplies", c5167k3.f17684g == 1 ? str : str2);
            aVarM9131a.mo9098d("EnableAdvertiserConsentMode", c5167k3.f17683f == 1 ? str : str2);
            aVarM9131a.mo9098d("PolicyVersion", String.valueOf(c5167k3.f17685h));
            aVarM9131a.mo9098d("CmpSdkID", String.valueOf(c5167k3.f17682e));
            aVarM9131a.mo9098d("PurposeOneTreatment", c5167k3.f17686i == 1 ? str : str2);
            aVarM9131a.mo9098d("PublisherCC", c5167k3.f17687j);
            aVarM9131a.mo9098d("PublisherRestrictions1", String.valueOf(enumC17031O2 != null ? enumC17031O2.m21219a() : EnumC17031O2.PURPOSE_RESTRICTION_UNDEFINED.m21219a()));
            aVarM9131a.mo9098d("PublisherRestrictions3", String.valueOf(enumC17031O3 != null ? enumC17031O3.m21219a() : EnumC17031O2.PURPOSE_RESTRICTION_UNDEFINED.m21219a()));
            aVarM9131a.mo9098d("PublisherRestrictions4", String.valueOf(enumC17031O4 != null ? enumC17031O4.m21219a() : EnumC17031O2.PURPOSE_RESTRICTION_UNDEFINED.m21219a()));
            aVarM9131a.mo9098d("PublisherRestrictions7", String.valueOf(enumC17031O5 != null ? enumC17031O5.m21219a() : EnumC17031O2.PURPOSE_RESTRICTION_UNDEFINED.m21219a()));
            String strM7505e = c5167k3.m7505e(enumC17038P2);
            String strM7505e2 = c5167k3.m7505e(enumC17038P3);
            String strM7505e3 = c5167k3.m7505e(enumC17038P4);
            String strM7505e4 = c5167k3.m7505e(enumC17038P5);
            C1443i.m2483c("Purpose1", strM7505e);
            C1443i.m2483c("Purpose3", strM7505e2);
            C1443i.m2483c("Purpose4", strM7505e3);
            C1443i.m2483c("Purpose7", strM7505e4);
            c5157i3 = new C5157I3(aVarM9131a.mo9100f(C6811m0.m9199j(4, new Object[]{"Purpose1", strM7505e, "Purpose3", strM7505e2, "Purpose4", strM7505e3, "Purpose7", strM7505e4}, null)).mo9100f(C6811m0.m9199j(5, new Object[]{"AuthorizePurpose1", c5167k3.m7508h(enumC17038P2) ? str : str2, "AuthorizePurpose3", c5167k3.m7508h(enumC17038P3) ? str : str2, "AuthorizePurpose4", c5167k3.m7508h(enumC17038P4) ? str : str2, "AuthorizePurpose7", c5167k3.m7508h(enumC17038P5) ? str : str2, "PurposeDiagnostics", new String(c5167k3.f17681d)}, null)).mo9097c());
        } else {
            str = "1";
            str2 = "0";
            String strM7503d = C5167K3.m7503d(sharedPreferencesM7988p, "IABTCF_VendorConsents");
            if (!"".equals(strM7503d) && strM7503d.length() > 754) {
                map.put("GoogleConsent", String.valueOf(strM7503d.charAt(754)));
            }
            int iM7501a = C5167K3.m7501a(sharedPreferencesM7988p, "IABTCF_gdprApplies");
            if (iM7501a != -1) {
                map.put("gdprApplies", String.valueOf(iM7501a));
            }
            int iM7501a2 = C5167K3.m7501a(sharedPreferencesM7988p, "IABTCF_EnableAdvertiserConsentMode");
            if (iM7501a2 != -1) {
                map.put("EnableAdvertiserConsentMode", String.valueOf(iM7501a2));
            }
            int iM7501a3 = C5167K3.m7501a(sharedPreferencesM7988p, "IABTCF_PolicyVersion");
            if (iM7501a3 != -1) {
                map.put("PolicyVersion", String.valueOf(iM7501a3));
            }
            String strM7503d2 = C5167K3.m7503d(sharedPreferencesM7988p, "IABTCF_PurposeConsents");
            if (!"".equals(strM7503d2)) {
                map.put("PurposeConsents", strM7503d2);
            }
            int iM7501a4 = C5167K3.m7501a(sharedPreferencesM7988p, "IABTCF_CmpSdkID");
            if (iM7501a4 != -1) {
                map.put("CmpSdkID", String.valueOf(iM7501a4));
            }
            c5157i3 = new C5157I3(map);
        }
        mo7589j().f18220H.m7867a(c5157i3, "Tcf preferences read");
        C5198R0 c5198r0 = this.f18376a;
        boolean zM7745r = c5198r0.f17823g.m7745r(null, c5202s);
        C23187a c23187a = c5198r0.f17800H;
        if (!zM7745r) {
            if (m7964d().m7986n(c5157i3)) {
                Bundle bundleM7480a = c5157i3.m7480a();
                mo7589j().f18220H.m7867a(bundleM7480a, "Consent generated from Tcf");
                if (bundleM7480a != Bundle.EMPTY) {
                    c23187a.getClass();
                    m7475v(bundleM7480a, -30, System.currentTimeMillis());
                }
                Bundle bundle = new Bundle();
                bundle.putString("_tcfd", c5157i3.m7481b());
                m7469K("auto", "_tcf", bundle);
                return;
            }
            return;
        }
        C5381x0 c5381x0M7964d = m7964d();
        c5381x0M7964d.mo7517g();
        String string = c5381x0M7964d.m7989q().getString("stored_tcf_param", "");
        HashMap map2 = new HashMap();
        if (TextUtils.isEmpty(string)) {
            c5157i4 = new C5157I3(map2);
        } else {
            for (String str3 : string.split(";")) {
                String[] strArrSplit = str3.split("=");
                if (strArrSplit.length >= 2 && C5167K3.f17677o.contains(strArrSplit[0])) {
                    map2.put(strArrSplit[0], strArrSplit[1]);
                }
            }
            c5157i4 = new C5157I3(map2);
        }
        if (m7964d().m7986n(c5157i3)) {
            Bundle bundleM7480a2 = c5157i3.m7480a();
            mo7589j().f18220H.m7867a(bundleM7480a2, "Consent generated from Tcf");
            if (bundleM7480a2 != Bundle.EMPTY) {
                c23187a.getClass();
                m7475v(bundleM7480a2, -30, System.currentTimeMillis());
            }
            Bundle bundle2 = new Bundle();
            HashMap map3 = c5157i4.f17662a;
            String str4 = (map3.isEmpty() || ((String) map3.get("Version")) != null) ? str2 : str;
            Bundle bundleM7480a3 = c5157i3.m7480a();
            Bundle bundleM7480a4 = c5157i4.m7480a();
            bundle2.putString("_tcfm", str4.concat((bundleM7480a3.size() == bundleM7480a4.size() && Objects.equals(bundleM7480a3.getString("ad_storage"), bundleM7480a4.getString("ad_storage")) && Objects.equals(bundleM7480a3.getString("ad_personalization"), bundleM7480a4.getString("ad_personalization")) && Objects.equals(bundleM7480a3.getString("ad_user_data"), bundleM7480a4.getString("ad_user_data"))) ? str2 : str));
            String str5 = (String) c5157i3.f17662a.get("PurposeDiagnostics");
            if (TextUtils.isEmpty(str5)) {
                str5 = "200000";
            }
            bundle2.putString("_tcfd2", str5);
            bundle2.putString("_tcfd", c5157i3.m7481b());
            m7469K("auto", "_tcf", bundle2);
        }
    }

    @TargetApi(30)
    /* JADX INFO: renamed from: H */
    public final void m7466H() {
        C5187O3 c5187o3Poll;
        AbstractC8213a abstractC8213aM7926s0;
        mo7517g();
        this.f17638H = false;
        if (m7461C().isEmpty() || this.f17654j || (c5187o3Poll = m7461C().poll()) == null || (abstractC8213aM7926s0 = m7965e().m7926s0()) == null) {
            return;
        }
        this.f17654j = true;
        C5327o0 c5327o0 = mo7589j().f18220H;
        String str = c5187o3Poll.f17730a;
        c5327o0.m7867a(str, "Registering trigger URI");
        InterfaceFutureC8297q<Unit> interfaceFutureC8297qMo10753b = abstractC8213aM7926s0.mo10753b(Uri.parse(str));
        if (interfaceFutureC8297qMo10753b != null) {
            interfaceFutureC8297qMo10753b.mo8594o(new C8293m.a(interfaceFutureC8297qMo10753b, new C5229X1(this, c5187o3Poll)), new ExecutorC5234Y1(this));
        } else {
            this.f17654j = false;
            m7461C().add(c5187o3Poll);
        }
    }

    /* JADX INFO: renamed from: I */
    public final void m7467I() {
        C5155I1 c5155i1;
        mo7517g();
        String strM7413a = m7964d().f18419H.m7413a();
        C5198R0 c5198r0 = this.f18376a;
        if (strM7413a == null) {
            c5155i1 = this;
        } else if ("unset".equals(strM7413a)) {
            c5198r0.f17800H.getClass();
            c5155i1 = this;
            c5155i1.m7471q(System.currentTimeMillis(), null, "app", "_npa");
        } else {
            c5155i1 = this;
            Long lValueOf = Long.valueOf("true".equals(strM7413a) ? 1L : 0L);
            c5198r0.f17800H.getClass();
            c5155i1.m7471q(System.currentTimeMillis(), lValueOf, "app", "_npa");
        }
        if (c5198r0.m7588i() && c5155i1.f17643U) {
            c5155i1.mo7589j().f18231y.m7868b("Recording app launch after enabling measurement for the first time (FE)");
            c5155i1.m7462D();
            c5155i1.m7520l().f17411e.m7485a();
            c5155i1.mo7590k().m7526r(new RunnableC5363u0(c5155i1, 1));
            return;
        }
        c5155i1.mo7589j().f18231y.m7868b("Updating Scion state (FE)");
        C5166K2 c5166k2M7598s = c5198r0.m7598s();
        c5166k2M7598s.mo7517g();
        c5166k2M7598s.m7749n();
        c5166k2M7598s.m7494t(new RunnableC5276f3(c5166k2M7598s, c5166k2M7598s.m7489B(true)));
    }

    /* JADX INFO: renamed from: J */
    public final void m7468J(String str) {
        this.f17652g.set(str);
    }

    /* JADX INFO: renamed from: K */
    public final void m7469K(String str, String str2, Bundle bundle) {
        mo7517g();
        this.f18376a.f17800H.getClass();
        m7470p(System.currentTimeMillis(), bundle, str, str2);
    }

    @Override // p371Re.AbstractC5297j0
    /* JADX INFO: renamed from: m */
    public final boolean mo7418m() {
        return false;
    }

    /* JADX INFO: renamed from: p */
    public final void m7470p(long j10, Bundle bundle, String str, String str2) {
        mo7517g();
        m7478y(str, str2, j10, bundle, true, this.f17649d == null || C5331o4.m7883m0(str2), true);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x004c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:18:0x004e  */
    /* JADX INFO: renamed from: q */
    public final void m7471q(long j10, Object obj, String str, String str2) {
        C20856m.m27424e(str);
        C20856m.m27424e(str2);
        mo7517g();
        m7749n();
        if ("allow_personalized_ads".equals(str2)) {
            if (obj instanceof String) {
                String str3 = (String) obj;
                if (!TextUtils.isEmpty(str3)) {
                    long j11 = "false".equals(str3.toLowerCase(Locale.ENGLISH)) ? 1L : 0L;
                    obj = Long.valueOf(j11);
                    m7964d().f18419H.m7414b(j11 == 1 ? "true" : "false");
                } else if (obj == null) {
                    m7964d().f18419H.m7414b("unset");
                }
                str2 = "_npa";
            } else if (obj == null) {
                m7964d().f18419H.m7414b("unset");
                str2 = "_npa";
            }
            mo7589j().f18220H.m7869c("Setting user property(FE)", "non_personalized_ads(_npa)", obj);
        }
        Object obj2 = obj;
        String str4 = str2;
        C5198R0 c5198r0 = this.f18376a;
        if (!c5198r0.m7588i()) {
            mo7589j().f18220H.m7868b("User property not set since app measurement is disabled");
            return;
        }
        if (c5198r0.m7591l()) {
            C5295i4 c5295i4 = new C5295i4(j10, obj2, str4, str);
            C5166K2 c5166k2M3998d = C2505j.m3998d(c5198r0);
            C5267e0 c5267e0M7595p = c5166k2M3998d.f18376a.m7595p();
            c5267e0M7595p.getClass();
            Parcel parcelObtain = Parcel.obtain();
            boolean zM7725q = false;
            c5295i4.writeToParcel(parcelObtain, 0);
            byte[] bArrMarshall = parcelObtain.marshall();
            parcelObtain.recycle();
            if (bArrMarshall.length > 131072) {
                c5267e0M7595p.mo7589j().f18225g.m7868b("User property too long for local database. Sending directly to service");
            } else {
                zM7725q = c5267e0M7595p.m7725q(1, bArrMarshall);
            }
            c5166k2M3998d.m7494t(new RunnableC5225W2(c5166k2M3998d, c5166k2M3998d.m7489B(true), zM7725q, c5295i4));
        }
    }

    /* JADX INFO: renamed from: r */
    public final void m7472r(C5385y c5385y, boolean z10) {
        RunnableC4394a runnableC4394a = new RunnableC4394a(this, 2, c5385y);
        if (!z10) {
            mo7590k().m7526r(runnableC4394a);
        } else {
            mo7517g();
            runnableC4394a.run();
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m7473s(C5387y1 c5387y1) {
        mo7517g();
        boolean z10 = (c5387y1.m8009i(C5387y1.a.ANALYTICS_STORAGE) && c5387y1.m8009i(C5387y1.a.AD_STORAGE)) || this.f18376a.m7598s().m7498x();
        C5198R0 c5198r0 = this.f18376a;
        C5184O0 c5184o0 = c5198r0.f17829k;
        C5198R0.m7584h(c5184o0);
        c5184o0.mo7517g();
        if (z10 != c5198r0.f17820e0) {
            C5198R0 c5198r1 = this.f18376a;
            C5184O0 c5184o1 = c5198r1.f17829k;
            C5198R0.m7584h(c5184o1);
            c5184o1.mo7517g();
            c5198r1.f17820e0 = z10;
            C5381x0 c5381x0M7964d = m7964d();
            c5381x0M7964d.mo7517g();
            Boolean boolValueOf = c5381x0M7964d.m7989q().contains("measurement_enabled_from_api") ? Boolean.valueOf(c5381x0M7964d.m7989q().getBoolean("measurement_enabled_from_api", true)) : null;
            if (!z10 || boolValueOf == null || boolValueOf.booleanValue()) {
                m7477x(Boolean.valueOf(z10), false);
            }
        }
    }

    /* JADX INFO: renamed from: t */
    public final void m7474t(C5387y1 c5387y1, boolean z10) {
        boolean z11;
        boolean z12;
        boolean z13;
        C5387y1 c5387y2;
        m7749n();
        int i10 = c5387y1.f18466b;
        if (i10 != -10) {
            EnumC5115A1 enumC5115A1 = c5387y1.f18465a.get(C5387y1.a.AD_STORAGE);
            if (enumC5115A1 == null) {
                enumC5115A1 = EnumC5115A1.UNINITIALIZED;
            }
            EnumC5115A1 enumC5115A2 = EnumC5115A1.UNINITIALIZED;
            if (enumC5115A1 == enumC5115A2) {
                EnumC5115A1 enumC5115A3 = c5387y1.f18465a.get(C5387y1.a.ANALYTICS_STORAGE);
                if (enumC5115A3 == null) {
                    enumC5115A3 = enumC5115A2;
                }
                if (enumC5115A3 == enumC5115A2) {
                    mo7589j().f18229l.m7868b("Ignoring empty consent settings");
                    return;
                }
            }
        }
        synchronized (this.f17653h) {
            try {
                z11 = false;
                if (C5387y1.m8007h(i10, this.f17639L.f18466b)) {
                    C5387y1 c5387y3 = this.f17639L;
                    EnumMap<C5387y1.a, EnumC5115A1> enumMap = c5387y1.f18465a;
                    C5387y1.a[] aVarArr = (C5387y1.a[]) enumMap.keySet().toArray(new C5387y1.a[0]);
                    int length = aVarArr.length;
                    int i11 = 0;
                    while (true) {
                        if (i11 >= length) {
                            z12 = false;
                            break;
                        }
                        C5387y1.a aVar = aVarArr[i11];
                        EnumC5115A1 enumC5115A4 = enumMap.get(aVar);
                        EnumC5115A1 enumC5115A5 = c5387y3.f18465a.get(aVar);
                        EnumC5115A1 enumC5115A6 = EnumC5115A1.DENIED;
                        if (enumC5115A4 == enumC5115A6 && enumC5115A5 != enumC5115A6) {
                            z12 = true;
                            break;
                        }
                        i11++;
                    }
                    C5387y1.a aVar2 = C5387y1.a.ANALYTICS_STORAGE;
                    if (c5387y1.m8009i(aVar2) && !this.f17639L.m8009i(aVar2)) {
                        z11 = true;
                    }
                    c5387y1 = c5387y1.m8010j(this.f17639L);
                    this.f17639L = c5387y1;
                    z13 = z11;
                    z11 = true;
                } else {
                    z12 = false;
                    z13 = false;
                }
                c5387y2 = c5387y1;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (!z11) {
            mo7589j().f18230x.m7867a(c5387y2, "Ignoring lower-priority consent settings, proposed settings");
            return;
        }
        long andIncrement = this.f17640M.getAndIncrement();
        if (z12) {
            m7468J(null);
            RunnableC5341q2 runnableC5341q2 = new RunnableC5341q2(this, c5387y2, andIncrement, z13);
            if (!z10) {
                mo7590k().m7527s(runnableC5341q2);
                return;
            } else {
                mo7517g();
                runnableC5341q2.run();
                return;
            }
        }
        RunnableC5335p2 runnableC5335p2 = new RunnableC5335p2(this, c5387y2, andIncrement, z13);
        if (z10) {
            mo7517g();
            runnableC5335p2.run();
        } else if (i10 == 30 || i10 == -10) {
            mo7590k().m7527s(runnableC5335p2);
        } else {
            mo7590k().m7526r(runnableC5335p2);
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m7475v(Bundle bundle, int i10, long j10) {
        Object obj;
        String string;
        m7749n();
        C5387y1 c5387y1 = C5387y1.f18464c;
        C5387y1.a[] aVarArr = EnumC5392z1.STORAGE.zzd;
        int length = aVarArr.length;
        int i11 = 0;
        while (true) {
            obj = null;
            if (i11 >= length) {
                break;
            }
            C5387y1.a aVar = aVarArr[i11];
            if (bundle.containsKey(aVar.zze) && (string = bundle.getString(aVar.zze)) != null) {
                if (string.equals("granted")) {
                    obj = Boolean.TRUE;
                } else if (string.equals("denied")) {
                    obj = Boolean.FALSE;
                }
                if (obj == null) {
                    obj = string;
                    break;
                }
            }
            i11++;
        }
        if (obj != null) {
            mo7589j().f18229l.m7867a(obj, "Ignoring invalid consent setting");
            mo7589j().f18229l.m7868b("Valid consent values are 'granted', 'denied'");
        }
        boolean zM7528t = mo7590k().m7528t();
        C5387y1 c5387y1M8002b = C5387y1.m8002b(i10, bundle);
        Iterator<EnumC5115A1> it = c5387y1M8002b.f18465a.values().iterator();
        while (it.hasNext()) {
            if (it.next() != EnumC5115A1.UNINITIALIZED) {
                m7474t(c5387y1M8002b, zM7528t);
                break;
            }
        }
        C5385y c5385yM7994a = C5385y.m7994a(i10, bundle);
        Iterator<EnumC5115A1> it2 = c5385yM7994a.f18458e.values().iterator();
        while (it2.hasNext()) {
            if (it2.next() != EnumC5115A1.UNINITIALIZED) {
                m7472r(c5385yM7994a, zM7528t);
                break;
            }
        }
        Boolean boolM7996c = C5385y.m7996c(bundle);
        if (boolM7996c != null) {
            String str = i10 == -30 ? "tcf" : "app";
            if (zM7528t) {
                m7471q(j10, boolM7996c.toString(), str, "allow_personalized_ads");
            } else {
                m7460B(str, "allow_personalized_ads", boolM7996c.toString(), false, j10);
            }
        }
    }

    /* JADX INFO: renamed from: w */
    public final void m7476w(Bundle bundle, long j10) {
        C20856m.m27427h(bundle);
        Bundle bundle2 = new Bundle(bundle);
        if (!TextUtils.isEmpty(bundle2.getString("app_id"))) {
            mo7589j().f18227j.m7868b("Package name should be null when calling setConditionalUserProperty");
        }
        bundle2.remove("app_id");
        C0236h.m498s(bundle2, "app_id", String.class, null);
        C0236h.m498s(bundle2, TtmlNode.ATTR_TTS_ORIGIN, String.class, null);
        C0236h.m498s(bundle2, "name", String.class, null);
        C0236h.m498s(bundle2, "value", Object.class, null);
        C0236h.m498s(bundle2, "trigger_event_name", String.class, null);
        C0236h.m498s(bundle2, "trigger_timeout", Long.class, 0L);
        C0236h.m498s(bundle2, "timed_out_event_name", String.class, null);
        C0236h.m498s(bundle2, "timed_out_event_params", Bundle.class, null);
        C0236h.m498s(bundle2, "triggered_event_name", String.class, null);
        C0236h.m498s(bundle2, "triggered_event_params", Bundle.class, null);
        C0236h.m498s(bundle2, "time_to_live", Long.class, 0L);
        C0236h.m498s(bundle2, "expired_event_name", String.class, null);
        C0236h.m498s(bundle2, "expired_event_params", Bundle.class, null);
        C20856m.m27424e(bundle2.getString("name"));
        C20856m.m27424e(bundle2.getString(TtmlNode.ATTR_TTS_ORIGIN));
        C20856m.m27427h(bundle2.get("value"));
        bundle2.putLong("creation_timestamp", j10);
        String string = bundle2.getString("name");
        Object obj = bundle2.get("value");
        int iM7910a0 = m7965e().m7910a0(string);
        C5198R0 c5198r0 = this.f18376a;
        if (iM7910a0 != 0) {
            C5315m0 c5315m0Mo7589j = mo7589j();
            c5315m0Mo7589j.f18224f.m7867a(c5198r0.f17832y.m7735g(string), "Invalid conditional user property name");
            return;
        }
        if (m7965e().m7918m(obj, string) != 0) {
            C5315m0 c5315m0Mo7589j2 = mo7589j();
            c5315m0Mo7589j2.f18224f.m7869c("Invalid conditional user property value", c5198r0.f17832y.m7735g(string), obj);
            return;
        }
        Object objM7913g0 = m7965e().m7913g0(obj, string);
        if (objM7913g0 == null) {
            C5315m0 c5315m0Mo7589j3 = mo7589j();
            c5315m0Mo7589j3.f18224f.m7869c("Unable to normalize conditional user property value", c5198r0.f17832y.m7735g(string), obj);
            return;
        }
        C0236h.m499t(bundle2, objM7913g0);
        long j11 = bundle2.getLong("trigger_timeout");
        if (!TextUtils.isEmpty(bundle2.getString("trigger_event_name")) && (j11 > 15552000000L || j11 < 1)) {
            C5315m0 c5315m0Mo7589j4 = mo7589j();
            c5315m0Mo7589j4.f18224f.m7869c("Invalid conditional user property timeout", c5198r0.f17832y.m7735g(string), Long.valueOf(j11));
            return;
        }
        long j12 = bundle2.getLong("time_to_live");
        if (j12 <= 15552000000L && j12 >= 1) {
            mo7590k().m7526r(new RunnableC5287h2(this, bundle2));
            return;
        }
        C5315m0 c5315m0Mo7589j5 = mo7589j();
        c5315m0Mo7589j5.f18224f.m7869c("Invalid conditional user property time to live", c5198r0.f17832y.m7735g(string), Long.valueOf(j12));
    }

    /* JADX INFO: renamed from: x */
    public final void m7477x(Boolean bool, boolean z10) {
        mo7517g();
        m7749n();
        mo7589j().f18231y.m7867a(bool, "Setting app measurement enabled (FE)");
        C5381x0 c5381x0M7964d = m7964d();
        c5381x0M7964d.mo7517g();
        SharedPreferences.Editor editorEdit = c5381x0M7964d.m7989q().edit();
        if (bool != null) {
            editorEdit.putBoolean("measurement_enabled", bool.booleanValue());
        } else {
            editorEdit.remove("measurement_enabled");
        }
        editorEdit.apply();
        if (z10) {
            C5381x0 c5381x0M7964d2 = m7964d();
            c5381x0M7964d2.mo7517g();
            SharedPreferences.Editor editorEdit2 = c5381x0M7964d2.m7989q().edit();
            if (bool != null) {
                editorEdit2.putBoolean("measurement_enabled_from_api", bool.booleanValue());
            } else {
                editorEdit2.remove("measurement_enabled_from_api");
            }
            editorEdit2.apply();
        }
        C5198R0 c5198r0 = this.f18376a;
        C5184O0 c5184o0 = c5198r0.f17829k;
        C5198R0.m7584h(c5184o0);
        c5184o0.mo7517g();
        if (c5198r0.f17820e0 || !(bool == null || bool.booleanValue())) {
            m7467I();
        }
    }

    /* JADX WARN: Code duplicated, block: B:131:0x0381  */
    /* JADX WARN: Code duplicated, block: B:132:0x0399  */
    /* JADX WARN: Code duplicated, block: B:135:0x03ae  */
    /* JADX WARN: Code duplicated, block: B:137:0x03b8  */
    /* JADX WARN: Code duplicated, block: B:139:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:140:0x03ca  */
    /* JADX WARN: Code duplicated, block: B:142:0x03ce  */
    /* JADX WARN: Code duplicated, block: B:143:0x03da  */
    /* JADX WARN: Code duplicated, block: B:145:0x03de  */
    /* JADX WARN: Code duplicated, block: B:146:0x03ed  */
    /* JADX WARN: Code duplicated, block: B:148:0x03f1  */
    /* JADX WARN: Code duplicated, block: B:153:0x03fd  */
    /* JADX WARN: Code duplicated, block: B:155:0x0407  */
    /* JADX WARN: Code duplicated, block: B:156:0x040a  */
    /* JADX WARN: Code duplicated, block: B:159:0x0410  */
    /* JADX WARN: Code duplicated, block: B:162:0x0454  */
    /* JADX WARN: Code duplicated, block: B:164:0x0463  */
    /* JADX WARN: Code duplicated, block: B:167:0x0477  */
    /* JADX WARN: Code duplicated, block: B:170:0x0483 A[LOOP:2: B:168:0x047d->B:170:0x0483, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:186:0x03f4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:187:0x03f4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:189:0x0497 A[SYNTHETIC] */
    /* JADX INFO: renamed from: y */
    public final void m7478y(String str, String str2, long j10, Bundle bundle, boolean z10, boolean z11, boolean z12) {
        long j11;
        boolean zM7979b;
        boolean z13;
        C5198R0 c5198r0;
        long j12;
        long j13;
        ArrayList arrayList;
        C5198R0 c5198r1;
        ArrayList arrayList2;
        int size;
        int i10;
        int i11;
        Bundle bundleM7927t;
        String str3;
        Bundle bundle2;
        C5267e0 c5267e0M7595p;
        byte[] bArrMarshall;
        boolean zM7725q;
        Iterator it;
        String str4;
        Object obj;
        Bundle[] bundleArr;
        int length;
        C5155I1 c5155i1 = this;
        String str5 = str;
        C20856m.m27424e(str5);
        C20856m.m27427h(bundle);
        c5155i1.mo7517g();
        c5155i1.m7749n();
        C5198R0 c5198r2 = c5155i1.f18376a;
        if (!c5198r2.m7588i()) {
            c5155i1.mo7589j().f18231y.m7868b("Event not sent since app measurement is disabled");
            return;
        }
        List<String> list = c5198r2.m7594o().f17951k;
        if (list != null && !list.contains(str2)) {
            c5155i1.mo7589j().f18231y.m7869c("Dropping non-safelisted event. event name, origin", str2, str5);
            return;
        }
        if (!c5155i1.f17651f) {
            c5155i1.f17651f = true;
            try {
                boolean z14 = c5198r2.f17819e;
                Context context = c5198r2.f17811a;
                try {
                    (!z14 ? Class.forName("com.google.android.gms.tagmanager.TagManagerService", true, context.getClassLoader()) : Class.forName("com.google.android.gms.tagmanager.TagManagerService")).getDeclaredMethod("initialize", Context.class).invoke(null, context);
                } catch (Exception e10) {
                    c5155i1.mo7589j().f18227j.m7867a(e10, "Failed to invoke Tag Manager's initialize() method");
                }
            } catch (ClassNotFoundException unused) {
                c5155i1.mo7589j().f18230x.m7868b("Tag Manager is not found and thus will not be used");
            }
        }
        boolean zEquals = Constants.ScionAnalytics.EVENT_FIREBASE_CAMPAIGN.equals(str2);
        C23187a c23187a = c5198r2.f17800H;
        if (zEquals && bundle.containsKey("gclid")) {
            String string = bundle.getString("gclid");
            c23187a.getClass();
            c5155i1.m7471q(System.currentTimeMillis(), string, "auto", "_lgclid");
        }
        if (z10 && !C5331o4.f18278k[0].equals(str2)) {
            c5155i1.m7965e().m7893D(bundle, c5155i1.m7964d().f18431b0.m8018a());
        }
        C5273f0 c5273f0 = c5198r2.f17832y;
        C1557m c1557m = c5155i1.f17647Y;
        if (!z12 && !"_iap".equals(str2)) {
            C5331o4 c5331o4 = c5198r2.f17831x;
            C5198R0.m7583g(c5331o4);
            int i12 = 2;
            if (c5331o4.m7915i0("event", str2)) {
                if (!c5331o4.m7908X("event", C5130D1.f17439b, C5130D1.f17440c, str2)) {
                    i12 = 13;
                } else if (c5331o4.m7906Q(40, "event", str2)) {
                    i12 = 0;
                }
            }
            if (i12 != 0) {
                c5155i1.mo7589j().f18226h.m7867a(c5273f0.m7732c(str2), "Invalid public event name. Event will not be logged (FE)");
                c5198r2.m7599t();
                String strM7890x = C5331o4.m7890x(40, str2, true);
                length = str2 != null ? str2.length() : 0;
                c5198r2.m7599t();
                C5331o4.m7871A(c1557m, null, i12, "_ev", strM7890x, length);
                return;
            }
        }
        C5131D2 c5131d2M7428p = c5155i1.m7519i().m7428p(false);
        if (c5131d2M7428p != null && !bundle.containsKey("_sc")) {
            c5131d2M7428p.f17447d = true;
        }
        C5331o4.m7891z(c5131d2M7428p, bundle, z10 && !z12);
        boolean zEquals2 = "am".equals(str5);
        boolean zM7883m0 = C5331o4.m7883m0(str2);
        if (z10 && c5155i1.f17649d != null && !zM7883m0 && !zEquals2) {
            c5155i1.mo7589j().f18231y.m7869c("Passing event to registered event handler (FE)", c5273f0.m7732c(str2), c5273f0.m7731b(bundle));
            C20856m.m27427h(c5155i1.f17649d);
            AppMeasurementDynamiteService.C17528b c17528b = (AppMeasurementDynamiteService.C17528b) c5155i1.f17649d;
            c17528b.getClass();
            try {
                c17528b.f55661a.mo20752m1(j10, bundle, str5, str2);
                return;
            } catch (RemoteException e11) {
                C5198R0 c5198r3 = AppMeasurementDynamiteService.this.f55657f;
                if (c5198r3 != null) {
                    C5315m0 c5315m0 = c5198r3.f17828j;
                    C5198R0.m7584h(c5315m0);
                    c5315m0.f18227j.m7867a(e11, "Event interceptor threw exception");
                    return;
                }
                return;
            }
        }
        if (c5198r2.m7591l()) {
            int iM7919n = c5155i1.m7965e().m7919n(str2);
            if (iM7919n != 0) {
                c5155i1.mo7589j().f18226h.m7867a(c5273f0.m7732c(str2), "Invalid event name. Event will not be logged (FE)");
                c5155i1.m7965e();
                String strM7890x2 = C5331o4.m7890x(40, str2, true);
                length = str2 != null ? str2.length() : 0;
                c5198r2.m7599t();
                C5331o4.m7871A(c1557m, null, iM7919n, "_ev", strM7890x2, length);
                return;
            }
            String str6 = "_o";
            Bundle bundleM7929u = c5155i1.m7965e().m7929u(str2, bundle, Collections.unmodifiableList(Arrays.asList("_o", "_sn", "_sc", "_si")), z12);
            C20856m.m27427h(bundleM7929u);
            if (c5155i1.m7519i().m7428p(false) == null || !"_ae".equals(str2)) {
                j11 = 0;
            } else {
                C5152H3 c5152h3 = c5155i1.m7520l().f17412f;
                c5152h3.f17516d.f18376a.f17800H.getClass();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                j11 = 0;
                long j14 = jElapsedRealtime - c5152h3.f17514b;
                c5152h3.f17514b = jElapsedRealtime;
                if (j14 > 0) {
                    c5155i1.m7965e().m7892C(bundleM7929u, j14);
                }
            }
            if (!"auto".equals(str5) && "_ssr".equals(str2)) {
                C5331o4 c5331o4M7965e = c5155i1.m7965e();
                String string2 = bundleM7929u.getString("_ffr");
                int i13 = C23193g.f77418a;
                if (string2 == null || string2.trim().isEmpty()) {
                    string2 = null;
                } else if (string2 != null) {
                    string2 = string2.trim();
                }
                if (Objects.equals(string2, c5331o4M7965e.m7964d().f18428Y.m7413a())) {
                    c5331o4M7965e.mo7589j().f18231y.m7868b("Not logging duplicate session_start_with_rollout event");
                    return;
                }
                c5331o4M7965e.m7964d().f18428Y.m7414b(string2);
            } else if ("_ae".equals(str2)) {
                String strM7413a = c5155i1.m7965e().m7964d().f18428Y.m7413a();
                if (!TextUtils.isEmpty(strM7413a)) {
                    bundleM7929u.putString("_ffr", strM7413a);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(bundleM7929u);
            Bundle[] bundleArr2 = null;
            if (c5198r2.f17823g.m7745r(null, C5153I.f17571a1)) {
                C5122B3 c5122b3M7520l = c5155i1.m7520l();
                c5122b3M7520l.mo7517g();
                zM7979b = c5122b3M7520l.f17410d;
            } else {
                zM7979b = c5155i1.m7964d().f18425V.m7979b();
            }
            if (c5155i1.m7964d().f18422Q.m7999a() > j11) {
                z13 = true;
                c5198r0 = c5198r2;
                j12 = j10;
                if (c5155i1.m7964d().m7985m(j12) && zM7979b) {
                    c5155i1.mo7589j().f18220H.m7868b("Current session is expired, remove the session number, ID, and engagement time");
                    c23187a.getClass();
                    bundleArr2 = null;
                    zEquals2 = zEquals2;
                    c23187a = c23187a;
                    j13 = j11;
                    arrayList = arrayList3;
                    c5155i1.m7471q(System.currentTimeMillis(), null, "auto", "_sid");
                    c23187a.getClass();
                    m7471q(System.currentTimeMillis(), null, "auto", "_sno");
                    c23187a.getClass();
                    m7471q(System.currentTimeMillis(), null, "auto", "_se");
                    c5155i1 = this;
                    c5155i1.m7964d().f18423T.m8000b(j13);
                }
                if (bundleM7929u.getLong("extend_session", j13) == 1) {
                    c5155i1.mo7589j().f18220H.m7868b("EXTEND_SESSION param attached: initiate a new session or extend the current active session");
                    c5198r1 = c5198r0;
                    C5122B3 c5122b3 = c5198r1.f17830l;
                    C5198R0.m7582e(c5122b3);
                    c5122b3.f17411e.m7486b(j12);
                } else {
                    c5198r1 = c5198r0;
                }
                arrayList2 = new ArrayList(bundleM7929u.keySet());
                Collections.sort(arrayList2);
                size = arrayList2.size();
                i10 = 0;
                while (i10 < size) {
                    Object obj2 = arrayList2.get(i10);
                    i10++;
                    str4 = (String) obj2;
                    if (str4 != null) {
                        c5155i1.m7965e();
                        obj = bundleM7929u.get(str4);
                        if (obj instanceof Bundle) {
                            bundleArr = new Bundle[]{(Bundle) obj};
                        } else if (obj instanceof Parcelable[]) {
                            Parcelable[] parcelableArr = (Parcelable[]) obj;
                            bundleArr = (Bundle[]) Arrays.copyOf(parcelableArr, parcelableArr.length, Bundle[].class);
                        } else if (obj instanceof ArrayList) {
                            ArrayList arrayList4 = (ArrayList) obj;
                            bundleArr = (Bundle[]) arrayList4.toArray(new Bundle[arrayList4.size()]);
                        } else {
                            bundleArr = bundleArr2;
                        }
                        if (bundleArr != null) {
                            bundleM7929u.putParcelableArray(str4, bundleArr);
                        }
                    }
                }
                i11 = 0;
                while (i11 < arrayList.size()) {
                    ArrayList arrayList5 = arrayList;
                    bundleM7927t = (Bundle) arrayList5.get(i11);
                    if (i11 != 0) {
                        str3 = "_ep";
                    } else {
                        str3 = str2;
                    }
                    bundleM7927t.putString(str6, str5);
                    if (z11) {
                        bundleM7927t = c5155i1.m7965e().m7927t(bundleM7927t);
                    }
                    bundle2 = bundleM7927t;
                    String str7 = str6;
                    C5143G c5143g = new C5143G(str3, new C5138F(bundle2), str5, j12);
                    C5166K2 c5166k2M7598s = c5198r1.m7598s();
                    c5166k2M7598s.getClass();
                    c5166k2M7598s.mo7517g();
                    c5166k2M7598s.m7749n();
                    c5267e0M7595p = c5166k2M7598s.f18376a.m7595p();
                    c5267e0M7595p.getClass();
                    Parcel parcelObtain = Parcel.obtain();
                    c5143g.writeToParcel(parcelObtain, 0);
                    bArrMarshall = parcelObtain.marshall();
                    parcelObtain.recycle();
                    if (bArrMarshall.length > 131072) {
                        c5267e0M7595p.mo7589j().f18225g.m7868b("Event is too long for local database. Sending event directly to service");
                        zM7725q = false;
                    } else {
                        zM7725q = c5267e0M7595p.m7725q(0, bArrMarshall);
                    }
                    c5166k2M7598s.m7494t(new RunnableC5288h3(c5166k2M7598s, c5166k2M7598s.m7489B(z13), zM7725q, c5143g));
                    if (!zEquals2) {
                        it = c5155i1.f17650e.iterator();
                        while (it.hasNext()) {
                            ((InterfaceC5150H1) it.next()).mo7455a(j10, new Bundle(bundle2), str, str2);
                        }
                    }
                    i11++;
                    j12 = j10;
                    str6 = str7;
                    arrayList = arrayList5;
                    z13 = true;
                    str5 = str;
                }
                if (c5155i1.m7519i().m7428p(false) == null && "_ae".equals(str2)) {
                    C5122B3 c5122b3M7520l2 = c5155i1.m7520l();
                    c23187a.getClass();
                    c5122b3M7520l2.f17412f.m7456a(SystemClock.elapsedRealtime(), true, true);
                    return;
                }
            }
            z13 = true;
            c5198r0 = c5198r2;
            j12 = j10;
            j13 = j11;
            arrayList = arrayList3;
            if (bundleM7929u.getLong("extend_session", j13) == 1) {
                c5155i1.mo7589j().f18220H.m7868b("EXTEND_SESSION param attached: initiate a new session or extend the current active session");
                c5198r1 = c5198r0;
                C5122B3 c5122b4 = c5198r1.f17830l;
                C5198R0.m7582e(c5122b4);
                c5122b4.f17411e.m7486b(j12);
            } else {
                c5198r1 = c5198r0;
            }
            arrayList2 = new ArrayList(bundleM7929u.keySet());
            Collections.sort(arrayList2);
            size = arrayList2.size();
            i10 = 0;
            while (i10 < size) {
                Object obj3 = arrayList2.get(i10);
                i10++;
                str4 = (String) obj3;
                if (str4 != null) {
                    c5155i1.m7965e();
                    obj = bundleM7929u.get(str4);
                    if (obj instanceof Bundle) {
                        bundleArr = new Bundle[]{(Bundle) obj};
                    } else if (obj instanceof Parcelable[]) {
                        Parcelable[] parcelableArr2 = (Parcelable[]) obj;
                        bundleArr = (Bundle[]) Arrays.copyOf(parcelableArr2, parcelableArr2.length, Bundle[].class);
                    } else if (obj instanceof ArrayList) {
                        ArrayList arrayList6 = (ArrayList) obj;
                        bundleArr = (Bundle[]) arrayList6.toArray(new Bundle[arrayList6.size()]);
                    } else {
                        bundleArr = bundleArr2;
                    }
                    if (bundleArr != null) {
                        bundleM7929u.putParcelableArray(str4, bundleArr);
                    }
                }
            }
            i11 = 0;
            while (i11 < arrayList.size()) {
                ArrayList arrayList7 = arrayList;
                bundleM7927t = (Bundle) arrayList7.get(i11);
                if (i11 != 0) {
                    str3 = "_ep";
                } else {
                    str3 = str2;
                }
                bundleM7927t.putString(str6, str5);
                if (z11) {
                    bundleM7927t = c5155i1.m7965e().m7927t(bundleM7927t);
                }
                bundle2 = bundleM7927t;
                String str8 = str6;
                C5143G c5143g2 = new C5143G(str3, new C5138F(bundle2), str5, j12);
                C5166K2 c5166k2M7598s2 = c5198r1.m7598s();
                c5166k2M7598s2.getClass();
                c5166k2M7598s2.mo7517g();
                c5166k2M7598s2.m7749n();
                c5267e0M7595p = c5166k2M7598s2.f18376a.m7595p();
                c5267e0M7595p.getClass();
                Parcel parcelObtain2 = Parcel.obtain();
                c5143g2.writeToParcel(parcelObtain2, 0);
                bArrMarshall = parcelObtain2.marshall();
                parcelObtain2.recycle();
                if (bArrMarshall.length > 131072) {
                    c5267e0M7595p.mo7589j().f18225g.m7868b("Event is too long for local database. Sending event directly to service");
                    zM7725q = false;
                } else {
                    zM7725q = c5267e0M7595p.m7725q(0, bArrMarshall);
                }
                c5166k2M7598s2.m7494t(new RunnableC5288h3(c5166k2M7598s2, c5166k2M7598s2.m7489B(z13), zM7725q, c5143g2));
                if (!zEquals2) {
                    it = c5155i1.f17650e.iterator();
                    while (it.hasNext()) {
                        ((InterfaceC5150H1) it.next()).mo7455a(j10, new Bundle(bundle2), str, str2);
                    }
                }
                i11++;
                j12 = j10;
                str6 = str8;
                arrayList = arrayList7;
                z13 = true;
                str5 = str;
            }
            if (c5155i1.m7519i().m7428p(false) == null) {
            }
        }
    }

    /* JADX INFO: renamed from: z */
    public final void m7479z(String str, String str2, Bundle bundle) {
        this.f18376a.f17800H.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        C20856m.m27424e(str);
        Bundle bundle2 = new Bundle();
        bundle2.putString("name", str);
        bundle2.putLong("creation_timestamp", jCurrentTimeMillis);
        if (str2 != null) {
            bundle2.putString("expired_event_name", str2);
            bundle2.putBundle("expired_event_params", bundle);
        }
        mo7590k().m7526r(new RunnableC5305k2(this, bundle2));
    }
}
