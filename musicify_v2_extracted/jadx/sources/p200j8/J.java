package p200j8;

import J3.C1334e;
import Nj.C1699g;
import Nj.Y;
import O.C1744d;
import Xj.b;
import com.apple.android.music.mediaapi.models.Error;
import com.google.android.exoplayer2.util.Log;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.l;
import p020ai.r;
import p042bi.n;
import p042bi.o;
import p042bi.v;
import p042bi.x;
import p129fi.a;
import p150gi.c;
import p222k9.m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final J f60277a = new J();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f60278b = J.class.getSimpleName();

    public static C a(m mVar, B b10) {
        String str = b10.f60243d == K.ADMINISTRATIVE_AREA ? mVar.f62640e : mVar.f62642g;
        String strF = f(b10);
        String str2 = mVar.f62643h;
        if (str != null && str2 != null && strF != null) {
            String str3 = mVar.f62641f;
            return new C(b10, strF, str, str3 != null ? C1334e.a(str, ", ", str3) : str, str2);
        }
        StringBuilder sbB = A6.m.b("convertMapApiResultToLocationOption(): city = ", str, " country = ", str2, " geohash = ");
        sbB.append(strF);
        Log.d(f60278b, sbB.toString());
        return null;
    }

    public static final String f(B b10) {
        double d10;
        int i10;
        double d11;
        if (b10 != null) {
            f60277a.getClass();
            double d12 = b10.f60240a;
            double dAbs = Math.abs(d12);
            double d13 = 90.0d;
            double d14 = b10.f60241b;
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
            Log.e(f60278b, "latitude/longitude given is out of range with values " + d12 + "/" + d14);
        }
        return null;
    }

    public static K i(String str) {
        K next;
        Iterator<K> it = K.a().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!l.c(next.name(), str));
        K k10 = next;
        return k10 == null ? K.LOCALITY : k10;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Serializable b(List list, c cVar) throws Throwable {
        D d10;
        ArrayList arrayList;
        C cA;
        p222k9.l[] lVarArr;
        if (cVar instanceof D) {
            d10 = (D) cVar;
            int i10 = d10.f60252d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                d10.f60252d = i10 - Integer.MIN_VALUE;
            } else {
                d10 = new D(this, cVar);
            }
        } else {
            d10 = new D(this, cVar);
        }
        Object objF = d10.f60250b;
        a aVar = a.COROUTINE_SUSPENDED;
        int i11 = d10.f60252d;
        String str = f60278b;
        if (i11 == 0) {
            r.b(objF);
            if (!list.isEmpty()) {
                Log.d(str, "fetchBulkReverseGeocode: fetching bulk reverse geocode > size " + list.size());
                new u();
                d10.f60249a = list;
                d10.f60252d = 1;
                String strJ0 = v.j0(list, ",", null, null, new C1744d(7), 30);
                Xj.c cVar2 = Y.f13596a;
                objF = C1699g.f(b.f26480b, new o(strJ0, null), d10);
                if (objF == aVar) {
                    return aVar;
                }
            }
            return x.f36258a;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        list = d10.f60249a;
        r.b(objF);
        p222k9.b bVar = (p222k9.b) objF;
        int i12 = 0;
        if (bVar == null || (lVarArr = bVar.f62589a) == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList(lVarArr.length);
            for (p222k9.l lVar : lVarArr) {
                m[] mVarArr = lVar.f62632a;
                arrayList.add(mVarArr != null ? (m) n.S(mVarArr) : null);
            }
        }
        Error[] errorArr = bVar != null ? bVar.f62590b : null;
        if (errorArr != null && errorArr.length != 0) {
            Log.e(str, "fetchBulkReverseGeocode: reverseBulkGeocode errors " + (bVar != null ? bVar.f62590b : null));
        }
        if (arrayList == null || arrayList.isEmpty()) {
            Log.d(str, "fetchBulkReverseGeocode: reverseBulkGeocode has null or empty address");
            return x.f36258a;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list) {
            int i13 = i12 + 1;
            if (i12 < 0) {
                o.z();
                throw null;
            }
            B b10 = (B) obj;
            m mVar = (m) v.e0(i12, arrayList);
            if (mVar != null) {
                f60277a.getClass();
                cA = a(mVar, b10);
            } else {
                cA = null;
            }
            if (cA != null) {
                arrayList2.add(cA);
            }
            i12 = i13;
        }
        return arrayList2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(B b10, c cVar) {
        E e10;
        if (cVar instanceof E) {
            e10 = (E) cVar;
            int i10 = e10.f60257e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                e10.f60257e = i10 - Integer.MIN_VALUE;
            } else {
                e10 = new E(this, cVar);
            }
        } else {
            e10 = new E(this, cVar);
        }
        Object objF = e10.f60255c;
        a aVar = a.COROUTINE_SUSPENDED;
        int i11 = e10.f60257e;
        String str = f60278b;
        if (i11 == 0) {
            r.b(objF);
            if (b10 != null) {
                Log.d(str, "fetchReverseGeocode: fetching reverse geocode from server");
                new u();
                e10.f60253a = this;
                e10.f60254b = b10;
                e10.f60257e = 1;
                String str2 = b10.f60240a + "," + b10.f60241b;
                Xj.c cVar2 = Y.f13596a;
                objF = C1699g.f(b.f26480b, new t(str2, null), e10);
                if (objF == aVar) {
                    return aVar;
                }
            }
            return null;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        b10 = e10.f60254b;
        this = e10.f60253a;
        r.b(objF);
        p222k9.l lVar = (p222k9.l) objF;
        m[] mVarArr = lVar != null ? lVar.f62632a : null;
        Error[] errorArr = lVar != null ? lVar.f62633b : null;
        if (errorArr != null && errorArr.length != 0) {
            Log.e(str, "fetchReverseGeocode: reverseGeocode errors " + (lVar != null ? lVar.f62633b : null));
        }
        if (mVarArr == null || mVarArr.length == 0) {
            Log.d(str, "fetchReverseGeocode: reverseGeocode has null or empty address");
            return null;
        }
        m mVar = mVarArr[0];
        this.getClass();
        return a(mVar, b10);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(B b10, c cVar) {
        F f10;
        String str;
        B b11;
        if (cVar instanceof F) {
            f10 = (F) cVar;
            int i10 = f10.f60262e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                f10.f60262e = i10 - Integer.MIN_VALUE;
            } else {
                f10 = new F(this, cVar);
            }
        } else {
            f10 = new F(this, cVar);
        }
        Object objD = f10.f60260c;
        a aVar = a.COROUTINE_SUSPENDED;
        int i11 = f10.f60262e;
        if (i11 == 0) {
            r.b(objD);
            p202ja.r rVar = p202ja.r.f60901a;
            f10.f60258a = b10;
            f10.f60262e = 1;
            objD = rVar.d(f10);
            if (objD != aVar) {
            }
            return aVar;
        }
        if (i11 == 1) {
            b10 = f10.f60258a;
            r.b(objD);
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String str2 = f10.f60259b;
            B b12 = f10.f60258a;
            r.b(objD);
            str = str2;
            b11 = b12;
        }
        String str3 = (String) objD;
        if (str == null && str3.length() > 0) {
            return new C(b11, str, str3, str3, "");
        }
        B b13 = (B) objD;
        if (b10 == null || !l.c(b13, b10)) {
            return null;
        }
        String strF = f(b10);
        p202ja.r rVar2 = p202ja.r.f60901a;
        f10.f60258a = b10;
        f10.f60259b = strF;
        f10.f60262e = 2;
        rVar2.getClass();
        Object objE = p202ja.r.f().e(p202ja.r.f60903c, "", f10);
        if (objE != aVar) {
            str = strF;
            b11 = b10;
            objD = objE;
            String str4 = (String) objD;
            return str == null ? null : null;
        }
        return aVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(B b10, c cVar) {
        G g10;
        String str;
        B b11;
        if (cVar instanceof G) {
            g10 = (G) cVar;
            int i10 = g10.f60267e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                g10.f60267e = i10 - Integer.MIN_VALUE;
            } else {
                g10 = new G(this, cVar);
            }
        } else {
            g10 = new G(this, cVar);
        }
        Object obj = g10.f60265c;
        a aVar = a.COROUTINE_SUSPENDED;
        int i11 = g10.f60267e;
        if (i11 == 0) {
            r.b(obj);
            if (b10 == null) {
                return null;
            }
            String strF = f(b10);
            p202ja.r rVar = p202ja.r.f60901a;
            g10.f60263a = b10;
            g10.f60264b = strF;
            g10.f60267e = 1;
            rVar.getClass();
            Object objE = p202ja.r.f().e(p202ja.r.f60909i, "", g10);
            if (objE == aVar) {
                return aVar;
            }
            str = strF;
            b11 = b10;
            obj = objE;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String str2 = g10.f60264b;
            B b12 = g10.f60263a;
            r.b(obj);
            str = str2;
            b11 = b12;
        }
        String str3 = (String) obj;
        if (str == null || str3.length() <= 0) {
            return null;
        }
        return new C(b11, str, str3, str3, "");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(c cVar) {
        H h3;
        if (cVar instanceof H) {
            h3 = (H) cVar;
            int i10 = h3.f60271d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                h3.f60271d = i10 - Integer.MIN_VALUE;
            } else {
                h3 = new H(this, cVar);
            }
        } else {
            h3 = new H(this, cVar);
        }
        Object objE = h3.f60269b;
        Object obj = a.COROUTINE_SUSPENDED;
        int i11 = h3.f60271d;
        if (i11 == 0) {
            r.b(objE);
            p202ja.r rVar = p202ja.r.f60901a;
            h3.f60268a = this;
            h3.f60271d = 1;
            objE = rVar.e(h3);
            if (objE != obj) {
            }
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(objE);
            return objE;
        }
        this = h3.f60268a;
        r.b(objE);
        List list = (List) objE;
        Log.d(f60278b, "getRecentLocationOptions(): " + list);
        h3.f60268a = null;
        h3.f60271d = 2;
        Object objB = this.b(list, h3);
        return objB == obj ? obj : objB;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x007b  */
    /* JADX WARN: Code duplicated, block: B:31:0x0089 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:32:0x008a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object h(c cVar) {
        I i10;
        J j10;
        B b10;
        C c10;
        Object objE;
        if (cVar instanceof I) {
            i10 = (I) cVar;
            int i11 = i10.f60276e;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                i10.f60276e = i11 - Integer.MIN_VALUE;
            } else {
                i10 = new I(this, cVar);
            }
        } else {
            i10 = new I(this, cVar);
        }
        Object objA = i10.f60274c;
        a aVar = a.COROUTINE_SUSPENDED;
        int i12 = i10.f60276e;
        if (i12 == 0) {
            r.b(objA);
            i10.f60272a = this;
            i10.f60276e = 1;
            objA = p202ja.r.a(i10);
            if (objA != aVar) {
            }
            return aVar;
        }
        if (i12 == 1) {
            this = i10.f60272a;
            r.b(objA);
        } else {
            if (i12 != 2) {
                if (i12 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(objA);
                return objA;
            }
            b10 = i10.f60273b;
            j10 = i10.f60272a;
            r.b(objA);
        }
        c10 = (C) objA;
        if (c10 == null) {
            return c10;
        }
        i10.f60272a = null;
        i10.f60273b = null;
        i10.f60276e = 3;
        objE = j10.e(b10, i10);
        if (objE != aVar) {
            return aVar;
        }
        return objE;
        B b11 = (B) objA;
        Log.d(f60278b, "getSelectedLocationOption(): " + b11);
        i10.f60272a = this;
        i10.f60273b = b11;
        i10.f60276e = 2;
        Object objC = this.c(b11, i10);
        if (objC != aVar) {
            j10 = this;
            b10 = b11;
            objA = objC;
            c10 = (C) objA;
            if (c10 == null) {
                return c10;
            }
            i10.f60272a = null;
            i10.f60273b = null;
            i10.f60276e = 3;
            objE = j10.e(b10, i10);
            if (objE != aVar) {
                return objE;
            }
        }
        return aVar;
    }
}
