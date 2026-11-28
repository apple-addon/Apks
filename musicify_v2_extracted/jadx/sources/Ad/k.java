package Ad;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class k extends l {
    private static final long serialVersionUID = 1;

    public k() {
        throw null;
    }

    public k(Class<?> cls, m mVar, p303od.g gVar, p303od.g[] gVarArr) {
        super(cls, mVar, gVar, gVarArr, 0, null, null, false);
    }

    public static k J1(Class<?> cls) {
        return new k(cls, null, null, null, 0, null, null, false);
    }

    @Override // p303od.g
    public p303od.g A1(Class<?> cls, m mVar, p303od.g gVar, p303od.g[] gVarArr) {
        return null;
    }

    @Override // p303od.g
    public p303od.g B1(p303od.g gVar) {
        throw new IllegalArgumentException("Simple types have no content types; cannot call withContentType()");
    }

    @Override // p303od.g
    public p303od.g C1(p440vd.d dVar) {
        throw new IllegalArgumentException("Simple types have no content types; cannot call withContenTypeHandler()");
    }

    @Override // Ad.l
    public String I1() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f67370b.getName());
        int length = this.f436j.f441b.length;
        if (length > 0) {
            sb2.append('<');
            for (int i10 = 0; i10 < length; i10++) {
                p303od.g gVarH1 = h1(i10);
                if (i10 > 0) {
                    sb2.append(',');
                }
                sb2.append(gVarH1.f1());
            }
            sb2.append('>');
        }
        return sb2.toString();
    }

    @Override // p303od.g
    public k K1() {
        return this.f67374f ? this : new k(this.f67370b, this.f436j, this.f434g, this.f435h, 0, this.f67372d, this.f67373e, true);
    }

    @Override // p303od.g
    /* JADX INFO: renamed from: L1, reason: merged with bridge method [inline-methods] */
    public k F1(Object obj) {
        return this.f67373e == obj ? this : new k(this.f67370b, this.f436j, this.f434g, this.f435h, 0, this.f67372d, obj, this.f67374f);
    }

    @Override // p303od.g
    /* JADX INFO: renamed from: M1, reason: merged with bridge method [inline-methods] */
    public k G1(Object obj) {
        return obj == this.f67372d ? this : new k(this.f67370b, this.f436j, this.f434g, this.f435h, 0, obj, this.f67373e, this.f67374f);
    }

    @Override // p303od.g
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || obj.getClass() != getClass()) {
            return false;
        }
        k kVar = (k) obj;
        if (kVar.f67370b != this.f67370b) {
            return false;
        }
        return this.f436j.equals(kVar.f436j);
    }

    @Override // p303od.g
    public StringBuilder m1(StringBuilder sb2) {
        l.H1(this.f67370b, sb2);
        int length = this.f436j.f441b.length;
        if (length > 0) {
            sb2.append('<');
            for (int i10 = 0; i10 < length; i10++) {
                sb2 = h1(i10).m1(sb2);
            }
            sb2.append('>');
        }
        sb2.append(';');
        return sb2;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(40);
        sb2.append("[simple type, class ");
        sb2.append(I1());
        sb2.append(']');
        return sb2.toString();
    }

    @Override // p303od.g
    public final boolean x1() {
        return false;
    }

    public k(Class<?> cls) {
        this(cls, m.f439g, null, null);
    }
}
