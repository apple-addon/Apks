package p158h6;

import Gj.v;
import Gj.w;
import android.graphics.Bitmap;
import com.google.android.exoplayer2.util.Log;
import java.util.ArrayList;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import jk.A;
import jk.C5165d;
import jk.t;
import jk.u;
import kotlin.jvm.internal.l;
import ok.c;
import p276n6.g;
import p276n6.m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final A f59065a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f59066b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static t a(t tVar, t tVar2) {
            t.a aVar = new t.a();
            int size = tVar.size();
            for (int i10 = 0; i10 < size; i10++) {
                String strE = tVar.e(i10);
                String strQ = tVar.q(i10);
                if ((!"Warning".equalsIgnoreCase(strE) || !w.E(strQ, "1", false)) && ("Content-Length".equalsIgnoreCase(strE) || "Content-Encoding".equalsIgnoreCase(strE) || "Content-Type".equalsIgnoreCase(strE) || !b(strE) || tVar2.d(strE) == null)) {
                    aVar.d(strE, strQ);
                }
            }
            int size2 = tVar2.size();
            for (int i11 = 0; i11 < size2; i11++) {
                String strE2 = tVar2.e(i11);
                if (!"Content-Length".equalsIgnoreCase(strE2) && !"Content-Encoding".equalsIgnoreCase(strE2) && !"Content-Type".equalsIgnoreCase(strE2) && b(strE2)) {
                    aVar.d(strE2, tVar2.q(i11));
                }
            }
            return aVar.e();
        }

        public static boolean b(String str) {
            return ("Connection".equalsIgnoreCase(str) || "Keep-Alive".equalsIgnoreCase(str) || "Proxy-Authenticate".equalsIgnoreCase(str) || "Proxy-Authorization".equalsIgnoreCase(str) || "TE".equalsIgnoreCase(str) || "Trailers".equalsIgnoreCase(str) || "Transfer-Encoding".equalsIgnoreCase(str) || "Upgrade".equalsIgnoreCase(str)) ? false : true;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final A f59067a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final c f59068b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Date f59069c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f59070d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Date f59071e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final String f59072f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final Date f59073g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final long f59074h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final long f59075i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final String f59076j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final int f59077k;

        public b(A a10, c cVar) {
            int i10;
            this.f59067a = a10;
            this.f59068b = cVar;
            this.f59077k = -1;
            if (cVar != null) {
                this.f59074h = cVar.f59061c;
                this.f59075i = cVar.f59062d;
                t tVar = cVar.f59064f;
                int size = tVar.size();
                for (int i11 = 0; i11 < size; i11++) {
                    String strE = tVar.e(i11);
                    if (w.y(strE, "Date", true)) {
                        String strD = tVar.d("Date");
                        this.f59069c = strD != null ? c.a(strD) : null;
                        this.f59070d = tVar.q(i11);
                    } else if (w.y(strE, "Expires", true)) {
                        String strD2 = tVar.d("Expires");
                        this.f59073g = strD2 != null ? c.a(strD2) : null;
                    } else if (w.y(strE, "Last-Modified", true)) {
                        String strD3 = tVar.d("Last-Modified");
                        this.f59071e = strD3 != null ? c.a(strD3) : null;
                        this.f59072f = tVar.q(i11);
                    } else if (w.y(strE, "ETag", true)) {
                        this.f59076j = tVar.q(i11);
                    } else if (w.y(strE, "Age", true)) {
                        String strQ = tVar.q(i11);
                        Bitmap.Config[] configArr = g.f65741a;
                        Long lR = v.r(strQ);
                        if (lR != null) {
                            long jLongValue = lR.longValue();
                            i10 = jLongValue > 2147483647L ? Log.LOG_LEVEL_OFF : jLongValue < 0 ? 0 : (int) jLongValue;
                        } else {
                            i10 = -1;
                        }
                        this.f59077k = i10;
                    }
                }
            }
        }

        /* JADX WARN: Code duplicated, block: B:43:0x00d5  */
        /* JADX WARN: Type inference failed for: r5v1, types: [ai.k, java.lang.Object] */
        public final d a() {
            String string;
            long time;
            String str;
            int i10;
            A a10 = this.f59067a;
            c cVar = this.f59068b;
            if (cVar == null) {
                return new d(a10, null);
            }
            u uVar = a10.f61278a;
            if (uVar.f61461j && !cVar.f59063e) {
                return new d(a10, null);
            }
            ?? r10 = cVar.f59059a;
            C5165d c5165d = (C5165d) r10.getValue();
            if (a10.a().f61362b || ((C5165d) r10.getValue()).f61362b || l.c(cVar.f59064f.d("Vary"), "*")) {
                return new d(a10, null);
            }
            C5165d c5165dA = a10.a();
            if (!c5165dA.f61361a) {
                t tVar = a10.f61280c;
                if (tVar.d("If-Modified-Since") == null && tVar.d("If-None-Match") == null) {
                    long time2 = this.f59075i;
                    Date date = this.f59069c;
                    long jMax = date != null ? Math.max(0L, time2 - date.getTime()) : 0L;
                    int i11 = this.f59077k;
                    long millis = 0;
                    if (i11 != -1) {
                        jMax = Math.max(jMax, TimeUnit.SECONDS.toMillis(i11));
                    }
                    long time3 = this.f59074h;
                    long jLongValue = jMax + (time2 - time3) + (((Number) m.f65761a.invoke()).longValue() - time2);
                    int i12 = ((C5165d) r10.getValue()).f61363c;
                    Date date2 = this.f59071e;
                    if (i12 != -1) {
                        time = TimeUnit.SECONDS.toMillis(i12);
                    } else {
                        Date date3 = this.f59073g;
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
                            ArrayList arrayList = uVar.f61458g;
                            if (arrayList == null) {
                                string = null;
                            } else {
                                StringBuilder sb2 = new StringBuilder();
                                u.b.e(arrayList, sb2);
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
                    int i13 = c5165dA.f61363c;
                    if (i13 != -1) {
                        time = Math.min(time, TimeUnit.SECONDS.toMillis(i13));
                    }
                    int i14 = c5165dA.f61369i;
                    long millis2 = i14 != -1 ? TimeUnit.SECONDS.toMillis(i14) : 0L;
                    if (!c5165d.f61367g && (i10 = c5165dA.f61368h) != -1) {
                        millis = TimeUnit.SECONDS.toMillis(i10);
                    }
                    if (!c5165d.f61361a && jLongValue + millis2 < time + millis) {
                        return new d(null, cVar);
                    }
                    String str2 = this.f59076j;
                    if (str2 != null) {
                        str = "If-None-Match";
                    } else {
                        if (date2 != null) {
                            str2 = this.f59072f;
                            l.d(str2);
                        } else {
                            if (date == null) {
                                return new d(a10, null);
                            }
                            str2 = this.f59070d;
                            l.d(str2);
                        }
                        str = "If-Modified-Since";
                    }
                    A.a aVarB = a10.b();
                    aVarB.a(str, str2);
                    return new d(aVarB.b(), cVar);
                }
            }
            return new d(a10, null);
        }
    }

    public d(A a10, c cVar) {
        this.f59065a = a10;
        this.f59066b = cVar;
    }
}
