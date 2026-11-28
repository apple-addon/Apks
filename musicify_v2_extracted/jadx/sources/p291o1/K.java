package p291o1;

import U0.c;
import java.util.Map;
import kotlin.jvm.internal.l;
import p252m1.AbstractC5433a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class K extends AbstractC5551a {
    @Override // p291o1.AbstractC5551a
    public final long b(AbstractC5558d0 abstractC5558d0, long j10) {
        N nL1 = abstractC5558d0.l1();
        l.d(nL1);
        long j11 = nL1.f66572Q;
        return c.f((((long) Float.floatToRawIntBits((int) (j11 & 4294967295L))) & 4294967295L) | (Float.floatToRawIntBits((int) (j11 >> 32)) << 32), j10);
    }

    @Override // p291o1.AbstractC5551a
    public final Map<AbstractC5433a, Integer> c(AbstractC5558d0 abstractC5558d0) {
        N nL1 = abstractC5558d0.l1();
        l.d(nL1);
        return nL1.w0().j();
    }

    @Override // p291o1.AbstractC5551a
    public final int d(AbstractC5558d0 abstractC5558d0, AbstractC5433a abstractC5433a) {
        N nL1 = abstractC5558d0.l1();
        l.d(nL1);
        return nL1.h(abstractC5433a);
    }
}
