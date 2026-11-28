package p004a1;

import O1.n;
import V0.C2559z;
import V0.f0;
import X0.e;
import Z0.c;
import p425ui.j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g extends c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final f0 f28655f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final j f28656g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final i f28657h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f28658j = 1.0f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public C2559z f28659k;

    public g(f0 f0Var, j jVar, i iVar) {
        this.f28655f = f0Var;
        this.f28656g = jVar;
        this.f28657h = iVar;
        n nVar = n.Ltr;
    }

    @Override // Z0.c
    public final boolean a(float f10) {
        this.f28658j = f10;
        return true;
    }

    @Override // Z0.c
    public final boolean b(C2559z c2559z) {
        this.f28659k = c2559z;
        return true;
    }

    @Override // Z0.c
    public final long h() {
        return 9205357640488583168L;
    }

    @Override // Z0.c
    public final void i(e eVar) {
        h hVarB = this.f28657h.b(this.f28655f, eVar.c(), eVar.getLayoutDirection(), eVar, this.f28656g);
        C2559z c2559z = this.f28659k;
        long jC = eVar.c();
        j jVar = this.f28656g;
        hVarB.b(eVar, c2559z, jC, jVar.f28670e, j.g(this.f28658j * jVar.f28671f, 0.0f, 1.0f), jVar.f28669d);
    }

    @Override // Z0.c
    public final void c(n nVar) {
    }
}
