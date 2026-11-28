package p311p0;

import C4.f;
import I.C1231c;
import I.C1257p;
import Nj.C1699g;
import Nj.G;
import Qj.InterfaceC1833h;
import Qj.m0;
import Sb.C2307w1;
import U0.c;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p308oi.p;
import p506z0.D1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.foundation.text.selection.SelectionMagnifierKt$rememberAnimatedMagnifierPosition$1$1", f = "SelectionMagnifier.kt", l = {83}, m = "invokeSuspend", v = 1)
public final class W extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f67562a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f67563b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ D1<c> f67564c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C1231c<c, C1257p> f67565d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ C1231c<c, C1257p> f67566a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ G f67567b;

        public a(C1231c<c, C1257p> c1231c, G g10) {
            this.f67566a = c1231c;
            this.f67567b = g10;
        }

        @Override // Qj.InterfaceC1833h
        public final Object emit(Object obj, Continuation continuation) {
            long j10 = ((c) obj).f21743a;
            C1231c<c, C1257p> c1231c = this.f67566a;
            if ((c1231c.d().f21743a & 9223372034707292159L) == 9205357640488583168L || (j10 & 9223372034707292159L) == 9205357640488583168L || Float.intBitsToFloat((int) (c1231c.d().f21743a & 4294967295L)) == Float.intBitsToFloat((int) (j10 & 4294967295L))) {
                Object objE = c1231c.e(new c(j10), continuation);
                return objE == p129fi.a.COROUTINE_SUSPENDED ? objE : Unit.f62964a;
            }
            C1699g.c(this.f67567b, null, null, new V(c1231c, j10, null), 3);
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public W(D1<c> d10, C1231c<c, C1257p> c1231c, Continuation<? super W> continuation) {
        super(2, continuation);
        this.f67564c = d10;
        this.f67565d = c1231c;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        W w = new W(this.f67564c, this.f67565d, continuation);
        w.f67563b = obj;
        return w;
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((W) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f67562a;
        if (i10 == 0) {
            r.b(obj);
            G g10 = (G) this.f67563b;
            m0 m0VarL = f.l(new C2307w1(this.f67564c, 12));
            a aVar2 = new a(this.f67565d, g10);
            this.f67562a = 1;
            if (m0VarL.collect(aVar2, this) == aVar) {
                return aVar;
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
