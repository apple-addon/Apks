package lk;

import Gj.n;
import Gj.w;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import jk.A;
import jk.C5164c;
import jk.C5164c.d;
import jk.C5165d;
import jk.D;
import jk.F;
import jk.p;
import jk.t;
import jk.u;
import jk.v;
import jk.z;
import kotlin.jvm.internal.l;
import wk.I;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C5164c f64551a;

    /* JADX INFO: renamed from: lk.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0764a {
        public static final D a(D d10) {
            if ((d10 != null ? d10.f61299g : null) == null) {
                return d10;
            }
            D.a aVarH = d10.h();
            aVarH.f61311g = null;
            return aVarH.a();
        }

        public static boolean b(String str) {
            return ("Connection".equalsIgnoreCase(str) || "Keep-Alive".equalsIgnoreCase(str) || "Proxy-Authenticate".equalsIgnoreCase(str) || "Proxy-Authorization".equalsIgnoreCase(str) || "TE".equalsIgnoreCase(str) || "Trailers".equalsIgnoreCase(str) || "Transfer-Encoding".equalsIgnoreCase(str) || "Upgrade".equalsIgnoreCase(str)) ? false : true;
        }
    }

    public a(C5164c c5164c) {
        this.f64551a = c5164c;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0259  */
    /* JADX WARN: Code duplicated, block: B:103:0x0261  */
    /* JADX WARN: Code duplicated, block: B:104:0x026f  */
    /* JADX WARN: Code duplicated, block: B:107:0x0275  */
    /* JADX WARN: Code duplicated, block: B:108:0x027d  */
    /* JADX WARN: Code duplicated, block: B:114:0x0290  */
    /* JADX WARN: Code duplicated, block: B:117:0x0297  */
    /* JADX WARN: Code duplicated, block: B:119:0x029e  */
    /* JADX WARN: Code duplicated, block: B:121:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:129:0x02d7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:130:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:131:0x02dd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:132:0x02df  */
    /* JADX WARN: Code duplicated, block: B:133:0x02e3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:134:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:136:0x030b  */
    /* JADX WARN: Code duplicated, block: B:261:0x0567  */
    /* JADX WARN: Code duplicated, block: B:263:0x059c  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v21, types: [jk.A, jk.D] */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v26, types: [lk.d$a] */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v52 */
    @Override // jk.v
    public final D a(ok.f fVar) throws Throwable {
        D dA;
        int iY;
        long j10;
        long j11;
        Date dateA;
        Date dateA2;
        Date dateA3;
        String str;
        String str2;
        String str3;
        d.a dVar;
        c cVar;
        long j12;
        long time;
        String string;
        int i10;
        int i11;
        long millis;
        long millis2;
        String str4;
        String str5;
        long j13;
        D.a aVarH;
        int i12;
        p pVar;
        F f10;
        d.a aVarC;
        F f11;
        nk.e eVar = fVar.f67434a;
        C5164c c5164c = this.f64551a;
        if (c5164c != null) {
            A request = fVar.f67438e;
            l.g(request, "request");
            u uVar = request.f61278a;
            try {
                d.c cVarH = c5164c.f61335a.h(C5164c.b.a(uVar));
                if (cVarH == null) {
                    dA = null;
                } else {
                    try {
                        C5164c.C0732c c0732c = new C5164c.C0732c((I) cVarH.f64598c.get(0));
                        t tVar = c0732c.f61343b;
                        String str6 = c0732c.f61344c;
                        u url = c0732c.f61342a;
                        t tVar2 = c0732c.f61348g;
                        String strD = tVar2.d("Content-Type");
                        String strD2 = tVar2.d("Content-Length");
                        A.a aVar = new A.a();
                        l.g(url, "url");
                        aVar.f61284a = url;
                        aVar.f(str6, null);
                        aVar.e(tVar);
                        A aB = aVar.b();
                        D.a aVar2 = new D.a();
                        aVar2.f61305a = aB;
                        z protocol = c0732c.f61345d;
                        l.g(protocol, "protocol");
                        aVar2.f61306b = protocol;
                        aVar2.f61307c = c0732c.f61346e;
                        String message = c0732c.f61347f;
                        l.g(message, "message");
                        aVar2.f61308d = message;
                        aVar2.c(tVar2);
                        aVar2.f61311g = new C5164c.a(cVarH, strD, strD2);
                        aVar2.f61309e = c0732c.f61349h;
                        aVar2.f61315k = c0732c.f61350i;
                        aVar2.l = c0732c.f61351j;
                        dA = aVar2.a();
                        if (url.equals(uVar) && str6.equals(request.f61279b)) {
                            Set setC = C5164c.b.c(dA.f61298f);
                            if (!(setC instanceof Collection) || !setC.isEmpty()) {
                                Iterator it = setC.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        String str7 = (String) it.next();
                                        if (!tVar.s(str7).equals(request.f61280c.s(str7))) {
                                        }
                                    }
                                }
                            }
                        }
                        F f12 = dA.f61299g;
                        if (f12 != null) {
                            kk.b.d(f12);
                        }
                    } catch (IOException unused) {
                        kk.b.d(cVarH);
                    }
                    dA = null;
                }
            } catch (IOException unused2) {
            }
        } else {
            dA = null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        A request2 = fVar.f67438e;
        l.g(request2, "request");
        if (dA != null) {
            j10 = dA.l;
            j11 = dA.f61303x;
            t tVar3 = dA.f61298f;
            int size = tVar3.size();
            int i13 = 0;
            iY = -1;
            dateA = null;
            dateA2 = null;
            dateA3 = null;
            str = null;
            str2 = null;
            str3 = null;
            while (i13 < size) {
                String strE = tVar3.e(i13);
                long j14 = jCurrentTimeMillis;
                String strQ = tVar3.q(i13);
                int i14 = i13;
                if (w.y(strE, "Date", true)) {
                    str3 = strQ;
                    dateA = ok.c.a(strQ);
                } else if (w.y(strE, "Expires", true)) {
                    dateA3 = ok.c.a(strQ);
                } else if (w.y(strE, "Last-Modified", true)) {
                    str2 = strQ;
                    dateA2 = ok.c.a(strQ);
                } else if (w.y(strE, "ETag", true)) {
                    str = strQ;
                } else if (w.y(strE, "Age", true)) {
                    iY = kk.b.y(-1, strQ);
                }
                i13 = i14 + 1;
                jCurrentTimeMillis = j14;
            }
        } else {
            iY = -1;
            j10 = 0;
            j11 = 0;
            dateA = null;
            dateA2 = null;
            dateA3 = null;
            str = null;
            str2 = null;
            str3 = null;
        }
        long j15 = jCurrentTimeMillis;
        if (dA == null) {
            dVar = 0;
            cVar = new c(request2, null);
        } else {
            dVar = 0;
            dVar = 0;
            if (!(request2.f61278a.f61461j && dA.f61297e == null) && c.a.a(request2, dA)) {
                C5165d c5165dA = request2.a();
                if (!c5165dA.f61361a && request2.f61280c.d("If-Modified-Since") == null && request2.f61280c.d("If-None-Match") == null) {
                    C5165d c5165dA2 = dA.a();
                    long jMax = dateA != null ? Math.max(0L, j11 - dateA.getTime()) : 0L;
                    if (iY != -1) {
                        jMax = Math.max(jMax, TimeUnit.SECONDS.toMillis(iY));
                    }
                    long j16 = jMax + (j11 - j10) + (j15 - j11);
                    int i15 = dA.a().f61363c;
                    if (i15 != -1) {
                        time = TimeUnit.SECONDS.toMillis(i15);
                    } else {
                        if (dateA3 != null) {
                            time = dateA3.getTime() - (dateA != null ? dateA.getTime() : j11);
                            if (time <= 0) {
                                time = 0;
                            }
                        } else if (dateA2 == null) {
                            j12 = 0;
                            time = j12;
                        } else {
                            ArrayList arrayList = dA.f61293a.f61278a.f61458g;
                            if (arrayList == null) {
                                string = null;
                            } else {
                                StringBuilder sb2 = new StringBuilder();
                                u.b.e(arrayList, sb2);
                                string = sb2.toString();
                            }
                            if (string == null) {
                                long time2 = (dateA != null ? dateA.getTime() : j10) - dateA2.getTime();
                                j12 = 0;
                                if (time2 > 0) {
                                    time = time2 / ((long) 10);
                                }
                            } else {
                                j12 = 0;
                            }
                            time = j12;
                        }
                        i10 = c5165dA.f61363c;
                        if (i10 != -1) {
                            time = Math.min(time, TimeUnit.SECONDS.toMillis(i10));
                        }
                        i11 = c5165dA.f61369i;
                        if (i11 != -1) {
                            millis = TimeUnit.SECONDS.toMillis(i11);
                        } else {
                            millis = j12;
                        }
                        if (!c5165dA2.f61367g || (i12 = c5165dA.f61368h) == -1) {
                            millis2 = j12;
                        } else {
                            millis2 = TimeUnit.SECONDS.toMillis(i12);
                        }
                        if (c5165dA2.f61361a) {
                            if (str != null) {
                                str4 = "If-None-Match";
                                str5 = str;
                            } else if (dateA2 != null) {
                                str4 = "If-Modified-Since";
                                str5 = str2;
                            } else if (dateA != null) {
                                str4 = r5;
                                str5 = str3;
                            } else {
                                dVar = 0;
                                cVar = new c(request2, null);
                            }
                            t.a aVarF = request2.f61280c.f();
                            l.d(str5);
                            aVarF.c(str4, str5);
                            A.a aVarB = request2.b();
                            aVarB.e(aVarF.e());
                            cVar = new c(aVarB.b(), dA);
                            dVar = 0;
                        } else {
                            j13 = j16 + millis;
                            if (j13 < millis2 + time) {
                                aVarH = dA.h();
                                if (j13 >= time) {
                                    aVarH.f61310f.a("Warning", "110 HttpURLConnection \"Response is stale\"");
                                }
                                if (j16 > 86400000 && dA.a().f61363c == -1 && dateA3 == null) {
                                    aVarH.f61310f.a("Warning", "113 HttpURLConnection \"Heuristic expiration\"");
                                }
                                cVar = new c(null, aVarH.a());
                                dVar = 0;
                            } else {
                                if (str != null) {
                                    str4 = "If-None-Match";
                                    str5 = str;
                                } else if (dateA2 != null) {
                                    str4 = "If-Modified-Since";
                                    str5 = str2;
                                } else if (dateA != null) {
                                    str4 = r5;
                                    str5 = str3;
                                } else {
                                    dVar = 0;
                                    cVar = new c(request2, null);
                                }
                                t.a aVarF2 = request2.f61280c.f();
                                l.d(str5);
                                aVarF2.c(str4, str5);
                                A.a aVarB2 = request2.b();
                                aVarB2.e(aVarF2.e());
                                cVar = new c(aVarB2.b(), dA);
                                dVar = 0;
                            }
                        }
                    }
                    j12 = 0;
                    i10 = c5165dA.f61363c;
                    if (i10 != -1) {
                        time = Math.min(time, TimeUnit.SECONDS.toMillis(i10));
                    }
                    i11 = c5165dA.f61369i;
                    if (i11 != -1) {
                        millis = TimeUnit.SECONDS.toMillis(i11);
                    } else {
                        millis = j12;
                    }
                    if (c5165dA2.f61367g) {
                        millis2 = j12;
                    } else {
                        millis2 = j12;
                    }
                    if (c5165dA2.f61361a) {
                        j13 = j16 + millis;
                        if (j13 < millis2 + time) {
                            aVarH = dA.h();
                            if (j13 >= time) {
                                aVarH.f61310f.a("Warning", "110 HttpURLConnection \"Response is stale\"");
                            }
                            if (j16 > 86400000) {
                                aVarH.f61310f.a("Warning", "113 HttpURLConnection \"Heuristic expiration\"");
                            }
                            cVar = new c(null, aVarH.a());
                            dVar = 0;
                        } else {
                            if (str != null) {
                                str4 = "If-None-Match";
                                str5 = str;
                            } else if (dateA2 != null) {
                                str4 = "If-Modified-Since";
                                str5 = str2;
                            } else if (dateA != null) {
                                str4 = r5;
                                str5 = str3;
                            } else {
                                dVar = 0;
                                cVar = new c(request2, null);
                            }
                            t.a aVarF3 = request2.f61280c.f();
                            l.d(str5);
                            aVarF3.c(str4, str5);
                            A.a aVarB3 = request2.b();
                            aVarB3.e(aVarF3.e());
                            cVar = new c(aVarB3.b(), dA);
                            dVar = 0;
                        }
                    } else {
                        if (str != null) {
                            str4 = "If-None-Match";
                            str5 = str;
                        } else if (dateA2 != null) {
                            str4 = "If-Modified-Since";
                            str5 = str2;
                        } else if (dateA != null) {
                            str4 = r5;
                            str5 = str3;
                        } else {
                            dVar = 0;
                            cVar = new c(request2, null);
                        }
                        t.a aVarF4 = request2.f61280c.f();
                        l.d(str5);
                        aVarF4.c(str4, str5);
                        A.a aVarB4 = request2.b();
                        aVarB4.e(aVarF4.e());
                        cVar = new c(aVarB4.b(), dA);
                        dVar = 0;
                    }
                } else {
                    dVar = 0;
                    cVar = new c(request2, null);
                }
            } else {
                cVar = new c(request2, null);
            }
        }
        if (cVar.f64556a != null && request2.a().f61370j) {
            cVar = new c(dVar, dVar);
        }
        A a10 = cVar.f64556a;
        D d10 = cVar.f64557b;
        C5164c c5164c2 = this.f64551a;
        if (c5164c2 != null) {
            synchronized (c5164c2) {
            }
        }
        nk.e eVar2 = eVar != null ? eVar : dVar;
        if (eVar2 == 0 || (pVar = eVar2.f66190d) == null) {
            pVar = p.NONE;
        }
        if (dA != null && d10 == null && (f11 = dA.f61299g) != null) {
            kk.b.d(f11);
        }
        if (a10 == null && d10 == null) {
            D.a aVar3 = new D.a();
            A request3 = fVar.f67438e;
            l.g(request3, "request");
            aVar3.f61305a = request3;
            z protocol2 = z.HTTP_1_1;
            l.g(protocol2, "protocol");
            aVar3.f61306b = protocol2;
            aVar3.f61307c = 504;
            aVar3.f61308d = "Unsatisfiable Request (only-if-cached)";
            aVar3.f61311g = kk.b.f62959c;
            aVar3.f61315k = -1L;
            aVar3.l = System.currentTimeMillis();
            D dA2 = aVar3.a();
            pVar.satisfactionFailure(eVar, dA2);
            return dA2;
        }
        if (a10 == null) {
            l.d(d10);
            D.a aVarH2 = d10.h();
            D dA3 = C0764a.a(d10);
            D.a.b("cacheResponse", dA3);
            aVarH2.f61313i = dA3;
            D dA4 = aVarH2.a();
            pVar.cacheHit(eVar, dA4);
            return dA4;
        }
        if (d10 != null) {
            pVar.cacheConditionalHit(eVar, d10);
        } else if (this.f64551a != null) {
            pVar.cacheMiss(eVar);
        }
        try {
            D dB = fVar.b(a10);
            if (d10 != null) {
                if (dB.f61296d == 304) {
                    D.a aVarH3 = d10.h();
                    t tVar4 = d10.f61298f;
                    t tVar5 = dB.f61298f;
                    t.a aVar4 = new t.a();
                    int size2 = tVar4.size();
                    for (int i16 = 0; i16 < size2; i16++) {
                        String strE2 = tVar4.e(i16);
                        String strQ2 = tVar4.q(i16);
                        if (!"Warning".equalsIgnoreCase(strE2) || !w.E(strQ2, "1", false)) {
                            if ("Content-Length".equalsIgnoreCase(strE2) || "Content-Encoding".equalsIgnoreCase(strE2) || "Content-Type".equalsIgnoreCase(strE2) || !C0764a.b(strE2) || tVar5.d(strE2) == null) {
                                aVar4.c(strE2, strQ2);
                            }
                        }
                    }
                    int size3 = tVar5.size();
                    for (int i17 = 0; i17 < size3; i17++) {
                        String strE3 = tVar5.e(i17);
                        if (!"Content-Length".equalsIgnoreCase(strE3) && !"Content-Encoding".equalsIgnoreCase(strE3) && !"Content-Type".equalsIgnoreCase(strE3) && C0764a.b(strE3)) {
                            aVar4.c(strE3, tVar5.q(i17));
                        }
                    }
                    aVarH3.c(aVar4.e());
                    aVarH3.f61315k = dB.l;
                    aVarH3.l = dB.f61303x;
                    D dA5 = C0764a.a(d10);
                    D.a.b("cacheResponse", dA5);
                    aVarH3.f61313i = dA5;
                    D dA6 = C0764a.a(dB);
                    D.a.b("networkResponse", dA6);
                    aVarH3.f61312h = dA6;
                    D dA7 = aVarH3.a();
                    F f13 = dB.f61299g;
                    l.d(f13);
                    f13.close();
                    C5164c c5164c3 = this.f64551a;
                    l.d(c5164c3);
                    synchronized (c5164c3) {
                    }
                    this.f64551a.getClass();
                    C5164c.C0732c c0732c2 = new C5164c.C0732c(dA7);
                    F f14 = d10.f61299g;
                    l.e(f14, "null cannot be cast to non-null type okhttp3.Cache.CacheResponseBody");
                    d.c cVar2 = ((C5164c.a) f14).f61336a;
                    try {
                        dVar = cVar2.f64599d.c(cVar2.f64597b, cVar2.f64596a);
                        if (dVar != 0) {
                            c0732c2.c(dVar);
                            dVar.b();
                        }
                    } catch (IOException unused3) {
                        if (dVar != 0) {
                            try {
                                dVar.a();
                            } catch (IOException unused4) {
                            }
                        }
                    }
                    pVar.cacheHit(eVar, dA7);
                    return dA7;
                }
                F f15 = d10.f61299g;
                if (f15 != null) {
                    kk.b.d(f15);
                }
            }
            D.a aVarH4 = dB.h();
            D dA8 = C0764a.a(d10);
            D.a.b("cacheResponse", dA8);
            aVarH4.f61313i = dA8;
            D dA9 = C0764a.a(dB);
            D.a.b("networkResponse", dA9);
            aVarH4.f61312h = dA9;
            D dA10 = aVarH4.a();
            if (this.f64551a != null) {
                if (ok.e.a(dA10) && c.a.a(a10, dA10)) {
                    C5164c c5164c4 = this.f64551a;
                    c5164c4.getClass();
                    A a11 = dA10.f61293a;
                    String method = a11.f61279b;
                    l.g(method, "method");
                    try {
                        if (!method.equals("POST") && !method.equals("PATCH") && !method.equals("PUT") && !method.equals("DELETE") && !method.equals("MOVE")) {
                            if (method.equals("GET") && !C5164c.b.c(dA10.f61298f).contains("*")) {
                                C5164c.C0732c c0732c3 = new C5164c.C0732c(dA10);
                                try {
                                    d dVar2 = c5164c4.f61335a;
                                    String strA = C5164c.b.a(a11.f61278a);
                                    n nVar = d.f64558U;
                                    aVarC = dVar2.c(-1L, strA);
                                    if (aVarC != 0) {
                                        try {
                                            c0732c3.c(aVarC);
                                            dVar = c5164c4.new d(aVarC);
                                        } catch (IOException unused5) {
                                            if (aVarC != 0) {
                                                aVarC.a();
                                            }
                                        }
                                    }
                                } catch (IOException unused6) {
                                    aVarC = dVar;
                                }
                            }
                            if (dVar != 0) {
                                C5164c.d.a aVar5 = dVar.f61354c;
                                F f16 = dA10.f61299g;
                                l.d(f16);
                                b bVar = new b(f16.h(), dVar, wk.v.a(aVar5));
                                String strB = D.b("Content-Type", dA10);
                                long jB = dA10.f61299g.b();
                                D.a aVarH5 = dA10.h();
                                aVarH5.f61311g = new ok.g(strB, jB, wk.v.b(bVar));
                                dA10 = aVarH5.a();
                            }
                            if (d10 != null) {
                                pVar.cacheMiss(eVar);
                            }
                            return dA10;
                        }
                        c5164c4.a(a11);
                    } catch (IOException unused7) {
                    }
                    if (dVar != 0) {
                        C5164c.d.a aVar6 = dVar.f61354c;
                        F f17 = dA10.f61299g;
                        l.d(f17);
                        b bVar2 = new b(f17.h(), dVar, wk.v.a(aVar6));
                        String strB2 = D.b("Content-Type", dA10);
                        long jB2 = dA10.f61299g.b();
                        D.a aVarH6 = dA10.h();
                        aVarH6.f61311g = new ok.g(strB2, jB2, wk.v.b(bVar2));
                        dA10 = aVarH6.a();
                    }
                    if (d10 != null) {
                        pVar.cacheMiss(eVar);
                    }
                    return dA10;
                }
                String method2 = a10.f61279b;
                l.g(method2, "method");
                if (method2.equals("POST") || method2.equals("PATCH") || method2.equals("PUT") || method2.equals("DELETE") || method2.equals("MOVE")) {
                    try {
                        this.f64551a.a(a10);
                    } catch (IOException unused8) {
                    }
                }
            }
            return dA10;
        } catch (Throwable th2) {
            if (dA != null && (f10 = dA.f61299g) != null) {
                kk.b.d(f10);
            }
            throw th2;
        }
    }
}
