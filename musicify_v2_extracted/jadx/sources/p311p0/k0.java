package p311p0;

import E1.D;
import E1.M;
import Nj.C1727u0;
import Nj.G;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p024b0.G0;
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
@e(c = "androidx.compose.foundation.text.selection.TextFieldSelectionManager$copy$1", f = "TextFieldSelectionManager.kt", l = {886}, m = "invokeSuspend", v = 1)
public final class k0 extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f67634a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p0 f67635b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f67636c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(p0 p0Var, boolean z10, Continuation<? super k0> continuation) {
        super(2, continuation);
        this.f67635b = p0Var;
        this.f67636c = z10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new k0(this.f67635b, this.f67636c, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((k0) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        C7015c c7015cH;
        a aVar = a.COROUTINE_SUSPENDED;
        int i10 = this.f67634a;
        if (i10 == 0) {
            r.b(obj);
            p0 p0Var = this.f67635b;
            if (W.d(p0Var.n().f3072b) || (p0Var.f67663f instanceof D)) {
                c7015cH = null;
            } else {
                c7015cH = M.h(p0Var.n());
                if (this.f67636c) {
                    int iF = W.f(p0Var.n().f3072b);
                    p0Var.f67660c.invoke(p0.e(p0Var.n().f3071a, C1727u0.d(iF, iF)));
                    p0Var.q(G0.None);
                }
            }
            if (c7015cH == null) {
                return Unit.f62964a;
            }
            InterfaceC5669l0 interfaceC5669l0 = p0Var.f67665h;
            if (interfaceC5669l0 != null) {
                C5665j0 c5665j0A = R.a.a(c7015cH);
                this.f67634a = 1;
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
