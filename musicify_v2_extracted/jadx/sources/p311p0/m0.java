package p311p0;

import E1.D;
import E1.M;
import Nj.C1727u0;
import Nj.G;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p024b0.G0;
import p024b0.Z1;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;
import p312p1.C5665j0;
import p312p1.InterfaceC5669l0;
import p507z1.C7015c;
import p507z1.W;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.foundation.text.selection.TextFieldSelectionManager$cut$1", f = "TextFieldSelectionManager.kt", l = {966}, m = "invokeSuspend", v = 1)
public final class m0 extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f67641a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p0 f67642b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(p0 p0Var, Continuation<? super m0> continuation) {
        super(2, continuation);
        this.f67642b = p0Var;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new m0(this.f67642b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((m0) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        C7015c c7015cH;
        a aVar = a.COROUTINE_SUSPENDED;
        int i10 = this.f67641a;
        if (i10 == 0) {
            r.b(obj);
            p0 p0Var = this.f67642b;
            if (W.d(p0Var.n().f3072b) || !p0Var.j() || (p0Var.f67663f instanceof D)) {
                c7015cH = null;
            } else {
                c7015cH = M.h(p0Var.n());
                C7015c c7015cJ = M.j(p0Var.n(), p0Var.n().f3071a.f86347b.length());
                C7015c c7015cI = M.i(p0Var.n(), p0Var.n().f3071a.f86347b.length());
                C7015c.b bVar = new C7015c.b(c7015cJ);
                bVar.d(c7015cI);
                C7015c c7015cI2 = bVar.i();
                int iG = W.g(p0Var.n().f3072b);
                p0Var.f67660c.invoke(p0.e(c7015cI2, C1727u0.d(iG, iG)));
                p0Var.q(G0.None);
                Z1 z10 = p0Var.f67658a;
                if (z10 != null) {
                    z10.f34456f = true;
                }
            }
            if (c7015cH == null) {
                return Unit.f62964a;
            }
            InterfaceC5669l0 interfaceC5669l0 = p0Var.f67665h;
            if (interfaceC5669l0 != null) {
                C5665j0 c5665j0A = R.a.a(c7015cH);
                this.f67641a = 1;
                if (interfaceC5669l0.a(c5665j0A) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
        }
        return Unit.f62964a;
    }
}
