package p507z1;

import F1.a;
import F9.h;
import I.W;
import K1.d;
import K1.e;
import K1.f;
import K1.j;
import K1.m;
import K1.n;
import O1.p;
import O1.r;
import kotlin.jvm.internal.l;

/* JADX INFO: renamed from: z1.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7036y implements C7015c.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f86420a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f86421b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f86422c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final m f86423d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final B f86424e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final f f86425f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f86426g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f86427h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final n f86428i;

    public C7036y(int i10, int i11, long j10, m mVar, B b10, f fVar, int i12, int i13, n nVar) {
        this.f86420a = i10;
        this.f86421b = i11;
        this.f86422c = j10;
        this.f86423d = mVar;
        this.f86424e = b10;
        this.f86425f = fVar;
        this.f86426g = i12;
        this.f86427h = i13;
        this.f86428i = nVar;
        if (p.a(j10, p.f14409c) || p.c(j10) >= 0.0f) {
            return;
        }
        a.c("lineHeight can't be negative (" + p.c(j10) + ')');
    }

    public final C7036y a(C7036y c7036y) {
        if (c7036y == null) {
            return this;
        }
        return C7037z.a(this, c7036y.f86420a, c7036y.f86421b, c7036y.f86422c, c7036y.f86423d, c7036y.f86424e, c7036y.f86425f, c7036y.f86426g, c7036y.f86427h, c7036y.f86428i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7036y)) {
            return false;
        }
        C7036y c7036y = (C7036y) obj;
        return this.f86420a == c7036y.f86420a && this.f86421b == c7036y.f86421b && p.a(this.f86422c, c7036y.f86422c) && l.c(this.f86423d, c7036y.f86423d) && l.c(this.f86424e, c7036y.f86424e) && l.c(this.f86425f, c7036y.f86425f) && this.f86426g == c7036y.f86426g && this.f86427h == c7036y.f86427h && l.c(this.f86428i, c7036y.f86428i);
    }

    public final int hashCode() {
        int iA = W.a(this.f86421b, Integer.hashCode(this.f86420a) * 31, 31);
        r[] rVarArr = p.f14408b;
        int iB = h.b(iA, 31, this.f86422c);
        m mVar = this.f86423d;
        int iHashCode = (iB + (mVar != null ? mVar.hashCode() : 0)) * 31;
        B b10 = this.f86424e;
        int iHashCode2 = (iHashCode + (b10 != null ? b10.hashCode() : 0)) * 31;
        f fVar = this.f86425f;
        int iA2 = W.a(this.f86427h, W.a(this.f86426g, (iHashCode2 + (fVar != null ? fVar.hashCode() : 0)) * 31, 31), 31);
        n nVar = this.f86428i;
        return iA2 + (nVar != null ? nVar.hashCode() : 0);
    }

    public final String toString() {
        return "ParagraphStyle(textAlign=" + ((Object) K1.h.a(this.f86420a)) + ", textDirection=" + ((Object) j.a(this.f86421b)) + ", lineHeight=" + ((Object) p.e(this.f86422c)) + ", textIndent=" + this.f86423d + ", platformStyle=" + this.f86424e + ", lineHeightStyle=" + this.f86425f + ", lineBreak=" + ((Object) e.a(this.f86426g)) + ", hyphens=" + ((Object) d.a(this.f86427h)) + ", textMotion=" + this.f86428i + ')';
    }

    public C7036y(int i10, m mVar, int i11) {
        this((i11 & 1) != 0 ? 0 : i10, 0, p.f14409c, (i11 & 8) != 0 ? null : mVar, null, null, 0, 0, null);
    }
}
