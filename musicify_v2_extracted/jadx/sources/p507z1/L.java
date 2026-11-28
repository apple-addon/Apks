package p507z1;

import D1.f;
import D1.n;
import D1.o;
import D1.p;
import F9.h;
import G1.c;
import G4.C1135c;
import K1.a;
import K1.i;
import K1.k;
import K1.l;
import O1.r;
import V0.AbstractC2555v;
import V0.C2558y;
import V0.e0;
import com.google.android.exoplayer2.C;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class L implements C7015c.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f86281a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f86282b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p f86283c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final n f86284d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final o f86285e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final f f86286f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f86287g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f86288h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final a f86289i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final l f86290j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final c f86291k;
    public final long l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final i f86292m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final e0 f86293n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final C f86294o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final X0.f f86295p;

    public L(long j10, long j11, p pVar, n nVar, o oVar, f fVar, String str, long j12, a aVar, l lVar, c cVar, long j13, i iVar, e0 e0Var, C c10) {
        this(j10 != 16 ? new K1.c(j10) : k.a.f9880a, j11, pVar, nVar, oVar, fVar, str, j12, aVar, lVar, cVar, j13, iVar, e0Var, c10, null);
    }

    public final boolean a(L l) {
        if (this == l) {
            return true;
        }
        return O1.p.a(this.f86282b, l.f86282b) && kotlin.jvm.internal.l.c(this.f86283c, l.f86283c) && kotlin.jvm.internal.l.c(this.f86284d, l.f86284d) && kotlin.jvm.internal.l.c(this.f86285e, l.f86285e) && kotlin.jvm.internal.l.c(this.f86286f, l.f86286f) && kotlin.jvm.internal.l.c(this.f86287g, l.f86287g) && O1.p.a(this.f86288h, l.f86288h) && kotlin.jvm.internal.l.c(this.f86289i, l.f86289i) && kotlin.jvm.internal.l.c(this.f86290j, l.f86290j) && kotlin.jvm.internal.l.c(this.f86291k, l.f86291k) && C2558y.c(this.l, l.l) && kotlin.jvm.internal.l.c(this.f86294o, l.f86294o);
    }

    public final boolean b(L l) {
        return kotlin.jvm.internal.l.c(this.f86281a, l.f86281a) && kotlin.jvm.internal.l.c(this.f86292m, l.f86292m) && kotlin.jvm.internal.l.c(this.f86293n, l.f86293n) && kotlin.jvm.internal.l.c(this.f86295p, l.f86295p);
    }

    public final L c(L l) {
        if (l == null) {
            return this;
        }
        k kVar = l.f86281a;
        return M.a(this, kVar.a(), kVar.d(), kVar.getAlpha(), l.f86282b, l.f86283c, l.f86284d, l.f86285e, l.f86286f, l.f86287g, l.f86288h, l.f86289i, l.f86290j, l.f86291k, l.l, l.f86292m, l.f86293n, l.f86294o, l.f86295p);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof L)) {
            return false;
        }
        L l = (L) obj;
        return a(l) && b(l);
    }

    public final int hashCode() {
        k kVar = this.f86281a;
        long jA = kVar.a();
        int i10 = C2558y.f23312j;
        int iHashCode = Long.hashCode(jA) * 31;
        AbstractC2555v abstractC2555vD = kVar.d();
        int iHashCode2 = (Float.hashCode(kVar.getAlpha()) + ((iHashCode + (abstractC2555vD != null ? abstractC2555vD.hashCode() : 0)) * 31)) * 31;
        r[] rVarArr = O1.p.f14408b;
        int iB = h.b(iHashCode2, 31, this.f86282b);
        p pVar = this.f86283c;
        int i11 = (iB + (pVar != null ? pVar.f2521a : 0)) * 31;
        n nVar = this.f86284d;
        int iHashCode3 = (i11 + (nVar != null ? Integer.hashCode(nVar.f2513a) : 0)) * 31;
        o oVar = this.f86285e;
        int iHashCode4 = (iHashCode3 + (oVar != null ? Integer.hashCode(oVar.f2514a) : 0)) * 31;
        f fVar = this.f86286f;
        int iHashCode5 = (iHashCode4 + (fVar != null ? fVar.hashCode() : 0)) * 31;
        String str = this.f86287g;
        int iB2 = h.b((iHashCode5 + (str != null ? str.hashCode() : 0)) * 31, 31, this.f86288h);
        a aVar = this.f86289i;
        int iHashCode6 = (iB2 + (aVar != null ? Float.hashCode(aVar.f9856a) : 0)) * 31;
        l lVar = this.f86290j;
        int iHashCode7 = (iHashCode6 + (lVar != null ? lVar.hashCode() : 0)) * 31;
        c cVar = this.f86291k;
        int iB3 = h.b((iHashCode7 + (cVar != null ? cVar.f4538a.hashCode() : 0)) * 31, 31, this.l);
        i iVar = this.f86292m;
        int i12 = (iB3 + (iVar != null ? iVar.f9878a : 0)) * 31;
        e0 e0Var = this.f86293n;
        int iHashCode8 = (i12 + (e0Var != null ? e0Var.hashCode() : 0)) * 31;
        C c10 = this.f86294o;
        int iHashCode9 = (iHashCode8 + (c10 != null ? c10.hashCode() : 0)) * 31;
        X0.f fVar2 = this.f86295p;
        return iHashCode9 + (fVar2 != null ? fVar2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SpanStyle(color=");
        k kVar = this.f86281a;
        sb2.append((Object) C2558y.i(kVar.a()));
        sb2.append(", brush=");
        sb2.append(kVar.d());
        sb2.append(", alpha=");
        sb2.append(kVar.getAlpha());
        sb2.append(", fontSize=");
        sb2.append((Object) O1.p.e(this.f86282b));
        sb2.append(", fontWeight=");
        sb2.append(this.f86283c);
        sb2.append(", fontStyle=");
        sb2.append(this.f86284d);
        sb2.append(", fontSynthesis=");
        sb2.append(this.f86285e);
        sb2.append(", fontFamily=");
        sb2.append(this.f86286f);
        sb2.append(", fontFeatureSettings=");
        sb2.append(this.f86287g);
        sb2.append(", letterSpacing=");
        sb2.append((Object) O1.p.e(this.f86288h));
        sb2.append(", baselineShift=");
        sb2.append(this.f86289i);
        sb2.append(", textGeometricTransform=");
        sb2.append(this.f86290j);
        sb2.append(", localeList=");
        sb2.append(this.f86291k);
        sb2.append(", background=");
        C1135c.f(this.l, ", textDecoration=", sb2);
        sb2.append(this.f86292m);
        sb2.append(", shadow=");
        sb2.append(this.f86293n);
        sb2.append(", platformStyle=");
        sb2.append(this.f86294o);
        sb2.append(", drawStyle=");
        sb2.append(this.f86295p);
        sb2.append(')');
        return sb2.toString();
    }

    public L(k kVar, long j10, p pVar, n nVar, o oVar, f fVar, String str, long j11, a aVar, l lVar, c cVar, long j12, i iVar, e0 e0Var, C c10, X0.f fVar2) {
        this.f86281a = kVar;
        this.f86282b = j10;
        this.f86283c = pVar;
        this.f86284d = nVar;
        this.f86285e = oVar;
        this.f86286f = fVar;
        this.f86287g = str;
        this.f86288h = j11;
        this.f86289i = aVar;
        this.f86290j = lVar;
        this.f86291k = cVar;
        this.l = j12;
        this.f86292m = iVar;
        this.f86293n = e0Var;
        this.f86294o = c10;
        this.f86295p = fVar2;
    }

    public L(long j10, long j11, p pVar, n nVar, o oVar, f fVar, String str, long j12, a aVar, l lVar, c cVar, long j13, i iVar, e0 e0Var, int i10) {
        this((i10 & 1) != 0 ? C2558y.f23311i : j10, (i10 & 2) != 0 ? O1.p.f14409c : j11, (i10 & 4) != 0 ? null : pVar, (i10 & 8) != 0 ? null : nVar, (i10 & 16) != 0 ? null : oVar, (i10 & 32) != 0 ? null : fVar, (i10 & 64) != 0 ? null : str, (i10 & 128) != 0 ? O1.p.f14409c : j12, (i10 & 256) != 0 ? null : aVar, (i10 & 512) != 0 ? null : lVar, (i10 & 1024) != 0 ? null : cVar, (i10 & C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0 ? C2558y.f23311i : j13, (i10 & 4096) != 0 ? null : iVar, (i10 & C.ROLE_FLAG_EASY_TO_READ) != 0 ? null : e0Var, (C) null);
    }
}
