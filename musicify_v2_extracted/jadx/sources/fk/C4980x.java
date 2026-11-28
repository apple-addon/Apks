package fk;

/* JADX INFO: renamed from: fk.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4980x extends C4958b0 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final dk.i.b f58371m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final p020ai.t f58372n;

    public C4980x(final String str, final int i10) {
        super(str, null, i10);
        this.f58371m = dk.i.b.f56975a;
        this.f58372n = p020ai.l.b(new p308oi.a() { // from class: fk.w
            @Override // p308oi.a
            public final Object invoke() {
                int i11 = i10;
                p088dk.e[] eVarArr = new p088dk.e[i11];
                for (int i12 = 0; i12 < i11; i12++) {
                    eVarArr[i12] = p088dk.h.c(str + '.' + this.f58301e[i12], dk.j.d.f56979a, new p088dk.e[0], new Vb.N(4));
                }
                return eVarArr;
            }
        });
    }

    @Override // fk.C4958b0
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof p088dk.e)) {
            return false;
        }
        p088dk.e eVar = (p088dk.e) obj;
        if (eVar.getKind() != dk.i.b.f56975a) {
            return false;
        }
        return this.f58297a.equals(eVar.h()) && kotlin.jvm.internal.l.c(C4956a0.a(this), C4956a0.a(eVar));
    }

    @Override // fk.C4958b0, p088dk.e
    public final p088dk.e g(int i10) {
        return ((p088dk.e[]) this.f58372n.getValue())[i10];
    }

    @Override // fk.C4958b0, p088dk.e
    public final p088dk.i getKind() {
        return this.f58371m;
    }

    @Override // fk.C4958b0
    public final int hashCode() {
        int iHashCode = this.f58297a.hashCode();
        p088dk.g gVar = new p088dk.g(this);
        int iHashCode2 = 1;
        while (gVar.hasNext()) {
            int i10 = iHashCode2 * 31;
            String str = (String) gVar.next();
            iHashCode2 = i10 + (str != null ? str.hashCode() : 0);
        }
        return (iHashCode * 31) + iHashCode2;
    }

    @Override // fk.C4958b0
    public final String toString() {
        return p042bi.v.j0(new p042bi.B(this, 1), ", ", this.f58297a.concat("("), ")", null, 56);
    }
}
