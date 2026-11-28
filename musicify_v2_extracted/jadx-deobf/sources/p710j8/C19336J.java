package p710j8;

import ai.C8541r;
import bi.C10075n;
import bi.C10076o;
import bi.C10083v;
import bi.C10085x;
import com.apple.android.music.mediaapi.models.Error;
import com.google.android.exoplayer2.util.Log;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p006A6.C0087m;
import p195J3.C2495e;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p293O.C4203d;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p712ja.C19458r;
import p732k9.C19861b;
import p732k9.C19871l;
import p732k9.C19872m;

/* JADX INFO: renamed from: j8.J */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19336J {

    /* JADX INFO: renamed from: a */
    public static final C19336J f61848a = new C19336J();

    /* JADX INFO: renamed from: b */
    public static final String f61849b = C19336J.class.getSimpleName();

    /* JADX INFO: renamed from: a */
    public static C19329C m25650a(C19872m c19872m, C19328B c19328b) {
        String str = c19328b.f61814d == EnumC19337K.ADMINISTRATIVE_AREA ? c19872m.f64255e : c19872m.f64257g;
        String strM25651f = m25651f(c19328b);
        String str2 = c19872m.f64258h;
        if (str != null && str2 != null && strM25651f != null) {
            String str3 = c19872m.f64256f;
            return new C19329C(c19328b, strM25651f, str, str3 != null ? C2495e.m3980a(str, ", ", str3) : str, str2);
        }
        StringBuilder sbM226b = C0087m.m226b("convertMapApiResultToLocationOption(): city = ", str, " country = ", str2, " geohash = ");
        sbM226b.append(strM25651f);
        Log.m20250d(f61849b, sbM226b.toString());
        return null;
    }

    /* JADX INFO: renamed from: f */
    public static final String m25651f(C19328B c19328b) {
        double d10;
        int i10;
        double d11;
        if (c19328b != null) {
            f61848a.getClass();
            double d12 = c19328b.f61811a;
            double dAbs = Math.abs(d12);
            double d13 = 90.0d;
            double d14 = c19328b.f61812b;
            if (dAbs <= 90.0d) {
                double d15 = 180.0d;
                if (Math.abs(d14) <= 180.0d) {
                    double d16 = -90.0d;
                    double d17 = -180.0d;
                    String str = "";
                    int i11 = 0;
                    boolean z10 = true;
                    while (true) {
                        int i12 = 0;
                        while (true) {
                            double d18 = d16;
                            if (str.length() >= 4) {
                                return str;
                            }
                            if (z10) {
                                double d19 = (d17 + d15) / ((double) 2);
                                if (d14 >= d19) {
                                    i10 = i12 | (1 << (4 - i11));
                                    d10 = d18;
                                    d17 = d19;
                                } else {
                                    i10 = i12;
                                    d10 = d18;
                                    d15 = d19;
                                }
                            } else {
                                d10 = (d18 + d13) / ((double) 2);
                                if (d12 >= d10) {
                                    i10 = i12 | (1 << (4 - i11));
                                } else {
                                    d13 = d10;
                                    i10 = i12;
                                    d10 = d18;
                                }
                            }
                            z10 = !z10;
                            d11 = d10;
                            if (i11 < 4) {
                                i11++;
                                i12 = i10;
                                d16 = d11;
                            }
                        }
                        str = str + "0123456789bcdefghjkmnpqrstuvwxyz".charAt(i10);
                        d16 = d11;
                        i11 = 0;
                    }
                }
            }
            Log.m20252e(f61849b, "latitude/longitude given is out of range with values " + d12 + "/" + d14);
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    public static EnumC19337K m25652i(String str) {
        EnumC19337K next;
        Iterator<EnumC19337K> it = EnumC19337K.m25659a().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!C19981l.m26521c(next.name(), str));
        EnumC19337K enumC19337K = next;
        return enumC19337K == null ? EnumC19337K.LOCALITY : enumC19337K;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX INFO: renamed from: b */
    public final Serializable m25653b(List list, AbstractC18775c abstractC18775c) throws Throwable {
        C19330D c19330d;
        ArrayList arrayList;
        C19329C c19329cM25650a;
        C19871l[] c19871lArr;
        if (abstractC18775c instanceof C19330D) {
            c19330d = (C19330D) abstractC18775c;
            int i10 = c19330d.f61823d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c19330d.f61823d = i10 - Integer.MIN_VALUE;
            } else {
                c19330d = new C19330D(this, abstractC18775c);
            }
        } else {
            c19330d = new C19330D(this, abstractC18775c);
        }
        Object objM6224f = c19330d.f61821b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c19330d.f61823d;
        String str = f61849b;
        if (i11 == 0) {
            C8541r.m11034b(objM6224f);
            if (!list.isEmpty()) {
                Log.m20250d(str, "fetchBulkReverseGeocode: fetching bulk reverse geocode > size " + list.size());
                new C19358u();
                c19330d.f61820a = list;
                c19330d.f61823d = 1;
                String strM14454j0 = C10083v.m14454j0(list, ",", null, null, new C4203d(7), 30);
                C7858c c7858c = C4087Y.f13770a;
                objM6224f = C4101g.m6224f(ExecutorC7857b.f26834b, new C19352o(strM14454j0, null), c19330d);
                if (objM6224f == enumC18475a) {
                    return enumC18475a;
                }
            }
            return C10085x.f36819a;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        list = c19330d.f61820a;
        C8541r.m11034b(objM6224f);
        C19861b c19861b = (C19861b) objM6224f;
        int i12 = 0;
        if (c19861b == null || (c19871lArr = c19861b.f64204a) == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList(c19871lArr.length);
            for (C19871l c19871l : c19871lArr) {
                C19872m[] c19872mArr = c19871l.f64247a;
                arrayList.add(c19872mArr != null ? (C19872m) C10075n.m14359S(c19872mArr) : null);
            }
        }
        Error[] errorArr = c19861b != null ? c19861b.f64205b : null;
        if (errorArr != null && errorArr.length != 0) {
            Log.m20252e(str, "fetchBulkReverseGeocode: reverseBulkGeocode errors " + (c19861b != null ? c19861b.f64205b : null));
        }
        if (arrayList == null || arrayList.isEmpty()) {
            Log.m20250d(str, "fetchBulkReverseGeocode: reverseBulkGeocode has null or empty address");
            return C10085x.f36819a;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list) {
            int i13 = i12 + 1;
            if (i12 < 0) {
                C10076o.m14396z();
                throw null;
            }
            C19328B c19328b = (C19328B) obj;
            C19872m c19872m = (C19872m) C10083v.m14449e0(i12, arrayList);
            if (c19872m != null) {
                f61848a.getClass();
                c19329cM25650a = m25650a(c19872m, c19328b);
            } else {
                c19329cM25650a = null;
            }
            if (c19329cM25650a != null) {
                arrayList2.add(c19329cM25650a);
            }
            i12 = i13;
        }
        return arrayList2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: c */
    public final Object m25654c(C19328B c19328b, AbstractC18775c abstractC18775c) {
        C19331E c19331e;
        if (abstractC18775c instanceof C19331E) {
            c19331e = (C19331E) abstractC18775c;
            int i10 = c19331e.f61828e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c19331e.f61828e = i10 - Integer.MIN_VALUE;
            } else {
                c19331e = new C19331E(this, abstractC18775c);
            }
        } else {
            c19331e = new C19331E(this, abstractC18775c);
        }
        Object objM6224f = c19331e.f61826c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c19331e.f61828e;
        String str = f61849b;
        if (i11 == 0) {
            C8541r.m11034b(objM6224f);
            if (c19328b != null) {
                Log.m20250d(str, "fetchReverseGeocode: fetching reverse geocode from server");
                new C19358u();
                c19331e.f61824a = this;
                c19331e.f61825b = c19328b;
                c19331e.f61828e = 1;
                String str2 = c19328b.f61811a + "," + c19328b.f61812b;
                C7858c c7858c = C4087Y.f13770a;
                objM6224f = C4101g.m6224f(ExecutorC7857b.f26834b, new C19357t(str2, null), c19331e);
                if (objM6224f == enumC18475a) {
                    return enumC18475a;
                }
            }
            return null;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        c19328b = c19331e.f61825b;
        this = c19331e.f61824a;
        C8541r.m11034b(objM6224f);
        C19871l c19871l = (C19871l) objM6224f;
        C19872m[] c19872mArr = c19871l != null ? c19871l.f64247a : null;
        Error[] errorArr = c19871l != null ? c19871l.f64248b : null;
        if (errorArr != null && errorArr.length != 0) {
            Log.m20252e(str, "fetchReverseGeocode: reverseGeocode errors " + (c19871l != null ? c19871l.f64248b : null));
        }
        if (c19872mArr == null || c19872mArr.length == 0) {
            Log.m20250d(str, "fetchReverseGeocode: reverseGeocode has null or empty address");
            return null;
        }
        C19872m c19872m = c19872mArr[0];
        this.getClass();
        return m25650a(c19872m, c19328b);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: d */
    public final Object m25655d(C19328B c19328b, AbstractC18775c abstractC18775c) {
        C19332F c19332f;
        String str;
        C19328B c19328b2;
        if (abstractC18775c instanceof C19332F) {
            c19332f = (C19332F) abstractC18775c;
            int i10 = c19332f.f61833e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c19332f.f61833e = i10 - Integer.MIN_VALUE;
            } else {
                c19332f = new C19332F(this, abstractC18775c);
            }
        } else {
            c19332f = new C19332F(this, abstractC18775c);
        }
        Object objM25815d = c19332f.f61831c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c19332f.f61833e;
        if (i11 == 0) {
            C8541r.m11034b(objM25815d);
            C19458r c19458r = C19458r.f62485a;
            c19332f.f61829a = c19328b;
            c19332f.f61833e = 1;
            objM25815d = c19458r.m25815d(c19332f);
            if (objM25815d != enumC18475a) {
            }
            return enumC18475a;
        }
        if (i11 == 1) {
            c19328b = c19332f.f61829a;
            C8541r.m11034b(objM25815d);
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String str2 = c19332f.f61830b;
            C19328B c19328b3 = c19332f.f61829a;
            C8541r.m11034b(objM25815d);
            str = str2;
            c19328b2 = c19328b3;
        }
        String str3 = (String) objM25815d;
        if (str == null && str3.length() > 0) {
            return new C19329C(c19328b2, str, str3, str3, "");
        }
        C19328B c19328b4 = (C19328B) objM25815d;
        if (c19328b == null || !C19981l.m26521c(c19328b4, c19328b)) {
            return null;
        }
        String strM25651f = m25651f(c19328b);
        C19458r c19458r2 = C19458r.f62485a;
        c19332f.f61829a = c19328b;
        c19332f.f61830b = strM25651f;
        c19332f.f61833e = 2;
        c19458r2.getClass();
        Object objM25680e = C19458r.m25810f().m25680e(C19458r.f62487c, "", c19332f);
        if (objM25680e != enumC18475a) {
            str = strM25651f;
            c19328b2 = c19328b;
            objM25815d = objM25680e;
            String str4 = (String) objM25815d;
            return str == null ? null : null;
        }
        return enumC18475a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: e */
    public final Object m25656e(C19328B c19328b, AbstractC18775c abstractC18775c) {
        C19333G c19333g;
        String str;
        C19328B c19328b2;
        if (abstractC18775c instanceof C19333G) {
            c19333g = (C19333G) abstractC18775c;
            int i10 = c19333g.f61838e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c19333g.f61838e = i10 - Integer.MIN_VALUE;
            } else {
                c19333g = new C19333G(this, abstractC18775c);
            }
        } else {
            c19333g = new C19333G(this, abstractC18775c);
        }
        Object obj = c19333g.f61836c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c19333g.f61838e;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            if (c19328b == null) {
                return null;
            }
            String strM25651f = m25651f(c19328b);
            C19458r c19458r = C19458r.f62485a;
            c19333g.f61834a = c19328b;
            c19333g.f61835b = strM25651f;
            c19333g.f61838e = 1;
            c19458r.getClass();
            Object objM25680e = C19458r.m25810f().m25680e(C19458r.f62493i, "", c19333g);
            if (objM25680e == enumC18475a) {
                return enumC18475a;
            }
            str = strM25651f;
            c19328b2 = c19328b;
            obj = objM25680e;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String str2 = c19333g.f61835b;
            C19328B c19328b3 = c19333g.f61834a;
            C8541r.m11034b(obj);
            str = str2;
            c19328b2 = c19328b3;
        }
        String str3 = (String) obj;
        if (str == null || str3.length() <= 0) {
            return null;
        }
        return new C19329C(c19328b2, str, str3, str3, "");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: g */
    public final Object m25657g(AbstractC18775c abstractC18775c) {
        C19334H c19334h;
        if (abstractC18775c instanceof C19334H) {
            c19334h = (C19334H) abstractC18775c;
            int i10 = c19334h.f61842d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c19334h.f61842d = i10 - Integer.MIN_VALUE;
            } else {
                c19334h = new C19334H(this, abstractC18775c);
            }
        } else {
            c19334h = new C19334H(this, abstractC18775c);
        }
        Object objM25816e = c19334h.f61840b;
        Object obj = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c19334h.f61842d;
        if (i11 == 0) {
            C8541r.m11034b(objM25816e);
            C19458r c19458r = C19458r.f62485a;
            c19334h.f61839a = this;
            c19334h.f61842d = 1;
            objM25816e = c19458r.m25816e(c19334h);
            if (objM25816e != obj) {
            }
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objM25816e);
            return objM25816e;
        }
        this = c19334h.f61839a;
        C8541r.m11034b(objM25816e);
        List list = (List) objM25816e;
        Log.m20250d(f61849b, "getRecentLocationOptions(): " + list);
        c19334h.f61839a = null;
        c19334h.f61842d = 2;
        Object objM25653b = this.m25653b(list, c19334h);
        return objM25653b == obj ? obj : objM25653b;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x007b  */
    /* JADX WARN: Code duplicated, block: B:31:0x0089 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:32:0x008a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: h */
    public final Object m25658h(AbstractC18775c abstractC18775c) {
        C19335I c19335i;
        C19336J c19336j;
        C19328B c19328b;
        C19329C c19329c;
        Object objM25656e;
        if (abstractC18775c instanceof C19335I) {
            c19335i = (C19335I) abstractC18775c;
            int i10 = c19335i.f61847e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c19335i.f61847e = i10 - Integer.MIN_VALUE;
            } else {
                c19335i = new C19335I(this, abstractC18775c);
            }
        } else {
            c19335i = new C19335I(this, abstractC18775c);
        }
        Object objM25807a = c19335i.f61845c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c19335i.f61847e;
        if (i11 == 0) {
            C8541r.m11034b(objM25807a);
            c19335i.f61843a = this;
            c19335i.f61847e = 1;
            objM25807a = C19458r.m25807a(c19335i);
            if (objM25807a != enumC18475a) {
            }
            return enumC18475a;
        }
        if (i11 == 1) {
            this = c19335i.f61843a;
            C8541r.m11034b(objM25807a);
        } else {
            if (i11 != 2) {
                if (i11 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(objM25807a);
                return objM25807a;
            }
            c19328b = c19335i.f61844b;
            c19336j = c19335i.f61843a;
            C8541r.m11034b(objM25807a);
        }
        c19329c = (C19329C) objM25807a;
        if (c19329c == null) {
            return c19329c;
        }
        c19335i.f61843a = null;
        c19335i.f61844b = null;
        c19335i.f61847e = 3;
        objM25656e = c19336j.m25656e(c19328b, c19335i);
        if (objM25656e != enumC18475a) {
            return enumC18475a;
        }
        return objM25656e;
        C19328B c19328b2 = (C19328B) objM25807a;
        Log.m20250d(f61849b, "getSelectedLocationOption(): " + c19328b2);
        c19335i.f61843a = this;
        c19335i.f61844b = c19328b2;
        c19335i.f61847e = 2;
        Object objM25654c = this.m25654c(c19328b2, c19335i);
        if (objM25654c != enumC18475a) {
            c19336j = this;
            c19328b = c19328b2;
            objM25807a = objM25654c;
            c19329c = (C19329C) objM25807a;
            if (c19329c == null) {
                return c19329c;
            }
            c19335i.f61843a = null;
            c19335i.f61844b = null;
            c19335i.f61847e = 3;
            objM25656e = c19336j.m25656e(c19328b, c19335i);
            if (objM25656e != enumC18475a) {
                return objM25656e;
            }
        }
        return enumC18475a;
    }
}
