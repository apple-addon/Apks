package p786o1;

import java.util.Map;
import kotlin.jvm.internal.C19981l;
import p419U0.C6543c;
import p757m1.AbstractC20507a;

/* JADX INFO: renamed from: o1.K */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20968K extends AbstractC20988a {
    @Override // p786o1.AbstractC20988a
    /* JADX INFO: renamed from: b */
    public final long mo27614b(AbstractC20995d0 abstractC20995d0, long j10) {
        AbstractC20974N abstractC20974NMo27547l1 = abstractC20995d0.mo27547l1();
        C19981l.m26522d(abstractC20974NMo27547l1);
        long j11 = abstractC20974NMo27547l1.f68244Q;
        return C6543c.m8816f((((long) Float.floatToRawIntBits((int) (j11 & 4294967295L))) & 4294967295L) | (Float.floatToRawIntBits((int) (j11 >> 32)) << 32), j10);
    }

    @Override // p786o1.AbstractC20988a
    /* JADX INFO: renamed from: c */
    public final Map<AbstractC20507a, Integer> mo27615c(AbstractC20995d0 abstractC20995d0) {
        AbstractC20974N abstractC20974NMo27547l1 = abstractC20995d0.mo27547l1();
        C19981l.m26522d(abstractC20974NMo27547l1);
        return abstractC20974NMo27547l1.mo27646w0().mo8765j();
    }

    @Override // p786o1.AbstractC20988a
    /* JADX INFO: renamed from: d */
    public final int mo27616d(AbstractC20995d0 abstractC20995d0, AbstractC20507a abstractC20507a) {
        AbstractC20974N abstractC20974NMo27547l1 = abstractC20995d0.mo27547l1();
        C19981l.m26522d(abstractC20974NMo27547l1);
        return abstractC20974NMo27547l1.mo27065h(abstractC20507a);
    }
}
