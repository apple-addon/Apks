package I3;

import R3.AbstractC1865o;
import p509z3.C7038a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class u0 extends AbstractC1865o {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final z3.M.d f7165f;

    public u0(p509z3.M m10) {
        super(m10);
        this.f7165f = new z3.M.d();
    }

    @Override // R3.AbstractC1865o, p509z3.M
    public final z3.M.b f(int i10, z3.M.b bVar, boolean z10) {
        p509z3.M m10 = this.f16786e;
        z3.M.b bVarF = m10.f(i10, bVar, z10);
        if (m10.m(bVarF.f86506c, this.f7165f, 0L).a()) {
            bVarF.i(bVar.f86504a, bVar.f86505b, bVar.f86506c, bVar.f86507d, bVar.f86508e, C7038a.f86695f, true);
            return bVarF;
        }
        bVarF.f86509f = true;
        return bVarF;
    }
}
