package p667h6;

import android.graphics.Bitmap;
import com.google.android.exoplayer2.util.Log;
import java.util.ArrayList;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1731v;
import p149Gj.C1732w;
import p721jk.C19572A;
import p721jk.C19583d;
import p721jk.C19599t;
import p721jk.C19600u;
import p775n6.C20758g;
import p775n6.C20764m;
import p805ok.C21256c;

/* JADX INFO: renamed from: h6.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18878d {

    /* JADX INFO: renamed from: a */
    public final C19572A f60625a;

    /* JADX INFO: renamed from: b */
    public final C18877c f60626b;

    /* JADX INFO: renamed from: h6.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static C19599t m25108a(C19599t c19599t, C19599t c19599t2) {
            C19599t.a aVar = new C19599t.a();
            int size = c19599t.size();
            for (int i10 = 0; i10 < size; i10++) {
                String strM26023e = c19599t.m26023e(i10);
                String strM26026q = c19599t.m26026q(i10);
                if ((!"Warning".equalsIgnoreCase(strM26023e) || !C1732w.m2973E(strM26026q, "1", false)) && ("Content-Length".equalsIgnoreCase(strM26023e) || "Content-Encoding".equalsIgnoreCase(strM26023e) || "Content-Type".equalsIgnoreCase(strM26023e) || !m25109b(strM26023e) || c19599t2.m26022d(strM26023e) == null)) {
                    aVar.m26031d(strM26023e, strM26026q);
                }
            }
            int size2 = c19599t2.size();
            for (int i11 = 0; i11 < size2; i11++) {
                String strM26023e2 = c19599t2.m26023e(i11);
                if (!"Content-Length".equalsIgnoreCase(strM26023e2) && !"Content-Encoding".equalsIgnoreCase(strM26023e2) && !"Content-Type".equalsIgnoreCase(strM26023e2) && m25109b(strM26023e2)) {
                    aVar.m26031d(strM26023e2, c19599t2.m26026q(i11));
                }
            }
            return aVar.m26032e();
        }

        /* JADX INFO: renamed from: b */
        public static boolean m25109b(String str) {
            return ("Connection".equalsIgnoreCase(str) || "Keep-Alive".equalsIgnoreCase(str) || "Proxy-Authenticate".equalsIgnoreCase(str) || "Proxy-Authorization".equalsIgnoreCase(str) || "TE".equalsIgnoreCase(str) || "Trailers".equalsIgnoreCase(str) || "Transfer-Encoding".equalsIgnoreCase(str) || "Upgrade".equalsIgnoreCase(str)) ? false : true;
        }
    }

    /* JADX INFO: renamed from: h6.d$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final C19572A f60627a;

        /* JADX INFO: renamed from: b */
        public final C18877c f60628b;

        /* JADX INFO: renamed from: c */
        public final Date f60629c;

        /* JADX INFO: renamed from: d */
        public final String f60630d;

        /* JADX INFO: renamed from: e */
        public final Date f60631e;

        /* JADX INFO: renamed from: f */
        public final String f60632f;

        /* JADX INFO: renamed from: g */
        public final Date f60633g;

        /* JADX INFO: renamed from: h */
        public final long f60634h;

        /* JADX INFO: renamed from: i */
        public final long f60635i;

        /* JADX INFO: renamed from: j */
        public final String f60636j;

        /* JADX INFO: renamed from: k */
        public final int f60637k;

        public b(C19572A c19572a, C18877c c18877c) {
            int i10;
            this.f60627a = c19572a;
            this.f60628b = c18877c;
            this.f60637k = -1;
            if (c18877c != null) {
                this.f60634h = c18877c.f60621c;
                this.f60635i = c18877c.f60622d;
                C19599t c19599t = c18877c.f60624f;
                int size = c19599t.size();
                for (int i11 = 0; i11 < size; i11++) {
                    String strM26023e = c19599t.m26023e(i11);
                    if (C1732w.m2980y(strM26023e, "Date", true)) {
                        String strM26022d = c19599t.m26022d("Date");
                        this.f60629c = strM26022d != null ? C21256c.m28025a(strM26022d) : null;
                        this.f60630d = c19599t.m26026q(i11);
                    } else if (C1732w.m2980y(strM26023e, "Expires", true)) {
                        String strM26022d2 = c19599t.m26022d("Expires");
                        this.f60633g = strM26022d2 != null ? C21256c.m28025a(strM26022d2) : null;
                    } else if (C1732w.m2980y(strM26023e, "Last-Modified", true)) {
                        String strM26022d3 = c19599t.m26022d("Last-Modified");
                        this.f60631e = strM26022d3 != null ? C21256c.m28025a(strM26022d3) : null;
                        this.f60632f = c19599t.m26026q(i11);
                    } else if (C1732w.m2980y(strM26023e, "ETag", true)) {
                        this.f60636j = c19599t.m26026q(i11);
                    } else if (C1732w.m2980y(strM26023e, "Age", true)) {
                        String strM26026q = c19599t.m26026q(i11);
                        Bitmap.Config[] configArr = C20758g.f67397a;
                        Long lM2968r = C1731v.m2968r(strM26026q);
                        if (lM2968r != null) {
                            long jLongValue = lM2968r.longValue();
                            i10 = jLongValue > 2147483647L ? Log.LOG_LEVEL_OFF : jLongValue < 0 ? 0 : (int) jLongValue;
                        } else {
                            i10 = -1;
                        }
                        this.f60637k = i10;
                    }
                }
            }
        }

        /* JADX WARN: Code duplicated, block: B:43:0x00d5  */
        /* JADX WARN: Type inference failed for: r5v1, types: [ai.k, java.lang.Object] */
        /* JADX INFO: renamed from: a */
        public final C18878d m25110a() {
            String string;
            long time;
            String str;
            int i10;
            C19572A c19572a = this.f60627a;
            C18877c c18877c = this.f60628b;
            if (c18877c == null) {
                return new C18878d(c19572a, null);
            }
            C19600u c19600u = c19572a.f62867a;
            if (c19600u.f63056j && !c18877c.f60623e) {
                return new C18878d(c19572a, null);
            }
            ?? r10 = c18877c.f60619a;
            C19583d c19583d = (C19583d) r10.getValue();
            if (c19572a.m25961a().f62954b || ((C19583d) r10.getValue()).f62954b || C19981l.m26521c(c18877c.f60624f.m26022d("Vary"), "*")) {
                return new C18878d(c19572a, null);
            }
            C19583d c19583dM25961a = c19572a.m25961a();
            if (!c19583dM25961a.f62953a) {
                C19599t c19599t = c19572a.f62869c;
                if (c19599t.m26022d("If-Modified-Since") == null && c19599t.m26022d("If-None-Match") == null) {
                    long time2 = this.f60635i;
                    Date date = this.f60629c;
                    long jMax = date != null ? Math.max(0L, time2 - date.getTime()) : 0L;
                    int i11 = this.f60637k;
                    long millis = 0;
                    if (i11 != -1) {
                        jMax = Math.max(jMax, TimeUnit.SECONDS.toMillis(i11));
                    }
                    long time3 = this.f60634h;
                    long jLongValue = jMax + (time2 - time3) + (((Number) C20764m.f67417a.invoke()).longValue() - time2);
                    int i12 = ((C19583d) r10.getValue()).f62955c;
                    Date date2 = this.f60631e;
                    if (i12 != -1) {
                        time = TimeUnit.SECONDS.toMillis(i12);
                    } else {
                        Date date3 = this.f60633g;
                        if (date3 != null) {
                            if (date != 0) {
                                time2 = date.getTime();
                            }
                            time = date3.getTime() - time2;
                            if (time <= 0) {
                                time = 0;
                            }
                        } else if (date2 == null) {
                            time = 0;
                        } else {
                            ArrayList arrayList = c19600u.f63053g;
                            if (arrayList == null) {
                                string = null;
                            } else {
                                StringBuilder sb2 = new StringBuilder();
                                C19600u.b.m26055e(arrayList, sb2);
                                string = sb2.toString();
                            }
                            if (string != null) {
                                time = 0;
                            } else {
                                if (date != 0) {
                                    time3 = date.getTime();
                                }
                                long time4 = time3 - date2.getTime();
                                if (time4 > 0) {
                                    time = time4 / ((long) 10);
                                } else {
                                    time = 0;
                                }
                            }
                        }
                    }
                    int i13 = c19583dM25961a.f62955c;
                    if (i13 != -1) {
                        time = Math.min(time, TimeUnit.SECONDS.toMillis(i13));
                    }
                    int i14 = c19583dM25961a.f62961i;
                    long millis2 = i14 != -1 ? TimeUnit.SECONDS.toMillis(i14) : 0L;
                    if (!c19583d.f62959g && (i10 = c19583dM25961a.f62960h) != -1) {
                        millis = TimeUnit.SECONDS.toMillis(i10);
                    }
                    if (!c19583d.f62953a && jLongValue + millis2 < time + millis) {
                        return new C18878d(null, c18877c);
                    }
                    String str2 = this.f60636j;
                    if (str2 != null) {
                        str = "If-None-Match";
                    } else {
                        if (date2 != null) {
                            str2 = this.f60632f;
                            C19981l.m26522d(str2);
                        } else {
                            if (date == null) {
                                return new C18878d(c19572a, null);
                            }
                            str2 = this.f60630d;
                            C19981l.m26522d(str2);
                        }
                        str = "If-Modified-Since";
                    }
                    C19572A.a aVarM25962b = c19572a.m25962b();
                    aVarM25962b.m25963a(str, str2);
                    return new C18878d(aVarM25962b.m25964b(), c18877c);
                }
            }
            return new C18878d(c19572a, null);
        }
    }

    public C18878d(C19572A c19572a, C18877c c18877c) {
        this.f60625a = c19572a;
        this.f60626b = c18877c;
    }
}
