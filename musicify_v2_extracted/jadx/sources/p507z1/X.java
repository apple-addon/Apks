package p507z1;

import D1.f;
import D1.n;
import D1.o;
import D1.p;
import G1.c;
import G4.C1135c;
import K1.a;
import K1.d;
import K1.e;
import K1.h;
import K1.i;
import K1.j;
import K1.k;
import K1.l;
import K1.m;
import V0.C2558y;
import V0.e0;
import com.google.android.exoplayer2.C;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class X {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final X f86330d = new X(0, 0, null, null, null, null, 0, 0, 0, 0, 16777215);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final L f86331a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C7036y f86332b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final D f86333c;

    public X(L l, C7036y c7036y, D d10) {
        this.f86331a = l;
        this.f86332b = c7036y;
        this.f86333c = d10;
    }

    public static X a(X x10, long j10, long j11, p pVar, f fVar, long j12, e0 e0Var, int i10, long j13, D d10, K1.f fVar2, int i11, int i12) {
        k cVar;
        long jA = (i12 & 1) != 0 ? x10.f86331a.f86281a.a() : j10;
        long j14 = (i12 & 2) != 0 ? x10.f86331a.f86282b : j11;
        p pVar2 = (i12 & 4) != 0 ? x10.f86331a.f86283c : pVar;
        L l = x10.f86331a;
        n nVar = l.f86284d;
        o oVar = l.f86285e;
        f fVar3 = (i12 & 32) != 0 ? l.f86286f : fVar;
        String str = l.f86287g;
        long j15 = (i12 & 128) != 0 ? l.f86288h : j12;
        a aVar = l.f86289i;
        l lVar = l.f86290j;
        c cVar2 = l.f86291k;
        long j16 = l.l;
        i iVar = l.f86292m;
        e0 e0Var2 = (i12 & C.ROLE_FLAG_EASY_TO_READ) != 0 ? l.f86293n : e0Var;
        X0.f fVar4 = l.f86295p;
        int i13 = (i12 & 32768) != 0 ? x10.f86332b.f86420a : i10;
        int i14 = (i12 & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0 ? x10.f86332b.f86421b : 3;
        long j17 = (i12 & 131072) != 0 ? x10.f86332b.f86422c : j13;
        C7036y c7036y = x10.f86332b;
        m mVar = c7036y.f86423d;
        D d11 = (i12 & 524288) != 0 ? x10.f86333c : d10;
        K1.f fVar5 = (i12 & 1048576) != 0 ? c7036y.f86425f : fVar2;
        int i15 = (i12 & 2097152) != 0 ? c7036y.f86426g : i11;
        int i16 = c7036y.f86427h;
        K1.n nVar2 = c7036y.f86428i;
        if (C2558y.c(jA, l.f86281a.a())) {
            cVar = l.f86281a;
        } else {
            cVar = jA != 16 ? new K1.c(jA) : k.a.f9880a;
        }
        return new X(new L(cVar, j14, pVar2, nVar, oVar, fVar3, str, j15, aVar, lVar, cVar2, j16, iVar, e0Var2, d11 != null ? d11.f86239a : null, fVar4), new C7036y(i13, i14, j17, mVar, d11 != null ? d11.f86240b : null, fVar5, i15, i16, nVar2), d11);
    }

    public static X e(X x10, long j10, long j11, p pVar, n nVar, f fVar, long j12, i iVar, int i10, long j13, int i11) {
        long j14 = (i11 & 1) != 0 ? C2558y.f23311i : j10;
        long j15 = (i11 & 2) != 0 ? O1.p.f14409c : j11;
        p pVar2 = (i11 & 4) != 0 ? null : pVar;
        n nVar2 = (i11 & 8) != 0 ? null : nVar;
        f fVar2 = (i11 & 32) != 0 ? null : fVar;
        long j16 = (i11 & 128) != 0 ? O1.p.f14409c : j12;
        long j17 = C2558y.f23311i;
        i iVar2 = (i11 & 4096) != 0 ? null : iVar;
        int i12 = (32768 & i11) != 0 ? 0 : i10;
        long j18 = (i11 & 131072) != 0 ? O1.p.f14409c : j13;
        L lA = M.a(x10.f86331a, j14, null, Float.NaN, j15, pVar2, nVar2, null, fVar2, null, j16, null, null, null, j17, iVar2, null, null, null);
        C7036y c7036yA = C7037z.a(x10.f86332b, i12, 0, j18, null, null, null, 0, 0, null);
        return (x10.f86331a == lA && x10.f86332b == c7036yA) ? x10 : new X(lA, c7036yA);
    }

    public final long b() {
        return this.f86331a.f86281a.a();
    }

    public final boolean c(X x10) {
        if (this != x10) {
            return kotlin.jvm.internal.l.c(this.f86332b, x10.f86332b) && this.f86331a.a(x10.f86331a);
        }
        return true;
    }

    public final X d(X x10) {
        return (x10 == null || x10.equals(f86330d)) ? this : new X(this.f86331a.c(x10.f86331a), this.f86332b.a(x10.f86332b));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof X)) {
            return false;
        }
        X x10 = (X) obj;
        return kotlin.jvm.internal.l.c(this.f86331a, x10.f86331a) && kotlin.jvm.internal.l.c(this.f86332b, x10.f86332b) && kotlin.jvm.internal.l.c(this.f86333c, x10.f86333c);
    }

    public final int hashCode() {
        int iHashCode = (this.f86332b.hashCode() + (this.f86331a.hashCode() * 31)) * 31;
        D d10 = this.f86333c;
        return iHashCode + (d10 != null ? d10.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TextStyle(color=");
        sb2.append((Object) C2558y.i(b()));
        sb2.append(", brush=");
        L l = this.f86331a;
        sb2.append(l.f86281a.d());
        sb2.append(", alpha=");
        sb2.append(l.f86281a.getAlpha());
        sb2.append(", fontSize=");
        sb2.append((Object) O1.p.e(l.f86282b));
        sb2.append(", fontWeight=");
        sb2.append(l.f86283c);
        sb2.append(", fontStyle=");
        sb2.append(l.f86284d);
        sb2.append(", fontSynthesis=");
        sb2.append(l.f86285e);
        sb2.append(", fontFamily=");
        sb2.append(l.f86286f);
        sb2.append(", fontFeatureSettings=");
        sb2.append(l.f86287g);
        sb2.append(", letterSpacing=");
        sb2.append((Object) O1.p.e(l.f86288h));
        sb2.append(", baselineShift=");
        sb2.append(l.f86289i);
        sb2.append(", textGeometricTransform=");
        sb2.append(l.f86290j);
        sb2.append(", localeList=");
        sb2.append(l.f86291k);
        sb2.append(", background=");
        C1135c.f(l.l, ", textDecoration=", sb2);
        sb2.append(l.f86292m);
        sb2.append(", shadow=");
        sb2.append(l.f86293n);
        sb2.append(", drawStyle=");
        sb2.append(l.f86295p);
        sb2.append(", textAlign=");
        C7036y c7036y = this.f86332b;
        sb2.append((Object) h.a(c7036y.f86420a));
        sb2.append(", textDirection=");
        sb2.append((Object) j.a(c7036y.f86421b));
        sb2.append(", lineHeight=");
        sb2.append((Object) O1.p.e(c7036y.f86422c));
        sb2.append(", textIndent=");
        sb2.append(c7036y.f86423d);
        sb2.append(", platformStyle=");
        sb2.append(this.f86333c);
        sb2.append(", lineHeightStyle=");
        sb2.append(c7036y.f86425f);
        sb2.append(", lineBreak=");
        sb2.append((Object) e.a(c7036y.f86426g));
        sb2.append(", hyphens=");
        sb2.append((Object) d.a(c7036y.f86427h));
        sb2.append(", textMotion=");
        sb2.append(c7036y.f86428i);
        sb2.append(')');
        return sb2.toString();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public X(L l, C7036y c7036y) {
        C c10 = l.f86294o;
        B b10 = c7036y.f86424e;
        this(l, c7036y, (c10 == null && b10 == null) ? null : new D(c10, b10));
    }

    public X(long j10, long j11, p pVar, n nVar, f fVar, String str, long j12, int i10, int i11, long j13, int i12) {
        this(new L((i12 & 1) != 0 ? C2558y.f23311i : j10, (i12 & 2) != 0 ? O1.p.f14409c : j11, (i12 & 4) != 0 ? null : pVar, (i12 & 8) != 0 ? null : nVar, (o) null, (i12 & 32) != 0 ? null : fVar, (i12 & 64) != 0 ? null : str, (i12 & 128) != 0 ? O1.p.f14409c : j12, (a) null, (l) null, (c) null, C2558y.f23311i, (i) null, (e0) null, (C) null), new C7036y((32768 & i12) != 0 ? 0 : i10, (65536 & i12) != 0 ? 0 : i11, (131072 & i12) != 0 ? O1.p.f14409c : j13, null, null, null, 0, (i12 & 4194304) == 0 ? 2 : 0, null), null);
    }
}
