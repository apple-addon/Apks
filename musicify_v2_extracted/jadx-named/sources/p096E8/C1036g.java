package p096E8;

import ai.C8541r;
import android.os.Looper;
import android.os.Parcel;
import bi.C10056H;
import com.apple.android.music.playback.player.mediasource.PurchaseResponse;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.util.LinkedHashMap;
import java.util.Map;
import ke.C19920a;
import kotlin.Pair;
import kotlin.jvm.internal.C19981l;
import ne.C20859p;
import p000A.C0001b;
import p030B8.C0265a;
import p052C8.C0567b;
import p052C8.C0571f;
import p083Dh.InterfaceC0873e;
import p118F9.C1364j;
import p144Ge.C1668c;
import p149Gj.C1708A;
import p159H8.C1909b;
import p196J4.C2802w1;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p452Ve.C7202l;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p721jk.C19575D;
import p750le.InterfaceC20374n;
import p928w8.C24389a;
import p928w8.C24391c;
import p928w8.C24392d;
import p950x9.C25009d1;
import p950x9.C25012e1;
import p950x9.C25013f;
import p950x9.C25016g;
import p950x9.C25019h;
import p950x9.C25022i;
import p950x9.C25025j;
import p950x9.C25028k;
import p950x9.C25031l;
import p950x9.C25034m;
import p950x9.C25037n;
import p950x9.C25040o;
import p950x9.C25043p;
import p950x9.C25046q;
import p950x9.C25049r;
import p950x9.C25052s;
import p972y9.C25345k;
import p992z8.C25762h;
import pe.C21633a;
import pe.C21635c;
import pe.C21636d;

