package S;

/* JADX INFO: renamed from: S.m0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2079m0 implements R0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final t1 f18811b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final O1.c f18812c;

    public C2079m0(t1 t1Var, O1.c cVar) {
        this.f18811b = t1Var;
        this.f18812c = cVar;
    }

    @Override // S.R0
    public final float a() {
        t1 t1Var = this.f18811b;
        O1.c cVar = this.f18812c;
        return cVar.q1(t1Var.a(cVar));
    }

    @Override // S.R0
    public final float b(O1.n nVar) {
        t1 t1Var = this.f18811b;
        O1.c cVar = this.f18812c;
        return cVar.q1(t1Var.b(cVar, nVar));
    }

    @Override // S.R0
    public final float c(O1.n nVar) {
        t1 t1Var = this.f18811b;
        O1.c cVar = this.f18812c;
        return cVar.q1(t1Var.c(cVar, nVar));
    }

    @Override // S.R0
    public final float d() {
        t1 t1Var = this.f18811b;
        O1.c cVar = this.f18812c;
        return cVar.q1(t1Var.d(cVar));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2079m0)) {
            return false;
        }
        C2079m0 c2079m0 = (C2079m0) obj;
        return kotlin.jvm.internal.l.c(this.f18811b, c2079m0.f18811b) && kotlin.jvm.internal.l.c(this.f18812c, c2079m0.f18812c);
    }

    public final int hashCode() {
        return this.f18812c.hashCode() + (this.f18811b.hashCode() * 31);
    }

    public final String toString() {
        return "InsetsPaddingValues(insets=" + this.f18811b + ", density=" + this.f18812c + ')';
    }
}
