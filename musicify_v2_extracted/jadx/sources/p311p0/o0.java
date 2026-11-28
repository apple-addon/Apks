package p311p0;

import E1.B;
import Nj.C1727u0;
import Nj.G;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;
import p507z1.W;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.foundation.text.selection.TextFieldSelectionManager$maybeSuggestSelection$1", f = "TextFieldSelectionManager.kt", l = {567}, m = "invokeSuspend", v = 1)
public final class o0 extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f67645a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC5635s f67646b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f67647c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f67648d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ W f67649e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p0 f67650f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ B f67651g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(InterfaceC5635s interfaceC5635s, String str, long j10, W w, p0 p0Var, B b10, Continuation<? super o0> continuation) {
        super(2, continuation);
        this.f67646b = interfaceC5635s;
        this.f67647c = str;
        this.f67648d = j10;
        this.f67649e = w;
        this.f67650f = p0Var;
        this.f67651g = b10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new o0(this.f67646b, this.f67647c, this.f67648d, this.f67649e, this.f67650f, this.f67651g, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((o0) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.COROUTINE_SUSPENDED;
        int i10 = this.f67645a;
        String str = this.f67647c;
        if (i10 == 0) {
            r.b(obj);
            this.f67645a = 1;
            obj = this.f67646b.b(str, this.f67648d, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
        }
        W w = (W) obj;
        if (w == null) {
            return Unit.f62964a;
        }
        long j10 = w.f86329a;
        B b10 = this.f67651g;
        long jD = C1727u0.d(b10.a((int) (j10 >> 32)), b10.a((int) (j10 & 4294967295L)));
        if (!W.b(jD, this.f67649e)) {
            p0 p0Var = this.f67650f;
            if (l.c(p0Var.n().f3071a.f86347b, str) && b10 == p0Var.f67659b) {
                p0Var.f67660c.invoke(p0.e(p0Var.n().f3071a, jD));
                p0Var.f67679x = new W(jD);
            }
        }
        return Unit.f62964a;
    }
}
