package Ad;

import J3.I;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class d extends l {
    private static final long serialVersionUID = 1;
    public final p303od.g l;

    public d(Class<?> cls, m mVar, p303od.g gVar, p303od.g[] gVarArr, p303od.g gVar2, Object obj, Object obj2, boolean z10) {
        super(cls, mVar, gVar, gVarArr, gVar2.f67371c, obj, obj2, z10);
        this.l = gVar2;
    }

    @Override // p303od.g
    public p303od.g A1(Class<?> cls, m mVar, p303od.g gVar, p303od.g[] gVarArr) {
        return new d(cls, mVar, gVar, gVarArr, this.l, this.f67372d, this.f67373e, this.f67374f);
    }

    @Override // p303od.g
    public p303od.g B1(p303od.g gVar) {
        if (this.l == gVar) {
            return this;
        }
        return new d(this.f67370b, this.f436j, this.f434g, this.f435h, gVar, this.f67372d, this.f67373e, this.f67374f);
    }

    @Override // p303od.g
    public final p303od.g D1(p303od.g gVar) {
        p303od.g gVar2;
        p303od.g gVarD1;
        p303od.g gVarD2 = super.D1(gVar);
        p303od.g gVarL1 = gVar.l1();
        return (gVarL1 == null || (gVarD1 = (gVar2 = this.l).D1(gVarL1)) == gVar2) ? gVarD2 : gVarD2.B1(gVarD1);
    }

    @Override // Ad.l
    public final String I1() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f67370b.getName());
        p303od.g gVar = this.l;
        if (gVar != null) {
            sb2.append('<');
            sb2.append(gVar.f1());
            sb2.append('>');
        }
        return sb2.toString();
    }

    @Override // p303od.g
    /* JADX INFO: renamed from: J1, reason: merged with bridge method [inline-methods] */
    public d C1(p440vd.d dVar) {
        p303od.g gVarF1 = this.l.F1(dVar);
        return new d(this.f67370b, this.f436j, this.f434g, this.f435h, gVarF1, this.f67372d, this.f67373e, this.f67374f);
    }

    @Override // p303od.g
    /* JADX INFO: renamed from: K1, reason: merged with bridge method [inline-methods] */
    public d K1() {
        if (this.f67374f) {
            return this;
        }
        p303od.g gVarE1 = this.l.K1();
        return new d(this.f67370b, this.f436j, this.f434g, this.f435h, gVarE1, this.f67372d, this.f67373e, true);
    }

    @Override // p303od.g
    /* JADX INFO: renamed from: L1, reason: merged with bridge method [inline-methods] */
    public d F1(Object obj) {
        return new d(this.f67370b, this.f436j, this.f434g, this.f435h, this.l, this.f67372d, obj, this.f67374f);
    }

    @Override // p303od.g
    /* JADX INFO: renamed from: M1, reason: merged with bridge method [inline-methods] */
    public d G1(Object obj) {
        return new d(this.f67370b, this.f436j, this.f434g, this.f435h, this.l, obj, this.f67373e, this.f67374f);
    }

    @Override // p303od.g
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || obj.getClass() != getClass()) {
            return false;
        }
        d dVar = (d) obj;
        return this.f67370b == dVar.f67370b && this.l.equals(dVar.l);
    }

    @Override // p303od.g
    public final p303od.g l1() {
        return this.l;
    }

    @Override // p303od.g
    public final StringBuilder m1(StringBuilder sb2) {
        l.H1(this.f67370b, sb2);
        sb2.append('<');
        this.l.m1(sb2);
        sb2.append(">;");
        return sb2;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("[collection-like type; class ");
        I.b(this.f67370b, sb2, ", contains ");
        sb2.append(this.l);
        sb2.append("]");
        return sb2.toString();
    }

    @Override // p303od.g
    public final boolean u1() {
        return super.u1() || this.l.u1();
    }

    @Override // p303od.g
    public final boolean w1() {
        return true;
    }

    @Override // p303od.g
    public final boolean x1() {
        return true;
    }
}
