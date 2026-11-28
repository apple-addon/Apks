package p985z1;

import kotlin.jvm.internal.C19981l;
import p110F1.C1235a;
import p118F9.C1362h;
import p170I.C2084W;
import p214K1.C3072d;
import p214K1.C3073e;
import p214K1.C3074f;
import p214K1.C3076h;
import p214K1.C3078j;
import p214K1.C3081m;
import p214K1.C3082n;
import p295O1.C4302p;
import p295O1.C4304r;

/* JADX INFO: renamed from: z1.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25694y implements C25672c.a {

    /* JADX INFO: renamed from: a */
    public final int f88338a;

    /* JADX INFO: renamed from: b */
    public final int f88339b;

    /* JADX INFO: renamed from: c */
    public final long f88340c;

    /* JADX INFO: renamed from: d */
    public final C3081m f88341d;

    /* JADX INFO: renamed from: e */
    public final C25644B f88342e;

    /* JADX INFO: renamed from: f */
    public final C3074f f88343f;

    /* JADX INFO: renamed from: g */
    public final int f88344g;

    /* JADX INFO: renamed from: h */
    public final int f88345h;

    /* JADX INFO: renamed from: i */
    public final C3082n f88346i;

    public C25694y(int i10, int i11, long j10, C3081m c3081m, C25644B c25644b, C3074f c3074f, int i12, int i13, C3082n c3082n) {
        this.f88338a = i10;
        this.f88339b = i11;
        this.f88340c = j10;
        this.f88341d = c3081m;
        this.f88342e = c25644b;
        this.f88343f = c3074f;
        this.f88344g = i12;
        this.f88345h = i13;
        this.f88346i = c3082n;
        if (C4302p.m6498a(j10, C4302p.f14592c) || C4302p.m6500c(j10) >= 0.0f) {
            return;
        }
        C1235a.m2148c("lineHeight can't be negative (" + C4302p.m6500c(j10) + ')');
    }

    /* JADX INFO: renamed from: a */
    public final C25694y m32052a(C25694y c25694y) {
        if (c25694y == null) {
            return this;
        }
        return C25695z.m32053a(this, c25694y.f88338a, c25694y.f88339b, c25694y.f88340c, c25694y.f88341d, c25694y.f88342e, c25694y.f88343f, c25694y.f88344g, c25694y.f88345h, c25694y.f88346i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C25694y)) {
            return false;
        }
        C25694y c25694y = (C25694y) obj;
        return this.f88338a == c25694y.f88338a && this.f88339b == c25694y.f88339b && C4302p.m6498a(this.f88340c, c25694y.f88340c) && C19981l.m26521c(this.f88341d, c25694y.f88341d) && C19981l.m26521c(this.f88342e, c25694y.f88342e) && C19981l.m26521c(this.f88343f, c25694y.f88343f) && this.f88344g == c25694y.f88344g && this.f88345h == c25694y.f88345h && C19981l.m26521c(this.f88346i, c25694y.f88346i);
    }

    public final int hashCode() {
        int iM3470a = C2084W.m3470a(this.f88339b, Integer.hashCode(this.f88338a) * 31, 31);
        C4304r[] c4304rArr = C4302p.f14591b;
        int iM2292b = C1362h.m2292b(iM3470a, 31, this.f88340c);
        C3081m c3081m = this.f88341d;
        int iHashCode = (iM2292b + (c3081m != null ? c3081m.hashCode() : 0)) * 31;
        C25644B c25644b = this.f88342e;
        int iHashCode2 = (iHashCode + (c25644b != null ? c25644b.hashCode() : 0)) * 31;
        C3074f c3074f = this.f88343f;
        int iM3470a2 = C2084W.m3470a(this.f88345h, C2084W.m3470a(this.f88344g, (iHashCode2 + (c3074f != null ? c3074f.hashCode() : 0)) * 31, 31), 31);
        C3082n c3082n = this.f88346i;
        return iM3470a2 + (c3082n != null ? c3082n.hashCode() : 0);
    }

    public final String toString() {
        return "ParagraphStyle(textAlign=" + ((Object) C3076h.m4895a(this.f88338a)) + ", textDirection=" + ((Object) C3078j.m4896a(this.f88339b)) + ", lineHeight=" + ((Object) C4302p.m6502e(this.f88340c)) + ", textIndent=" + this.f88341d + ", platformStyle=" + this.f88342e + ", lineHeightStyle=" + this.f88343f + ", lineBreak=" + ((Object) C3073e.m4892a(this.f88344g)) + ", hyphens=" + ((Object) C3072d.m4891a(this.f88345h)) + ", textMotion=" + this.f88346i + ')';
    }

    public C25694y(int i10, C3081m c3081m, int i11) {
        this((i11 & 1) != 0 ? 0 : i10, 0, C4302p.f14592c, (i11 & 8) != 0 ? null : c3081m, null, null, 0, 0, null);
    }
}
