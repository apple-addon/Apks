package Ad;

import J3.I;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e extends d {
    private static final long serialVersionUID = 1;

    public e() {
        throw null;
    }

    @Override // Ad.d, p303od.g
    public final p303od.g A1(Class<?> cls, m mVar, p303od.g gVar, p303od.g[] gVarArr) {
        return new e(cls, mVar, gVar, gVarArr, this.l, this.f67372d, this.f67373e, this.f67374f);
    }

    @Override // Ad.d, p303od.g
    public final p303od.g B1(p303od.g gVar) {
        return this.l == gVar ? this : new e(this.f67370b, this.f436j, this.f434g, this.f435h, gVar, this.f67372d, this.f67373e, this.f67374f);
    }

    @Override // Ad.d, p303od.g
    public final p303od.g C1(p440vd.d dVar) {
        p303od.g gVarF1 = this.l.F1(dVar);
        return new e(this.f67370b, this.f436j, this.f434g, this.f435h, gVarF1, this.f67372d, this.f67373e, this.f67374f);
    }

    @Override // Ad.d, p303od.g
    public final p303od.g F1(Object obj) {
        return new e(this.f67370b, this.f436j, this.f434g, this.f435h, this.l, this.f67372d, obj, this.f67374f);
    }

    @Override // Ad.d, p303od.g
    public final p303od.g G1(Object obj) {
        return new e(this.f67370b, this.f436j, this.f434g, this.f435h, this.l, obj, this.f67373e, this.f67374f);
    }

    @Override // Ad.d
    /* JADX INFO: renamed from: J1 */
    public final d C1(p440vd.d dVar) {
        p303od.g gVarF1 = this.l.F1(dVar);
        return new e(this.f67370b, this.f436j, this.f434g, this.f435h, gVarF1, this.f67372d, this.f67373e, this.f67374f);
    }

    @Override // Ad.d
    /* JADX INFO: renamed from: L1 */
    public final d F1(Object obj) {
        return new e(this.f67370b, this.f436j, this.f434g, this.f435h, this.l, this.f67372d, obj, this.f67374f);
    }

    @Override // Ad.d
    /* JADX INFO: renamed from: M1 */
    public final d G1(Object obj) {
        return new e(this.f67370b, this.f436j, this.f434g, this.f435h, this.l, obj, this.f67373e, this.f67374f);
    }

    @Override // Ad.d
    /* JADX INFO: renamed from: N1, reason: merged with bridge method [inline-methods] */
    public final e E1() {
        if (this.f67374f) {
            return this;
        }
        return new e(this.f67370b, this.f436j, this.f434g, this.f435h, this.l.K1(), this.f67372d, this.f67373e, true);
    }

    @Override // Ad.d
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("[collection type; class ");
        I.b(this.f67370b, sb2, ", contains ");
        sb2.append(this.l);
        sb2.append("]");
        return sb2.toString();
    }
}
