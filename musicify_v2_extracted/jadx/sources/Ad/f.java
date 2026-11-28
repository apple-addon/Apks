package Ad;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class f extends l {
    private static final long serialVersionUID = 1;
    public final p303od.g l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final p303od.g f430x;

    public f(Class<?> cls, m mVar, p303od.g gVar, p303od.g[] gVarArr, p303od.g gVar2, p303od.g gVar3, Object obj, Object obj2, boolean z10) {
        super(cls, mVar, gVar, gVarArr, gVar2.f67371c ^ gVar3.f67371c, obj, obj2, z10);
        this.l = gVar2;
        this.f430x = gVar3;
    }

    @Override // p303od.g
    public p303od.g A1(Class<?> cls, m mVar, p303od.g gVar, p303od.g[] gVarArr) {
        return new f(cls, mVar, gVar, gVarArr, this.l, this.f430x, this.f67372d, this.f67373e, this.f67374f);
    }

    @Override // p303od.g
    public p303od.g B1(p303od.g gVar) {
        if (this.f430x == gVar) {
            return this;
        }
        return new f(this.f67370b, this.f436j, this.f434g, this.f435h, this.l, gVar, this.f67372d, this.f67373e, this.f67374f);
    }

    @Override // p303od.g
    public final p303od.g D1(p303od.g gVar) {
        p303od.g gVar2;
        p303od.g gVarD1;
        p303od.g gVar3;
        p303od.g gVarD2;
        p303od.g gVarD3 = super.D1(gVar);
        p303od.g gVarO1 = gVar.o1();
        if ((gVarD3 instanceof f) && gVarO1 != null && (gVarD2 = (gVar3 = this.l).D1(gVarO1)) != gVar3) {
            gVarD3 = ((f) gVarD3).K1(gVarD2);
        }
        p303od.g gVarL1 = gVar.l1();
        return (gVarL1 == null || (gVarD1 = (gVar2 = this.f430x).D1(gVarL1)) == gVar2) ? gVarD3 : gVarD3.B1(gVarD1);
    }

    @Override // Ad.l
    public final String I1() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f67370b.getName());
        p303od.g gVar = this.l;
        if (gVar != null) {
            sb2.append('<');
            sb2.append(gVar.f1());
            sb2.append(',');
            sb2.append(this.f430x.f1());
            sb2.append('>');
        }
        return sb2.toString();
    }

    @Override // p303od.g
    /* JADX INFO: renamed from: J1, reason: merged with bridge method [inline-methods] */
    public f C1(p440vd.d dVar) {
        p303od.g gVarF1 = this.f430x.F1(dVar);
        return new f(this.f67370b, this.f436j, this.f434g, this.f435h, this.l, gVarF1, this.f67372d, this.f67373e, this.f67374f);
    }

    public f K1(p303od.g gVar) {
        if (gVar == this.l) {
            return this;
        }
        return new f(this.f67370b, this.f436j, this.f434g, this.f435h, gVar, this.f430x, this.f67372d, this.f67373e, this.f67374f);
    }

    @Override // p303od.g
    /* JADX INFO: renamed from: L1, reason: merged with bridge method [inline-methods] */
    public f K1() {
        if (this.f67374f) {
            return this;
        }
        p303od.g gVarE1 = this.f430x.K1();
        return new f(this.f67370b, this.f436j, this.f434g, this.f435h, this.l, gVarE1, this.f67372d, this.f67373e, true);
    }

    @Override // p303od.g
    /* JADX INFO: renamed from: M1, reason: merged with bridge method [inline-methods] */
    public f F1(Object obj) {
        return new f(this.f67370b, this.f436j, this.f434g, this.f435h, this.l, this.f430x, this.f67372d, obj, this.f67374f);
    }

    @Override // p303od.g
    /* JADX INFO: renamed from: N1, reason: merged with bridge method [inline-methods] */
    public f G1(Object obj) {
        return new f(this.f67370b, this.f436j, this.f434g, this.f435h, this.l, this.f430x, obj, this.f67373e, this.f67374f);
    }

    @Override // p303od.g
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || obj.getClass() != getClass()) {
            return false;
        }
        f fVar = (f) obj;
        return this.f67370b == fVar.f67370b && this.l.equals(fVar.l) && this.f430x.equals(fVar.f430x);
    }

    @Override // p303od.g
    public final p303od.g l1() {
        return this.f430x;
    }

    @Override // p303od.g
    public final StringBuilder m1(StringBuilder sb2) {
        l.H1(this.f67370b, sb2);
        sb2.append('<');
        this.l.m1(sb2);
        this.f430x.m1(sb2);
        sb2.append(">;");
        return sb2;
    }

    @Override // p303od.g
    public final p303od.g o1() {
        return this.l;
    }

    public String toString() {
        return String.format("[map-like type; class %s, %s -> %s]", this.f67370b.getName(), this.l, this.f430x);
    }

    @Override // p303od.g
    public final boolean u1() {
        return super.u1() || this.f430x.u1() || this.l.u1();
    }

    @Override // p303od.g
    public final boolean x1() {
        return true;
    }

    @Override // p303od.g
    public final boolean z1() {
        return true;
    }
}
