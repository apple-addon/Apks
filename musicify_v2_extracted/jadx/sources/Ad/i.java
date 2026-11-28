package Ad;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i extends k {
    private static final long serialVersionUID = 1;
    public final p303od.g l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final i f432x;

    public i(Class cls, m mVar, p303od.g gVar, p303od.g[] gVarArr, p303od.g gVar2, i iVar, Object obj, Object obj2, boolean z10) {
        super(cls, mVar, gVar, gVarArr, gVar2.f67371c, obj, obj2, z10);
        this.l = gVar2;
        this.f432x = iVar == null ? this : iVar;
    }

    @Override // Ad.k, p303od.g
    public final p303od.g A1(Class<?> cls, m mVar, p303od.g gVar, p303od.g[] gVarArr) {
        return new i(cls, this.f436j, gVar, gVarArr, this.l, this.f432x, this.f67372d, this.f67373e, this.f67374f);
    }

    @Override // Ad.k, p303od.g
    public final p303od.g B1(p303od.g gVar) {
        if (this.l == gVar) {
            return this;
        }
        return new i(this.f67370b, this.f436j, this.f434g, this.f435h, gVar, this.f432x, this.f67372d, this.f67373e, this.f67374f);
    }

    @Override // Ad.k, p303od.g
    public final p303od.g C1(p440vd.d dVar) {
        p303od.g gVar = this.l;
        if (dVar == gVar.f67373e) {
            return this;
        }
        return new i(this.f67370b, this.f436j, this.f434g, this.f435h, gVar.F1(dVar), this.f432x, this.f67372d, this.f67373e, this.f67374f);
    }

    @Override // Ad.k, p303od.g
    public final p303od.g F1(Object obj) {
        if (obj == this.f67373e) {
            return this;
        }
        return new i(this.f67370b, this.f436j, this.f434g, this.f435h, this.l, this.f432x, this.f67372d, obj, this.f67374f);
    }

    @Override // Ad.k, p303od.g
    public final p303od.g G1(Object obj) {
        if (obj == this.f67372d) {
            return this;
        }
        return new i(this.f67370b, this.f436j, this.f434g, this.f435h, this.l, this.f432x, obj, this.f67373e, this.f67374f);
    }

    @Override // Ad.k, Ad.l
    public final String I1() {
        return this.f67370b.getName() + '<' + this.l.f1() + '>';
    }

    @Override // Ad.k
    /* JADX INFO: renamed from: L1 */
    public final k F1(Object obj) {
        if (obj == this.f67373e) {
            return this;
        }
        return new i(this.f67370b, this.f436j, this.f434g, this.f435h, this.l, this.f432x, this.f67372d, obj, this.f67374f);
    }

    @Override // Ad.k
    /* JADX INFO: renamed from: M1 */
    public final k G1(Object obj) {
        if (obj == this.f67372d) {
            return this;
        }
        return new i(this.f67370b, this.f436j, this.f434g, this.f435h, this.l, this.f432x, obj, this.f67373e, this.f67374f);
    }

    @Override // Ad.k
    /* JADX INFO: renamed from: N1, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final i K1() {
        if (this.f67374f) {
            return this;
        }
        return new i(this.f67370b, this.f436j, this.f434g, this.f435h, this.l.K1(), this.f432x, this.f67372d, this.f67373e, true);
    }

    @Override // p303od.g, p082de.AbstractC4927f
    public final p303od.g U0() {
        return this.l;
    }

    @Override // p082de.AbstractC4927f
    public final boolean Y0() {
        return true;
    }

    @Override // Ad.k, p303od.g
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || obj.getClass() != i.class) {
            return false;
        }
        i iVar = (i) obj;
        if (iVar.f67370b != this.f67370b) {
            return false;
        }
        return this.l.equals(iVar.l);
    }

    @Override // p303od.g
    public final p303od.g l1() {
        return this.l;
    }

    @Override // Ad.k, p303od.g
    public final StringBuilder m1(StringBuilder sb2) {
        l.H1(this.f67370b, sb2);
        sb2.append('<');
        StringBuilder sbM1 = this.l.m1(sb2);
        sbM1.append(">;");
        return sbM1;
    }

    @Override // p303od.g
    /* JADX INFO: renamed from: q1 */
    public final p303od.g U0() {
        return this.l;
    }

    @Override // Ad.k
    public final String toString() {
        StringBuilder sb2 = new StringBuilder(40);
        sb2.append("[reference type, class ");
        sb2.append(I1());
        sb2.append('<');
        sb2.append(this.l);
        sb2.append(">]");
        return sb2.toString();
    }
}
