package p961xk;

import java.io.IOException;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19964F;
import p803oi.InterfaceC21237p;
import p939wk.C24728C;

/* JADX INFO: renamed from: xk.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25217k extends AbstractC19983n implements InterfaceC21237p<Integer, Long, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C24728C f86032a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C19964F<Long> f86033b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C19964F<Long> f86034c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C19964F<Long> f86035d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C25217k(C24728C c24728c, C19964F c19964f, C19964F c19964f2, C19964F c19964f3) {
        super(2);
        this.f86032a = c24728c;
        this.f86033b = c19964f;
        this.f86034c = c19964f2;
        this.f86035d = c19964f3;
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [T, java.lang.Long] */
    /* JADX WARN: Type inference failed for: r0v7, types: [T, java.lang.Long] */
    /* JADX WARN: Type inference failed for: r12v9, types: [T, java.lang.Long] */
    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(Integer num, Long l) throws IOException {
        int iIntValue = num.intValue();
        long jLongValue = l.longValue();
        if (iIntValue == 21589) {
            if (jLongValue < 1) {
                throw new IOException("bad zip: extended timestamp extra too short");
            }
            C24728C c24728c = this.f86032a;
            byte bM30733c = c24728c.m30733c();
            boolean z10 = (bM30733c & 1) == 1;
            boolean z11 = (bM30733c & 2) == 2;
            boolean z12 = (bM30733c & 4) == 4;
            long j10 = z10 ? 5L : 1L;
            if (z11) {
                j10 += 4;
            }
            if (z12) {
                j10 += 4;
            }
            if (jLongValue < j10) {
                throw new IOException("bad zip: extended timestamp extra too short");
            }
            if (z10) {
                this.f86033b.f64587a = Long.valueOf(((long) c24728c.m30738j()) * 1000);
            }
            if (z11) {
                this.f86034c.f64587a = Long.valueOf(((long) c24728c.m30738j()) * 1000);
            }
            if (z12) {
                this.f86035d.f64587a = Long.valueOf(((long) c24728c.m30738j()) * 1000);
            }
        }
        return Unit.f64582a;
    }
}
