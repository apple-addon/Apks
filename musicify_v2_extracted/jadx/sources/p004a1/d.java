package p004a1;

import O1.n;
import V0.C2559z;
import V0.f0;
import X0.e;
import Z0.c;
import p425ui.j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d extends c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final f0 f28644f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final j f28645g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final f f28646h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f28647j = 1.0f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public C2559z f28648k;

    public d(f0 f0Var, j jVar, f fVar) {
        this.f28644f = f0Var;
        this.f28645g = jVar;
        this.f28646h = fVar;
        n nVar = n.Ltr;
    }

    @Override // Z0.c
    public final boolean a(float f10) {
        this.f28647j = f10;
        return true;
    }

    @Override // Z0.c
    public final boolean b(C2559z c2559z) {
        this.f28648k = c2559z;
        return true;
    }

    @Override // Z0.c
    public final long h() {
        return 9205357640488583168L;
    }

    @Override // Z0.c
    public final void i(e eVar) {
        e eVarD = this.f28646h.d(this.f28644f, eVar.c(), eVar.getLayoutDirection(), eVar, this.f28645g);
        j jVar = eVarD.f28649i;
        j jVar2 = this.f28645g;
        float fA1 = eVar.A1(Float.intBitsToFloat((int) (jVar2.f28668c >> 32)));
        float fA2 = eVar.A1(Float.intBitsToFloat((int) (jVar2.f28668c & 4294967295L)));
        eVar.E1().f25374a.a(fA1, fA2);
        try {
            eVarD.b(eVar, this.f28648k, eVar.c(), jVar.f28670e, j.g(this.f28647j * jVar.f28671f, 0.0f, 1.0f), jVar.f28669d);
        } finally {
            eVar.E1().f25374a.a(-fA1, -fA2);
        }
    }
}
