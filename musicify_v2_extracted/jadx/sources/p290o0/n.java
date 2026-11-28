package p290o0;

import D1.f;
import F9.j;
import I.W;
import O0.i;
import U0.d;
import V0.C;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import p291o1.Y;
import p308oi.l;
import p507z1.A;
import p507z1.C7015c;
import p507z1.Q;
import p507z1.X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lo0/n;", "Lo1/Y;", "Lo0/o;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class n extends Y<o> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C7015c f66388a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final X f66389b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f.a f66390c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final l<Q, Unit> f66391d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f66392e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f66393f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f66394g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f66395h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final List<C7015c.d<A>> f66396j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final l<List<d>, Unit> f66397k;
    public final C l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final l<o.a, Unit> f66398x;

    public n() {
        throw null;
    }

    public n(C7015c c7015c, X x10, f.a aVar, l lVar, int i10, boolean z10, int i11, int i12, List list, l lVar2, C c10, l lVar3) {
        this.f66388a = c7015c;
        this.f66389b = x10;
        this.f66390c = aVar;
        this.f66391d = lVar;
        this.f66392e = i10;
        this.f66393f = z10;
        this.f66394g = i11;
        this.f66395h = i12;
        this.f66396j = list;
        this.f66397k = lVar2;
        this.l = c10;
        this.f66398x = lVar3;
    }

    @Override // p291o1.Y
    public final i.c a() {
        return new o(this.f66388a, this.f66389b, this.f66390c, this.f66391d, this.f66392e, this.f66393f, this.f66394g, this.f66395h, this.f66396j, this.f66397k, null, this.l, this.f66398x);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0025  */
    @Override // p291o1.Y
    public final void c(i.c cVar) {
        boolean z10;
        o oVar = (o) cVar;
        C c10 = oVar.f66410b0;
        C c11 = this.l;
        boolean zC = kotlin.jvm.internal.l.c(c11, c10);
        oVar.f66410b0 = c11;
        if (zC) {
            X x10 = oVar.f66400M;
            X x11 = this.f66389b;
            if (x11 == x10) {
                x11.getClass();
            } else if (!x11.f86331a.b(x10.f86331a)) {
                z10 = true;
            }
            z10 = false;
        } else {
            z10 = true;
        }
        oVar.r2(z10, oVar.w2(this.f66388a), oVar.v2(this.f66389b, this.f66396j, this.f66395h, this.f66394g, this.f66393f, this.f66390c, this.f66392e), oVar.u2(this.f66391d, this.f66397k, null, this.f66398x));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return kotlin.jvm.internal.l.c(this.l, nVar.l) && kotlin.jvm.internal.l.c(this.f66388a, nVar.f66388a) && kotlin.jvm.internal.l.c(this.f66389b, nVar.f66389b) && kotlin.jvm.internal.l.c(this.f66396j, nVar.f66396j) && kotlin.jvm.internal.l.c(this.f66390c, nVar.f66390c) && this.f66391d == nVar.f66391d && this.f66398x == nVar.f66398x && this.f66392e == nVar.f66392e && this.f66393f == nVar.f66393f && this.f66394g == nVar.f66394g && this.f66395h == nVar.f66395h && this.f66397k == nVar.f66397k;
    }

    public final int hashCode() {
        int iHashCode = (this.f66390c.hashCode() + J3.C.c(this.f66388a.hashCode() * 31, 31, this.f66389b)) * 31;
        l<Q, Unit> lVar = this.f66391d;
        int iB = (((j.b(W.a(this.f66392e, (iHashCode + (lVar != null ? lVar.hashCode() : 0)) * 31, 31), 31, this.f66393f) + this.f66394g) * 31) + this.f66395h) * 31;
        List<C7015c.d<A>> list = this.f66396j;
        int iHashCode2 = (iB + (list != null ? list.hashCode() : 0)) * 31;
        l<List<d>, Unit> lVar2 = this.f66397k;
        int iHashCode3 = (iHashCode2 + (lVar2 != null ? lVar2.hashCode() : 0)) * 961;
        C c10 = this.l;
        int iHashCode4 = (iHashCode3 + (c10 != null ? c10.hashCode() : 0)) * 31;
        l<o.a, Unit> lVar3 = this.f66398x;
        return iHashCode4 + (lVar3 != null ? lVar3.hashCode() : 0);
    }
}
