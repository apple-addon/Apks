package p950x9;

import ai.C8541r;
import android.os.Looper;
import bi.C10056H;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.C19965G;
import p000A.C0001b;
import p118F9.C1364j;
import p149Gj.C1708A;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p721jk.C19575D;
import p972y9.C25345k;
import p972y9.InterfaceC25347m;

/* JADX INFO: renamed from: x9.m1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C25036m1 implements InterfaceC25347m {

    /* JADX INFO: renamed from: a */
    public final C25345k f85368a;

    static {
        C19965G.f64588a.mo26494b(C25036m1.class).mo26515i();
    }

    public C25036m1(C25345k c25345k) {
        this.f85368a = c25345k;
    }

    /* JADX WARN: Code duplicated, block: B:63:0x015d  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0195, code lost:
    
        if (r3 == r5) goto L73;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [int, java.lang.Object] */
    @Override // p972y9.InterfaceC25347m
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo31174a(Long l, String str, String str2, String str3, String str4, LinkedHashMap linkedHashMap, AbstractC18775c abstractC18775c) throws Throwable {
        C25033l1 c25033l1;
        C25009d1 c25009d1;
        String str5;
        String str6;
        C19575D c19575d;
        Object obj;
        if (abstractC18775c instanceof C25033l1) {
            c25033l1 = (C25033l1) abstractC18775c;
            int i10 = c25033l1.f85355f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c25033l1.f85355f = i10 - Integer.MIN_VALUE;
            } else {
                c25033l1 = new C25033l1(this, abstractC18775c);
            }
        } else {
            c25033l1 = new C25033l1(this, abstractC18775c);
        }
        Object objM6224f = c25033l1.f85353d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        ?? r10 = c25033l1.f85355f;
        try {
            try {
                if (r10 == 0) {
                    C8541r.m11034b(objM6224f);
                    Map mapM14328w = C10056H.m14328w(linkedHashMap, new Pair("term", str4));
                    c25009d1 = C25009d1.f85258a;
                    String strM2297c = C1364j.m2297c("/v1/catalog/", str3, "/search/suggestions");
                    String strM5e = C0001b.m5e("GET ", strM2297c);
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    if (l != null && l.longValue() > 0) {
                        linkedHashMap2.put(AppleHeaderName.XDsid, l.toString());
                    }
                    if (str != 0 && !C1708A.m2860Q(str)) {
                        linkedHashMap2.put(AppleHeaderName.UserAgent, str);
                    }
                    if (str2 != null && !C1708A.m2860Q(str2)) {
                        linkedHashMap2.put("Authorization", str2);
                    }
                    c25009d1.getClass();
                    c25033l1.f85350a = c25009d1;
                    c25033l1.f85351b = "GET";
                    c25033l1.f85352c = strM5e;
                    c25033l1.f85355f = 1;
                    objM6224f = this.f85368a.m31386a(strM2297c, "GET", false, linkedHashMap2, mapM14328w, null, c25033l1);
                    if (objM6224f != enumC18475a) {
                        str5 = "GET";
                        str6 = strM5e;
                    }
                    return enumC18475a;
                }
                if (r10 == 1) {
                    str6 = (String) c25033l1.f85352c;
                    String str7 = c25033l1.f85351b;
                    C25009d1 c25009d2 = (C25009d1) c25033l1.f85350a;
                    C8541r.m11034b(objM6224f);
                    c25009d1 = c25009d2;
                    str5 = str7;
                } else {
                    if (r10 == 2) {
                        c19575d = (C19575D) c25033l1.f85352c;
                        str5 = c25033l1.f85351b;
                        c25009d1 = (C25009d1) c25033l1.f85350a;
                        C8541r.m11034b(objM6224f);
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
                        C25012e1 c25012e1 = new C25012e1(c19575d, null);
                        c25033l1.f85350a = objM6224f;
                        c25033l1.f85351b = null;
                        c25033l1.f85352c = null;
                        c25033l1.f85355f = 3;
                        Object objM6224f2 = C4101g.m6224f(executorC7857b, c25012e1, c25033l1);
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
                        th = (Throwable) c25033l1.f85350a;
                        C8541r.m11034b(objM6224f);
                        throw th;
                    }
                    obj = c25033l1.f85350a;
                    C8541r.m11034b(objM6224f);
                }
                return obj;
                c19575d = (C19575D) objM6224f;
                Integer num = c19575d != null ? new Integer(c19575d.f62885d) : null;
                C7858c c7858c2 = C4087Y.f13770a;
                ExecutorC7857b executorC7857b2 = ExecutorC7857b.f26834b;
                C25030k1 c25030k1 = new C25030k1(c19575d, str6, num, null);
                c25033l1.f85350a = c25009d1;
                c25033l1.f85351b = str5;
                c25033l1.f85352c = c19575d;
                c25033l1.f85355f = 2;
                objM6224f = C4101g.m6224f(executorC7857b2, c25030k1, c25033l1);
                if (objM6224f != enumC18475a) {
                    if ("POST".equals(str5)) {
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
                c25033l1.f85350a = th;
                c25033l1.f85351b = null;
                c25033l1.f85352c = null;
                c25033l1.f85355f = 4;
                objM6224f = C4101g.m6224f(executorC7857b3, c25012e2, c25033l1);
            } else if (str != 0) {
                str.close();
            }
        }
        return enumC18475a;
    }
}
