package p291o1;

import E1.M;
import java.util.Map;
import p252m1.AbstractC5433a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class G extends AbstractC5551a {
    @Override // p291o1.AbstractC5551a
    public final long b(AbstractC5558d0 abstractC5558d0, long j10) {
        p0 p0Var = abstractC5558d0.f66733q0;
        if (p0Var != null) {
            j10 = p0Var.c(j10, false);
        }
        return M.o(j10, abstractC5558d0.f66721e0);
    }

    @Override // p291o1.AbstractC5551a
    public final Map<AbstractC5433a, Integer> c(AbstractC5558d0 abstractC5558d0) {
        return abstractC5558d0.w0().j();
    }

    @Override // p291o1.AbstractC5551a
    public final int d(AbstractC5558d0 abstractC5558d0, AbstractC5433a abstractC5433a) {
        return abstractC5558d0.h(abstractC5433a);
    }
}
