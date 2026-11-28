package p371Re;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.AbstractC17254t3;
import com.google.android.gms.internal.measurement.C16930A;
import com.google.android.gms.internal.measurement.C16941B3;
import com.google.android.gms.internal.measurement.C17070U0;
import com.google.android.gms.internal.measurement.C17097Y;
import com.google.android.gms.internal.measurement.C17130c2;
import com.google.android.gms.internal.measurement.C17138d2;
import com.google.android.gms.internal.measurement.C17175i1;
import com.google.android.gms.internal.measurement.C17182j1;
import com.google.android.gms.internal.measurement.C17189k1;
import com.google.android.gms.internal.measurement.C17203m1;
import com.google.android.gms.internal.measurement.C17231q1;
import com.google.android.gms.internal.measurement.C17238r1;
import com.google.android.gms.internal.measurement.C17245s1;
import com.google.android.gms.internal.measurement.C17252t1;
import com.google.android.gms.internal.measurement.C17280x1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import ne.C20856m;
import p108F.C1199a;
import p210Ji.C2932d;
import p315P0.C4569o;

/* JADX INFO: renamed from: Re.G0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5144G0 extends AbstractC5236Y3 implements InterfaceC5308l {

    /* JADX INFO: renamed from: H */
    public final C1199a f17483H;

    /* JADX INFO: renamed from: d */
    public final C1199a f17484d;

    /* JADX INFO: renamed from: e */
    public final C1199a f17485e;

    /* JADX INFO: renamed from: f */
    public final C1199a f17486f;

    /* JADX INFO: renamed from: g */
    public final C1199a f17487g;

    /* JADX INFO: renamed from: h */
    public final C1199a f17488h;

    /* JADX INFO: renamed from: j */
    public final C1199a f17489j;

    /* JADX INFO: renamed from: k */
    public final C5159J0 f17490k;

    /* JADX INFO: renamed from: l */
    public final C2932d f17491l;

    /* JADX INFO: renamed from: x */
    public final C1199a f17492x;

    /* JADX INFO: renamed from: y */
    public final C1199a f17493y;

    public C5144G0(C5259c4 c5259c4) {
        super(c5259c4);
        this.f17484d = new C1199a();
        this.f17485e = new C1199a();
        this.f17486f = new C1199a();
        this.f17487g = new C1199a();
        this.f17488h = new C1199a();
        this.f17492x = new C1199a();
        this.f17493y = new C1199a();
        this.f17483H = new C1199a();
        this.f17489j = new C1199a();
        this.f17490k = new C5159J0(this);
        this.f17491l = new C2932d(this);
    }

    /* JADX INFO: renamed from: q */
    public static C1199a m7435q(C17252t1 c17252t1) {
        C1199a c1199a = new C1199a();
        for (C17280x1 c17280x1 : c17252t1.m21705K()) {
            c1199a.put(c17280x1.m21747t(), c17280x1.m21748u());
        }
        return c1199a;
    }

    /* JADX INFO: renamed from: r */
    public static C5387y1.a m7436r(C17231q1.e eVar) {
        int i10 = C5179N0.f17709b[eVar.ordinal()];
        if (i10 == 1) {
            return C5387y1.a.AD_STORAGE;
        }
        if (i10 == 2) {
            return C5387y1.a.ANALYTICS_STORAGE;
        }
        if (i10 == 3) {
            return C5387y1.a.AD_USER_DATA;
        }
        if (i10 != 4) {
            return null;
        }
        return C5387y1.a.AD_PERSONALIZATION;
    }

    /* JADX INFO: renamed from: A */
    public final boolean m7437A(String str, C5387y1.a aVar) {
        mo7517g();
        m7443G(str);
        C17231q1 c17231q1M7452y = m7452y(str);
        if (c17231q1M7452y == null) {
            return false;
        }
        for (C17231q1.a aVar2 : c17231q1M7452y.m21632v()) {
            if (aVar == m7436r(aVar2.m21638u())) {
                return aVar2.m21637t() == C17231q1.d.GRANTED;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: B */
    public final boolean m7438B(String str, String str2) {
        Boolean bool;
        mo7517g();
        m7443G(str);
        if ("ecommerce_purchase".equals(str2) || "purchase".equals(str2) || "refund".equals(str2)) {
            return true;
        }
        Map map = (Map) this.f17487g.get(str);
        if (map == null || (bool = (Boolean) map.get(str2)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    /* JADX INFO: renamed from: C */
    public final boolean m7439C(String str, String str2) {
        Boolean bool;
        mo7517g();
        m7443G(str);
        if ("1".equals(mo7444c(str, "measurement.upload.blacklist_internal")) && C5331o4.m7883m0(str2)) {
            return true;
        }
        if ("1".equals(mo7444c(str, "measurement.upload.blacklist_public")) && C5331o4.m7884o0(str2)) {
            return true;
        }
        Map map = (Map) this.f17486f.get(str);
        if (map == null || (bool = (Boolean) map.get(str2)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: D */
    public final String m7440D(String str) {
        mo7517g();
        m7443G(str);
        return (String) this.f17492x.get(str);
    }

    /* JADX INFO: renamed from: E */
    public final boolean m7441E(String str) {
        mo7517g();
        m7443G(str);
        C1199a c1199a = this.f17485e;
        return c1199a.get(str) != 0 && ((Set) c1199a.get(str)).contains("app_instance_id");
    }

    /* JADX INFO: renamed from: F */
    public final boolean m7442F(String str) {
        mo7517g();
        m7443G(str);
        C1199a c1199a = this.f17485e;
        if (c1199a.get(str) != 0) {
            return ((Set) c1199a.get(str)).contains("os_version") || ((Set) c1199a.get(str)).contains("device_info");
        }
        return false;
    }

    /* JADX INFO: renamed from: G */
    public final void m7443G(String str) {
        m7639m();
        mo7517g();
        C20856m.m27424e(str);
        C1199a c1199a = this.f17488h;
        if (c1199a.get(str) == 0) {
            C5338q c5338qM7838i0 = m7605i().m7838i0(str);
            C1199a c1199a2 = this.f17483H;
            C1199a c1199a3 = this.f17493y;
            C1199a c1199a4 = this.f17492x;
            C1199a c1199a5 = this.f17484d;
            if (c5338qM7838i0 != null) {
                C17252t1.a aVarM21720p = m7447t(str, c5338qM7838i0.f18296a).m21720p();
                m7448u(str, aVarM21720p);
                c1199a5.put(str, m7435q((C17252t1) aVarM21720p.m21725i()));
                c1199a.put(str, (C17252t1) aVarM21720p.m21725i());
                m7449v(str, (C17252t1) aVarM21720p.m21725i());
                c1199a4.put(str, ((C17252t1) aVarM21720p.f55330b).m21701G());
                c1199a3.put(str, c5338qM7838i0.f18297b);
                c1199a2.put(str, c5338qM7838i0.f18298c);
                return;
            }
            c1199a5.put(str, null);
            this.f17486f.put(str, null);
            this.f17485e.put(str, null);
            this.f17487g.put(str, null);
            c1199a.put(str, null);
            c1199a4.put(str, null);
            c1199a3.put(str, null);
            c1199a2.put(str, null);
            this.f17489j.put(str, null);
        }
    }

    @Override // p371Re.InterfaceC5308l
    /* JADX INFO: renamed from: c */
    public final String mo7444c(String str, String str2) {
        mo7517g();
        m7443G(str);
        Map map = (Map) this.f17484d.get(str);
        if (map != null) {
            return (String) map.get(str2);
        }
        return null;
    }

    @Override // p371Re.AbstractC5236Y3
    /* JADX INFO: renamed from: o */
    public final boolean mo7415o() {
        return false;
    }

    /* JADX INFO: renamed from: p */
    public final long m7445p(String str) {
        String strMo7444c = mo7444c(str, "measurement.account.time_zone_offset_minutes");
        if (TextUtils.isEmpty(strMo7444c)) {
            return 0L;
        }
        try {
            return Long.parseLong(strMo7444c);
        } catch (NumberFormatException e10) {
            C5315m0 c5315m0Mo7589j = mo7589j();
            c5315m0Mo7589j.f18227j.m7869c("Unable to parse timezone offset. appId", C5315m0.m7789m(str), e10);
            return 0L;
        }
    }

    /* JADX INFO: renamed from: s */
    public final EnumC5115A1 m7446s(String str, C5387y1.a aVar) {
        mo7517g();
        m7443G(str);
        C17231q1 c17231q1M7452y = m7452y(str);
        if (c17231q1M7452y == null) {
            return EnumC5115A1.UNINITIALIZED;
        }
        for (C17231q1.a aVar2 : c17231q1M7452y.m21634x()) {
            if (m7436r(aVar2.m21638u()) == aVar) {
                int i10 = C5179N0.f17710c[aVar2.m21637t().ordinal()];
                if (i10 != 1) {
                    return i10 != 2 ? EnumC5115A1.UNINITIALIZED : EnumC5115A1.GRANTED;
                }
                return EnumC5115A1.DENIED;
            }
        }
        return EnumC5115A1.UNINITIALIZED;
    }

    /* JADX INFO: renamed from: t */
    public final C17252t1 m7447t(String str, byte[] bArr) {
        if (bArr == null) {
            return C17252t1.m21694D();
        }
        try {
            C17252t1 c17252t1 = (C17252t1) ((C17252t1.a) C5301j4.m7770y(C17252t1.m21692B(), bArr)).m21725i();
            mo7589j().f18220H.m7869c("Parsed config. version, gmp_app_id", c17252t1.m21709O() ? Long.valueOf(c17252t1.m21713z()) : null, c17252t1.m21707M() ? c17252t1.m21700F() : null);
            return c17252t1;
        } catch (C16941B3 e10) {
            mo7589j().f18227j.m7869c("Unable to merge remote config. appId", C5315m0.m7789m(str), e10);
            return C17252t1.m21694D();
        } catch (RuntimeException e11) {
            mo7589j().f18227j.m7869c("Unable to merge remote config. appId", C5315m0.m7789m(str), e11);
            return C17252t1.m21694D();
        }
    }

    /* JADX INFO: renamed from: u */
    public final void m7448u(String str, C17252t1.a aVar) {
        HashSet hashSet = new HashSet();
        C1199a c1199a = new C1199a();
        C1199a c1199a2 = new C1199a();
        C1199a c1199a3 = new C1199a();
        Iterator it = Collections.unmodifiableList(((C17252t1) aVar.f55330b).m21703I()).iterator();
        while (it.hasNext()) {
            hashSet.add(((C17238r1) it.next()).m21667t());
        }
        for (int i10 = 0; i10 < ((C17252t1) aVar.f55330b).m21712x(); i10++) {
            C17245s1.a aVarM21720p = ((C17252t1) aVar.f55330b).m21711u(i10).m21720p();
            if (aVarM21720p.m21685m().isEmpty()) {
                mo7589j().f18227j.m7868b("EventConfig contained null event name");
            } else {
                String strM21685m = aVarM21720p.m21685m();
                String strM6876q = C4569o.m6876q(aVarM21720p.m21685m(), C5130D1.f17439b, C5130D1.f17441d);
                if (!TextUtils.isEmpty(strM6876q)) {
                    aVarM21720p.m21727k();
                    C17245s1.m21676u((C17245s1) aVarM21720p.f55330b, strM6876q);
                    aVar.m21727k();
                    C17252t1.m21696w((C17252t1) aVar.f55330b, i10, (C17245s1) aVarM21720p.m21725i());
                }
                if (((C17245s1) aVarM21720p.f55330b).m21684z() && ((C17245s1) aVarM21720p.f55330b).m21682x()) {
                    c1199a.put(strM21685m, Boolean.TRUE);
                }
                if (((C17245s1) aVarM21720p.f55330b).m21678A() && ((C17245s1) aVarM21720p.f55330b).m21683y()) {
                    c1199a2.put(aVarM21720p.m21685m(), Boolean.TRUE);
                }
                if (((C17245s1) aVarM21720p.f55330b).m21679B()) {
                    if (((C17245s1) aVarM21720p.f55330b).m21680t() < 2 || ((C17245s1) aVarM21720p.f55330b).m21680t() > 65535) {
                        C5315m0 c5315m0Mo7589j = mo7589j();
                        c5315m0Mo7589j.f18227j.m7869c("Invalid sampling rate. Event name, sample rate", aVarM21720p.m21685m(), Integer.valueOf(((C17245s1) aVarM21720p.f55330b).m21680t()));
                    } else {
                        c1199a3.put(aVarM21720p.m21685m(), Integer.valueOf(((C17245s1) aVarM21720p.f55330b).m21680t()));
                    }
                }
            }
        }
        this.f17485e.put(str, hashSet);
        this.f17486f.put(str, c1199a);
        this.f17487g.put(str, c1199a2);
        this.f17489j.put(str, c1199a3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: v */
    public final void m7449v(String str, C17252t1 c17252t1) {
        int iM21710t = c17252t1.m21710t();
        C5159J0 c5159j0 = this.f17490k;
        if (iM21710t == 0) {
            c5159j0.m2137e(str);
            return;
        }
        C5315m0 c5315m0Mo7589j = mo7589j();
        c5315m0Mo7589j.f18220H.m7867a(Integer.valueOf(c17252t1.m21710t()), "EES programs found");
        C17138d2 c17138d2 = (C17138d2) c17252t1.m21704J().get(0);
        try {
            C16930A c16930a = new C16930A();
            C17070U0 c17070u0 = c16930a.f54820a;
            CallableC5139F0 callableC5139F0 = new CallableC5139F0();
            callableC5139F0.f17461a = this;
            callableC5139F0.f17462b = str;
            c17070u0.f55055d.f54914a.put("internal.remoteConfig", callableC5139F0);
            CallableC5154I0 callableC5154I0 = new CallableC5154I0();
            callableC5154I0.f17636a = this;
            callableC5154I0.f17637b = str;
            c17070u0.f55055d.f54914a.put("internal.appMetadata", callableC5154I0);
            CallableC5149H0 callableC5149H0 = new CallableC5149H0();
            callableC5149H0.f17507a = this;
            c17070u0.f55055d.f54914a.put("internal.logger", callableC5149H0);
            c16930a.m20729a(c17138d2);
            c5159j0.m2136d(str, c16930a);
            mo7589j().f18220H.m7869c("EES program loaded for appId, activities", str, Integer.valueOf(c17138d2.m21404t().m21398t()));
            Iterator<C17130c2> it = c17138d2.m21404t().m21399v().iterator();
            while (it.hasNext()) {
                mo7589j().f18220H.m7867a(it.next().m21400t(), "EES program activity");
            }
        } catch (C17097Y unused) {
            mo7589j().f18224f.m7867a(str, "Failed to load EES program. appId");
        }
    }

    /* JADX INFO: renamed from: w */
    public final void m7450w(String str, String str2, String str3, byte[] bArr) {
        byte[] bArrM21248j;
        boolean z10;
        boolean z11;
        m7639m();
        mo7517g();
        C20856m.m27424e(str);
        C17252t1.a aVarM21720p = m7447t(str, bArr).m21720p();
        m7448u(str, aVarM21720p);
        m7449v(str, (C17252t1) aVarM21720p.m21725i());
        C1199a c1199a = this.f17488h;
        c1199a.put(str, (C17252t1) aVarM21720p.m21725i());
        this.f17492x.put(str, ((C17252t1) aVarM21720p.f55330b).m21701G());
        this.f17493y.put(str, str2);
        this.f17483H.put(str, str3);
        this.f17484d.put(str, m7435q((C17252t1) aVarM21720p.m21725i()));
        C5326o c5326oM7605i = m7605i();
        ArrayList<C17175i1> arrayList = new ArrayList(Collections.unmodifiableList(((C17252t1) aVarM21720p.f55330b).m21702H()));
        int i10 = 0;
        while (i10 < arrayList.size()) {
            C17175i1.a aVarM21720p2 = ((C17175i1) arrayList.get(i10)).m21720p();
            if (((C17175i1) aVarM21720p2.f55330b).m21531x() != 0) {
                int i11 = 0;
                while (i11 < ((C17175i1) aVarM21720p2.f55330b).m21531x()) {
                    C17182j1.a aVarM21720p3 = ((C17175i1) aVarM21720p2.f55330b).m21530u(i11).m21720p();
                    C1199a c1199a2 = c1199a;
                    C17182j1.a aVar = (C17182j1.a) ((AbstractC17254t3.b) aVarM21720p3.clone());
                    String strM6876q = C4569o.m6876q(((C17182j1) aVarM21720p3.f55330b).m21540B(), C5130D1.f17439b, C5130D1.f17441d);
                    if (strM6876q != null) {
                        aVar.m21727k();
                        C17182j1.m21536w((C17182j1) aVar.f55330b, strM6876q);
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    int i12 = 0;
                    while (i12 < ((C17182j1) aVarM21720p3.f55330b).m21548t()) {
                        C17189k1 c17189k1M21549u = ((C17182j1) aVarM21720p3.f55330b).m21549u(i12);
                        boolean z12 = z11;
                        C17182j1.a aVar2 = aVarM21720p3;
                        String strM6876q2 = C4569o.m6876q(c17189k1M21549u.m21567y(), C5120B1.f17404b, C5120B1.f17405c);
                        if (strM6876q2 != null) {
                            C17189k1.a aVarM21720p4 = c17189k1M21549u.m21720p();
                            aVarM21720p4.m21727k();
                            C17189k1.m21559u((C17189k1) aVarM21720p4.f55330b, strM6876q2);
                            C17189k1 c17189k1 = (C17189k1) aVarM21720p4.m21725i();
                            aVar.m21727k();
                            C17182j1.m21535v((C17182j1) aVar.f55330b, i12, c17189k1);
                            z11 = true;
                        } else {
                            z11 = z12;
                        }
                        i12++;
                        aVarM21720p3 = aVar2;
                    }
                    if (z11) {
                        aVarM21720p2.m21727k();
                        C17175i1.m21524v((C17175i1) aVarM21720p2.f55330b, i11, (C17182j1) aVar.m21725i());
                        arrayList.set(i10, (C17175i1) aVarM21720p2.m21725i());
                    }
                    i11++;
                    c1199a = c1199a2;
                }
            }
            C1199a c1199a3 = c1199a;
            if (((C17175i1) aVarM21720p2.f55330b).m21533z() != 0) {
                for (int i13 = 0; i13 < ((C17175i1) aVarM21720p2.f55330b).m21533z(); i13++) {
                    C17203m1 c17203m1M21532y = ((C17175i1) aVarM21720p2.f55330b).m21532y(i13);
                    String strM6876q3 = C4569o.m6876q(c17203m1M21532y.m21597y(), C5140F1.f17463b, C5140F1.f17464c);
                    if (strM6876q3 != null) {
                        C17203m1.a aVarM21720p5 = c17203m1M21532y.m21720p();
                        aVarM21720p5.m21727k();
                        C17203m1.m21588u((C17203m1) aVarM21720p5.f55330b, strM6876q3);
                        aVarM21720p2.m21727k();
                        C17175i1.m21525w((C17175i1) aVarM21720p2.f55330b, i13, (C17203m1) aVarM21720p5.m21725i());
                        arrayList.set(i10, (C17175i1) aVarM21720p2.m21725i());
                    }
                }
            }
            i10++;
            c1199a = c1199a3;
        }
        C1199a c1199a4 = c1199a;
        c5326oM7605i.m7639m();
        c5326oM7605i.mo7517g();
        C20856m.m27424e(str);
        SQLiteDatabase sQLiteDatabaseM7845p = c5326oM7605i.m7845p();
        sQLiteDatabaseM7845p.beginTransaction();
        try {
            c5326oM7605i.m7639m();
            c5326oM7605i.mo7517g();
            C20856m.m27424e(str);
            SQLiteDatabase sQLiteDatabaseM7845p2 = c5326oM7605i.m7845p();
            sQLiteDatabaseM7845p2.delete("property_filters", "app_id=?", new String[]{str});
            sQLiteDatabaseM7845p2.delete("event_filters", "app_id=?", new String[]{str});
            for (C17175i1 c17175i1 : arrayList) {
                c5326oM7605i.m7639m();
                c5326oM7605i.mo7517g();
                C20856m.m27424e(str);
                C20856m.m27427h(c17175i1);
                if (c17175i1.m21528D()) {
                    int iM21529t = c17175i1.m21529t();
                    Iterator<C17182j1> it = c17175i1.m21526B().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (!it.next().m21546H()) {
                                c5326oM7605i.mo7589j().f18227j.m7869c("Event filter with no ID. Audience definition ignored. appId, audienceId", C5315m0.m7789m(str), Integer.valueOf(iM21529t));
                                break;
                            }
                        } else {
                            Iterator<C17203m1> it2 = c17175i1.m21527C().iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    Iterator<C17182j1> it3 = c17175i1.m21526B().iterator();
                                    while (true) {
                                        if (it3.hasNext()) {
                                            if (!c5326oM7605i.m7823S(str, iM21529t, it3.next())) {
                                                z10 = false;
                                                break;
                                            }
                                        } else {
                                            z10 = true;
                                            break;
                                        }
                                    }
                                    if (z10) {
                                        Iterator<C17203m1> it4 = c17175i1.m21527C().iterator();
                                        while (it4.hasNext()) {
                                            if (!c5326oM7605i.m7824T(str, iM21529t, it4.next())) {
                                                z10 = false;
                                                break;
                                            }
                                        }
                                    }
                                    if (!z10) {
                                        c5326oM7605i.m7639m();
                                        c5326oM7605i.mo7517g();
                                        C20856m.m27424e(str);
                                        SQLiteDatabase sQLiteDatabaseM7845p3 = c5326oM7605i.m7845p();
                                        sQLiteDatabaseM7845p3.delete("property_filters", "app_id=? and audience_id=?", new String[]{str, String.valueOf(iM21529t)});
                                        sQLiteDatabaseM7845p3.delete("event_filters", "app_id=? and audience_id=?", new String[]{str, String.valueOf(iM21529t)});
                                        break;
                                    }
                                    break;
                                }
                                if (!it2.next().m21593C()) {
                                    c5326oM7605i.mo7589j().f18227j.m7869c("Property filter with no ID. Audience definition ignored. appId, audienceId", C5315m0.m7789m(str), Integer.valueOf(iM21529t));
                                    break;
                                }
                            }
                        }
                    }
                } else {
                    c5326oM7605i.mo7589j().f18227j.m7867a(C5315m0.m7789m(str), "Audience with no ID. appId");
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it5 = arrayList.iterator();
            while (true) {
                Integer numValueOf = null;
                if (!it5.hasNext()) {
                    break;
                }
                C17175i1 c17175i2 = (C17175i1) it5.next();
                if (c17175i2.m21528D()) {
                    numValueOf = Integer.valueOf(c17175i2.m21529t());
                }
                arrayList2.add(numValueOf);
            }
            c5326oM7605i.m7833d0(str, arrayList2);
            sQLiteDatabaseM7845p.setTransactionSuccessful();
            sQLiteDatabaseM7845p.endTransaction();
            try {
                aVarM21720p.m21727k();
                C17252t1.m21695v((C17252t1) aVarM21720p.f55330b);
                bArrM21248j = ((C17252t1) aVarM21720p.m21725i()).m21248j();
            } catch (RuntimeException e10) {
                mo7589j().f18227j.m7869c("Unable to serialize reduced-size config. Storing full config instead. appId", C5315m0.m7789m(str), e10);
                bArrM21248j = bArr;
            }
            C5326o c5326oM7605i2 = m7605i();
            C20856m.m27424e(str);
            c5326oM7605i2.mo7517g();
            c5326oM7605i2.m7639m();
            ContentValues contentValues = new ContentValues();
            contentValues.put("remote_config", bArrM21248j);
            contentValues.put("config_last_modified_time", str2);
            contentValues.put("e_tag", str3);
            try {
                if (c5326oM7605i2.m7845p().update("apps", contentValues, "app_id = ?", new String[]{str}) == 0) {
                    c5326oM7605i2.mo7589j().f18224f.m7867a(C5315m0.m7789m(str), "Failed to update remote config (got 0). appId");
                }
            } catch (SQLiteException e11) {
                c5326oM7605i2.mo7589j().f18224f.m7869c("Error storing remote config. appId", C5315m0.m7789m(str), e11);
            }
            if (this.f18376a.f17823g.m7745r(null, C5153I.f17610n1)) {
                aVarM21720p.m21727k();
                C17252t1.m21697y((C17252t1) aVarM21720p.f55330b);
            }
            c1199a4.put(str, (C17252t1) aVarM21720p.m21725i());
        } catch (Throwable th2) {
            sQLiteDatabaseM7845p.endTransaction();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: x */
    public final int m7451x(String str, String str2) {
        Integer num;
        mo7517g();
        m7443G(str);
        Map map = (Map) this.f17489j.get(str);
        if (map == null || (num = (Integer) map.get(str2)) == null) {
            return 1;
        }
        return num.intValue();
    }

    /* JADX INFO: renamed from: y */
    public final C17231q1 m7452y(String str) {
        mo7517g();
        m7443G(str);
        C17252t1 c17252t1M7453z = m7453z(str);
        if (c17252t1M7453z == null || !c17252t1M7453z.m21706L()) {
            return null;
        }
        return c17252t1M7453z.m21698A();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: z */
    public final C17252t1 m7453z(String str) {
        m7639m();
        mo7517g();
        C20856m.m27424e(str);
        m7443G(str);
        return (C17252t1) this.f17488h.get(str);
    }
}
