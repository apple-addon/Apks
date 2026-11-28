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
import p291o1.C5571k;
import p291o1.Y;
import p308oi.l;
import p507z1.A;
import p507z1.C7015c;
import p507z1.Q;
import p507z1.X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lo0/g;", "Lo1/Y;", "Lo0/h;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class g extends Y<h> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C7015c f66357a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final X f66358b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f.a f66359c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final l<Q, Unit> f66360d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f66361e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f66362f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f66363g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f66364h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final List<C7015c.d<A>> f66365j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final l<List<d>, Unit> f66366k;
    public final i l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final C f66367x;

    public g() {
        throw null;
    }

    public g(C7015c c7015c, X x10, f.a aVar, l lVar, int i10, boolean z10, int i11, int i12, List list, l lVar2, i iVar, C c10) {
        this.f66357a = c7015c;
        this.f66358b = x10;
        this.f66359c = aVar;
        this.f66360d = lVar;
        this.f66361e = i10;
        this.f66362f = z10;
        this.f66363g = i11;
        this.f66364h = i12;
        this.f66365j = list;
        this.f66366k = lVar2;
        this.l = iVar;
        this.f66367x = c10;
    }

    @Override // p291o1.Y
    public final i.c a() {
        return new h(this.f66357a, this.f66358b, this.f66359c, this.f66360d, this.f66361e, this.f66362f, this.f66363g, this.f66364h, this.f66365j, this.f66366k, this.l, this.f66367x);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0026  */
    @Override // p291o1.Y
    public final void c(i.c cVar) {
        boolean z10;
        h hVar = (h) cVar;
        o oVar = hVar.f66369T;
        C c10 = oVar.f66410b0;
        C c11 = this.f66367x;
        boolean zC = kotlin.jvm.internal.l.c(c11, c10);
        oVar.f66410b0 = c11;
        X x10 = this.f66358b;
        if (zC) {
            X x11 = oVar.f66400M;
            if (x10 == x11) {
                x10.getClass();
            } else if (!x10.f86331a.b(x11.f86331a)) {
                z10 = true;
            }
            z10 = false;
        } else {
            z10 = true;
        }
        boolean zW2 = oVar.w2(this.f66357a);
        boolean zV2 = hVar.f66369T.v2(x10, this.f66365j, this.f66364h, this.f66363g, this.f66362f, this.f66359c, this.f66361e);
        l<Q, Unit> lVar = this.f66360d;
        l<List<d>, Unit> lVar2 = this.f66366k;
        i iVar = this.l;
        oVar.r2(z10, zW2, zV2, oVar.u2(lVar, lVar2, iVar, null));
        hVar.f66368Q = iVar;
        C5571k.g(hVar).P();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        if (!kotlin.jvm.internal.l.c(this.f66367x, gVar.f66367x) || !kotlin.jvm.internal.l.c(this.f66357a, gVar.f66357a) || !kotlin.jvm.internal.l.c(this.f66358b, gVar.f66358b) || !kotlin.jvm.internal.l.c(this.f66365j, gVar.f66365j) || !kotlin.jvm.internal.l.c(this.f66359c, gVar.f66359c)) {
            return false;
        }
        gVar.getClass();
        if (this.f66360d != gVar.f66360d) {
            return false;
        }
        return this.f66361e == gVar.f66361e && this.f66362f == gVar.f66362f && this.f66363g == gVar.f66363g && this.f66364h == gVar.f66364h && this.f66366k == gVar.f66366k && kotlin.jvm.internal.l.c(this.l, gVar.l);
    }

    public final int hashCode() {
        int iHashCode = (this.f66359c.hashCode() + J3.C.c(this.f66357a.hashCode() * 31, 31, this.f66358b)) * 31;
        l<Q, Unit> lVar = this.f66360d;
        int iB = (((j.b(W.a(this.f66361e, (iHashCode + (lVar != null ? lVar.hashCode() : 0)) * 31, 31), 31, this.f66362f) + this.f66363g) * 31) + this.f66364h) * 31;
        List<C7015c.d<A>> list = this.f66365j;
        int iHashCode2 = (iB + (list != null ? list.hashCode() : 0)) * 31;
        l<List<d>, Unit> lVar2 = this.f66366k;
        int iHashCode3 = (iHashCode2 + (lVar2 != null ? lVar2.hashCode() : 0)) * 31;
        i iVar = this.l;
        int iHashCode4 = (iHashCode3 + (iVar != null ? iVar.hashCode() : 0)) * 961;
        C c10 = this.f66367x;
        return iHashCode4 + (c10 != null ? c10.hashCode() : 0);
    }
}
