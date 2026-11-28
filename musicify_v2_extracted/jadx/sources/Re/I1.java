package Re;

import J3.C1344j;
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
import com.google.android.gms.internal.measurement.C4697t5;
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
import p283ne.C5538m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class I1 extends AbstractC1932j0 {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public boolean f17415H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public C2007y1 f17416L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final AtomicLong f17417M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public long f17418Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final t4 f17419T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public boolean f17420U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public C1919g2 f17421V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public U1 f17422W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public C1904d2 f17423X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final G5.m f17424Y;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C1973r2 f17425c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public E1 f17426d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final CopyOnWriteArraySet f17427e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f17428f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AtomicReference<String> f17429g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f17430h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f17431j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f17432k;
    public C1889a2 l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public W1 f17433x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public PriorityQueue<O3> f17434y;

    public I1(R0 r10) {
        super(r10);
        this.f17427e = new CopyOnWriteArraySet();
        this.f17430h = new Object();
        this.f17431j = false;
        this.f17432k = 1;
        this.f17420U = true;
        this.f17424Y = new G5.m(this);
        this.f17429g = new AtomicReference<>();
        this.f17416L = C2007y1.f18228c;
        this.f17418Q = -1L;
        this.f17417M = new AtomicLong(0L);
        this.f17419T = new t4(r10);
    }

    public static void u(I1 i10, C2007y1 c2007y1, long j10, boolean z10, boolean z11) {
        i10.g();
        i10.n();
        C2007y1 c2007y1S = i10.d().s();
        long j11 = i10.f17418Q;
        int i11 = c2007y1.f18230b;
        if (j10 <= j11 && C2007y1.h(c2007y1S.f18230b, i11)) {
            i10.j().f17996x.a(c2007y1, "Dropped out-of-date consent setting, proposed settings");
            return;
        }
        C2001x0 c2001x0D = i10.d();
        c2001x0D.g();
        if (!C2007y1.h(i11, c2001x0D.q().getInt("consent_source", 100))) {
            C1947m0 c1947m0J = i10.j();
            c1947m0J.f17996x.a(Integer.valueOf(i11), "Lower precedence consent source ignored, proposed source");
            return;
        }
        SharedPreferences.Editor editorEdit = c2001x0D.q().edit();
        editorEdit.putString("consent_settings", c2007y1.l());
        editorEdit.putInt("consent_source", i11);
        editorEdit.apply();
        i10.j().f17987H.a(c2007y1, "Setting storage consent(FE)");
        i10.f17418Q = j10;
        R0 r10 = i10.f18141a;
        K2 k2D = C1344j.d(r10);
        if (k2D.y() && k2D.e().n0() < 241200) {
            K2 k2D2 = C1344j.d(r10);
            if (k2D2.x()) {
                k2D2.t(new N1(k2D2, 1, k2D2.B(false)));
            }
        } else {
            K2 k2D3 = C1344j.d(r10);
            N2 n10 = new N2();
            n10.f17489a = k2D3;
            k2D3.t(n10);
        }
        if (z11) {
            r10.s().s(new AtomicReference<>());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0052, code lost:
    
        if (r1 > 500) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0082, code lost:
    
        if (r2 > 500) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void A(java.lang.String r15, java.lang.String r16, android.os.Bundle r17, boolean r18, boolean r19, long r20) {
        /*
            Method dump skipped, instruction units count: 437
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Re.I1.A(java.lang.String, java.lang.String, android.os.Bundle, boolean, boolean, long):void");
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0021  */
    public final void B(String str, String str2, Object obj, boolean z10, long j10) {
        int iA0;
        int length;
        String str3 = str == null ? "app" : str;
        if (z10) {
            iA0 = e().a0(str2);
        } else {
            o4 o4VarE = e();
            if (!o4VarE.i0("user property", str2)) {
                iA0 = 6;
            } else if (!o4VarE.X("user property", F1.f17244b, null, str2)) {
                iA0 = 15;
            } else if (o4VarE.Q(24, "user property", str2)) {
                iA0 = 0;
            } else {
                iA0 = 6;
            }
        }
        G5.m mVar = this.f17424Y;
        R0 r10 = this.f18141a;
        if (iA0 != 0) {
            e();
            String strX = o4.x(24, str2, true);
            length = str2 != null ? str2.length() : 0;
            r10.t();
            o4.A(mVar, null, iA0, "_ev", strX, length);
            return;
        }
        if (obj == null) {
            k().r(new RunnableC1914f2(this, str3, str2, null, j10));
            return;
        }
        int iM = e().m(obj, str2);
        if (iM == 0) {
            Object objG0 = e().g0(obj, str2);
            if (objG0 != null) {
                k().r(new RunnableC1914f2(this, str3, str2, objG0, j10));
                return;
            }
            return;
        }
        e();
        String strX2 = o4.x(24, str2, true);
        length = ((obj instanceof String) || (obj instanceof CharSequence)) ? String.valueOf(obj).length() : 0;
        r10.t();
        o4.A(mVar, null, iM, "_ev", strX2, length);
    }

    @TargetApi(30)
    public final PriorityQueue<O3> C() {
        if (this.f17434y == null) {
            this.f17434y = new PriorityQueue<>(Comparator.comparing(new K1(), new J1(0)));
        }
        return this.f17434y;
    }

    public final void D() {
        g();
        n();
        R0 r10 = this.f18141a;
        if (r10.l()) {
            Boolean boolQ = r10.f17595g.q("google_analytics_deferred_deep_link_enabled");
            if (boolQ != null && boolQ.booleanValue()) {
                j().f17997y.b("Deferred Deep Link feature enabled.");
                O0 o0K = k();
                R1 r11 = new R1();
                r11.f17604a = this;
                o0K.r(r11);
            }
            K2 k2D = C1344j.d(r10);
            k4 k4VarB = k2D.B(true);
            k2D.f18141a.p().q(3, new byte[0]);
            k2D.t(new C1(k2D, 1, k4VarB));
            this.f17420U = false;
            C2001x0 c2001x0D = d();
            c2001x0D.g();
            String string = c2001x0D.q().getString("previous_os_version", null);
            c2001x0D.f18141a.n().h();
            String str = Build.VERSION.RELEASE;
            if (!TextUtils.isEmpty(str) && !str.equals(string)) {
                SharedPreferences.Editor editorEdit = c2001x0D.q().edit();
                editorEdit.putString("previous_os_version", str);
                editorEdit.apply();
            }
            if (TextUtils.isEmpty(string)) {
                return;
            }
            r10.n().h();
            if (string.equals(str)) {
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("_po", string);
            K("auto", "_ou", bundle);
        }
    }

    public final void E() {
        R0 r10 = this.f18141a;
        if (!(r10.f17583a.getApplicationContext() instanceof Application) || this.f17425c == null) {
            return;
        }
        ((Application) r10.f17583a.getApplicationContext()).unregisterActivityLifecycleCallbacks(this.f17425c);
    }

    public final void F() {
        C4697t5.a();
        if (this.f18141a.f17595g.r(null, I.f17339V0)) {
            if (k().t()) {
                j().f17991f.b("Cannot get trigger URIs from analytics worker thread");
                return;
            }
            if (C1906e.g()) {
                j().f17991f.b("Cannot get trigger URIs from main thread");
                return;
            }
            n();
            j().f17987H.b("Getting trigger URIs (FE)");
            AtomicReference atomicReference = new AtomicReference();
            O0 o0K = k();
            L1 l10 = new L1();
            l10.f17471a = this;
            l10.f17472b = atomicReference;
            o0K.n(atomicReference, 10000L, "get trigger URIs", l10);
            List list = (List) atomicReference.get();
            if (list == null) {
                j().f17991f.b("Timed out waiting for get trigger URIs");
                return;
            }
            O0 o0K2 = k();
            O1 o10 = new O1();
            o10.f17498a = this;
            o10.f17499b = list;
            o0K2.r(o10);
        }
    }

    public final void G() {
        String str;
        String str2;
        I3 i10;
        I3 i11;
        g();
        j().f17997y.b("Handle tcf update.");
        SharedPreferences sharedPreferencesP = d().p();
        HashMap map = new HashMap();
        S<Boolean> s10 = I.f17380k1;
        if (s10.a(null).booleanValue()) {
            K3 k10 = new K3(sharedPreferencesP);
            com.google.android.gms.internal.measurement.P2 p8 = com.google.android.gms.internal.measurement.P2.IAB_TCF_PURPOSE_STORE_AND_ACCESS_INFORMATION_ON_A_DEVICE;
            Uf.m0 m0Var = k10.f17455b;
            com.google.android.gms.internal.measurement.O2 o10 = (com.google.android.gms.internal.measurement.O2) m0Var.get(p8);
            com.google.android.gms.internal.measurement.P2 p10 = com.google.android.gms.internal.measurement.P2.IAB_TCF_PURPOSE_CREATE_A_PERSONALISED_ADS_PROFILE;
            com.google.android.gms.internal.measurement.O2 o11 = (com.google.android.gms.internal.measurement.O2) m0Var.get(p10);
            com.google.android.gms.internal.measurement.P2 p11 = com.google.android.gms.internal.measurement.P2.IAB_TCF_PURPOSE_SELECT_PERSONALISED_ADS;
            com.google.android.gms.internal.measurement.O2 o12 = (com.google.android.gms.internal.measurement.O2) m0Var.get(p11);
            str = "1";
            com.google.android.gms.internal.measurement.P2 p12 = com.google.android.gms.internal.measurement.P2.IAB_TCF_PURPOSE_MEASURE_AD_PERFORMANCE;
            com.google.android.gms.internal.measurement.O2 o13 = (com.google.android.gms.internal.measurement.O2) m0Var.get(p12);
            str2 = "0";
            Uf.G.a aVarA = Uf.G.a();
            aVarA.d("Version", "2");
            aVarA.d("VendorConsent", k10.f17465m ? str : str2);
            aVarA.d("VendorLegitimateInterest", k10.f17466n ? str : str2);
            aVarA.d("gdprApplies", k10.f17460g == 1 ? str : str2);
            aVarA.d("EnableAdvertiserConsentMode", k10.f17459f == 1 ? str : str2);
            aVarA.d("PolicyVersion", String.valueOf(k10.f17461h));
            aVarA.d("CmpSdkID", String.valueOf(k10.f17458e));
            aVarA.d("PurposeOneTreatment", k10.f17462i == 1 ? str : str2);
            aVarA.d("PublisherCC", k10.f17463j);
            aVarA.d("PublisherRestrictions1", String.valueOf(o10 != null ? o10.a() : com.google.android.gms.internal.measurement.O2.PURPOSE_RESTRICTION_UNDEFINED.a()));
            aVarA.d("PublisherRestrictions3", String.valueOf(o11 != null ? o11.a() : com.google.android.gms.internal.measurement.O2.PURPOSE_RESTRICTION_UNDEFINED.a()));
            aVarA.d("PublisherRestrictions4", String.valueOf(o12 != null ? o12.a() : com.google.android.gms.internal.measurement.O2.PURPOSE_RESTRICTION_UNDEFINED.a()));
            aVarA.d("PublisherRestrictions7", String.valueOf(o13 != null ? o13.a() : com.google.android.gms.internal.measurement.O2.PURPOSE_RESTRICTION_UNDEFINED.a()));
            String strE = k10.e(p8);
            String strE2 = k10.e(p10);
            String strE3 = k10.e(p11);
            String strE4 = k10.e(p12);
            Fi.i.c("Purpose1", strE);
            Fi.i.c("Purpose3", strE2);
            Fi.i.c("Purpose4", strE3);
            Fi.i.c("Purpose7", strE4);
            i10 = new I3(aVarA.f(Uf.m0.j(4, new Object[]{"Purpose1", strE, "Purpose3", strE2, "Purpose4", strE3, "Purpose7", strE4}, null)).f(Uf.m0.j(5, new Object[]{"AuthorizePurpose1", k10.h(p8) ? str : str2, "AuthorizePurpose3", k10.h(p10) ? str : str2, "AuthorizePurpose4", k10.h(p11) ? str : str2, "AuthorizePurpose7", k10.h(p12) ? str : str2, "PurposeDiagnostics", new String(k10.f17457d)}, null)).c());
        } else {
            str = "1";
            str2 = "0";
            String strD = K3.d(sharedPreferencesP, "IABTCF_VendorConsents");
            if (!"".equals(strD) && strD.length() > 754) {
                map.put("GoogleConsent", String.valueOf(strD.charAt(754)));
            }
            int iA = K3.a(sharedPreferencesP, "IABTCF_gdprApplies");
            if (iA != -1) {
                map.put("gdprApplies", String.valueOf(iA));
            }
            int iA2 = K3.a(sharedPreferencesP, "IABTCF_EnableAdvertiserConsentMode");
            if (iA2 != -1) {
                map.put("EnableAdvertiserConsentMode", String.valueOf(iA2));
            }
            int iA3 = K3.a(sharedPreferencesP, "IABTCF_PolicyVersion");
            if (iA3 != -1) {
                map.put("PolicyVersion", String.valueOf(iA3));
            }
            String strD2 = K3.d(sharedPreferencesP, "IABTCF_PurposeConsents");
            if (!"".equals(strD2)) {
                map.put("PurposeConsents", strD2);
            }
            int iA4 = K3.a(sharedPreferencesP, "IABTCF_CmpSdkID");
            if (iA4 != -1) {
                map.put("CmpSdkID", String.valueOf(iA4));
            }
            i10 = new I3(map);
        }
        j().f17987H.a(i10, "Tcf preferences read");
        R0 r10 = this.f18141a;
        boolean zR = r10.f17595g.r(null, s10);
        p384se.a aVar = r10.f17572H;
        if (!zR) {
            if (d().n(i10)) {
                Bundle bundleA = i10.a();
                j().f17987H.a(bundleA, "Consent generated from Tcf");
                if (bundleA != Bundle.EMPTY) {
                    aVar.getClass();
                    v(bundleA, -30, System.currentTimeMillis());
                }
                Bundle bundle = new Bundle();
                bundle.putString("_tcfd", i10.b());
                K("auto", "_tcf", bundle);
                return;
            }
            return;
        }
        C2001x0 c2001x0D = d();
        c2001x0D.g();
        String string = c2001x0D.q().getString("stored_tcf_param", "");
        HashMap map2 = new HashMap();
        if (TextUtils.isEmpty(string)) {
            i11 = new I3(map2);
        } else {
            for (String str3 : string.split(";")) {
                String[] strArrSplit = str3.split("=");
                if (strArrSplit.length >= 2 && K3.f17453o.contains(strArrSplit[0])) {
                    map2.put(strArrSplit[0], strArrSplit[1]);
                }
            }
            i11 = new I3(map2);
        }
        if (d().n(i10)) {
            Bundle bundleA2 = i10.a();
            j().f17987H.a(bundleA2, "Consent generated from Tcf");
            if (bundleA2 != Bundle.EMPTY) {
                aVar.getClass();
                v(bundleA2, -30, System.currentTimeMillis());
            }
            Bundle bundle2 = new Bundle();
            HashMap map3 = i11.f17438a;
            String str4 = (map3.isEmpty() || ((String) map3.get("Version")) != null) ? str2 : str;
            Bundle bundleA3 = i10.a();
            Bundle bundleA4 = i11.a();
            bundle2.putString("_tcfm", str4.concat((bundleA3.size() == bundleA4.size() && Objects.equals(bundleA3.getString("ad_storage"), bundleA4.getString("ad_storage")) && Objects.equals(bundleA3.getString("ad_personalization"), bundleA4.getString("ad_personalization")) && Objects.equals(bundleA3.getString("ad_user_data"), bundleA4.getString("ad_user_data"))) ? str2 : str));
            String str5 = (String) i10.f17438a.get("PurposeDiagnostics");
            if (TextUtils.isEmpty(str5)) {
                str5 = "200000";
            }
            bundle2.putString("_tcfd2", str5);
            bundle2.putString("_tcfd", i10.b());
            K("auto", "_tcf", bundle2);
        }
    }

    @TargetApi(30)
    public final void H() {
        O3 o3Poll;
        Z4.a aVarS0;
        g();
        this.f17415H = false;
        if (C().isEmpty() || this.f17431j || (o3Poll = C().poll()) == null || (aVarS0 = e().s0()) == null) {
            return;
        }
        this.f17431j = true;
        C1957o0 c1957o0 = j().f17987H;
        String str = o3Poll.f17504a;
        c1957o0.a(str, "Registering trigger URI");
        Zf.q<Unit> qVarB = aVarS0.b(Uri.parse(str));
        if (qVarB != null) {
            qVarB.o(new Zf.m.a(qVarB, new X1(this, o3Poll)), new Y1(this));
        } else {
            this.f17431j = false;
            C().add(o3Poll);
        }
    }

    public final void I() {
        I1 i10;
        g();
        String strA = d().f18184H.a();
        R0 r10 = this.f18141a;
        if (strA == null) {
            i10 = this;
        } else if ("unset".equals(strA)) {
            r10.f17572H.getClass();
            i10 = this;
            i10.q(System.currentTimeMillis(), null, "app", "_npa");
        } else {
            i10 = this;
            Long lValueOf = Long.valueOf("true".equals(strA) ? 1L : 0L);
            r10.f17572H.getClass();
            i10.q(System.currentTimeMillis(), lValueOf, "app", "_npa");
        }
        if (r10.i() && i10.f17420U) {
            i10.j().f17997y.b("Recording app launch after enabling measurement for the first time (FE)");
            i10.D();
            i10.l().f17192e.a();
            i10.k().r(new RunnableC1986u0(i10, 1));
            return;
        }
        i10.j().f17997y.b("Updating Scion state (FE)");
        K2 k2S = r10.s();
        k2S.g();
        k2S.n();
        k2S.t(new RunnableC1915f3(k2S, k2S.B(true)));
    }

    public final void J(String str) {
        this.f17429g.set(str);
    }

    public final void K(String str, String str2, Bundle bundle) {
        g();
        this.f18141a.f17572H.getClass();
        p(System.currentTimeMillis(), bundle, str, str2);
    }

    @Override // Re.AbstractC1932j0
    public final boolean m() {
        return false;
    }

    public final void p(long j10, Bundle bundle, String str, String str2) {
        g();
        y(str, str2, j10, bundle, true, this.f17426d == null || o4.m0(str2), true);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x004c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:18:0x004e  */
    public final void q(long j10, Object obj, String str, String str2) {
        C5538m.e(str);
        C5538m.e(str2);
        g();
        n();
        if ("allow_personalized_ads".equals(str2)) {
            if (obj instanceof String) {
                String str3 = (String) obj;
                if (!TextUtils.isEmpty(str3)) {
                    long j11 = "false".equals(str3.toLowerCase(Locale.ENGLISH)) ? 1L : 0L;
                    obj = Long.valueOf(j11);
                    d().f18184H.b(j11 == 1 ? "true" : "false");
                } else if (obj == null) {
                    d().f18184H.b("unset");
                }
                str2 = "_npa";
            } else if (obj == null) {
                d().f18184H.b("unset");
                str2 = "_npa";
            }
            j().f17987H.c("Setting user property(FE)", "non_personalized_ads(_npa)", obj);
        }
        Object obj2 = obj;
        String str4 = str2;
        R0 r10 = this.f18141a;
        if (!r10.i()) {
            j().f17987H.b("User property not set since app measurement is disabled");
            return;
        }
        if (r10.l()) {
            i4 i4Var = new i4(j10, obj2, str4, str);
            K2 k2D = C1344j.d(r10);
            C1907e0 c1907e0P = k2D.f18141a.p();
            c1907e0P.getClass();
            Parcel parcelObtain = Parcel.obtain();
            boolean zQ = false;
            i4Var.writeToParcel(parcelObtain, 0);
            byte[] bArrMarshall = parcelObtain.marshall();
            parcelObtain.recycle();
            if (bArrMarshall.length > 131072) {
                c1907e0P.j().f17992g.b("User property too long for local database. Sending directly to service");
            } else {
                zQ = c1907e0P.q(1, bArrMarshall);
            }
            k2D.t(new W2(k2D, k2D.B(true), zQ, i4Var));
        }
    }

    public final void r(C2005y c2005y, boolean z10) {
        O5.a aVar = new O5.a(this, 2, c2005y);
        if (!z10) {
            k().r(aVar);
        } else {
            g();
            aVar.run();
        }
    }

    public final void s(C2007y1 c2007y1) {
        g();
        boolean z10 = (c2007y1.i(C2007y1.a.ANALYTICS_STORAGE) && c2007y1.i(C2007y1.a.AD_STORAGE)) || this.f18141a.s().x();
        R0 r10 = this.f18141a;
        O0 o10 = r10.f17601k;
        R0.h(o10);
        o10.g();
        if (z10 != r10.f17592e0) {
            R0 r11 = this.f18141a;
            O0 o11 = r11.f17601k;
            R0.h(o11);
            o11.g();
            r11.f17592e0 = z10;
            C2001x0 c2001x0D = d();
            c2001x0D.g();
            Boolean boolValueOf = c2001x0D.q().contains("measurement_enabled_from_api") ? Boolean.valueOf(c2001x0D.q().getBoolean("measurement_enabled_from_api", true)) : null;
            if (!z10 || boolValueOf == null || boolValueOf.booleanValue()) {
                x(Boolean.valueOf(z10), false);
            }
        }
    }

    public final void t(C2007y1 c2007y1, boolean z10) {
        boolean z11;
        boolean z12;
        boolean z13;
        C2007y1 c2007y2;
        n();
        int i10 = c2007y1.f18230b;
        if (i10 != -10) {
            A1 a10 = c2007y1.f18229a.get(C2007y1.a.AD_STORAGE);
            if (a10 == null) {
                a10 = A1.UNINITIALIZED;
            }
            A1 a11 = A1.UNINITIALIZED;
            if (a10 == a11) {
                A1 a12 = c2007y1.f18229a.get(C2007y1.a.ANALYTICS_STORAGE);
                if (a12 == null) {
                    a12 = a11;
                }
                if (a12 == a11) {
                    j().l.b("Ignoring empty consent settings");
                    return;
                }
            }
        }
        synchronized (this.f17430h) {
            try {
                z11 = false;
                if (C2007y1.h(i10, this.f17416L.f18230b)) {
                    C2007y1 c2007y3 = this.f17416L;
                    EnumMap<C2007y1.a, A1> enumMap = c2007y1.f18229a;
                    C2007y1.a[] aVarArr = (C2007y1.a[]) enumMap.keySet().toArray(new C2007y1.a[0]);
                    int length = aVarArr.length;
                    int i11 = 0;
                    while (true) {
                        if (i11 >= length) {
                            z12 = false;
                            break;
                        }
                        C2007y1.a aVar = aVarArr[i11];
                        A1 a13 = enumMap.get(aVar);
                        A1 a14 = c2007y3.f18229a.get(aVar);
                        A1 a15 = A1.DENIED;
                        if (a13 == a15 && a14 != a15) {
                            z12 = true;
                            break;
                        }
                        i11++;
                    }
                    C2007y1.a aVar2 = C2007y1.a.ANALYTICS_STORAGE;
                    if (c2007y1.i(aVar2) && !this.f17416L.i(aVar2)) {
                        z11 = true;
                    }
                    c2007y1 = c2007y1.j(this.f17416L);
                    this.f17416L = c2007y1;
                    z13 = z11;
                    z11 = true;
                } else {
                    z12 = false;
                    z13 = false;
                }
                c2007y2 = c2007y1;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (!z11) {
            j().f17996x.a(c2007y2, "Ignoring lower-priority consent settings, proposed settings");
            return;
        }
        long andIncrement = this.f17417M.getAndIncrement();
        if (z12) {
            J(null);
            RunnableC1969q2 runnableC1969q2 = new RunnableC1969q2(this, c2007y2, andIncrement, z13);
            if (!z10) {
                k().s(runnableC1969q2);
                return;
            } else {
                g();
                runnableC1969q2.run();
                return;
            }
        }
        RunnableC1964p2 runnableC1964p2 = new RunnableC1964p2(this, c2007y2, andIncrement, z13);
        if (z10) {
            g();
            runnableC1964p2.run();
        } else if (i10 == 30 || i10 == -10) {
            k().s(runnableC1964p2);
        } else {
            k().r(runnableC1964p2);
        }
    }

    public final void v(Bundle bundle, int i10, long j10) {
        Object obj;
        String string;
        n();
        C2007y1 c2007y1 = C2007y1.f18228c;
        C2007y1.a[] aVarArr = EnumC2012z1.STORAGE.zzd;
        int length = aVarArr.length;
        int i11 = 0;
        while (true) {
            obj = null;
            if (i11 >= length) {
                break;
            }
            C2007y1.a aVar = aVarArr[i11];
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
            j().l.a(obj, "Ignoring invalid consent setting");
            j().l.b("Valid consent values are 'granted', 'denied'");
        }
        boolean zT = k().t();
        C2007y1 c2007y1B = C2007y1.b(i10, bundle);
        Iterator<A1> it = c2007y1B.f18229a.values().iterator();
        while (it.hasNext()) {
            if (it.next() != A1.UNINITIALIZED) {
                t(c2007y1B, zT);
                break;
            }
        }
        C2005y c2005yA = C2005y.a(i10, bundle);
        Iterator<A1> it2 = c2005yA.f18222e.values().iterator();
        while (it2.hasNext()) {
            if (it2.next() != A1.UNINITIALIZED) {
                r(c2005yA, zT);
                break;
            }
        }
        Boolean boolC = C2005y.c(bundle);
        if (boolC != null) {
            String str = i10 == -30 ? "tcf" : "app";
            if (zT) {
                q(j10, boolC.toString(), str, "allow_personalized_ads");
            } else {
                B(str, "allow_personalized_ads", boolC.toString(), false, j10);
            }
        }
    }

    public final void w(Bundle bundle, long j10) {
        C5538m.h(bundle);
        Bundle bundle2 = new Bundle(bundle);
        if (!TextUtils.isEmpty(bundle2.getString("app_id"))) {
            j().f17994j.b("Package name should be null when calling setConditionalUserProperty");
        }
        bundle2.remove("app_id");
        B3.h.s(bundle2, "app_id", String.class, null);
        B3.h.s(bundle2, TtmlNode.ATTR_TTS_ORIGIN, String.class, null);
        B3.h.s(bundle2, "name", String.class, null);
        B3.h.s(bundle2, "value", Object.class, null);
        B3.h.s(bundle2, "trigger_event_name", String.class, null);
        B3.h.s(bundle2, "trigger_timeout", Long.class, 0L);
        B3.h.s(bundle2, "timed_out_event_name", String.class, null);
        B3.h.s(bundle2, "timed_out_event_params", Bundle.class, null);
        B3.h.s(bundle2, "triggered_event_name", String.class, null);
        B3.h.s(bundle2, "triggered_event_params", Bundle.class, null);
        B3.h.s(bundle2, "time_to_live", Long.class, 0L);
        B3.h.s(bundle2, "expired_event_name", String.class, null);
        B3.h.s(bundle2, "expired_event_params", Bundle.class, null);
        C5538m.e(bundle2.getString("name"));
        C5538m.e(bundle2.getString(TtmlNode.ATTR_TTS_ORIGIN));
        C5538m.h(bundle2.get("value"));
        bundle2.putLong("creation_timestamp", j10);
        String string = bundle2.getString("name");
        Object obj = bundle2.get("value");
        int iA0 = e().a0(string);
        R0 r10 = this.f18141a;
        if (iA0 != 0) {
            C1947m0 c1947m0J = j();
            c1947m0J.f17991f.a(r10.f17603y.g(string), "Invalid conditional user property name");
            return;
        }
        if (e().m(obj, string) != 0) {
            C1947m0 c1947m0J2 = j();
            c1947m0J2.f17991f.c("Invalid conditional user property value", r10.f17603y.g(string), obj);
            return;
        }
        Object objG0 = e().g0(obj, string);
        if (objG0 == null) {
            C1947m0 c1947m0J3 = j();
            c1947m0J3.f17991f.c("Unable to normalize conditional user property value", r10.f17603y.g(string), obj);
            return;
        }
        B3.h.t(bundle2, objG0);
        long j11 = bundle2.getLong("trigger_timeout");
        if (!TextUtils.isEmpty(bundle2.getString("trigger_event_name")) && (j11 > 15552000000L || j11 < 1)) {
            C1947m0 c1947m0J4 = j();
            c1947m0J4.f17991f.c("Invalid conditional user property timeout", r10.f17603y.g(string), Long.valueOf(j11));
            return;
        }
        long j12 = bundle2.getLong("time_to_live");
        if (j12 <= 15552000000L && j12 >= 1) {
            k().r(new RunnableC1924h2(this, bundle2));
            return;
        }
        C1947m0 c1947m0J5 = j();
        c1947m0J5.f17991f.c("Invalid conditional user property time to live", r10.f17603y.g(string), Long.valueOf(j12));
    }

    public final void x(Boolean bool, boolean z10) {
        g();
        n();
        j().f17997y.a(bool, "Setting app measurement enabled (FE)");
        C2001x0 c2001x0D = d();
        c2001x0D.g();
        SharedPreferences.Editor editorEdit = c2001x0D.q().edit();
        if (bool != null) {
            editorEdit.putBoolean("measurement_enabled", bool.booleanValue());
        } else {
            editorEdit.remove("measurement_enabled");
        }
        editorEdit.apply();
        if (z10) {
            C2001x0 c2001x0D2 = d();
            c2001x0D2.g();
            SharedPreferences.Editor editorEdit2 = c2001x0D2.q().edit();
            if (bool != null) {
                editorEdit2.putBoolean("measurement_enabled_from_api", bool.booleanValue());
            } else {
                editorEdit2.remove("measurement_enabled_from_api");
            }
            editorEdit2.apply();
        }
        R0 r10 = this.f18141a;
        O0 o10 = r10.f17601k;
        R0.h(o10);
        o10.g();
        if (r10.f17592e0 || !(bool == null || bool.booleanValue())) {
            I();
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
    public final void y(String str, String str2, long j10, Bundle bundle, boolean z10, boolean z11, boolean z12) {
        long j11;
        boolean zB;
        boolean z13;
        R0 r10;
        long j12;
        long j13;
        ArrayList arrayList;
        R0 r11;
        ArrayList arrayList2;
        int size;
        int i10;
        int i11;
        Bundle bundleT;
        String str3;
        Bundle bundle2;
        C1907e0 c1907e0P;
        byte[] bArrMarshall;
        boolean zQ;
        Iterator it;
        String str4;
        Object obj;
        Bundle[] bundleArr;
        int length;
        I1 i12 = this;
        String str5 = str;
        C5538m.e(str5);
        C5538m.h(bundle);
        i12.g();
        i12.n();
        R0 r12 = i12.f18141a;
        if (!r12.i()) {
            i12.j().f17997y.b("Event not sent since app measurement is disabled");
            return;
        }
        List<String> list = r12.o().f17722k;
        if (list != null && !list.contains(str2)) {
            i12.j().f17997y.c("Dropping non-safelisted event. event name, origin", str2, str5);
            return;
        }
        if (!i12.f17428f) {
            i12.f17428f = true;
            try {
                boolean z14 = r12.f17591e;
                Context context = r12.f17583a;
                try {
                    (!z14 ? Class.forName("com.google.android.gms.tagmanager.TagManagerService", true, context.getClassLoader()) : Class.forName("com.google.android.gms.tagmanager.TagManagerService")).getDeclaredMethod("initialize", Context.class).invoke(null, context);
                } catch (Exception e10) {
                    i12.j().f17994j.a(e10, "Failed to invoke Tag Manager's initialize() method");
                }
            } catch (ClassNotFoundException unused) {
                i12.j().f17996x.b("Tag Manager is not found and thus will not be used");
            }
        }
        boolean zEquals = Constants.ScionAnalytics.EVENT_FIREBASE_CAMPAIGN.equals(str2);
        p384se.a aVar = r12.f17572H;
        if (zEquals && bundle.containsKey("gclid")) {
            String string = bundle.getString("gclid");
            aVar.getClass();
            i12.q(System.currentTimeMillis(), string, "auto", "_lgclid");
        }
        if (z10 && !o4.f18043k[0].equals(str2)) {
            i12.e().D(bundle, i12.d().f18196b0.a());
        }
        C1912f0 c1912f0 = r12.f17603y;
        G5.m mVar = i12.f17424Y;
        if (!z12 && !"_iap".equals(str2)) {
            o4 o4Var = r12.f17602x;
            R0.g(o4Var);
            int i13 = 2;
            if (o4Var.i0("event", str2)) {
                if (!o4Var.X("event", D1.f17220b, D1.f17221c, str2)) {
                    i13 = 13;
                } else if (o4Var.Q(40, "event", str2)) {
                    i13 = 0;
                }
            }
            if (i13 != 0) {
                i12.j().f17993h.a(c1912f0.c(str2), "Invalid public event name. Event will not be logged (FE)");
                r12.t();
                String strX = o4.x(40, str2, true);
                length = str2 != null ? str2.length() : 0;
                r12.t();
                o4.A(mVar, null, i13, "_ev", strX, length);
                return;
            }
        }
        D2 d2P = i12.i().p(false);
        if (d2P != null && !bundle.containsKey("_sc")) {
            d2P.f17228d = true;
        }
        o4.z(d2P, bundle, z10 && !z12);
        boolean zEquals2 = "am".equals(str5);
        boolean zM0 = o4.m0(str2);
        if (z10 && i12.f17426d != null && !zM0 && !zEquals2) {
            i12.j().f17997y.c("Passing event to registered event handler (FE)", c1912f0.c(str2), c1912f0.b(bundle));
            C5538m.h(i12.f17426d);
            AppMeasurementDynamiteService.b bVar = (AppMeasurementDynamiteService.b) i12.f17426d;
            bVar.getClass();
            try {
                bVar.f54216a.m1(j10, bundle, str5, str2);
                return;
            } catch (RemoteException e11) {
                R0 r13 = AppMeasurementDynamiteService.this.f54212f;
                if (r13 != null) {
                    C1947m0 c1947m0 = r13.f17600j;
                    R0.h(c1947m0);
                    c1947m0.f17994j.a(e11, "Event interceptor threw exception");
                    return;
                }
                return;
            }
        }
        if (r12.l()) {
            int iN = i12.e().n(str2);
            if (iN != 0) {
                i12.j().f17993h.a(c1912f0.c(str2), "Invalid event name. Event will not be logged (FE)");
                i12.e();
                String strX2 = o4.x(40, str2, true);
                length = str2 != null ? str2.length() : 0;
                r12.t();
                o4.A(mVar, null, iN, "_ev", strX2, length);
                return;
            }
            String str6 = "_o";
            Bundle bundleU = i12.e().u(str2, bundle, Collections.unmodifiableList(Arrays.asList("_o", "_sn", "_sc", "_si")), z12);
            C5538m.h(bundleU);
            if (i12.i().p(false) == null || !"_ae".equals(str2)) {
                j11 = 0;
            } else {
                H3 h3 = i12.l().f17193f;
                h3.f17295d.f18141a.f17572H.getClass();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                j11 = 0;
                long j14 = jElapsedRealtime - h3.f17293b;
                h3.f17293b = jElapsedRealtime;
                if (j14 > 0) {
                    i12.e().C(bundleU, j14);
                }
            }
            if (!"auto".equals(str5) && "_ssr".equals(str2)) {
                o4 o4VarE = i12.e();
                String string2 = bundleU.getString("_ffr");
                int i14 = p384se.g.f75684a;
                if (string2 == null || string2.trim().isEmpty()) {
                    string2 = null;
                } else if (string2 != null) {
                    string2 = string2.trim();
                }
                if (Objects.equals(string2, o4VarE.d().f18193Y.a())) {
                    o4VarE.j().f17997y.b("Not logging duplicate session_start_with_rollout event");
                    return;
                }
                o4VarE.d().f18193Y.b(string2);
            } else if ("_ae".equals(str2)) {
                String strA = i12.e().d().f18193Y.a();
                if (!TextUtils.isEmpty(strA)) {
                    bundleU.putString("_ffr", strA);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(bundleU);
            Bundle[] bundleArr2 = null;
            if (r12.f17595g.r(null, I.f17350a1)) {
                B3 b3L = i12.l();
                b3L.g();
                zB = b3L.f17191d;
            } else {
                zB = i12.d().f18190V.b();
            }
            if (i12.d().f18187Q.a() > j11) {
                z13 = true;
                r10 = r12;
                j12 = j10;
                if (i12.d().m(j12) && zB) {
                    i12.j().f17987H.b("Current session is expired, remove the session number, ID, and engagement time");
                    aVar.getClass();
                    bundleArr2 = null;
                    zEquals2 = zEquals2;
                    aVar = aVar;
                    j13 = j11;
                    arrayList = arrayList3;
                    i12.q(System.currentTimeMillis(), null, "auto", "_sid");
                    aVar.getClass();
                    q(System.currentTimeMillis(), null, "auto", "_sno");
                    aVar.getClass();
                    q(System.currentTimeMillis(), null, "auto", "_se");
                    i12 = this;
                    i12.d().f18188T.b(j13);
                }
                if (bundleU.getLong("extend_session", j13) == 1) {
                    i12.j().f17987H.b("EXTEND_SESSION param attached: initiate a new session or extend the current active session");
                    r11 = r10;
                    B3 b10 = r11.l;
                    R0.e(b10);
                    b10.f17192e.b(j12);
                } else {
                    r11 = r10;
                }
                arrayList2 = new ArrayList(bundleU.keySet());
                Collections.sort(arrayList2);
                size = arrayList2.size();
                i10 = 0;
                while (i10 < size) {
                    Object obj2 = arrayList2.get(i10);
                    i10++;
                    str4 = (String) obj2;
                    if (str4 != null) {
                        i12.e();
                        obj = bundleU.get(str4);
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
                            bundleU.putParcelableArray(str4, bundleArr);
                        }
                    }
                }
                i11 = 0;
                while (i11 < arrayList.size()) {
                    ArrayList arrayList5 = arrayList;
                    bundleT = (Bundle) arrayList5.get(i11);
                    if (i11 != 0) {
                        str3 = "_ep";
                    } else {
                        str3 = str2;
                    }
                    bundleT.putString(str6, str5);
                    if (z11) {
                        bundleT = i12.e().t(bundleT);
                    }
                    bundle2 = bundleT;
                    String str7 = str6;
                    G g10 = new G(str3, new F(bundle2), str5, j12);
                    K2 k2S = r11.s();
                    k2S.getClass();
                    k2S.g();
                    k2S.n();
                    c1907e0P = k2S.f18141a.p();
                    c1907e0P.getClass();
                    Parcel parcelObtain = Parcel.obtain();
                    g10.writeToParcel(parcelObtain, 0);
                    bArrMarshall = parcelObtain.marshall();
                    parcelObtain.recycle();
                    if (bArrMarshall.length > 131072) {
                        c1907e0P.j().f17992g.b("Event is too long for local database. Sending event directly to service");
                        zQ = false;
                    } else {
                        zQ = c1907e0P.q(0, bArrMarshall);
                    }
                    k2S.t(new RunnableC1925h3(k2S, k2S.B(z13), zQ, g10));
                    if (!zEquals2) {
                        it = i12.f17427e.iterator();
                        while (it.hasNext()) {
                            ((H1) it.next()).a(j10, new Bundle(bundle2), str, str2);
                        }
                    }
                    i11++;
                    j12 = j10;
                    str6 = str7;
                    arrayList = arrayList5;
                    z13 = true;
                    str5 = str;
                }
                if (i12.i().p(false) == null && "_ae".equals(str2)) {
                    B3 b3L2 = i12.l();
                    aVar.getClass();
                    b3L2.f17193f.a(SystemClock.elapsedRealtime(), true, true);
                    return;
                }
            }
            z13 = true;
            r10 = r12;
            j12 = j10;
            j13 = j11;
            arrayList = arrayList3;
            if (bundleU.getLong("extend_session", j13) == 1) {
                i12.j().f17987H.b("EXTEND_SESSION param attached: initiate a new session or extend the current active session");
                r11 = r10;
                B3 b11 = r11.l;
                R0.e(b11);
                b11.f17192e.b(j12);
            } else {
                r11 = r10;
            }
            arrayList2 = new ArrayList(bundleU.keySet());
            Collections.sort(arrayList2);
            size = arrayList2.size();
            i10 = 0;
            while (i10 < size) {
                Object obj3 = arrayList2.get(i10);
                i10++;
                str4 = (String) obj3;
                if (str4 != null) {
                    i12.e();
                    obj = bundleU.get(str4);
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
                        bundleU.putParcelableArray(str4, bundleArr);
                    }
                }
            }
            i11 = 0;
            while (i11 < arrayList.size()) {
                ArrayList arrayList7 = arrayList;
                bundleT = (Bundle) arrayList7.get(i11);
                if (i11 != 0) {
                    str3 = "_ep";
                } else {
                    str3 = str2;
                }
                bundleT.putString(str6, str5);
                if (z11) {
                    bundleT = i12.e().t(bundleT);
                }
                bundle2 = bundleT;
                String str8 = str6;
                G g11 = new G(str3, new F(bundle2), str5, j12);
                K2 k2S2 = r11.s();
                k2S2.getClass();
                k2S2.g();
                k2S2.n();
                c1907e0P = k2S2.f18141a.p();
                c1907e0P.getClass();
                Parcel parcelObtain2 = Parcel.obtain();
                g11.writeToParcel(parcelObtain2, 0);
                bArrMarshall = parcelObtain2.marshall();
                parcelObtain2.recycle();
                if (bArrMarshall.length > 131072) {
                    c1907e0P.j().f17992g.b("Event is too long for local database. Sending event directly to service");
                    zQ = false;
                } else {
                    zQ = c1907e0P.q(0, bArrMarshall);
                }
                k2S2.t(new RunnableC1925h3(k2S2, k2S2.B(z13), zQ, g11));
                if (!zEquals2) {
                    it = i12.f17427e.iterator();
                    while (it.hasNext()) {
                        ((H1) it.next()).a(j10, new Bundle(bundle2), str, str2);
                    }
                }
                i11++;
                j12 = j10;
                str6 = str8;
                arrayList = arrayList7;
                z13 = true;
                str5 = str;
            }
            if (i12.i().p(false) == null) {
            }
        }
    }

    public final void z(String str, String str2, Bundle bundle) {
        this.f18141a.f17572H.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        C5538m.e(str);
        Bundle bundle2 = new Bundle();
        bundle2.putString("name", str);
        bundle2.putLong("creation_timestamp", jCurrentTimeMillis);
        if (str2 != null) {
            bundle2.putString("expired_event_name", str2);
            bundle2.putBundle("expired_event_params", bundle);
        }
        k().r(new RunnableC1939k2(this, bundle2));
    }
}
