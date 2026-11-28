package p507z1;

import D1.f;
import D1.n;
import D1.o;
import F9.h;
import F9.i;
import F9.j;
import G1.c;
import I.W;
import O1.a;
import O1.p;
import O1.r;
import V0.C2558y;
import kotlin.jvm.internal.l;

/* JADX INFO: renamed from: z1.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7023k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final P f86379a;

    public C7023k(P p8) {
        this.f86379a = p8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7023k)) {
            return false;
        }
        P p8 = this.f86379a;
        C7023k c7023k = (C7023k) obj;
        if (!l.c(p8.f86303a, c7023k.f86379a.f86303a)) {
            return false;
        }
        P p10 = c7023k.f86379a;
        return p8.f86304b.c(p10.f86304b) && l.c(p8.f86305c, p10.f86305c) && p8.f86306d == p10.f86306d && p8.f86307e == p10.f86307e && p8.f86308f == p10.f86308f && l.c(p8.f86309g, p10.f86309g) && p8.f86310h == p10.f86310h && p8.f86311i == p10.f86311i && a.b(p8.f86312j, p10.f86312j);
    }

    public final int hashCode() {
        P p8 = this.f86379a;
        int iHashCode = p8.f86303a.hashCode() * 31;
        X x10 = p8.f86304b;
        L l = x10.f86331a;
        l.getClass();
        r[] rVarArr = p.f14408b;
        int iHashCode2 = Long.hashCode(l.f86282b) * 31;
        D1.p pVar = l.f86283c;
        int i10 = (iHashCode2 + (pVar != null ? pVar.f2521a : 0)) * 31;
        n nVar = l.f86284d;
        int iHashCode3 = (i10 + (nVar != null ? Integer.hashCode(nVar.f2513a) : 0)) * 31;
        o oVar = l.f86285e;
        int iHashCode4 = (iHashCode3 + (oVar != null ? Integer.hashCode(oVar.f2514a) : 0)) * 31;
        f fVar = l.f86286f;
        int iHashCode5 = (iHashCode4 + (fVar != null ? fVar.hashCode() : 0)) * 31;
        String str = l.f86287g;
        int iB = h.b((iHashCode5 + (str != null ? str.hashCode() : 0)) * 31, 31, l.f86288h);
        K1.a aVar = l.f86289i;
        int iHashCode6 = (iB + (aVar != null ? Float.hashCode(aVar.f9856a) : 0)) * 31;
        K1.l lVar = l.f86290j;
        int iHashCode7 = (iHashCode6 + (lVar != null ? lVar.hashCode() : 0)) * 31;
        c cVar = l.f86291k;
        int iHashCode8 = (iHashCode7 + (cVar != null ? cVar.f4538a.hashCode() : 0)) * 31;
        int i11 = C2558y.f23312j;
        int iB2 = h.b(iHashCode8, 31, l.l);
        C c10 = l.f86294o;
        int iHashCode9 = (x10.f86332b.hashCode() + ((iB2 + (c10 != null ? c10.hashCode() : 0)) * 31)) * 31;
        D d10 = x10.f86333c;
        return Long.hashCode(p8.f86312j) + ((p8.f86311i.hashCode() + ((p8.f86310h.hashCode() + ((p8.f86309g.hashCode() + W.a(p8.f86308f, j.b((i.d((iHashCode9 + (d10 != null ? d10.hashCode() : 0) + iHashCode) * 31, 31, p8.f86305c) + p8.f86306d) * 31, 31, p8.f86307e), 31)) * 31)) * 31)) * 31);
    }
}
