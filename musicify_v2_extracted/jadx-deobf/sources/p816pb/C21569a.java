package p816pb;

import kotlin.jvm.internal.C19981l;
import p118F9.C1362h;
import p118F9.C1364j;
import p150H.C1787a;
import p195J3.C2446B;
import p195J3.C2448C;

/* JADX INFO: renamed from: pb.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C21569a {

    /* JADX INFO: renamed from: a */
    public final String f70014a;

    /* JADX INFO: renamed from: b */
    public final String f70015b;

    /* JADX INFO: renamed from: c */
    public final boolean f70016c;

    /* JADX INFO: renamed from: d */
    public final long f70017d;

    /* JADX INFO: renamed from: e */
    public final long f70018e;

    /* JADX INFO: renamed from: f */
    public final long f70019f;

    /* JADX INFO: renamed from: g */
    public final long f70020g;

    /* JADX INFO: renamed from: h */
    public final long f70021h;

    /* JADX INFO: renamed from: i */
    public final long f70022i;

    /* JADX INFO: renamed from: j */
    public final long f70023j;

    /* JADX INFO: renamed from: k */
    public final long f70024k;

    /* JADX INFO: renamed from: l */
    public final long f70025l;

    /* JADX INFO: renamed from: m */
    public final long f70026m;

    public C21569a(String url, String method, boolean z10, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19) {
        C19981l.m26525g(url, "url");
        C19981l.m26525g(method, "method");
        this.f70014a = url;
        this.f70015b = method;
        this.f70016c = z10;
        this.f70017d = j10;
        this.f70018e = j11;
        this.f70019f = j12;
        this.f70020g = j13;
        this.f70021h = j14;
        this.f70022i = j15;
        this.f70023j = j16;
        this.f70024k = j17;
        this.f70025l = j18;
        this.f70026m = j19;
    }

    /* JADX INFO: renamed from: a */
    public static long m28264a(long j10, long j11) {
        if (j10 < 0 || j11 < 0) {
            return -1L;
        }
        return j10 - j11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21569a)) {
            return false;
        }
        C21569a c21569a = (C21569a) obj;
        return C19981l.m26521c(this.f70014a, c21569a.f70014a) && C19981l.m26521c(this.f70015b, c21569a.f70015b) && this.f70016c == c21569a.f70016c && this.f70017d == c21569a.f70017d && this.f70018e == c21569a.f70018e && this.f70019f == c21569a.f70019f && this.f70020g == c21569a.f70020g && this.f70021h == c21569a.f70021h && this.f70022i == c21569a.f70022i && this.f70023j == c21569a.f70023j && this.f70024k == c21569a.f70024k && this.f70025l == c21569a.f70025l && this.f70026m == c21569a.f70026m;
    }

    public final int hashCode() {
        return C1362h.m2292b(C1362h.m2292b(C1362h.m2292b(C1362h.m2292b(C1362h.m2292b(C1362h.m2292b(C1362h.m2292b(C1362h.m2292b(C1362h.m2292b(C1362h.m2292b(C1364j.m2296b(C2448C.m3853a(this.f70014a.hashCode() * 31, 31, this.f70015b), 31, this.f70016c), 31, this.f70017d), 31, this.f70018e), 31, this.f70019f), 31, this.f70020g), 31, this.f70021h), 31, this.f70022i), 31, this.f70023j), 31, this.f70024k), 31, this.f70025l), 31, this.f70026m);
    }

    public final String toString() {
        long jM28264a = m28264a(this.f70019f, this.f70018e);
        long jM28264a2 = m28264a(this.f70021h, this.f70020g);
        long jM28264a3 = m28264a(this.f70023j, this.f70022i);
        long j10 = this.f70025l;
        long jM28264a4 = m28264a(j10, this.f70024k);
        long j11 = this.f70026m;
        long jM28264a5 = m28264a(j11, j10);
        long jM28264a6 = m28264a(j11, this.f70017d);
        StringBuilder sbM3021g = C1787a.m3021g(jM28264a, " dnsTimeMs: ", ", connectTimeMs: ");
        sbM3021g.append(jM28264a2);
        C2446B.m3849c(sbM3021g, ", sslNegotiationTime: ", jM28264a3, ", requestTimeMs: ");
        sbM3021g.append(jM28264a4);
        C2446B.m3849c(sbM3021g, ", totalTimeMs: ", jM28264a5, ", serviceTimingApp: ");
        sbM3021g.append(jM28264a6);
        return sbM3021g.toString();
    }
}
