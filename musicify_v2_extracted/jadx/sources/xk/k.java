package xk;

import java.io.IOException;
import kotlin.Unit;
import kotlin.jvm.internal.F;
import kotlin.jvm.internal.n;
import p308oi.p;
import wk.C;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class k extends n implements p<Integer, Long, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C f84170a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ F<Long> f84171b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ F<Long> f84172c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ F<Long> f84173d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(C c10, F f10, F f11, F f12) {
        super(2);
        this.f84170a = c10;
        this.f84171b = f10;
        this.f84172c = f11;
        this.f84173d = f12;
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [T, java.lang.Long] */
    /* JADX WARN: Type inference failed for: r0v7, types: [T, java.lang.Long] */
    /* JADX WARN: Type inference failed for: r12v9, types: [T, java.lang.Long] */
    @Override // p308oi.p
    public final Unit invoke(Integer num, Long l) throws IOException {
        int iIntValue = num.intValue();
        long jLongValue = l.longValue();
        if (iIntValue == 21589) {
            if (jLongValue < 1) {
                throw new IOException("bad zip: extended timestamp extra too short");
            }
            C c10 = this.f84170a;
            byte bC = c10.c();
            boolean z10 = (bC & 1) == 1;
            boolean z11 = (bC & 2) == 2;
            boolean z12 = (bC & 4) == 4;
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
                this.f84171b.f62969a = Long.valueOf(((long) c10.j()) * 1000);
            }
            if (z11) {
                this.f84172c.f62969a = Long.valueOf(((long) c10.j()) * 1000);
            }
            if (z12) {
                this.f84173d.f62969a = Long.valueOf(((long) c10.j()) * 1000);
            }
        }
        return Unit.f62964a;
    }
}