/* JADX INFO: renamed from: E8.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C1036g implements InterfaceC0873e, InterfaceC20374n {

    /* JADX INFO: renamed from: a */
    public Object f3290a;

    public /* synthetic */ C1036g(Object obj) {
        this.f3290a = obj;
    }

    /* JADX WARN: Code duplicated, block: B:67:0x0152  */
    /* JADX WARN: Code duplicated, block: B:78:0x016a  */
    /* JADX WARN: Code duplicated, block: B:85:0x0196  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x018e, code lost:
    
        if (r3 == r4) goto L82;
     */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, java.lang.String, kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Object, java.lang.String, kotlin.coroutines.Continuation] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object m1750a(Long l, String str, String str2, String str3, LinkedHashMap linkedHashMap, AbstractC18775c abstractC18775c) throws Throwable {
        C25016g c25016g;
        String str4;
        String str5;
        C25009d1 c25009d1;
        Integer num;
        C19575D c19575d;
        ?? r10;
        Object obj;
        if (abstractC18775c instanceof C25016g) {
            c25016g = (C25016g) abstractC18775c;
            int i10 = c25016g.f85282f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c25016g.f85282f = i10 - Integer.MIN_VALUE;
            } else {
                c25016g = new C25016g(this, abstractC18775c);
            }
        } else {
            c25016g = new C25016g(this, abstractC18775c);
        }
        C25016g c25016g2 = c25016g;
        Object objM6224f = c25016g2.f85280d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c25016g2.f85282f;
        Integer num2 = null;
        if (i11 == 0) {
            C8541r.m11034b(objM6224f);
            C25009d1 c25009d2 = C25009d1.f85258a;
            String strM5e = C0001b.m5e("GET ", str3);
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            if (l != null && l.longValue() > 0) {
                linkedHashMap2.put(AppleHeaderName.XDsid, l.toString());
            }
            if (str != null && !C1708A.m2860Q(str)) {
                linkedHashMap2.put(AppleHeaderName.UserAgent, str);
            }
            if (str2 != null && !C1708A.m2860Q(str2)) {
                linkedHashMap2.put("Authorization", str2);
            }
            c25009d2.getClass();
            c25016g2.f85277a = c25009d2;
            c25016g2.f85278b = "GET";
            c25016g2.f85279c = strM5e;
            c25016g2.f85282f = 1;
            str4 = "GET";
            str5 = strM5e;
            Object objM31386a = ((C25345k) this.f3290a).m31386a(str3, str4, false, linkedHashMap2, linkedHashMap, null, c25016g2);
            if (objM31386a != enumC18475a) {
                c25009d1 = c25009d2;
                objM6224f = objM31386a;
            }
            return enumC18475a;
        }
        if (i11 != 1) {
            if (i11 == 2) {
                c19575d = (C19575D) c25016g2.f85279c;
                String str6 = c25016g2.f85278b;
                c25009d1 = (C25009d1) c25016g2.f85277a;
                try {
                    C8541r.m11034b(objM6224f);
                    str4 = str6;
                    num2 = num2;
                    if ("POST".equals(str4) || Looper.myLooper() != Looper.getMainLooper()) {
                        if (c19575d != null) {
                            c19575d.close();
                        }
                        return objM6224f;
                    }
                    c25009d1.getClass();
                    C25009d1 c25009d3 = C25009d1.f85258a;
                    C7858c c7858c = C4087Y.f13770a;
                    ExecutorC7857b executorC7857b = ExecutorC7857b.f26834b;
                    C25012e1 c25012e1 = new C25012e1(c19575d, num2);
                    c25016g2.f85277a = objM6224f;
                    c25016g2.f85278b = num2;
                    c25016g2.f85279c = num2;
                    c25016g2.f85282f = 3;
                    Object objM6224f2 = C4101g.m6224f(executorC7857b, c25012e1, c25016g2);
                    if (objM6224f2 != enumC18475a) {
                        Object obj2 = objM6224f;
                        objM6224f = objM6224f2;
                        obj = obj2;
                    }
                    return enumC18475a;
                } catch (Exception e10) {
                    e = e10;
                    str4 = str6;
                    r10 = num2;
                    try {
                        c25009d1.getClass();
                        C25009d1 c25009d4 = C25009d1.f85258a;
                        e.getMessage();
                        throw e;
                    } catch (Throwable th2) {
                        th = th2;
                        if (!"POST".equals(str4) && Looper.myLooper() == Looper.getMainLooper()) {
                            c25009d1.getClass();
                            C25009d1 c25009d5 = C25009d1.f85258a;
                            C7858c c7858c2 = C4087Y.f13770a;
                            ExecutorC7857b executorC7857b2 = ExecutorC7857b.f26834b;
                            C25012e1 c25012e2 = new C25012e1(c19575d, r10);
                            c25016g2.f85277a = th;
                            c25016g2.f85278b = r10;
                            c25016g2.f85279c = r10;
                            c25016g2.f85282f = 4;
                            objM6224f = C4101g.m6224f(executorC7857b2, c25012e2, c25016g2);
                        } else if (c19575d != null) {
                            c19575d.close();
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    str4 = str6;
                    r10 = num2;
                    if (!"POST".equals(str4)) {
                    }
                    if (c19575d != null) {
                        c19575d.close();
                    }
                    throw th;
                }
            }
            if (i11 != 3) {
                if (i11 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                th = (Throwable) c25016g2.f85277a;
                C8541r.m11034b(objM6224f);
                throw th;
            }
            obj = c25016g2.f85277a;
            C8541r.m11034b(objM6224f);
            return obj;
        }
        String str7 = (String) c25016g2.f85279c;
        String str8 = c25016g2.f85278b;
        C25009d1 c25009d6 = (C25009d1) c25016g2.f85277a;
        C8541r.m11034b(objM6224f);
        str4 = str8;
        c25009d1 = c25009d6;
        str5 = str7;
        C19575D c19575d2 = (C19575D) objM6224f;
        if (c19575d2 != null) {
            try {
                num = new Integer(c19575d2.f62885d);
            } catch (Exception e11) {
                e = e11;
                c19575d = c19575d2;
                c25009d1.getClass();
                C25009d1 c25009d7 = C25009d1.f85258a;
                e.getMessage();
                throw e;
            } catch (Throwable th4) {
                th = th4;
                c19575d = c19575d2;
                if (!"POST".equals(str4)) {
                }
                if (c19575d != null) {
                    c19575d.close();
                }
                throw th;
            }
        } else {
            num = num2;
        }
        C7858c c7858c3 = C4087Y.f13770a;
        ExecutorC7857b executorC7857b3 = ExecutorC7857b.f26834b;
        C25013f c25013f = new C25013f(c19575d2, str5, num, num2);
        c25016g2.f85277a = c25009d1;
        c25016g2.f85278b = str4;
        c25016g2.f85279c = c19575d2;
        c25016g2.f85282f = 2;
        Object objM6224f3 = C4101g.m6224f(executorC7857b3, c25013f, c25016g2);
        if (objM6224f3 != enumC18475a) {
            c19575d = c19575d2;
            objM6224f = objM6224f3;
            if ("POST".equals(str4)) {
            }
            if (c19575d != null) {
                c19575d.close();
            }
            return objM6224f;
        }
        return enumC18475a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p750le.InterfaceC20374n
    public void accept(Object obj, Object obj2) {
        C7202l c7202l = (C7202l) obj2;
        C19920a c19920a = C21635c.f70241l;
        C21633a c21633a = (C21633a) ((C21636d) obj).m27411z();
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(c21633a.f5438g);
        int i10 = C1668c.f5439a;
        C20859p c20859p = (C20859p) this.f3290a;
        if (c20859p == null) {
            parcelObtain.writeInt(0);
        } else {
            parcelObtain.writeInt(1);
            c20859p.writeToParcel(parcelObtain, 0);
        }
        try {
            c21633a.f5437f.transact(1, parcelObtain, null, 1);
            parcelObtain.recycle();
            c7202l.m9686b(null);
        } catch (Throwable th2) {
            parcelObtain.recycle();
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:63:0x0170  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x01a8, code lost:
    
        if (r3 == r5) goto L73;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [int, java.lang.Object] */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object m1751b(Long l, String str, String str2, String str3, String str4, String str5, Map map, AbstractC18775c abstractC18775c) throws Throwable {
        C25022i c25022i;
        C25009d1 c25009d1;
        String str6;
        String str7;
        C19575D c19575d;
        Object obj;
        if (abstractC18775c instanceof C25022i) {
            c25022i = (C25022i) abstractC18775c;
            int i10 = c25022i.f85309f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c25022i.f85309f = i10 - Integer.MIN_VALUE;
            } else {
                c25022i = new C25022i(this, abstractC18775c);
            }
        } else {
            c25022i = new C25022i(this, abstractC18775c);
        }
        Object objM6224f = c25022i.f85307d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        ?? r10 = c25022i.f85309f;
        try {
            try {
                if (r10 == 0) {
                    C8541r.m11034b(objM6224f);
                    LinkedHashMap linkedHashMapM14327v = C10056H.m14327v(map, C10056H.m14324s(new Pair("name", str4), new Pair("platform", str5)));
                    c25009d1 = C25009d1.f85258a;
                    String strM2297c = C1364j.m2297c("/v1/editorial/", str3, "/groupings");
                    String strM5e = C0001b.m5e("GET ", strM2297c);
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    if (l != null && l.longValue() > 0) {
                        linkedHashMap.put(AppleHeaderName.XDsid, l.toString());
                    }
                    if (str != 0 && !C1708A.m2860Q(str)) {
                        linkedHashMap.put(AppleHeaderName.UserAgent, str);
                    }
                    if (str2 != null && !C1708A.m2860Q(str2)) {
                        linkedHashMap.put("Authorization", str2);
                    }
                    c25009d1.getClass();
                    c25022i.f85304a = c25009d1;
                    c25022i.f85305b = "GET";
                    c25022i.f85306c = strM5e;
                    c25022i.f85309f = 1;
                    objM6224f = ((C25345k) this.f3290a).m31386a(strM2297c, "GET", false, linkedHashMap, linkedHashMapM14327v, null, c25022i);
                    if (objM6224f != enumC18475a) {
                        str6 = "GET";
                        str7 = strM5e;
                    }
                    return enumC18475a;
                }
                if (r10 == 1) {
                    str7 = (String) c25022i.f85306c;
                    String str8 = c25022i.f85305b;
                    C25009d1 c25009d2 = (C25009d1) c25022i.f85304a;
                    C8541r.m11034b(objM6224f);
                    c25009d1 = c25009d2;
                    str6 = str8;
                } else {
                    if (r10 == 2) {
                        c19575d = (C19575D) c25022i.f85306c;
                        str6 = c25022i.f85305b;
                        c25009d1 = (C25009d1) c25022i.f85304a;
                        C8541r.m11034b(objM6224f);
                        if ("POST".equals(str6) || Looper.myLooper() != Looper.getMainLooper()) {
                            if (c19575d != null) {
                                c19575d.close();
                            }
                            return objM6224f;
                        }
                        c25009d1.getClass();
                        C25009d1 c25009d3 = C25009d1.f85258a;
                        C7858c c7858c = C4087Y.f13770a;
                        ExecutorC7857b executorC7857b = ExecutorC7857b.f26834b;
                        C25012e1 c25012e1 = new C25012e1(c19575d, null);
                        c25022i.f85304a = objM6224f;
                        c25022i.f85305b = null;
                        c25022i.f85306c = null;
                        c25022i.f85309f = 3;
                        Object objM6224f2 = C4101g.m6224f(executorC7857b, c25012e1, c25022i);
                        if (objM6224f2 != enumC18475a) {
                            Object obj2 = objM6224f;
                            objM6224f = objM6224f2;
                            obj = obj2;
                        }
                        return enumC18475a;
                    }
                    if (r10 != 3) {
                        if (r10 != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        th = (Throwable) c25022i.f85304a;
                        C8541r.m11034b(objM6224f);
                        throw th;
                    }
                    obj = c25022i.f85304a;
                    C8541r.m11034b(objM6224f);
                }
                return obj;
                c19575d = (C19575D) objM6224f;
                Integer num = c19575d != null ? new Integer(c19575d.f62885d) : null;
                C7858c c7858c2 = C4087Y.f13770a;
                ExecutorC7857b executorC7857b2 = ExecutorC7857b.f26834b;
                C25019h c25019h = new C25019h(c19575d, str7, num, null);
                c25022i.f85304a = c25009d1;
                c25022i.f85305b = str6;
                c25022i.f85306c = c19575d;
                c25022i.f85309f = 2;
                objM6224f = C4101g.m6224f(executorC7857b2, c25019h, c25022i);
                if (objM6224f != enumC18475a) {
                    if ("POST".equals(str6)) {
                    }
                    if (c19575d != null) {
                        c19575d.close();
                    }
                    return objM6224f;
                }
            } catch (Exception e10) {
                r10.getClass();
                C25009d1 c25009d4 = C25009d1.f85258a;
                e10.getMessage();
                throw e10;
            }
        } catch (Throwable th2) {
            th = th2;
            if ("POST".equals(str2) && Looper.myLooper() == Looper.getMainLooper()) {
                r10.getClass();
                C25009d1 c25009d5 = C25009d1.f85258a;
                C7858c c7858c3 = C4087Y.f13770a;
                ExecutorC7857b executorC7857b3 = ExecutorC7857b.f26834b;
                C25012e1 c25012e2 = new C25012e1(str, null);
                c25022i.f85304a = th;
                c25022i.f85305b = null;
                c25022i.f85306c = null;
                c25022i.f85309f = 4;
                objM6224f = C4101g.m6224f(executorC7857b3, c25012e2, c25022i);
            } else if (str != 0) {
                str.close();
            }
        }
        return enumC18475a;
    }

    /* JADX WARN: Code duplicated, block: B:63:0x0161  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0199, code lost:
    
        if (r3 == r5) goto L73;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [int, java.lang.Object] */
    /* JADX INFO: renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object m1752c(Long l, String str, String str2, String str3, String str4, String str5, Map map, AbstractC18775c abstractC18775c) throws Throwable {
        C25028k c25028k;
        C25009d1 c25009d1;
        String str6;
        String str7;
        C19575D c19575d;
        Object obj;
        if (abstractC18775c instanceof C25028k) {
            c25028k = (C25028k) abstractC18775c;
            int i10 = c25028k.f85334f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c25028k.f85334f = i10 - Integer.MIN_VALUE;
            } else {
                c25028k = new C25028k(this, abstractC18775c);
            }
        } else {
            c25028k = new C25028k(this, abstractC18775c);
        }
        Object objM6224f = c25028k.f85332d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        ?? r10 = c25028k.f85334f;
        try {
            try {
                if (r10 == 0) {
                    C8541r.m11034b(objM6224f);
                    Map mapM14328w = C10056H.m14328w(map, new Pair("platform", str5));
                    c25009d1 = C25009d1.f85258a;
                    String strM4655d = C2802w1.m4655d("/v1/editorial/", str3, "/groupings/", str4);
                    String strM5e = C0001b.m5e("GET ", strM4655d);
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    if (l != null && l.longValue() > 0) {
                        linkedHashMap.put(AppleHeaderName.XDsid, l.toString());
                    }
                    if (str != 0 && !C1708A.m2860Q(str)) {
                        linkedHashMap.put(AppleHeaderName.UserAgent, str);
                    }
                    if (str2 != null && !C1708A.m2860Q(str2)) {
                        linkedHashMap.put("Authorization", str2);
                    }
                    c25009d1.getClass();
                    c25028k.f85329a = c25009d1;
                    c25028k.f85330b = "GET";
                    c25028k.f85331c = strM5e;
                    c25028k.f85334f = 1;
                    objM6224f = ((C25345k) this.f3290a).m31386a(strM4655d, "GET", false, linkedHashMap, mapM14328w, null, c25028k);
                    if (objM6224f != enumC18475a) {
                        str6 = "GET";
                        str7 = strM5e;
                    }
                    return enumC18475a;
                }
                if (r10 == 1) {
                    str7 = (String) c25028k.f85331c;
                    String str8 = c25028k.f85330b;
                    C25009d1 c25009d2 = (C25009d1) c25028k.f85329a;
                    C8541r.m11034b(objM6224f);
                    c25009d1 = c25009d2;
                    str6 = str8;
                } else {
                    if (r10 == 2) {
                        c19575d = (C19575D) c25028k.f85331c;
                        str6 = c25028k.f85330b;
                        c25009d1 = (C25009d1) c25028k.f85329a;
                        C8541r.m11034b(objM6224f);
                        if ("POST".equals(str6) || Looper.myLooper() != Looper.getMainLooper()) {
                            if (c19575d != null) {
                                c19575d.close();
                            }
                            return objM6224f;
                        }
                        c25009d1.getClass();
                        C25009d1 c25009d3 = C25009d1.f85258a;
                        C7858c c7858c = C4087Y.f13770a;
                        ExecutorC7857b executorC7857b = ExecutorC7857b.f26834b;
                        C25012e1 c25012e1 = new C25012e1(c19575d, null);
                        c25028k.f85329a = objM6224f;
                        c25028k.f85330b = null;
                        c25028k.f85331c = null;
                        c25028k.f85334f = 3;
                        Object objM6224f2 = C4101g.m6224f(executorC7857b, c25012e1, c25028k);
                        if (objM6224f2 != enumC18475a) {
                            Object obj2 = objM6224f;
                            objM6224f = objM6224f2;
                            obj = obj2;
                        }
                        return enumC18475a;
                    }
                    if (r10 != 3) {
                        if (r10 != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        th = (Throwable) c25028k.f85329a;
                        C8541r.m11034b(objM6224f);
                        throw th;
                    }
                    obj = c25028k.f85329a;
                    C8541r.m11034b(objM6224f);
                }
                return obj;
                c19575d = (C19575D) objM6224f;
                Integer num = c19575d != null ? new Integer(c19575d.f62885d) : null;
                C7858c c7858c2 = C4087Y.f13770a;
                ExecutorC7857b executorC7857b2 = ExecutorC7857b.f26834b;
                C25025j c25025j = new C25025j(c19575d, str7, num, null);
                c25028k.f85329a = c25009d1;
                c25028k.f85330b = str6;
                c25028k.f85331c = c19575d;
                c25028k.f85334f = 2;
                objM6224f = C4101g.m6224f(executorC7857b2, c25025j, c25028k);
                if (objM6224f != enumC18475a) {
                    if ("POST".equals(str6)) {
                    }
                    if (c19575d != null) {
                        c19575d.close();
                    }
                    return objM6224f;
                }
            } catch (Exception e10) {
                r10.getClass();
                C25009d1 c25009d4 = C25009d1.f85258a;
                e10.getMessage();
                throw e10;
            }
        } catch (Throwable th2) {
            th = th2;
            if ("POST".equals(str2) && Looper.myLooper() == Looper.getMainLooper()) {
                r10.getClass();
                C25009d1 c25009d5 = C25009d1.f85258a;
                C7858c c7858c3 = C4087Y.f13770a;
                ExecutorC7857b executorC7857b3 = ExecutorC7857b.f26834b;
                C25012e1 c25012e2 = new C25012e1(str, null);
                c25028k.f85329a = th;
                c25028k.f85330b = null;
                c25028k.f85331c = null;
                c25028k.f85334f = 4;
                objM6224f = C4101g.m6224f(executorC7857b3, c25012e2, c25028k);
            } else if (str != 0) {
                str.close();
            }
        }
        return enumC18475a;
    }

    /* JADX WARN: Code duplicated, block: B:67:0x015c  */
    /* JADX WARN: Code duplicated, block: B:78:0x0174  */
    /* JADX WARN: Code duplicated, block: B:85:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0198, code lost:
    
        if (r3 == r4) goto L82;
     */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, java.lang.String, kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Object, java.lang.String, kotlin.coroutines.Continuation] */
    /* JADX INFO: renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object m1753d(Long l, String str, String str2, String str3, String str4, LinkedHashMap linkedHashMap, AbstractC18775c abstractC18775c) throws Throwable {
        C25034m c25034m;
        String str5;
        String str6;
        int i10;
        C25009d1 c25009d1;
        Integer num;
        C19575D c19575d;
        ?? r10;
        Object obj;
        if (abstractC18775c instanceof C25034m) {
            c25034m = (C25034m) abstractC18775c;
            int i11 = c25034m.f85361f;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c25034m.f85361f = i11 - Integer.MIN_VALUE;
            } else {
                c25034m = new C25034m(this, abstractC18775c);
            }
        } else {
            c25034m = new C25034m(this, abstractC18775c);
        }
        C25034m c25034m2 = c25034m;
        Object objM6224f = c25034m2.f85359d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i12 = c25034m2.f85361f;
        Integer num2 = null;
        if (i12 == 0) {
            C8541r.m11034b(objM6224f);
            C25009d1 c25009d2 = C25009d1.f85258a;
            String strM4655d = C2802w1.m4655d("/v1/editorial/", str3, "/multiplex/", str4);
            String strM5e = C0001b.m5e("GET ", strM4655d);
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            if (l != null && l.longValue() > 0) {
                linkedHashMap2.put(AppleHeaderName.XDsid, l.toString());
            }
            if (str != null && !C1708A.m2860Q(str)) {
                linkedHashMap2.put(AppleHeaderName.UserAgent, str);
            }
            if (str2 != null && !C1708A.m2860Q(str2)) {
                linkedHashMap2.put("Authorization", str2);
            }
            c25009d2.getClass();
            c25034m2.f85356a = c25009d2;
            c25034m2.f85357b = "GET";
            c25034m2.f85358c = strM5e;
            c25034m2.f85361f = 1;
            str5 = "GET";
            str6 = strM5e;
            i10 = 2;
            Object objM31386a = ((C25345k) this.f3290a).m31386a(strM4655d, str5, false, linkedHashMap2, linkedHashMap, null, c25034m2);
            if (objM31386a != enumC18475a) {
                c25009d1 = c25009d2;
                objM6224f = objM31386a;
            }
            return enumC18475a;
        }
        if (i12 != 1) {
            if (i12 == 2) {
                c19575d = (C19575D) c25034m2.f85358c;
                String str7 = c25034m2.f85357b;
                c25009d1 = (C25009d1) c25034m2.f85356a;
                try {
                    C8541r.m11034b(objM6224f);
                    str5 = str7;
                    num2 = num2;
                    if ("POST".equals(str5) || Looper.myLooper() != Looper.getMainLooper()) {
                        if (c19575d != null) {
                            c19575d.close();
                        }
                        return objM6224f;
                    }
                    c25009d1.getClass();
                    C25009d1 c25009d3 = C25009d1.f85258a;
                    C7858c c7858c = C4087Y.f13770a;
                    ExecutorC7857b executorC7857b = ExecutorC7857b.f26834b;
                    C25012e1 c25012e1 = new C25012e1(c19575d, num2);
                    c25034m2.f85356a = objM6224f;
                    c25034m2.f85357b = num2;
                    c25034m2.f85358c = num2;
                    c25034m2.f85361f = 3;
                    Object objM6224f2 = C4101g.m6224f(executorC7857b, c25012e1, c25034m2);
                    if (objM6224f2 != enumC18475a) {
                        Object obj2 = objM6224f;
                        objM6224f = objM6224f2;
                        obj = obj2;
                    }
                    return enumC18475a;
                } catch (Exception e10) {
                    e = e10;
                    str5 = str7;
                    r10 = num2;
                    try {
                        c25009d1.getClass();
                        C25009d1 c25009d4 = C25009d1.f85258a;
                        e.getMessage();
                        throw e;
                    } catch (Throwable th2) {
                        th = th2;
                        if (!"POST".equals(str5) && Looper.myLooper() == Looper.getMainLooper()) {
                            c25009d1.getClass();
                            C25009d1 c25009d5 = C25009d1.f85258a;
                            C7858c c7858c2 = C4087Y.f13770a;
                            ExecutorC7857b executorC7857b2 = ExecutorC7857b.f26834b;
                            C25012e1 c25012e2 = new C25012e1(c19575d, r10);
                            c25034m2.f85356a = th;
                            c25034m2.f85357b = r10;
                            c25034m2.f85358c = r10;
                            c25034m2.f85361f = 4;
                            objM6224f = C4101g.m6224f(executorC7857b2, c25012e2, c25034m2);
                        } else if (c19575d != null) {
                            c19575d.close();
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    str5 = str7;
                    r10 = num2;
                    if (!"POST".equals(str5)) {
                    }
                    if (c19575d != null) {
                        c19575d.close();
                    }
                    throw th;
                }
            }
            if (i12 != 3) {
                if (i12 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                th = (Throwable) c25034m2.f85356a;
                C8541r.m11034b(objM6224f);
                throw th;
            }
            obj = c25034m2.f85356a;
            C8541r.m11034b(objM6224f);
            return obj;
        }
        String str8 = (String) c25034m2.f85358c;
        String str9 = c25034m2.f85357b;
        C25009d1 c25009d6 = (C25009d1) c25034m2.f85356a;
        C8541r.m11034b(objM6224f);
        str5 = str9;
        c25009d1 = c25009d6;
        str6 = str8;
        i10 = 2;
        C19575D c19575d2 = (C19575D) objM6224f;
        if (c19575d2 != null) {
            try {
                num = new Integer(c19575d2.f62885d);
            } catch (Exception e11) {
                e = e11;
                c19575d = c19575d2;
                c25009d1.getClass();
                C25009d1 c25009d7 = C25009d1.f85258a;
                e.getMessage();
                throw e;
            } catch (Throwable th4) {
                th = th4;
                c19575d = c19575d2;
                if (!"POST".equals(str5)) {
                }
                if (c19575d != null) {
                    c19575d.close();
                }
                throw th;
            }
        } else {
            num = num2;
        }
        C7858c c7858c3 = C4087Y.f13770a;
        ExecutorC7857b executorC7857b3 = ExecutorC7857b.f26834b;
        C25031l c25031l = new C25031l(c19575d2, str6, num, num2);
        c25034m2.f85356a = c25009d1;
        c25034m2.f85357b = str5;
        c25034m2.f85358c = c19575d2;
        c25034m2.f85361f = i10;
        Object objM6224f3 = C4101g.m6224f(executorC7857b3, c25031l, c25034m2);
        if (objM6224f3 != enumC18475a) {
            c19575d = c19575d2;
            objM6224f = objM6224f3;
            if ("POST".equals(str5)) {
            }
            if (c19575d != null) {
                c19575d.close();
            }
            return objM6224f;
        }
        return enumC18475a;
    }

    /* JADX WARN: Code duplicated, block: B:67:0x015c  */
    /* JADX WARN: Code duplicated, block: B:78:0x0174  */
    /* JADX WARN: Code duplicated, block: B:85:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0198, code lost:
    
        if (r3 == r4) goto L82;
     */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, java.lang.String, kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Object, java.lang.String, kotlin.coroutines.Continuation] */
    /* JADX INFO: renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object m1754e(Long l, String str, String str2, String str3, String str4, LinkedHashMap linkedHashMap, AbstractC18775c abstractC18775c) throws Throwable {
        C25040o c25040o;
        String str5;
        String str6;
        int i10;
        C25009d1 c25009d1;
        Integer num;
        C19575D c19575d;
        ?? r10;
        Object obj;
        if (abstractC18775c instanceof C25040o) {
            c25040o = (C25040o) abstractC18775c;
            int i11 = c25040o.f85383f;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c25040o.f85383f = i11 - Integer.MIN_VALUE;
            } else {
                c25040o = new C25040o(this, abstractC18775c);
            }
        } else {
            c25040o = new C25040o(this, abstractC18775c);
        }
        C25040o c25040o2 = c25040o;
        Object objM6224f = c25040o2.f85381d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i12 = c25040o2.f85383f;
        Integer num2 = null;
        if (i12 == 0) {
            C8541r.m11034b(objM6224f);
            C25009d1 c25009d2 = C25009d1.f85258a;
            String strM4655d = C2802w1.m4655d("/v1/editorial/", str3, "/multirooms/", str4);
            String strM5e = C0001b.m5e("GET ", strM4655d);
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            if (l != null && l.longValue() > 0) {
                linkedHashMap2.put(AppleHeaderName.XDsid, l.toString());
            }
            if (str != null && !C1708A.m2860Q(str)) {
                linkedHashMap2.put(AppleHeaderName.UserAgent, str);
            }
            if (str2 != null && !C1708A.m2860Q(str2)) {
                linkedHashMap2.put("Authorization", str2);
            }
            c25009d2.getClass();
            c25040o2.f85378a = c25009d2;
            c25040o2.f85379b = "GET";
            c25040o2.f85380c = strM5e;
            c25040o2.f85383f = 1;
            str5 = "GET";
            str6 = strM5e;
            i10 = 2;
            Object objM31386a = ((C25345k) this.f3290a).m31386a(strM4655d, str5, false, linkedHashMap2, linkedHashMap, null, c25040o2);
            if (objM31386a != enumC18475a) {
                c25009d1 = c25009d2;
                objM6224f = objM31386a;
            }
            return enumC18475a;
        }
        if (i12 != 1) {
            if (i12 == 2) {
                c19575d = (C19575D) c25040o2.f85380c;
                String str7 = c25040o2.f85379b;
                c25009d1 = (C25009d1) c25040o2.f85378a;
                try {
                    C8541r.m11034b(objM6224f);
                    str5 = str7;
                    num2 = num2;
                    if ("POST".equals(str5) || Looper.myLooper() != Looper.getMainLooper()) {
                        if (c19575d != null) {
                            c19575d.close();
                        }
                        return objM6224f;
                    }
                    c25009d1.getClass();
                    C25009d1 c25009d3 = C25009d1.f85258a;
                    C7858c c7858c = C4087Y.f13770a;
                    ExecutorC7857b executorC7857b = ExecutorC7857b.f26834b;
                    C25012e1 c25012e1 = new C25012e1(c19575d, num2);
                    c25040o2.f85378a = objM6224f;
                    c25040o2.f85379b = num2;
                    c25040o2.f85380c = num2;
                    c25040o2.f85383f = 3;
                    Object objM6224f2 = C4101g.m6224f(executorC7857b, c25012e1, c25040o2);
                    if (objM6224f2 != enumC18475a) {
                        Object obj2 = objM6224f;
                        objM6224f = objM6224f2;
                        obj = obj2;
                    }
                    return enumC18475a;
                } catch (Exception e10) {
                    e = e10;
                    str5 = str7;
                    r10 = num2;
                    try {
                        c25009d1.getClass();
                        C25009d1 c25009d4 = C25009d1.f85258a;
                        e.getMessage();
                        throw e;
                    } catch (Throwable th2) {
                        th = th2;
                        if (!"POST".equals(str5) && Looper.myLooper() == Looper.getMainLooper()) {
                            c25009d1.getClass();
                            C25009d1 c25009d5 = C25009d1.f85258a;
                            C7858c c7858c2 = C4087Y.f13770a;
                            ExecutorC7857b executorC7857b2 = ExecutorC7857b.f26834b;
                            C25012e1 c25012e2 = new C25012e1(c19575d, r10);
                            c25040o2.f85378a = th;
                            c25040o2.f85379b = r10;
                            c25040o2.f85380c = r10;
                            c25040o2.f85383f = 4;
                            objM6224f = C4101g.m6224f(executorC7857b2, c25012e2, c25040o2);
                        } else if (c19575d != null) {
                            c19575d.close();
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    str5 = str7;
                    r10 = num2;
                    if (!"POST".equals(str5)) {
                    }
                    if (c19575d != null) {
                        c19575d.close();
                    }
                    throw th;
                }
            }
            if (i12 != 3) {
                if (i12 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                th = (Throwable) c25040o2.f85378a;
                C8541r.m11034b(objM6224f);
                throw th;
            }
            obj = c25040o2.f85378a;
            C8541r.m11034b(objM6224f);
            return obj;
        }
        String str8 = (String) c25040o2.f85380c;
        String str9 = c25040o2.f85379b;
        C25009d1 c25009d6 = (C25009d1) c25040o2.f85378a;
        C8541r.m11034b(objM6224f);
        str5 = str9;
        c25009d1 = c25009d6;
        str6 = str8;
        i10 = 2;
        C19575D c19575d2 = (C19575D) objM6224f;
        if (c19575d2 != null) {
            try {
                num = new Integer(c19575d2.f62885d);
            } catch (Exception e11) {
                e = e11;
                c19575d = c19575d2;
                c25009d1.getClass();
                C25009d1 c25009d7 = C25009d1.f85258a;
                e.getMessage();
                throw e;
            } catch (Throwable th4) {
                th = th4;
                c19575d = c19575d2;
                if (!"POST".equals(str5)) {
                }
                if (c19575d != null) {
                    c19575d.close();
                }
                throw th;
            }
        } else {
            num = num2;
        }
        C7858c c7858c3 = C4087Y.f13770a;
        ExecutorC7857b executorC7857b3 = ExecutorC7857b.f26834b;
        C25037n c25037n = new C25037n(c19575d2, str6, num, num2);
        c25040o2.f85378a = c25009d1;
        c25040o2.f85379b = str5;
        c25040o2.f85380c = c19575d2;
        c25040o2.f85383f = i10;
        Object objM6224f3 = C4101g.m6224f(executorC7857b3, c25037n, c25040o2);
        if (objM6224f3 != enumC18475a) {
            c19575d = c19575d2;
            objM6224f = objM6224f3;
            if ("POST".equals(str5)) {
            }
            if (c19575d != null) {
                c19575d.close();
            }
            return objM6224f;
        }
        return enumC18475a;
    }

    /* JADX WARN: Code duplicated, block: B:67:0x015a  */
    /* JADX WARN: Code duplicated, block: B:78:0x0172  */
    /* JADX WARN: Code duplicated, block: B:85:0x019e  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0196, code lost:
    
        if (r3 == r4) goto L82;
     */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, java.lang.String, kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Object, java.lang.String, kotlin.coroutines.Continuation] */
    /* JADX INFO: renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object m1755f(Long l, String str, String str2, String str3, LinkedHashMap linkedHashMap, AbstractC18775c abstractC18775c) throws Throwable {
        C25046q c25046q;
        String str4;
        String str5;
        int i10;
        C25009d1 c25009d1;
        Integer num;
        C19575D c19575d;
        ?? r10;
        Object obj;
        if (abstractC18775c instanceof C25046q) {
            c25046q = (C25046q) abstractC18775c;
            int i11 = c25046q.f85410f;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c25046q.f85410f = i11 - Integer.MIN_VALUE;
            } else {
                c25046q = new C25046q(this, abstractC18775c);
            }
        } else {
            c25046q = new C25046q(this, abstractC18775c);
        }
        C25046q c25046q2 = c25046q;
        Object objM6224f = c25046q2.f85408d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i12 = c25046q2.f85410f;
        Integer num2 = null;
        if (i12 == 0) {
            C8541r.m11034b(objM6224f);
            C25009d1 c25009d2 = C25009d1.f85258a;
            String strM2297c = C1364j.m2297c("/v1/editorial/", str3, "/groupings");
            String strM5e = C0001b.m5e("GET ", strM2297c);
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            if (l != null && l.longValue() > 0) {
                linkedHashMap2.put(AppleHeaderName.XDsid, l.toString());
            }
            if (str != null && !C1708A.m2860Q(str)) {
                linkedHashMap2.put(AppleHeaderName.UserAgent, str);
            }
            if (str2 != null && !C1708A.m2860Q(str2)) {
                linkedHashMap2.put("Authorization", str2);
            }
            c25009d2.getClass();
            c25046q2.f85405a = c25009d2;
            c25046q2.f85406b = "GET";
            c25046q2.f85407c = strM5e;
            c25046q2.f85410f = 1;
            str4 = "GET";
            str5 = strM5e;
            i10 = 2;
            Object objM31386a = ((C25345k) this.f3290a).m31386a(strM2297c, str4, false, linkedHashMap2, linkedHashMap, null, c25046q2);
            if (objM31386a != enumC18475a) {
                c25009d1 = c25009d2;
                objM6224f = objM31386a;
            }
            return enumC18475a;
        }
        if (i12 != 1) {
            if (i12 == 2) {
                c19575d = (C19575D) c25046q2.f85407c;
                String str6 = c25046q2.f85406b;
                c25009d1 = (C25009d1) c25046q2.f85405a;
                try {
                    C8541r.m11034b(objM6224f);
                    str4 = str6;
                    num2 = num2;
                    if ("POST".equals(str4) || Looper.myLooper() != Looper.getMainLooper()) {
                        if (c19575d != null) {
                            c19575d.close();
                        }
                        return objM6224f;
                    }
                    c25009d1.getClass();
                    C25009d1 c25009d3 = C25009d1.f85258a;
                    C7858c c7858c = C4087Y.f13770a;
                    ExecutorC7857b executorC7857b = ExecutorC7857b.f26834b;
                    C25012e1 c25012e1 = new C25012e1(c19575d, num2);
                    c25046q2.f85405a = objM6224f;
                    c25046q2.f85406b = num2;
                    c25046q2.f85407c = num2;
                    c25046q2.f85410f = 3;
                    Object objM6224f2 = C4101g.m6224f(executorC7857b, c25012e1, c25046q2);
                    if (objM6224f2 != enumC18475a) {
                        Object obj2 = objM6224f;
                        objM6224f = objM6224f2;
                        obj = obj2;
                    }
                    return enumC18475a;
                } catch (Exception e10) {
                    e = e10;
                    str4 = str6;
                    r10 = num2;
                    try {
                        c25009d1.getClass();
                        C25009d1 c25009d4 = C25009d1.f85258a;
                        e.getMessage();
                        throw e;
                    } catch (Throwable th2) {
                        th = th2;
                        if (!"POST".equals(str4) && Looper.myLooper() == Looper.getMainLooper()) {
                            c25009d1.getClass();
                            C25009d1 c25009d5 = C25009d1.f85258a;
                            C7858c c7858c2 = C4087Y.f13770a;
                            ExecutorC7857b executorC7857b2 = ExecutorC7857b.f26834b;
                            C25012e1 c25012e2 = new C25012e1(c19575d, r10);
                            c25046q2.f85405a = th;
                            c25046q2.f85406b = r10;
                            c25046q2.f85407c = r10;
                            c25046q2.f85410f = 4;
                            objM6224f = C4101g.m6224f(executorC7857b2, c25012e2, c25046q2);
                        } else if (c19575d != null) {
                            c19575d.close();
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    str4 = str6;
                    r10 = num2;
                    if (!"POST".equals(str4)) {
                    }
                    if (c19575d != null) {
                        c19575d.close();
                    }
                    throw th;
                }
            }
            if (i12 != 3) {
                if (i12 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                th = (Throwable) c25046q2.f85405a;
                C8541r.m11034b(objM6224f);
                throw th;
            }
            obj = c25046q2.f85405a;
            C8541r.m11034b(objM6224f);
            return obj;
        }
        String str7 = (String) c25046q2.f85407c;
        String str8 = c25046q2.f85406b;
        C25009d1 c25009d6 = (C25009d1) c25046q2.f85405a;
        C8541r.m11034b(objM6224f);
        str4 = str8;
        c25009d1 = c25009d6;
        str5 = str7;
        i10 = 2;
        C19575D c19575d2 = (C19575D) objM6224f;
        if (c19575d2 != null) {
            try {
                num = new Integer(c19575d2.f62885d);
            } catch (Exception e11) {
                e = e11;
                c19575d = c19575d2;
                c25009d1.getClass();
                C25009d1 c25009d7 = C25009d1.f85258a;
                e.getMessage();
                throw e;
            } catch (Throwable th4) {
                th = th4;
                c19575d = c19575d2;
                if (!"POST".equals(str4)) {
                }
                if (c19575d != null) {
                    c19575d.close();
                }
                throw th;
            }
        } else {
            num = num2;
        }
        C7858c c7858c3 = C4087Y.f13770a;
        ExecutorC7857b executorC7857b3 = ExecutorC7857b.f26834b;
        C25043p c25043p = new C25043p(c19575d2, str5, num, num2);
        c25046q2.f85405a = c25009d1;
        c25046q2.f85406b = str4;
        c25046q2.f85407c = c19575d2;
        c25046q2.f85410f = i10;
        Object objM6224f3 = C4101g.m6224f(executorC7857b3, c25043p, c25046q2);
        if (objM6224f3 != enumC18475a) {
            c19575d = c19575d2;
            objM6224f = objM6224f3;
            if ("POST".equals(str4)) {
            }
            if (c19575d != null) {
                c19575d.close();
            }
            return objM6224f;
        }
        return enumC18475a;
    }

    /* JADX WARN: Code duplicated, block: B:63:0x0148  */
    /* JADX WARN: Code duplicated, block: B:74:0x0160  */
    /* JADX WARN: Code duplicated, block: B:81:0x018c  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0184, code lost:
    
        if (r3 == r4) goto L78;
     */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, java.lang.String, kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Object, java.lang.String, kotlin.coroutines.Continuation] */
    /* JADX INFO: renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object m1756g(String str, String str2, String str3, String str4, Map map, AbstractC18775c abstractC18775c) throws Throwable {
        C25052s c25052s;
        String str5;
        String str6;
        C25009d1 c25009d1;
        Integer num;
        C19575D c19575d;
        ?? r10;
        Object obj;
        if (abstractC18775c instanceof C25052s) {
            c25052s = (C25052s) abstractC18775c;
            int i10 = c25052s.f85437f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c25052s.f85437f = i10 - Integer.MIN_VALUE;
            } else {
                c25052s = new C25052s(this, abstractC18775c);
            }
        } else {
            c25052s = new C25052s(this, abstractC18775c);
        }
        C25052s c25052s2 = c25052s;
        Object objM6224f = c25052s2.f85435d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c25052s2.f85437f;
        Integer num2 = null;
        if (i11 == 0) {
            C8541r.m11034b(objM6224f);
            C25009d1 c25009d2 = C25009d1.f85258a;
            String strM4655d = C2802w1.m4655d("/v1/editorial/", str3, "/rooms/", str4);
            String strM5e = C0001b.m5e("GET ", strM4655d);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (str != null && !C1708A.m2860Q(str)) {
                linkedHashMap.put(AppleHeaderName.UserAgent, str);
            }
            if (str2 != null && !C1708A.m2860Q(str2)) {
                linkedHashMap.put("Authorization", str2);
            }
            c25009d2.getClass();
            c25052s2.f85432a = c25009d2;
            c25052s2.f85433b = "GET";
            c25052s2.f85434c = strM5e;
            c25052s2.f85437f = 1;
            str5 = "GET";
            str6 = strM5e;
            Object objM31386a = ((C25345k) this.f3290a).m31386a(strM4655d, str5, false, linkedHashMap, map, null, c25052s2);
            if (objM31386a != enumC18475a) {
                c25009d1 = c25009d2;
                objM6224f = objM31386a;
            }
            return enumC18475a;
        }
        if (i11 != 1) {
            if (i11 == 2) {
                c19575d = (C19575D) c25052s2.f85434c;
                String str7 = c25052s2.f85433b;
                c25009d1 = (C25009d1) c25052s2.f85432a;
                try {
                    C8541r.m11034b(objM6224f);
                    str5 = str7;
                    num2 = num2;
                    if ("POST".equals(str5) || Looper.myLooper() != Looper.getMainLooper()) {
                        if (c19575d != null) {
                            c19575d.close();
                        }
                        return objM6224f;
                    }
                    c25009d1.getClass();
                    C25009d1 c25009d3 = C25009d1.f85258a;
                    C7858c c7858c = C4087Y.f13770a;
                    ExecutorC7857b executorC7857b = ExecutorC7857b.f26834b;
                    C25012e1 c25012e1 = new C25012e1(c19575d, num2);
                    c25052s2.f85432a = objM6224f;
                    c25052s2.f85433b = num2;
                    c25052s2.f85434c = num2;
                    c25052s2.f85437f = 3;
                    Object objM6224f2 = C4101g.m6224f(executorC7857b, c25012e1, c25052s2);
                    if (objM6224f2 != enumC18475a) {
                        Object obj2 = objM6224f;
                        objM6224f = objM6224f2;
                        obj = obj2;
                    }
                    return enumC18475a;
                } catch (Exception e10) {
                    e = e10;
                    str5 = str7;
                    r10 = num2;
                    try {
                        c25009d1.getClass();
                        C25009d1 c25009d4 = C25009d1.f85258a;
                        e.getMessage();
                        throw e;
                    } catch (Throwable th2) {
                        th = th2;
                        if (!"POST".equals(str5) && Looper.myLooper() == Looper.getMainLooper()) {
                            c25009d1.getClass();
                            C25009d1 c25009d5 = C25009d1.f85258a;
                            C7858c c7858c2 = C4087Y.f13770a;
                            ExecutorC7857b executorC7857b2 = ExecutorC7857b.f26834b;
                            C25012e1 c25012e2 = new C25012e1(c19575d, r10);
                            c25052s2.f85432a = th;
                            c25052s2.f85433b = r10;
                            c25052s2.f85434c = r10;
                            c25052s2.f85437f = 4;
                            objM6224f = C4101g.m6224f(executorC7857b2, c25012e2, c25052s2);
                        } else if (c19575d != null) {
                            c19575d.close();
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    str5 = str7;
                    r10 = num2;
                    if (!"POST".equals(str5)) {
                    }
                    if (c19575d != null) {
                        c19575d.close();
                    }
                    throw th;
                }
            }
            if (i11 != 3) {
                if (i11 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                th = (Throwable) c25052s2.f85432a;
                C8541r.m11034b(objM6224f);
                throw th;
            }
            obj = c25052s2.f85432a;
            C8541r.m11034b(objM6224f);
            return obj;
        }
        String str8 = (String) c25052s2.f85434c;
        String str9 = c25052s2.f85433b;
        C25009d1 c25009d6 = (C25009d1) c25052s2.f85432a;
        C8541r.m11034b(objM6224f);
        str5 = str9;
        c25009d1 = c25009d6;
        str6 = str8;
        C19575D c19575d2 = (C19575D) objM6224f;
        if (c19575d2 != null) {
            try {
                num = new Integer(c19575d2.f62885d);
            } catch (Exception e11) {
                e = e11;
                c19575d = c19575d2;
                c25009d1.getClass();
                C25009d1 c25009d7 = C25009d1.f85258a;
                e.getMessage();
                throw e;
            } catch (Throwable th4) {
                th = th4;
                c19575d = c19575d2;
                if (!"POST".equals(str5)) {
                }
                if (c19575d != null) {
                    c19575d.close();
                }
                throw th;
            }
        } else {
            num = num2;
        }
        C7858c c7858c3 = C4087Y.f13770a;
        ExecutorC7857b executorC7857b3 = ExecutorC7857b.f26834b;
        C25049r c25049r = new C25049r(c19575d2, str6, num, num2);
        c25052s2.f85432a = c25009d1;
        c25052s2.f85433b = str5;
        c25052s2.f85434c = c19575d2;
        c25052s2.f85437f = 2;
        Object objM6224f3 = C4101g.m6224f(executorC7857b3, c25049r, c25052s2);
        if (objM6224f3 != enumC18475a) {
            c19575d = c19575d2;
            objM6224f = objM6224f3;
            if ("POST".equals(str5)) {
            }
            if (c19575d != null) {
                c19575d.close();
            }
            return objM6224f;
        }
        return enumC18475a;
    }

    @Override // p083Dh.InterfaceC0873e
    public void accept(Object obj) {
        C25762h queueItemDownloadables = (C25762h) obj;
        C19981l.m26525g(queueItemDownloadables, "queueItemDownloadables");
        long j10 = queueItemDownloadables.f89224a.f6232a;
        queueItemDownloadables.f89225b.size();
        C1034e c1034e = (C1034e) this.f3290a;
        c1034e.getClass();
        C1909b c1909b = queueItemDownloadables.f89224a;
        boolean zIsEmpty = queueItemDownloadables.f89225b.isEmpty();
        String str = c1909b.f6236e;
        if (!zIsEmpty) {
            c1034e.m1747f(new C0571f(c1909b, queueItemDownloadables.f89225b));
            c1034e.f3282k.mo1744c(new C24392d(queueItemDownloadables));
        } else {
            int i10 = C1034e.a.f3288c[queueItemDownloadables.f89227d.ordinal()];
            if (i10 == 1) {
                c1909b.f6243x = 3;
                c1034e.f3278f.m2686i(new C0567b(c1909b));
                PurchaseResponse.ErrorCode errorCode = queueItemDownloadables.f89228e;
                if (errorCode == null || errorCode != PurchaseResponse.ErrorCode.ITUNES_STORE_ERROR) {
                    c1034e.f3271L++;
                }
            } else if (i10 == 2) {
                c1034e.f3278f.m2686i(new C0567b(c1909b));
            } else if (i10 == 3) {
                c1034e.m1746e();
                c1034e.f3282k.mo1744c(new C24389a(C24391c.a.CANCELALL));
                c1034e.f3278f.m2682a();
            } else if (i10 == 4) {
                c1909b.f6243x = 3;
                c1034e.f3278f.m2686i(new C0567b(c1909b));
                c1034e.f3276d.m29411b(new C0265a(C0265a.a.SERVER_CONSTRAINT_ERROR, 0));
            } else if (i10 == 5) {
                c1909b.f6243x = 3;
                c1034e.m1746e();
                c1034e.f3282k.mo1744c(new C24389a(C24391c.a.CANCELALL));
                c1034e.f3278f.m2686i(new C0567b(c1909b));
                c1034e.f3276d.m29411b(new C0265a(C0265a.a.ERROR_LOW_SPACE, 0));
                c1034e.f3278f.m2682a();
            }
        }
        synchronized (c1034e.f3284x) {
        }
    }
}
