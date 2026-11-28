package p321pb;

import F9.h;
import F9.j;
import H.C1151a;
import J3.B;
import J3.C;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f68326a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f68327b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f68328c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f68329d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f68330e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f68331f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f68332g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f68333h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f68334i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f68335j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f68336k;
    public final long l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final long f68337m;

    public a(String url, String method, boolean z10, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19) {
        l.g(url, "url");
        l.g(method, "method");
        this.f68326a = url;
        this.f68327b = method;
        this.f68328c = z10;
        this.f68329d = j10;
        this.f68330e = j11;
        this.f68331f = j12;
        this.f68332g = j13;
        this.f68333h = j14;
        this.f68334i = j15;
        this.f68335j = j16;
        this.f68336k = j17;
        this.l = j18;
        this.f68337m = j19;
    }

    public static long a(long j10, long j11) {
        if (j10 < 0 || j11 < 0) {
            return -1L;
        }
        return j10 - j11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return l.c(this.f68326a, aVar.f68326a) && l.c(this.f68327b, aVar.f68327b) && this.f68328c == aVar.f68328c && this.f68329d == aVar.f68329d && this.f68330e == aVar.f68330e && this.f68331f == aVar.f68331f && this.f68332g == aVar.f68332g && this.f68333h == aVar.f68333h && this.f68334i == aVar.f68334i && this.f68335j == aVar.f68335j && this.f68336k == aVar.f68336k && this.l == aVar.l && this.f68337m == aVar.f68337m;
    }

    public final int hashCode() {
        return h.b(h.b(h.b(h.b(h.b(h.b(h.b(h.b(h.b(h.b(j.b(C.a(this.f68326a.hashCode() * 31, 31, this.f68327b), 31, this.f68328c), 31, this.f68329d), 31, this.f68330e), 31, this.f68331f), 31, this.f68332g), 31, this.f68333h), 31, this.f68334i), 31, this.f68335j), 31, this.f68336k), 31, this.l), 31, this.f68337m);
    }

    public final String toString() {
        long jA = a(this.f68331f, this.f68330e);
        long jA2 = a(this.f68333h, this.f68332g);
        long jA3 = a(this.f68335j, this.f68334i);
        long j10 = this.l;
        long jA4 = a(j10, this.f68336k);
        long j11 = this.f68337m;
        long jA5 = a(j11, j10);
        long jA6 = a(j11, this.f68329d);
        StringBuilder sbG = C1151a.g(jA, " dnsTimeMs: ", ", connectTimeMs: ");
        sbG.append(jA2);
        B.c(sbG, ", sslNegotiationTime: ", jA3, ", requestTimeMs: ");
        sbG.append(jA4);
        B.c(sbG, ", totalTimeMs: ", jA5, ", serviceTimingApp: ");
        sbG.append(jA6);
        return sbG.toString();
    }
}
