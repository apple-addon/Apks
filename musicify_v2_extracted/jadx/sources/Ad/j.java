package Ad;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j extends l {
    private static final long serialVersionUID = 1;
    public p303od.g l;

    public j() {
        throw null;
    }

    @Override // p303od.g
    public final p303od.g A1(Class<?> cls, m mVar, p303od.g gVar, p303od.g[] gVarArr) {
        return null;
    }

    @Override // p303od.g
    public final boolean equals(Object obj) {
        return obj == this;
    }

    @Override // Ad.l, p303od.g
    public final m k1() {
        p303od.g gVar = this.l;
        return gVar != null ? gVar.k1() : this.f436j;
    }

    @Override // p303od.g
    public final StringBuilder m1(StringBuilder sb2) {
        p303od.g gVar = this.l;
        if (gVar != null) {
            return gVar.m1(sb2);
        }
        sb2.append("?");
        return sb2;
    }

    @Override // Ad.l, p303od.g
    public final p303od.g r1() {
        p303od.g gVar = this.l;
        return gVar != null ? gVar.r1() : this.f434g;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(40);
        sb2.append("[recursive type; ");
        p303od.g gVar = this.l;
        if (gVar == null) {
            sb2.append("UNRESOLVED");
        } else {
            sb2.append(gVar.f67370b.getName());
        }
        return sb2.toString();
    }

    @Override // p303od.g
    public final boolean x1() {
        return false;
    }

    @Override // p303od.g
    /* JADX INFO: renamed from: E1 */
    public final p303od.g K1() {
        return this;
    }

    @Override // p303od.g
    public final p303od.g B1(p303od.g gVar) {
        return this;
    }

    @Override // p303od.g
    public final p303od.g C1(p440vd.d dVar) {
        return this;
    }

    @Override // p303od.g
    public final p303od.g F1(Object obj) {
        return this;
    }

    @Override // p303od.g
    public final p303od.g G1(Object obj) {
        return this;
    }
}
