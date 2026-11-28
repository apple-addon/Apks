package Ad;

import J3.I;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g extends f {
    private static final long serialVersionUID = 1;

    public g() {
        throw null;
    }

    @Override // Ad.f, p303od.g
    public final p303od.g A1(Class<?> cls, m mVar, p303od.g gVar, p303od.g[] gVarArr) {
        return new g(cls, mVar, gVar, gVarArr, this.l, this.f430x, this.f67372d, this.f67373e, this.f67374f);
    }

    @Override // Ad.f, p303od.g
    public final p303od.g B1(p303od.g gVar) {
        return this.f430x == gVar ? this : new g(this.f67370b, this.f436j, this.f434g, this.f435h, this.l, gVar, this.f67372d, this.f67373e, this.f67374f);
    }

    @Override // Ad.f, p303od.g
    public final p303od.g C1(p440vd.d dVar) {
        p303od.g gVarF1 = this.f430x.F1(dVar);
        return new g(this.f67370b, this.f436j, this.f434g, this.f435h, this.l, gVarF1, this.f67372d, this.f67373e, this.f67374f);
    }

    @Override // Ad.f, p303od.g
    public final p303od.g F1(Object obj) {
        return new g(this.f67370b, this.f436j, this.f434g, this.f435h, this.l, this.f430x, this.f67372d, obj, this.f67374f);
    }

    @Override // Ad.f, p303od.g
    public final p303od.g G1(Object obj) {
        return new g(this.f67370b, this.f436j, this.f434g, this.f435h, this.l, this.f430x, obj, this.f67373e, this.f67374f);
    }

    @Override // Ad.f
    /* JADX INFO: renamed from: J1 */
    public final f C1(p440vd.d dVar) {
        p303od.g gVarF1 = this.f430x.F1(dVar);
        return new g(this.f67370b, this.f436j, this.f434g, this.f435h, this.l, gVarF1, this.f67372d, this.f67373e, this.f67374f);
    }

    @Override // Ad.f
    public final f K1(p303od.g gVar) {
        if (gVar == this.l) {
            return this;
        }
        return new g(this.f67370b, this.f436j, this.f434g, this.f435h, gVar, this.f430x, this.f67372d, this.f67373e, this.f67374f);
    }

    @Override // Ad.f
    /* JADX INFO: renamed from: M1 */
    public final f F1(Object obj) {
        return new g(this.f67370b, this.f436j, this.f434g, this.f435h, this.l, this.f430x, this.f67372d, obj, this.f67374f);
    }

    @Override // Ad.f
    /* JADX INFO: renamed from: N1 */
    public final f G1(Object obj) {
        return new g(this.f67370b, this.f436j, this.f434g, this.f435h, this.l, this.f430x, obj, this.f67373e, this.f67374f);
    }

    @Override // Ad.f
    /* JADX INFO: renamed from: O1, reason: merged with bridge method [inline-methods] */
    public final g E1() {
        if (this.f67374f) {
            return this;
        }
        return new g(this.f67370b, this.f436j, this.f434g, this.f435h, this.l.K1(), this.f430x.K1(), this.f67372d, this.f67373e, true);
    }

    @Override // Ad.f
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("[map type; class ");
        I.b(this.f67370b, sb2, ", ");
        sb2.append(this.l);
        sb2.append(" -> ");
        sb2.append(this.f430x);
        sb2.append("]");
        return sb2.toString();
    }
}
