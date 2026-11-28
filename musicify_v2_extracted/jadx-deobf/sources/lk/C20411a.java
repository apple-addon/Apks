package lk;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1723n;
import p149Gj.C1732w;
import p721jk.AbstractC19577F;
import p721jk.AbstractC19595p;
import p721jk.C19572A;
import p721jk.C19575D;
import p721jk.C19582c;
import p721jk.C19582c.d;
import p721jk.C19583d;
import p721jk.C19599t;
import p721jk.C19600u;
import p721jk.EnumC19605z;
import p721jk.InterfaceC19601v;
import p739kk.C19958b;
import p783nk.C20913e;
import p805ok.C21256c;
import p805ok.C21258e;
import p805ok.C21259f;
import p805ok.C21260g;
import p939wk.C24758v;
import p939wk.InterfaceC24734I;

/* JADX INFO: renamed from: lk.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20411a implements InterfaceC19601v {

    /* JADX INFO: renamed from: a */
    public final C19582c f66197a;

    /* JADX INFO: renamed from: lk.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static final C19575D m26908a(C19575D c19575d) {
            if ((c19575d != null ? c19575d.f62888g : null) == null) {
                return c19575d;
            }
            C19575D.a aVarM25976h = c19575d.m25976h();
            aVarM25976h.f62901g = null;
            return aVarM25976h.m25978a();
        }

        /* JADX INFO: renamed from: b */
        public static boolean m26909b(String str) {
            return ("Connection".equalsIgnoreCase(str) || "Keep-Alive".equalsIgnoreCase(str) || "Proxy-Authenticate".equalsIgnoreCase(str) || "Proxy-Authorization".equalsIgnoreCase(str) || "TE".equalsIgnoreCase(str) || "Trailers".equalsIgnoreCase(str) || "Transfer-Encoding".equalsIgnoreCase(str) || "Upgrade".equalsIgnoreCase(str)) ? false : true;
        }
    }

    public C20411a(C19582c c19582c) {
        this.f66197a = c19582c;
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
    @Override // p721jk.InterfaceC19601v
    /* JADX INFO: renamed from: a */
    public final C19575D mo26056a(C21259f c21259f) throws Throwable {
        C19575D c19575dM25978a;
        int iM26483y;
        long j10;
        long j11;
        Date dateM28025a;
        Date dateM28025a2;
        Date dateM28025a3;
        String str;
        String str2;
        String str3;
        C20414d.a dVar;
        C20413c c20413c;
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
        C19575D.a aVarM25976h;
        int i12;
        AbstractC19595p abstractC19595p;
        AbstractC19577F abstractC19577F;
        C20414d.a aVarM26915c;
        AbstractC19577F abstractC19577F2;
        C20913e c20913e = c21259f.f69112a;
        C19582c c19582c = this.f66197a;
        if (c19582c != null) {
            C19572A request = c21259f.f69116e;
            C19981l.m26525g(request, "request");
            C19600u c19600u = request.f62867a;
            try {
                C20414d.c cVarM26916h = c19582c.f62926a.m26916h(C19582c.b.m25986a(c19600u));
                if (cVarM26916h == null) {
                    c19575dM25978a = null;
                } else {
                    try {
                        C19582c.c cVar = new C19582c.c((InterfaceC24734I) cVarM26916h.f66245c.get(0));
                        C19599t c19599t = cVar.f62935b;
                        String str6 = cVar.f62936c;
                        C19600u url = cVar.f62934a;
                        C19599t c19599t2 = cVar.f62940g;
                        String strM26022d = c19599t2.m26022d("Content-Type");
                        String strM26022d2 = c19599t2.m26022d("Content-Length");
                        C19572A.a aVar = new C19572A.a();
                        C19981l.m26525g(url, "url");
                        aVar.f62873a = url;
                        aVar.m25968f(str6, null);
                        aVar.m25967e(c19599t);
                        C19572A c19572aM25964b = aVar.m25964b();
                        C19575D.a aVar2 = new C19575D.a();
                        aVar2.f62895a = c19572aM25964b;
                        EnumC19605z protocol = cVar.f62937d;
                        C19981l.m26525g(protocol, "protocol");
                        aVar2.f62896b = protocol;
                        aVar2.f62897c = cVar.f62938e;
                        String message = cVar.f62939f;
                        C19981l.m26525g(message, "message");
                        aVar2.f62898d = message;
                        aVar2.m25979c(c19599t2);
                        aVar2.f62901g = new C19582c.a(cVarM26916h, strM26022d, strM26022d2);
                        aVar2.f62899e = cVar.f62941h;
                        aVar2.f62905k = cVar.f62942i;
                        aVar2.f62906l = cVar.f62943j;
                        c19575dM25978a = aVar2.m25978a();
                        if (url.equals(c19600u) && str6.equals(request.f62868b)) {
                            Set setM25988c = C19582c.b.m25988c(c19575dM25978a.f62887f);
                            if (!(setM25988c instanceof Collection) || !setM25988c.isEmpty()) {
                                Iterator it = setM25988c.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        String str7 = (String) it.next();
                                        if (!c19599t.m26027s(str7).equals(request.f62869c.m26027s(str7))) {
                                        }
                                    }
                                }
                            }
                        }
                        AbstractC19577F abstractC19577F3 = c19575dM25978a.f62888g;
                        if (abstractC19577F3 != null) {
                            C19958b.m26462d(abstractC19577F3);
                        }
                    } catch (IOException unused) {
                        C19958b.m26462d(cVarM26916h);
                    }
                    c19575dM25978a = null;
                }
            } catch (IOException unused2) {
            }
        } else {
            c19575dM25978a = null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        C19572A request2 = c21259f.f69116e;
        C19981l.m26525g(request2, "request");
        if (c19575dM25978a != null) {
            j10 = c19575dM25978a.f62892l;
            j11 = c19575dM25978a.f62893x;
            C19599t c19599t3 = c19575dM25978a.f62887f;
            int size = c19599t3.size();
            int i13 = 0;
            iM26483y = -1;
            dateM28025a = null;
            dateM28025a2 = null;
            dateM28025a3 = null;
            str = null;
            str2 = null;
            str3 = null;
            while (i13 < size) {
                String strM26023e = c19599t3.m26023e(i13);
                long j14 = jCurrentTimeMillis;
                String strM26026q = c19599t3.m26026q(i13);
                int i14 = i13;
                if (C1732w.m2980y(strM26023e, "Date", true)) {
                    str3 = strM26026q;
                    dateM28025a = C21256c.m28025a(strM26026q);
                } else if (C1732w.m2980y(strM26023e, "Expires", true)) {
                    dateM28025a3 = C21256c.m28025a(strM26026q);
                } else if (C1732w.m2980y(strM26023e, "Last-Modified", true)) {
                    str2 = strM26026q;
                    dateM28025a2 = C21256c.m28025a(strM26026q);
                } else if (C1732w.m2980y(strM26023e, "ETag", true)) {
                    str = strM26026q;
                } else if (C1732w.m2980y(strM26023e, "Age", true)) {
                    iM26483y = C19958b.m26483y(-1, strM26026q);
                }
                i13 = i14 + 1;
                jCurrentTimeMillis = j14;
            }
        } else {
            iM26483y = -1;
            j10 = 0;
            j11 = 0;
            dateM28025a = null;
            dateM28025a2 = null;
            dateM28025a3 = null;
            str = null;
            str2 = null;
            str3 = null;
        }
        long j15 = jCurrentTimeMillis;
        if (c19575dM25978a == null) {
            dVar = 0;
            c20413c = new C20413c(request2, null);
        } else {
            dVar = 0;
            dVar = 0;
            if (!(request2.f62867a.f63056j && c19575dM25978a.f62886e == null) && C20413c.a.m26911a(request2, c19575dM25978a)) {
                C19583d c19583dM25961a = request2.m25961a();
                if (!c19583dM25961a.f62953a && request2.f62869c.m26022d("If-Modified-Since") == null && request2.f62869c.m26022d("If-None-Match") == null) {
                    C19583d c19583dM25974a = c19575dM25978a.m25974a();
                    long jMax = dateM28025a != null ? Math.max(0L, j11 - dateM28025a.getTime()) : 0L;
                    if (iM26483y != -1) {
                        jMax = Math.max(jMax, TimeUnit.SECONDS.toMillis(iM26483y));
                    }
                    long j16 = jMax + (j11 - j10) + (j15 - j11);
                    int i15 = c19575dM25978a.m25974a().f62955c;
                    if (i15 != -1) {
                        time = TimeUnit.SECONDS.toMillis(i15);
                    } else {
                        if (dateM28025a3 != null) {
                            time = dateM28025a3.getTime() - (dateM28025a != null ? dateM28025a.getTime() : j11);
                            if (time <= 0) {
                                time = 0;
                            }
                        } else if (dateM28025a2 == null) {
                            j12 = 0;
                            time = j12;
                        } else {
                            ArrayList arrayList = c19575dM25978a.f62882a.f62867a.f63053g;
                            if (arrayList == null) {
                                string = null;
                            } else {
                                StringBuilder sb2 = new StringBuilder();
                                C19600u.b.m26055e(arrayList, sb2);
                                string = sb2.toString();
                            }
                            if (string == null) {
                                long time2 = (dateM28025a != null ? dateM28025a.getTime() : j10) - dateM28025a2.getTime();
                                j12 = 0;
                                if (time2 > 0) {
                                    time = time2 / ((long) 10);
                                }
                            } else {
                                j12 = 0;
                            }
                            time = j12;
                        }
                        i10 = c19583dM25961a.f62955c;
                        if (i10 != -1) {
                            time = Math.min(time, TimeUnit.SECONDS.toMillis(i10));
                        }
                        i11 = c19583dM25961a.f62961i;
                        if (i11 != -1) {
                            millis = TimeUnit.SECONDS.toMillis(i11);
                        } else {
                            millis = j12;
                        }
                        if (!c19583dM25974a.f62959g || (i12 = c19583dM25961a.f62960h) == -1) {
                            millis2 = j12;
                        } else {
                            millis2 = TimeUnit.SECONDS.toMillis(i12);
                        }
                        if (c19583dM25974a.f62953a) {
                            if (str != null) {
                                str4 = "If-None-Match";
                                str5 = str;
                            } else if (dateM28025a2 != null) {
                                str4 = "If-Modified-Since";
                                str5 = str2;
                            } else if (dateM28025a != null) {
                                str4 = r5;
                                str5 = str3;
                            } else {
                                dVar = 0;
                                c20413c = new C20413c(request2, null);
                            }
                            C19599t.a aVarM26024f = request2.f62869c.m26024f();
                            C19981l.m26522d(str5);
                            aVarM26024f.m26030c(str4, str5);
                            C19572A.a aVarM25962b = request2.m25962b();
                            aVarM25962b.m25967e(aVarM26024f.m26032e());
                            c20413c = new C20413c(aVarM25962b.m25964b(), c19575dM25978a);
                            dVar = 0;
                        } else {
                            j13 = j16 + millis;
                            if (j13 < millis2 + time) {
                                aVarM25976h = c19575dM25978a.m25976h();
                                if (j13 >= time) {
                                    aVarM25976h.f62900f.m26028a("Warning", "110 HttpURLConnection \"Response is stale\"");
                                }
                                if (j16 > 86400000 && c19575dM25978a.m25974a().f62955c == -1 && dateM28025a3 == null) {
                                    aVarM25976h.f62900f.m26028a("Warning", "113 HttpURLConnection \"Heuristic expiration\"");
                                }
                                c20413c = new C20413c(null, aVarM25976h.m25978a());
                                dVar = 0;
                            } else {
                                if (str != null) {
                                    str4 = "If-None-Match";
                                    str5 = str;
                                } else if (dateM28025a2 != null) {
                                    str4 = "If-Modified-Since";
                                    str5 = str2;
                                } else if (dateM28025a != null) {
                                    str4 = r5;
                                    str5 = str3;
                                } else {
                                    dVar = 0;
                                    c20413c = new C20413c(request2, null);
                                }
                                C19599t.a aVarM26024f2 = request2.f62869c.m26024f();
                                C19981l.m26522d(str5);
                                aVarM26024f2.m26030c(str4, str5);
                                C19572A.a aVarM25962b2 = request2.m25962b();
                                aVarM25962b2.m25967e(aVarM26024f2.m26032e());
                                c20413c = new C20413c(aVarM25962b2.m25964b(), c19575dM25978a);
                                dVar = 0;
                            }
                        }
                    }
                    j12 = 0;
                    i10 = c19583dM25961a.f62955c;
                    if (i10 != -1) {
                        time = Math.min(time, TimeUnit.SECONDS.toMillis(i10));
                    }
                    i11 = c19583dM25961a.f62961i;
                    if (i11 != -1) {
                        millis = TimeUnit.SECONDS.toMillis(i11);
                    } else {
                        millis = j12;
                    }
                    if (c19583dM25974a.f62959g) {
                        millis2 = j12;
                    } else {
                        millis2 = j12;
                    }
                    if (c19583dM25974a.f62953a) {
                        j13 = j16 + millis;
                        if (j13 < millis2 + time) {
                            aVarM25976h = c19575dM25978a.m25976h();
                            if (j13 >= time) {
                                aVarM25976h.f62900f.m26028a("Warning", "110 HttpURLConnection \"Response is stale\"");
                            }
                            if (j16 > 86400000) {
                                aVarM25976h.f62900f.m26028a("Warning", "113 HttpURLConnection \"Heuristic expiration\"");
                            }
                            c20413c = new C20413c(null, aVarM25976h.m25978a());
                            dVar = 0;
                        } else {
                            if (str != null) {
                                str4 = "If-None-Match";
                                str5 = str;
                            } else if (dateM28025a2 != null) {
                                str4 = "If-Modified-Since";
                                str5 = str2;
                            } else if (dateM28025a != null) {
                                str4 = r5;
                                str5 = str3;
                            } else {
                                dVar = 0;
                                c20413c = new C20413c(request2, null);
                            }
                            C19599t.a aVarM26024f3 = request2.f62869c.m26024f();
                            C19981l.m26522d(str5);
                            aVarM26024f3.m26030c(str4, str5);
                            C19572A.a aVarM25962b3 = request2.m25962b();
                            aVarM25962b3.m25967e(aVarM26024f3.m26032e());
                            c20413c = new C20413c(aVarM25962b3.m25964b(), c19575dM25978a);
                            dVar = 0;
                        }
                    } else {
                        if (str != null) {
                            str4 = "If-None-Match";
                            str5 = str;
                        } else if (dateM28025a2 != null) {
                            str4 = "If-Modified-Since";
                            str5 = str2;
                        } else if (dateM28025a != null) {
                            str4 = r5;
                            str5 = str3;
                        } else {
                            dVar = 0;
                            c20413c = new C20413c(request2, null);
                        }
                        C19599t.a aVarM26024f4 = request2.f62869c.m26024f();
                        C19981l.m26522d(str5);
                        aVarM26024f4.m26030c(str4, str5);
                        C19572A.a aVarM25962b4 = request2.m25962b();
                        aVarM25962b4.m25967e(aVarM26024f4.m26032e());
                        c20413c = new C20413c(aVarM25962b4.m25964b(), c19575dM25978a);
                        dVar = 0;
                    }
                } else {
                    dVar = 0;
                    c20413c = new C20413c(request2, null);
                }
            } else {
                c20413c = new C20413c(request2, null);
            }
        }
        if (c20413c.f66202a != null && request2.m25961a().f62962j) {
            c20413c = new C20413c(dVar, dVar);
        }
        C19572A c19572a = c20413c.f66202a;
        C19575D c19575d = c20413c.f66203b;
        C19582c c19582c2 = this.f66197a;
        if (c19582c2 != null) {
            synchronized (c19582c2) {
            }
        }
        C20913e c20913e2 = c20913e != null ? c20913e : dVar;
        if (c20913e2 == 0 || (abstractC19595p = c20913e2.f67851d) == null) {
            abstractC19595p = AbstractC19595p.NONE;
        }
        if (c19575dM25978a != null && c19575d == null && (abstractC19577F2 = c19575dM25978a.f62888g) != null) {
            C19958b.m26462d(abstractC19577F2);
        }
        if (c19572a == null && c19575d == null) {
            C19575D.a aVar3 = new C19575D.a();
            C19572A request3 = c21259f.f69116e;
            C19981l.m26525g(request3, "request");
            aVar3.f62895a = request3;
            EnumC19605z protocol2 = EnumC19605z.HTTP_1_1;
            C19981l.m26525g(protocol2, "protocol");
            aVar3.f62896b = protocol2;
            aVar3.f62897c = 504;
            aVar3.f62898d = "Unsatisfiable Request (only-if-cached)";
            aVar3.f62901g = C19958b.f64577c;
            aVar3.f62905k = -1L;
            aVar3.f62906l = System.currentTimeMillis();
            C19575D c19575dM25978a2 = aVar3.m25978a();
            abstractC19595p.satisfactionFailure(c20913e, c19575dM25978a2);
            return c19575dM25978a2;
        }
        if (c19572a == null) {
            C19981l.m26522d(c19575d);
            C19575D.a aVarM25976h2 = c19575d.m25976h();
            C19575D c19575dM26908a = a.m26908a(c19575d);
            C19575D.a.m25977b("cacheResponse", c19575dM26908a);
            aVarM25976h2.f62903i = c19575dM26908a;
            C19575D c19575dM25978a3 = aVarM25976h2.m25978a();
            abstractC19595p.cacheHit(c20913e, c19575dM25978a3);
            return c19575dM25978a3;
        }
        if (c19575d != null) {
            abstractC19595p.cacheConditionalHit(c20913e, c19575d);
        } else if (this.f66197a != null) {
            abstractC19595p.cacheMiss(c20913e);
        }
        try {
            C19575D c19575dMo26058b = c21259f.mo26058b(c19572a);
            if (c19575d != null) {
                if (c19575dMo26058b.f62885d == 304) {
                    C19575D.a aVarM25976h3 = c19575d.m25976h();
                    C19599t c19599t4 = c19575d.f62887f;
                    C19599t c19599t5 = c19575dMo26058b.f62887f;
                    C19599t.a aVar4 = new C19599t.a();
                    int size2 = c19599t4.size();
                    for (int i16 = 0; i16 < size2; i16++) {
                        String strM26023e2 = c19599t4.m26023e(i16);
                        String strM26026q2 = c19599t4.m26026q(i16);
                        if (!"Warning".equalsIgnoreCase(strM26023e2) || !C1732w.m2973E(strM26026q2, "1", false)) {
                            if ("Content-Length".equalsIgnoreCase(strM26023e2) || "Content-Encoding".equalsIgnoreCase(strM26023e2) || "Content-Type".equalsIgnoreCase(strM26023e2) || !a.m26909b(strM26023e2) || c19599t5.m26022d(strM26023e2) == null) {
                                aVar4.m26030c(strM26023e2, strM26026q2);
                            }
                        }
                    }
                    int size3 = c19599t5.size();
                    for (int i17 = 0; i17 < size3; i17++) {
                        String strM26023e3 = c19599t5.m26023e(i17);
                        if (!"Content-Length".equalsIgnoreCase(strM26023e3) && !"Content-Encoding".equalsIgnoreCase(strM26023e3) && !"Content-Type".equalsIgnoreCase(strM26023e3) && a.m26909b(strM26023e3)) {
                            aVar4.m26030c(strM26023e3, c19599t5.m26026q(i17));
                        }
                    }
                    aVarM25976h3.m25979c(aVar4.m26032e());
                    aVarM25976h3.f62905k = c19575dMo26058b.f62892l;
                    aVarM25976h3.f62906l = c19575dMo26058b.f62893x;
                    C19575D c19575dM26908a2 = a.m26908a(c19575d);
                    C19575D.a.m25977b("cacheResponse", c19575dM26908a2);
                    aVarM25976h3.f62903i = c19575dM26908a2;
                    C19575D c19575dM26908a3 = a.m26908a(c19575dMo26058b);
                    C19575D.a.m25977b("networkResponse", c19575dM26908a3);
                    aVarM25976h3.f62902h = c19575dM26908a3;
                    C19575D c19575dM25978a4 = aVarM25976h3.m25978a();
                    AbstractC19577F abstractC19577F4 = c19575dMo26058b.f62888g;
                    C19981l.m26522d(abstractC19577F4);
                    abstractC19577F4.close();
                    C19582c c19582c3 = this.f66197a;
                    C19981l.m26522d(c19582c3);
                    synchronized (c19582c3) {
                    }
                    this.f66197a.getClass();
                    C19582c.c cVar2 = new C19582c.c(c19575dM25978a4);
                    AbstractC19577F abstractC19577F5 = c19575d.f62888g;
                    C19981l.m26523e(abstractC19577F5, "null cannot be cast to non-null type okhttp3.Cache.CacheResponseBody");
                    C20414d.c cVar3 = ((C19582c.a) abstractC19577F5).f62927a;
                    try {
                        dVar = cVar3.f66246d.m26915c(cVar3.f66244b, cVar3.f66243a);
                        if (dVar != 0) {
                            cVar2.m25991c(dVar);
                            dVar.m26926b();
                        }
                    } catch (IOException unused3) {
                        if (dVar != 0) {
                            try {
                                dVar.m26925a();
                            } catch (IOException unused4) {
                            }
                        }
                    }
                    abstractC19595p.cacheHit(c20913e, c19575dM25978a4);
                    return c19575dM25978a4;
                }
                AbstractC19577F abstractC19577F6 = c19575d.f62888g;
                if (abstractC19577F6 != null) {
                    C19958b.m26462d(abstractC19577F6);
                }
            }
            C19575D.a aVarM25976h4 = c19575dMo26058b.m25976h();
            C19575D c19575dM26908a4 = a.m26908a(c19575d);
            C19575D.a.m25977b("cacheResponse", c19575dM26908a4);
            aVarM25976h4.f62903i = c19575dM26908a4;
            C19575D c19575dM26908a5 = a.m26908a(c19575dMo26058b);
            C19575D.a.m25977b("networkResponse", c19575dM26908a5);
            aVarM25976h4.f62902h = c19575dM26908a5;
            C19575D c19575dM25978a5 = aVarM25976h4.m25978a();
            if (this.f66197a != null) {
                if (C21258e.m28034a(c19575dM25978a5) && C20413c.a.m26911a(c19572a, c19575dM25978a5)) {
                    C19582c c19582c4 = this.f66197a;
                    c19582c4.getClass();
                    C19572A c19572a2 = c19575dM25978a5.f62882a;
                    String method = c19572a2.f62868b;
                    C19981l.m26525g(method, "method");
                    try {
                        if (!method.equals("POST") && !method.equals("PATCH") && !method.equals("PUT") && !method.equals("DELETE") && !method.equals("MOVE")) {
                            if (method.equals("GET") && !C19582c.b.m25988c(c19575dM25978a5.f62887f).contains("*")) {
                                C19582c.c cVar4 = new C19582c.c(c19575dM25978a5);
                                try {
                                    C20414d c20414d = c19582c4.f62926a;
                                    String strM25986a = C19582c.b.m25986a(c19572a2.f62867a);
                                    C1723n c1723n = C20414d.f66204U;
                                    aVarM26915c = c20414d.m26915c(-1L, strM25986a);
                                    if (aVarM26915c != 0) {
                                        try {
                                            cVar4.m25991c(aVarM26915c);
                                            dVar = c19582c4.new d(aVarM26915c);
                                        } catch (IOException unused5) {
                                            if (aVarM26915c != 0) {
                                                aVarM26915c.m26925a();
                                            }
                                        }
                                    }
                                } catch (IOException unused6) {
                                    aVarM26915c = dVar;
                                }
                            }
                            if (dVar != 0) {
                                C19582c.d.a aVar5 = dVar.f62946c;
                                AbstractC19577F abstractC19577F7 = c19575dM25978a5.f62888g;
                                C19981l.m26522d(abstractC19577F7);
                                C20412b c20412b = new C20412b(abstractC19577F7.mo394h(), dVar, C24758v.m30834a(aVar5));
                                String strM25973b = C19575D.m25973b("Content-Type", c19575dM25978a5);
                                long jMo392b = c19575dM25978a5.f62888g.mo392b();
                                C19575D.a aVarM25976h5 = c19575dM25978a5.m25976h();
                                aVarM25976h5.f62901g = new C21260g(strM25973b, jMo392b, C24758v.m30835b(c20412b));
                                c19575dM25978a5 = aVarM25976h5.m25978a();
                            }
                            if (c19575d != null) {
                                abstractC19595p.cacheMiss(c20913e);
                            }
                            return c19575dM25978a5;
                        }
                        c19582c4.m25985a(c19572a2);
                    } catch (IOException unused7) {
                    }
                    if (dVar != 0) {
                        C19582c.d.a aVar6 = dVar.f62946c;
                        AbstractC19577F abstractC19577F8 = c19575dM25978a5.f62888g;
                        C19981l.m26522d(abstractC19577F8);
                        C20412b c20412b2 = new C20412b(abstractC19577F8.mo394h(), dVar, C24758v.m30834a(aVar6));
                        String strM25973b2 = C19575D.m25973b("Content-Type", c19575dM25978a5);
                        long jMo392b2 = c19575dM25978a5.f62888g.mo392b();
                        C19575D.a aVarM25976h6 = c19575dM25978a5.m25976h();
                        aVarM25976h6.f62901g = new C21260g(strM25973b2, jMo392b2, C24758v.m30835b(c20412b2));
                        c19575dM25978a5 = aVarM25976h6.m25978a();
                    }
                    if (c19575d != null) {
                        abstractC19595p.cacheMiss(c20913e);
                    }
                    return c19575dM25978a5;
                }
                String method2 = c19572a.f62868b;
                C19981l.m26525g(method2, "method");
                if (method2.equals("POST") || method2.equals("PATCH") || method2.equals("PUT") || method2.equals("DELETE") || method2.equals("MOVE")) {
                    try {
                        this.f66197a.m25985a(c19572a);
                    } catch (IOException unused8) {
                    }
                }
            }
            return c19575dM25978a5;
        } catch (Throwable th2) {
            if (c19575dM25978a != null && (abstractC19577F = c19575dM25978a.f62888g) != null) {
                C19958b.m26462d(abstractC19577F);
            }
            throw th2;
        }
    }
}
