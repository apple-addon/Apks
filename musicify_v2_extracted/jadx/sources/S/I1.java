package S;

import com.google.android.exoplayer2.util.Log;
import kotlin.Unit;
import p252m1.InterfaceC5436b0;
import p252m1.InterfaceC5440d0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class I1 extends O0.i.c implements p291o1.B {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public G f18595L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public boolean f18596M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public p308oi.p<? super O1.l, ? super O1.n, O1.j> f18597Q;

    public I1() {
        throw null;
    }

    @Override // p291o1.B
    public final InterfaceC5436b0 o(final InterfaceC5440d0 interfaceC5440d0, p252m1.Z z10, long j10) {
        G g10 = this.f18595L;
        G g11 = G.Vertical;
        int iJ = g10 != g11 ? 0 : O1.a.j(j10);
        G g12 = this.f18595L;
        G g13 = G.Horizontal;
        int i10 = g12 == g13 ? O1.a.i(j10) : 0;
        G g14 = this.f18595L;
        int iG = Log.LOG_LEVEL_OFF;
        int iH = (g14 == g11 || !this.f18596M) ? O1.a.h(j10) : Integer.MAX_VALUE;
        if (this.f18595L == g13 || !this.f18596M) {
            iG = O1.a.g(j10);
        }
        final p252m1.y0 y0VarZ = z10.z(O1.b.a(iJ, iH, i10, iG));
        final int iH2 = p425ui.j.h(y0VarZ.f65019a, O1.a.j(j10), O1.a.h(j10));
        final int iH3 = p425ui.j.h(y0VarZ.f65020b, O1.a.i(j10), O1.a.g(j10));
        return interfaceC5440d0.G0(iH2, iH3, p042bi.y.f36259a, new p308oi.l() { // from class: S.H1
            @Override // p308oi.l
            public final Object invoke(Object obj) {
                p308oi.p<? super O1.l, ? super O1.n, O1.j> pVar = this.f18586a.f18597Q;
                p252m1.y0 y0Var = y0VarZ;
                m1.y0.a.j((m1.y0.a) obj, y0Var, pVar.invoke(new O1.l((((long) (iH2 - y0Var.f65019a)) << 32) | (((long) (iH3 - y0Var.f65020b)) & 4294967295L)), interfaceC5440d0.getLayoutDirection()).f14400a);
                return Unit.f62964a;
            }
        });
    }
}
