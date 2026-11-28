package Re;

import F.C1093a;
import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.AbstractC4695t3;
import com.google.android.gms.internal.measurement.C4576c2;
import com.google.android.gms.internal.measurement.C4583d2;
import com.google.android.gms.internal.measurement.C4617i1;
import com.google.android.gms.internal.measurement.C4624j1;
import com.google.android.gms.internal.measurement.C4631k1;
import com.google.android.gms.internal.measurement.C4645m1;
import com.google.android.gms.internal.measurement.C4673q1;
import com.google.android.gms.internal.measurement.C4679r1;
import com.google.android.gms.internal.measurement.C4686s1;
import com.google.android.gms.internal.measurement.C4693t1;
import com.google.android.gms.internal.measurement.C4721x1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import p283ne.C5538m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class G0 extends Y3 implements InterfaceC1941l {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final C1093a f17263H;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C1093a f17264d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C1093a f17265e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C1093a f17266f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C1093a f17267g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C1093a f17268h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C1093a f17269j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final J0 f17270k;
    public final Ji.d l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final C1093a f17271x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final C1093a f17272y;

    public G0(c4 c4Var) {
        super(c4Var);
        this.f17264d = new C1093a();
        this.f17265e = new C1093a();
        this.f17266f = new C1093a();
        this.f17267g = new C1093a();
        this.f17268h = new C1093a();
        this.f17271x = new C1093a();
        this.f17272y = new C1093a();
        this.f17263H = new C1093a();
        this.f17269j = new C1093a();
        this.f17270k = new J0(this);
        this.l = new Ji.d(this);
    }

    public static C1093a q(C4693t1 c4693t1) {
        C1093a c1093a = new C1093a();
        for (C4721x1 c4721x1 : c4693t1.K()) {
            c1093a.put(c4721x1.t(), c4721x1.u());
        }
        return c1093a;
    }

    public static C2007y1.a r(C4673q1.e eVar) {
        int i10 = N0.f17484b[eVar.ordinal()];
        if (i10 == 1) {
            return C2007y1.a.AD_STORAGE;
        }
        if (i10 == 2) {
            return C2007y1.a.ANALYTICS_STORAGE;
        }
        if (i10 == 3) {
            return C2007y1.a.AD_USER_DATA;
        }
        if (i10 != 4) {
            return null;
        }
        return C2007y1.a.AD_PERSONALIZATION;
    }

    public final boolean A(String str, C2007y1.a aVar) {
        g();
        G(str);
        C4673q1 c4673q1Y = y(str);
        if (c4673q1Y == null) {
            return false;
        }
        for (C4673q1.a aVar2 : c4673q1Y.v()) {
            if (aVar == r(aVar2.u())) {
                return aVar2.t() == C4673q1.d.GRANTED;
            }
        }
        return false;
    }

    public final boolean B(String str, String str2) {
        Boolean bool;
        g();
        G(str);
        if ("ecommerce_purchase".equals(str2) || "purchase".equals(str2) || "refund".equals(str2)) {
            return true;
        }
        Map map = (Map) this.f17267g.get(str);
        if (map == null || (bool = (Boolean) map.get(str2)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public final boolean C(String str, String str2) {
        Boolean bool;
        g();
        G(str);
        if ("1".equals(c(str, "measurement.upload.blacklist_internal")) && o4.m0(str2)) {
            return true;
        }
        if ("1".equals(c(str, "measurement.upload.blacklist_public")) && o4.o0(str2)) {
            return true;
        }
        Map map = (Map) this.f17266f.get(str);
        if (map == null || (bool = (Boolean) map.get(str2)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String D(String str) {
        g();
        G(str);
        return (String) this.f17271x.get(str);
    }

    public final boolean E(String str) {
        g();
        G(str);
        C1093a c1093a = this.f17265e;
        return c1093a.get(str) != 0 && ((Set) c1093a.get(str)).contains("app_instance_id");
    }

    public final boolean F(String str) {
        g();
        G(str);
        C1093a c1093a = this.f17265e;
        if (c1093a.get(str) != 0) {
            return ((Set) c1093a.get(str)).contains("os_version") || ((Set) c1093a.get(str)).contains("device_info");
        }
        return false;
    }

    public final void G(String str) {
        m();
        g();
        C5538m.e(str);
        C1093a c1093a = this.f17268h;
        if (c1093a.get(str) == 0) {
            C1966q c1966qI0 = i().i0(str);
            C1093a c1093a2 = this.f17263H;
            C1093a c1093a3 = this.f17272y;
            C1093a c1093a4 = this.f17271x;
            C1093a c1093a5 = this.f17264d;
            if (c1966qI0 != null) {
                C4693t1.a aVarP = t(str, c1966qI0.f18061a).p();
                u(str, aVarP);
                c1093a5.put(str, q((C4693t1) aVarP.i()));
                c1093a.put(str, (C4693t1) aVarP.i());
                v(str, (C4693t1) aVarP.i());
                c1093a4.put(str, ((C4693t1) aVarP.f53885b).G());
                c1093a3.put(str, c1966qI0.f18062b);
                c1093a2.put(str, c1966qI0.f18063c);
                return;
            }
            c1093a5.put(str, null);
            this.f17266f.put(str, null);
            this.f17265e.put(str, null);
            this.f17267g.put(str, null);
            c1093a.put(str, null);
            c1093a4.put(str, null);
            c1093a3.put(str, null);
            c1093a2.put(str, null);
            this.f17269j.put(str, null);
        }
    }

    @Override // Re.InterfaceC1941l
    public final String c(String str, String str2) {
        g();
        G(str);
        Map map = (Map) this.f17264d.get(str);
        if (map != null) {
            return (String) map.get(str2);
        }
        return null;
    }

    @Override // Re.Y3
    public final boolean o() {
        return false;
    }

    public final long p(String str) {
        String strC = c(str, "measurement.account.time_zone_offset_minutes");
        if (TextUtils.isEmpty(strC)) {
            return 0L;
        }
        try {
            return Long.parseLong(strC);
        } catch (NumberFormatException e10) {
            C1947m0 c1947m0J = j();
            c1947m0J.f17994j.c("Unable to parse timezone offset. appId", C1947m0.m(str), e10);
            return 0L;
        }
    }

    public final A1 s(String str, C2007y1.a aVar) {
        g();
        G(str);
        C4673q1 c4673q1Y = y(str);
        if (c4673q1Y == null) {
            return A1.UNINITIALIZED;
        }
        for (C4673q1.a aVar2 : c4673q1Y.x()) {
            if (r(aVar2.u()) == aVar) {
                int i10 = N0.f17485c[aVar2.t().ordinal()];
                if (i10 != 1) {
                    return i10 != 2 ? A1.UNINITIALIZED : A1.GRANTED;
                }
                return A1.DENIED;
            }
        }
        return A1.UNINITIALIZED;
    }

    public final C4693t1 t(String str, byte[] bArr) {
        if (bArr == null) {
            return C4693t1.D();
        }
        try {
            C4693t1 c4693t1 = (C4693t1) ((C4693t1.a) j4.y(C4693t1.B(), bArr)).i();
            j().f17987H.c("Parsed config. version, gmp_app_id", c4693t1.O() ? Long.valueOf(c4693t1.z()) : null, c4693t1.M() ? c4693t1.F() : null);
            return c4693t1;
        } catch (com.google.android.gms.internal.measurement.B3 e10) {
            j().f17994j.c("Unable to merge remote config. appId", C1947m0.m(str), e10);
            return C4693t1.D();
        } catch (RuntimeException e11) {
            j().f17994j.c("Unable to merge remote config. appId", C1947m0.m(str), e11);
            return C4693t1.D();
        }
    }

    public final void u(String str, C4693t1.a aVar) {
        HashSet hashSet = new HashSet();
        C1093a c1093a = new C1093a();
        C1093a c1093a2 = new C1093a();
        C1093a c1093a3 = new C1093a();
        Iterator it = Collections.unmodifiableList(((C4693t1) aVar.f53885b).I()).iterator();
        while (it.hasNext()) {
            hashSet.add(((C4679r1) it.next()).t());
        }
        for (int i10 = 0; i10 < ((C4693t1) aVar.f53885b).x(); i10++) {
            C4686s1.a aVarP = ((C4693t1) aVar.f53885b).u(i10).p();
            if (aVarP.m().isEmpty()) {
                j().f17994j.b("EventConfig contained null event name");
            } else {
                String strM = aVarP.m();
                String strQ = P0.o.q(aVarP.m(), D1.f17220b, D1.f17222d);
                if (!TextUtils.isEmpty(strQ)) {
                    aVarP.k();
                    C4686s1.u((C4686s1) aVarP.f53885b, strQ);
                    aVar.k();
                    C4693t1.w((C4693t1) aVar.f53885b, i10, (C4686s1) aVarP.i());
                }
                if (((C4686s1) aVarP.f53885b).z() && ((C4686s1) aVarP.f53885b).x()) {
                    c1093a.put(strM, Boolean.TRUE);
                }
                if (((C4686s1) aVarP.f53885b).A() && ((C4686s1) aVarP.f53885b).y()) {
                    c1093a2.put(aVarP.m(), Boolean.TRUE);
                }
                if (((C4686s1) aVarP.f53885b).B()) {
                    if (((C4686s1) aVarP.f53885b).t() < 2 || ((C4686s1) aVarP.f53885b).t() > 65535) {
                        C1947m0 c1947m0J = j();
                        c1947m0J.f17994j.c("Invalid sampling rate. Event name, sample rate", aVarP.m(), Integer.valueOf(((C4686s1) aVarP.f53885b).t()));
                    } else {
                        c1093a3.put(aVarP.m(), Integer.valueOf(((C4686s1) aVarP.f53885b).t()));
                    }
                }
            }
        }
        this.f17265e.put(str, hashSet);
        this.f17266f.put(str, c1093a);
        this.f17267g.put(str, c1093a2);
        this.f17269j.put(str, c1093a3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void v(String str, C4693t1 c4693t1) {
        int iT = c4693t1.t();
        J0 j10 = this.f17270k;
        if (iT == 0) {
            j10.e(str);
            return;
        }
        C1947m0 c1947m0J = j();
        c1947m0J.f17987H.a(Integer.valueOf(c4693t1.t()), "EES programs found");
        C4583d2 c4583d2 = (C4583d2) c4693t1.J().get(0);
        try {
            com.google.android.gms.internal.measurement.A a10 = new com.google.android.gms.internal.measurement.A();
            com.google.android.gms.internal.measurement.U0 u9 = a10.f53379a;
            F0 f10 = new F0();
            f10.f17242a = this;
            f10.f17243b = str;
            u9.f53612d.f53473a.put("internal.remoteConfig", f10);
            I0 i10 = new I0();
            i10.f17413a = this;
            i10.f17414b = str;
            u9.f53612d.f53473a.put("internal.appMetadata", i10);
            H0 h3 = new H0();
            h3.f17286a = this;
            u9.f53612d.f53473a.put("internal.logger", h3);
            a10.a(c4583d2);
            j10.d(str, a10);
            j().f17987H.c("EES program loaded for appId, activities", str, Integer.valueOf(c4583d2.t().t()));
            Iterator<C4576c2> it = c4583d2.t().v().iterator();
            while (it.hasNext()) {
                j().f17987H.a(it.next().t(), "EES program activity");
            }
        } catch (com.google.android.gms.internal.measurement.Y unused) {
            j().f17991f.a(str, "Failed to load EES program. appId");
        }
    }

    public final void w(String str, String str2, String str3, byte[] bArr) {
        byte[] bArrJ;
        boolean z10;
        boolean z11;
        m();
        g();
        C5538m.e(str);
        C4693t1.a aVarP = t(str, bArr).p();
        u(str, aVarP);
        v(str, (C4693t1) aVarP.i());
        C1093a c1093a = this.f17268h;
        c1093a.put(str, (C4693t1) aVarP.i());
        this.f17271x.put(str, ((C4693t1) aVarP.f53885b).G());
        this.f17272y.put(str, str2);
        this.f17263H.put(str, str3);
        this.f17264d.put(str, q((C4693t1) aVarP.i()));
        C1956o c1956oI = i();
        ArrayList<C4617i1> arrayList = new ArrayList(Collections.unmodifiableList(((C4693t1) aVarP.f53885b).H()));
        int i10 = 0;
        while (i10 < arrayList.size()) {
            C4617i1.a aVarP2 = ((C4617i1) arrayList.get(i10)).p();
            if (((C4617i1) aVarP2.f53885b).x() != 0) {
                int i11 = 0;
                while (i11 < ((C4617i1) aVarP2.f53885b).x()) {
                    C4624j1.a aVarP3 = ((C4617i1) aVarP2.f53885b).u(i11).p();
                    C1093a c1093a2 = c1093a;
                    C4624j1.a aVar = (C4624j1.a) ((AbstractC4695t3.b) aVarP3.clone());
                    String strQ = P0.o.q(((C4624j1) aVarP3.f53885b).B(), D1.f17220b, D1.f17222d);
                    if (strQ != null) {
                        aVar.k();
                        C4624j1.w((C4624j1) aVar.f53885b, strQ);
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    int i12 = 0;
                    while (i12 < ((C4624j1) aVarP3.f53885b).t()) {
                        C4631k1 c4631k1U = ((C4624j1) aVarP3.f53885b).u(i12);
                        boolean z12 = z11;
                        C4624j1.a aVar2 = aVarP3;
                        String strQ2 = P0.o.q(c4631k1U.y(), B1.f17185b, B1.f17186c);
                        if (strQ2 != null) {
                            C4631k1.a aVarP4 = c4631k1U.p();
                            aVarP4.k();
                            C4631k1.u((C4631k1) aVarP4.f53885b, strQ2);
                            C4631k1 c4631k1 = (C4631k1) aVarP4.i();
                            aVar.k();
                            C4624j1.v((C4624j1) aVar.f53885b, i12, c4631k1);
                            z11 = true;
                        } else {
                            z11 = z12;
                        }
                        i12++;
                        aVarP3 = aVar2;
                    }
                    if (z11) {
                        aVarP2.k();
                        C4617i1.v((C4617i1) aVarP2.f53885b, i11, (C4624j1) aVar.i());
                        arrayList.set(i10, (C4617i1) aVarP2.i());
                    }
                    i11++;
                    c1093a = c1093a2;
                }
            }
            C1093a c1093a3 = c1093a;
            if (((C4617i1) aVarP2.f53885b).z() != 0) {
                for (int i13 = 0; i13 < ((C4617i1) aVarP2.f53885b).z(); i13++) {
                    C4645m1 c4645m1Y = ((C4617i1) aVarP2.f53885b).y(i13);
                    String strQ3 = P0.o.q(c4645m1Y.y(), F1.f17244b, F1.f17245c);
                    if (strQ3 != null) {
                        C4645m1.a aVarP5 = c4645m1Y.p();
                        aVarP5.k();
                        C4645m1.u((C4645m1) aVarP5.f53885b, strQ3);
                        aVarP2.k();
                        C4617i1.w((C4617i1) aVarP2.f53885b, i13, (C4645m1) aVarP5.i());
                        arrayList.set(i10, (C4617i1) aVarP2.i());
                    }
                }
            }
            i10++;
            c1093a = c1093a3;
        }
        C1093a c1093a4 = c1093a;
        c1956oI.m();
        c1956oI.g();
        C5538m.e(str);
        SQLiteDatabase sQLiteDatabaseP = c1956oI.p();
        sQLiteDatabaseP.beginTransaction();
        try {
            c1956oI.m();
            c1956oI.g();
            C5538m.e(str);
            SQLiteDatabase sQLiteDatabaseP2 = c1956oI.p();
            sQLiteDatabaseP2.delete("property_filters", "app_id=?", new String[]{str});
            sQLiteDatabaseP2.delete("event_filters", "app_id=?", new String[]{str});
            for (C4617i1 c4617i1 : arrayList) {
                c1956oI.m();
                c1956oI.g();
                C5538m.e(str);
                C5538m.h(c4617i1);
                if (c4617i1.D()) {
                    int iT = c4617i1.t();
                    Iterator<C4624j1> it = c4617i1.B().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (!it.next().H()) {
                                c1956oI.j().f17994j.c("Event filter with no ID. Audience definition ignored. appId, audienceId", C1947m0.m(str), Integer.valueOf(iT));
                                break;
                            }
                        } else {
                            Iterator<C4645m1> it2 = c4617i1.C().iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    Iterator<C4624j1> it3 = c4617i1.B().iterator();
                                    while (true) {
                                        if (it3.hasNext()) {
                                            if (!c1956oI.S(str, iT, it3.next())) {
                                                z10 = false;
                                                break;
                                            }
                                        } else {
                                            z10 = true;
                                            break;
                                        }
                                    }
                                    if (z10) {
                                        Iterator<C4645m1> it4 = c4617i1.C().iterator();
                                        while (it4.hasNext()) {
                                            if (!c1956oI.T(str, iT, it4.next())) {
                                                z10 = false;
                                                break;
                                            }
                                        }
                                    }
                                    if (!z10) {
                                        c1956oI.m();
                                        c1956oI.g();
                                        C5538m.e(str);
                                        SQLiteDatabase sQLiteDatabaseP3 = c1956oI.p();
                                        sQLiteDatabaseP3.delete("property_filters", "app_id=? and audience_id=?", new String[]{str, String.valueOf(iT)});
                                        sQLiteDatabaseP3.delete("event_filters", "app_id=? and audience_id=?", new String[]{str, String.valueOf(iT)});
                                        break;
                                    }
                                    break;
                                }
                                if (!it2.next().C()) {
                                    c1956oI.j().f17994j.c("Property filter with no ID. Audience definition ignored. appId, audienceId", C1947m0.m(str), Integer.valueOf(iT));
                                    break;
                                }
                            }
                        }
                    }
                } else {
                    c1956oI.j().f17994j.a(C1947m0.m(str), "Audience with no ID. appId");
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it5 = arrayList.iterator();
            while (true) {
                Integer numValueOf = null;
                if (!it5.hasNext()) {
                    break;
                }
                C4617i1 c4617i2 = (C4617i1) it5.next();
                if (c4617i2.D()) {
                    numValueOf = Integer.valueOf(c4617i2.t());
                }
                arrayList2.add(numValueOf);
            }
            c1956oI.d0(str, arrayList2);
            sQLiteDatabaseP.setTransactionSuccessful();
            sQLiteDatabaseP.endTransaction();
            try {
                aVarP.k();
                C4693t1.v((C4693t1) aVarP.f53885b);
                bArrJ = ((C4693t1) aVarP.i()).j();
            } catch (RuntimeException e10) {
                j().f17994j.c("Unable to serialize reduced-size config. Storing full config instead. appId", C1947m0.m(str), e10);
                bArrJ = bArr;
            }
            C1956o c1956oI2 = i();
            C5538m.e(str);
            c1956oI2.g();
            c1956oI2.m();
            ContentValues contentValues = new ContentValues();
            contentValues.put("remote_config", bArrJ);
            contentValues.put("config_last_modified_time", str2);
            contentValues.put("e_tag", str3);
            try {
                if (c1956oI2.p().update("apps", contentValues, "app_id = ?", new String[]{str}) == 0) {
                    c1956oI2.j().f17991f.a(C1947m0.m(str), "Failed to update remote config (got 0). appId");
                }
            } catch (SQLiteException e11) {
                c1956oI2.j().f17991f.c("Error storing remote config. appId", C1947m0.m(str), e11);
            }
            if (this.f18141a.f17595g.r(null, I.f17388n1)) {
                aVarP.k();
                C4693t1.y((C4693t1) aVarP.f53885b);
            }
            c1093a4.put(str, (C4693t1) aVarP.i());
        } catch (Throwable th2) {
            sQLiteDatabaseP.endTransaction();
            throw th2;
        }
    }

    public final int x(String str, String str2) {
        Integer num;
        g();
        G(str);
        Map map = (Map) this.f17269j.get(str);
        if (map == null || (num = (Integer) map.get(str2)) == null) {
            return 1;
        }
        return num.intValue();
    }

    public final C4673q1 y(String str) {
        g();
        G(str);
        C4693t1 c4693t1Z = z(str);
        if (c4693t1Z == null || !c4693t1Z.L()) {
            return null;
        }
        return c4693t1Z.A();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final C4693t1 z(String str) {
        m();
        g();
        C5538m.e(str);
        G(str);
        return (C4693t1) this.f17268h.get(str);
    }
}
