package V0;

import java.io.IOException;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g0 extends kotlin.jvm.internal.n implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23255a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f23256b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g0(Object obj, int i10) {
        super(1);
        this.f23255a = i10;
        this.f23256b = obj;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        Object obj2 = this.f23256b;
        switch (this.f23255a) {
            case 0:
                M m10 = (M) obj;
                h0 h0Var = (h0) obj2;
                m10.r0(h0Var.f23257L);
                m10.f1(h0Var.f23258M);
                m10.r(h0Var.f23259Q);
                m10.L1(0.0f);
                m10.F(0.0f);
                m10.Q0(h0Var.f23260T);
                m10.L0(0.0f);
                m10.N0(0.0f);
                m10.a1(h0Var.f23261U);
                m10.K0(h0Var.f23262V);
                m10.y0(h0Var.f23263W);
                m10.B1(h0Var.f23264X);
                m10.v0(h0Var.f23265Y);
                m10.L(null);
                m10.o0(h0Var.f23266Z);
                m10.z0(h0Var.f23267a0);
                m10.P(h0Var.f23268b0);
                m10.e(h0Var.f23269c0);
                m10.q0();
                break;
            case 1:
                U1.H.a((p447w1.L) obj, (U1.F) obj2);
                break;
            default:
                IOException it = (IOException) obj;
                kotlin.jvm.internal.l.g(it, "it");
                byte[] bArr = kk.b.f62957a;
                ((lk.d) obj2).f64577k = true;
                break;
        }
        return Unit.f62964a;
    }
}
