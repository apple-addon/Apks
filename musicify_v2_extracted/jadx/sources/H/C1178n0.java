package H;

import I.C1257p;
import kotlin.Metadata;

/* JADX INFO: renamed from: H.n0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LH/n0;", "Lo1/Y;", "LH/L0;", "animation"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class C1178n0 extends p291o1.Y<L0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final I.C0<EnumC1176m0> f5830a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final I.C0<EnumC1176m0>.a<O1.l, C1257p> f5831b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final I.C0<EnumC1176m0>.a<O1.j, C1257p> f5832c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final I.C0<EnumC1176m0>.a<O1.j, C1257p> f5833d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final M0 f5834e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final O0 f5835f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p308oi.a<Boolean> f5836g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final T0 f5837h;

    public C1178n0(I.C0<EnumC1176m0> c10, I.C0<EnumC1176m0>.a<O1.l, C1257p> aVar, I.C0<EnumC1176m0>.a<O1.j, C1257p> aVar2, I.C0<EnumC1176m0>.a<O1.j, C1257p> aVar3, M0 m10, O0 o10, p308oi.a<Boolean> aVar4, T0 t9) {
        this.f5830a = c10;
        this.f5831b = aVar;
        this.f5832c = aVar2;
        this.f5833d = aVar3;
        this.f5834e = m10;
        this.f5835f = o10;
        this.f5836g = aVar4;
        this.f5837h = t9;
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
        M0 m10 = this.f5834e;
        O0 o10 = this.f5835f;
        return new L0(this.f5830a, this.f5831b, this.f5832c, this.f5833d, m10, o10, this.f5836g, this.f5837h);
    }

    @Override // p291o1.Y
    public final void c(O0.i.c cVar) {
        L0 l10 = (L0) cVar;
        l10.f5639L = this.f5830a;
        l10.f5640M = this.f5831b;
        l10.f5641Q = this.f5832c;
        l10.f5642T = this.f5833d;
        l10.f5643U = this.f5834e;
        l10.f5644V = this.f5835f;
        l10.f5645W = this.f5836g;
        l10.f5646X = this.f5837h;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1178n0)) {
            return false;
        }
        C1178n0 c1178n0 = (C1178n0) obj;
        return kotlin.jvm.internal.l.c(c1178n0.f5830a, this.f5830a) && kotlin.jvm.internal.l.c(c1178n0.f5831b, this.f5831b) && kotlin.jvm.internal.l.c(c1178n0.f5832c, this.f5832c) && kotlin.jvm.internal.l.c(c1178n0.f5833d, this.f5833d) && kotlin.jvm.internal.l.c(c1178n0.f5834e, this.f5834e) && kotlin.jvm.internal.l.c(c1178n0.f5835f, this.f5835f) && c1178n0.f5836g == this.f5836g && kotlin.jvm.internal.l.c(c1178n0.f5837h, this.f5837h);
    }

    public final int hashCode() {
        int iHashCode = this.f5830a.hashCode() * 31;
        I.C0<EnumC1176m0>.a<O1.l, C1257p> aVar = this.f5831b;
        int iHashCode2 = (iHashCode + (aVar != null ? aVar.hashCode() : 0)) * 31;
        I.C0<EnumC1176m0>.a<O1.j, C1257p> aVar2 = this.f5832c;
        int iHashCode3 = (iHashCode2 + (aVar2 != null ? aVar2.hashCode() : 0)) * 31;
        I.C0<EnumC1176m0>.a<O1.j, C1257p> aVar3 = this.f5833d;
        return this.f5837h.hashCode() + ((this.f5836g.hashCode() + ((this.f5835f.hashCode() + ((this.f5834e.hashCode() + ((iHashCode3 + (aVar3 != null ? aVar3.hashCode() : 0)) * 31)) * 31)) * 31)) * 31);
    }
}
