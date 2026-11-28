package p985z1;

import com.google.android.exoplayer2.C16311C;
import kotlin.jvm.internal.C19981l;
import p067D1.AbstractC0751f;
import p067D1.C0759n;
import p067D1.C0760o;
import p067D1.C0761p;
import p131G1.C1483c;
import p134G4.C1521c;
import p214K1.C3069a;
import p214K1.C3071c;
import p214K1.C3072d;
import p214K1.C3073e;
import p214K1.C3074f;
import p214K1.C3076h;
import p214K1.C3077i;
import p214K1.C3078j;
import p214K1.C3080l;
import p214K1.C3081m;
import p214K1.C3082n;
import p214K1.InterfaceC3079k;
import p295O1.C4302p;
import p438V0.C6989e0;
import p438V0.C7017y;
import p478X0.AbstractC7569f;

/* JADX INFO: renamed from: z1.X */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25665X {

    /* JADX INFO: renamed from: d */
    public static final C25665X f88248d = new C25665X(0, 0, null, null, null, null, 0, 0, 0, 0, 16777215);

    /* JADX INFO: renamed from: a */
    public final C25654L f88249a;

    /* JADX INFO: renamed from: b */
    public final C25694y f88250b;

    /* JADX INFO: renamed from: c */
    public final C25646D f88251c;

    public C25665X(C25654L c25654l, C25694y c25694y, C25646D c25646d) {
        this.f88249a = c25654l;
        this.f88250b = c25694y;
        this.f88251c = c25646d;
    }

    /* JADX INFO: renamed from: a */
    public static C25665X m31994a(C25665X c25665x, long j10, long j11, C0761p c0761p, AbstractC0751f abstractC0751f, long j12, C6989e0 c6989e0, int i10, long j13, C25646D c25646d, C3074f c3074f, int i11, int i12) {
        InterfaceC3079k c3071c;
        long jMo4889a = (i12 & 1) != 0 ? c25665x.f88249a.f88198a.mo4889a() : j10;
        long j14 = (i12 & 2) != 0 ? c25665x.f88249a.f88199b : j11;
        C0761p c0761p2 = (i12 & 4) != 0 ? c25665x.f88249a.f88200c : c0761p;
        C25654L c25654l = c25665x.f88249a;
        C0759n c0759n = c25654l.f88201d;
        C0760o c0760o = c25654l.f88202e;
        AbstractC0751f abstractC0751f2 = (i12 & 32) != 0 ? c25654l.f88203f : abstractC0751f;
        String str = c25654l.f88204g;
        long j15 = (i12 & 128) != 0 ? c25654l.f88205h : j12;
        C3069a c3069a = c25654l.f88206i;
        C3080l c3080l = c25654l.f88207j;
        C1483c c1483c = c25654l.f88208k;
        long j16 = c25654l.f88209l;
        C3077i c3077i = c25654l.f88210m;
        C6989e0 c6989e1 = (i12 & C16311C.ROLE_FLAG_EASY_TO_READ) != 0 ? c25654l.f88211n : c6989e0;
        AbstractC7569f abstractC7569f = c25654l.f88213p;
        int i13 = (i12 & 32768) != 0 ? c25665x.f88250b.f88338a : i10;
        int i14 = (i12 & C16311C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0 ? c25665x.f88250b.f88339b : 3;
        long j17 = (i12 & 131072) != 0 ? c25665x.f88250b.f88340c : j13;
        C25694y c25694y = c25665x.f88250b;
        C3081m c3081m = c25694y.f88341d;
        C25646D c25646d2 = (i12 & 524288) != 0 ? c25665x.f88251c : c25646d;
        C3074f c3074f2 = (i12 & 1048576) != 0 ? c25694y.f88343f : c3074f;
        int i15 = (i12 & 2097152) != 0 ? c25694y.f88344g : i11;
        int i16 = c25694y.f88345h;
        C3082n c3082n = c25694y.f88346i;
        if (C7017y.m9470c(jMo4889a, c25654l.f88198a.mo4889a())) {
            c3071c = c25654l.f88198a;
        } else {
            c3071c = jMo4889a != 16 ? new C3071c(jMo4889a) : InterfaceC3079k.a.f9992a;
        }
        return new C25665X(new C25654L(c3071c, j14, c0761p2, c0759n, c0760o, abstractC0751f2, str, j15, c3069a, c3080l, c1483c, j16, c3077i, c6989e1, c25646d2 != null ? c25646d2.f88154a : null, abstractC7569f), new C25694y(i13, i14, j17, c3081m, c25646d2 != null ? c25646d2.f88155b : null, c3074f2, i15, i16, c3082n), c25646d2);
    }

    /* JADX INFO: renamed from: e */
    public static C25665X m31995e(C25665X c25665x, long j10, long j11, C0761p c0761p, C0759n c0759n, AbstractC0751f abstractC0751f, long j12, C3077i c3077i, int i10, long j13, int i11) {
        long j14 = (i11 & 1) != 0 ? C7017y.f23612i : j10;
        long j15 = (i11 & 2) != 0 ? C4302p.f14592c : j11;
        C0761p c0761p2 = (i11 & 4) != 0 ? null : c0761p;
        C0759n c0759n2 = (i11 & 8) != 0 ? null : c0759n;
        AbstractC0751f abstractC0751f2 = (i11 & 32) != 0 ? null : abstractC0751f;
        long j16 = (i11 & 128) != 0 ? C4302p.f14592c : j12;
        long j17 = C7017y.f23612i;
        C3077i c3077i2 = (i11 & 4096) != 0 ? null : c3077i;
        int i12 = (32768 & i11) != 0 ? 0 : i10;
        long j18 = (i11 & 131072) != 0 ? C4302p.f14592c : j13;
        C25654L c25654lM31967a = C25655M.m31967a(c25665x.f88249a, j14, null, Float.NaN, j15, c0761p2, c0759n2, null, abstractC0751f2, null, j16, null, null, null, j17, c3077i2, null, null, null);
        C25694y c25694yM32053a = C25695z.m32053a(c25665x.f88250b, i12, 0, j18, null, null, null, 0, 0, null);
        return (c25665x.f88249a == c25654lM31967a && c25665x.f88250b == c25694yM32053a) ? c25665x : new C25665X(c25654lM31967a, c25694yM32053a);
    }

    /* JADX INFO: renamed from: b */
    public final long m31996b() {
        return this.f88249a.f88198a.mo4889a();
    }

    /* JADX INFO: renamed from: c */
    public final boolean m31997c(C25665X c25665x) {
        if (this != c25665x) {
            return C19981l.m26521c(this.f88250b, c25665x.f88250b) && this.f88249a.m31964a(c25665x.f88249a);
        }
        return true;
    }

    /* JADX INFO: renamed from: d */
    public final C25665X m31998d(C25665X c25665x) {
        return (c25665x == null || c25665x.equals(f88248d)) ? this : new C25665X(this.f88249a.m31966c(c25665x.f88249a), this.f88250b.m32052a(c25665x.f88250b));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C25665X)) {
            return false;
        }
        C25665X c25665x = (C25665X) obj;
        return C19981l.m26521c(this.f88249a, c25665x.f88249a) && C19981l.m26521c(this.f88250b, c25665x.f88250b) && C19981l.m26521c(this.f88251c, c25665x.f88251c);
    }

    public final int hashCode() {
        int iHashCode = (this.f88250b.hashCode() + (this.f88249a.hashCode() * 31)) * 31;
        C25646D c25646d = this.f88251c;
        return iHashCode + (c25646d != null ? c25646d.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TextStyle(color=");
        sb2.append((Object) C7017y.m9476i(m31996b()));
        sb2.append(", brush=");
        C25654L c25654l = this.f88249a;
        sb2.append(c25654l.f88198a.mo4890d());
        sb2.append(", alpha=");
        sb2.append(c25654l.f88198a.getAlpha());
        sb2.append(", fontSize=");
        sb2.append((Object) C4302p.m6502e(c25654l.f88199b));
        sb2.append(", fontWeight=");
        sb2.append(c25654l.f88200c);
        sb2.append(", fontStyle=");
        sb2.append(c25654l.f88201d);
        sb2.append(", fontSynthesis=");
        sb2.append(c25654l.f88202e);
        sb2.append(", fontFamily=");
        sb2.append(c25654l.f88203f);
        sb2.append(", fontFeatureSettings=");
        sb2.append(c25654l.f88204g);
        sb2.append(", letterSpacing=");
        sb2.append((Object) C4302p.m6502e(c25654l.f88205h));
        sb2.append(", baselineShift=");
        sb2.append(c25654l.f88206i);
        sb2.append(", textGeometricTransform=");
        sb2.append(c25654l.f88207j);
        sb2.append(", localeList=");
        sb2.append(c25654l.f88208k);
        sb2.append(", background=");
        C1521c.m2626f(c25654l.f88209l, ", textDecoration=", sb2);
        sb2.append(c25654l.f88210m);
        sb2.append(", shadow=");
        sb2.append(c25654l.f88211n);
        sb2.append(", drawStyle=");
        sb2.append(c25654l.f88213p);
        sb2.append(", textAlign=");
        C25694y c25694y = this.f88250b;
        sb2.append((Object) C3076h.m4895a(c25694y.f88338a));
        sb2.append(", textDirection=");
        sb2.append((Object) C3078j.m4896a(c25694y.f88339b));
        sb2.append(", lineHeight=");
        sb2.append((Object) C4302p.m6502e(c25694y.f88340c));
        sb2.append(", textIndent=");
        sb2.append(c25694y.f88341d);
        sb2.append(", platformStyle=");
        sb2.append(this.f88251c);
        sb2.append(", lineHeightStyle=");
        sb2.append(c25694y.f88343f);
        sb2.append(", lineBreak=");
        sb2.append((Object) C3073e.m4892a(c25694y.f88344g));
        sb2.append(", hyphens=");
        sb2.append((Object) C3072d.m4891a(c25694y.f88345h));
        sb2.append(", textMotion=");
        sb2.append(c25694y.f88346i);
        sb2.append(')');
        return sb2.toString();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C25665X(C25654L c25654l, C25694y c25694y) {
        C25645C c25645c = c25654l.f88212o;
        C25644B c25644b = c25694y.f88342e;
        this(c25654l, c25694y, (c25645c == null && c25644b == null) ? null : new C25646D(c25645c, c25644b));
    }

    public C25665X(long j10, long j11, C0761p c0761p, C0759n c0759n, AbstractC0751f abstractC0751f, String str, long j12, int i10, int i11, long j13, int i12) {
        this(new C25654L((i12 & 1) != 0 ? C7017y.f23612i : j10, (i12 & 2) != 0 ? C4302p.f14592c : j11, (i12 & 4) != 0 ? null : c0761p, (i12 & 8) != 0 ? null : c0759n, (C0760o) null, (i12 & 32) != 0 ? null : abstractC0751f, (i12 & 64) != 0 ? null : str, (i12 & 128) != 0 ? C4302p.f14592c : j12, (C3069a) null, (C3080l) null, (C1483c) null, C7017y.f23612i, (C3077i) null, (C6989e0) null, (C25645C) null), new C25694y((32768 & i12) != 0 ? 0 : i10, (65536 & i12) != 0 ? 0 : i11, (131072 & i12) != 0 ? C4302p.f14592c : j13, null, null, null, 0, (i12 & 4194304) == 0 ? 2 : 0, null), null);
    }
}
