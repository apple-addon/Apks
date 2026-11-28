package p251m0;

import Ba.C0966i;
import C4.f;
import K.C1550o;
import K.L0;
import Nj.C1699g;
import Nj.G;
import Nj.InterfaceC1721r0;
import Qj.C1844t;
import Qj.m0;
import S.Z;
import com.apple.android.music.library3.Q0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.J;
import kotlin.jvm.internal.l;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$startToolbarAndHandlesVisibilityObserver$2", f = "TextFieldSelectionState.kt", l = {}, m = "invokeSuspend", v = 1)
public final class C extends i implements p<G, Continuation<? super InterfaceC1721r0>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f64638a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q f64639b;

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$startToolbarAndHandlesVisibilityObserver$2$1", f = "TextFieldSelectionState.kt", l = {538}, m = "invokeSuspend", v = 1)
    public static final class a extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f64640a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ q f64641b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(q qVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f64641b = qVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f64641b, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f64640a;
            if (i10 == 0) {
                r.b(obj);
                this.f64640a = 1;
                q qVar = this.f64641b;
                qVar.getClass();
                m0 m0VarL = f.l(new C0966i(qVar, 9));
                v vVar = v.f64809a;
                C1550o c1550o = C1844t.f16209a;
                l.e(vVar, "null cannot be cast to non-null type kotlin.Function2<kotlin.Any?, kotlin.Any?, kotlin.Boolean>");
                J.d(2, vVar);
                Object objCollect = Q0.p(C1844t.a(m0VarL, c1550o, vVar), 1).collect(new w(qVar), this);
                if (objCollect != aVar) {
                    objCollect = Unit.f62964a;
                }
                if (objCollect == aVar) {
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

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$startToolbarAndHandlesVisibilityObserver$2$2", f = "TextFieldSelectionState.kt", l = {539}, m = "invokeSuspend", v = 1)
    public static final class b extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f64642a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ q f64643b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(q qVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f64643b = qVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f64643b, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f64642a;
            if (i10 == 0) {
                r.b(obj);
                this.f64642a = 1;
                q qVar = this.f64643b;
                qVar.getClass();
                Object objCollect = C1844t.a(f.l(new L0(qVar, 7)), new Z(6), C1844t.f16210b).collect(new x(qVar), this);
                if (objCollect != aVar) {
                    objCollect = Unit.f62964a;
                }
                if (objCollect == aVar) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C(q qVar, Continuation<? super C> continuation) {
        super(2, continuation);
        this.f64639b = qVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C c10 = new C(this.f64639b, continuation);
        c10.f64638a = obj;
        return c10;
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super InterfaceC1721r0> continuation) {
        return ((C) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        r.b(obj);
        G g10 = (G) this.f64638a;
        q qVar = this.f64639b;
        C1699g.c(g10, null, null, new a(qVar, null), 3);
        return C1699g.c(g10, null, null, new b(qVar, null), 3);
    }
}
