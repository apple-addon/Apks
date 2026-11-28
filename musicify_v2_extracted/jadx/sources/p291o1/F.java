package p291o1;

import B0.c;
import O0.i;
import kotlin.Unit;
import kotlin.jvm.internal.n;
import p308oi.a;
import p447w1.C6562q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class F extends n implements a<Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ E f66514a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.F<C6562q> f66515b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F(E e10, kotlin.jvm.internal.F<C6562q> f10) {
        super(0);
        this.f66514a = e10;
        this.f66515b = f10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [O0.i$c] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [O0.i$c] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [B0.c] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6, types: [B0.c] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v7, types: [T, w1.q] */
    @Override // p308oi.a
    public final Unit invoke() {
        C5554b0 c5554b0 = this.f66514a.f66494i0;
        if ((c5554b0.f66680f.f14370d & 8) != 0) {
            for (i.c cVar = c5554b0.f66679e; cVar != null; cVar = cVar.f14371e) {
                if ((cVar.f14369c & 8) != 0) {
                    ?? B10 = cVar;
                    ?? cVar2 = 0;
                    while (B10 != 0) {
                        if (B10 instanceof G0) {
                            G0 g10 = (G0) B10;
                            boolean zT = g10.T();
                            kotlin.jvm.internal.F<C6562q> f10 = this.f66515b;
                            if (zT) {
                                ?? c6562q = new C6562q();
                                f10.f62969a = c6562q;
                                c6562q.f80181d = true;
                            }
                            if (g10.X1()) {
                                f10.f62969a.f80180c = true;
                            }
                            g10.I0(f10.f62969a);
                        } else if ((B10.f14369c & 8) != 0 && (B10 instanceof AbstractC5575m)) {
                            i.c cVar3 = ((AbstractC5575m) B10).f66782M;
                            int i10 = 0;
                            B10 = B10;
                            cVar2 = cVar2;
                            while (cVar3 != null) {
                                if ((cVar3.f14369c & 8) != 0) {
                                    i10++;
                                    cVar2 = cVar2;
                                    if (i10 == 1) {
                                        B10 = cVar3;
                                    } else {
                                        if (cVar2 == 0) {
                                            cVar2 = new c(0, new i.c[16]);
                                        }
                                        if (B10 != 0) {
                                            cVar2.e(B10);
                                            B10 = 0;
                                        }
                                        cVar2.e(cVar3);
                                    }
                                }
                                cVar3 = cVar3.f14372f;
                                B10 = B10;
                                cVar2 = cVar2;
                            }
                            if (i10 == 1) {
                            }
                        }
                        B10 = C5571k.b(cVar2);
                    }
                }
            }
        }
        return Unit.f62964a;
    }
}
