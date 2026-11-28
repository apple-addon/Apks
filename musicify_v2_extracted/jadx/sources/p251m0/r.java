package p251m0;

import Nj.C1699g;
import Nj.G;
import Nj.I;
import Nj.InterfaceC1721r0;
import O.n1;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p150gi.e;
import p150gi.i;
import p173i1.E;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$cursorHandleGestures$2", f = "TextFieldSelectionState.kt", l = {}, m = "invokeSuspend", v = 1)
public final class r extends i implements p<G, Continuation<? super InterfaceC1721r0>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f64783a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q f64784b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ E f64785c;

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$cursorHandleGestures$2$1", f = "TextFieldSelectionState.kt", l = {493}, m = "invokeSuspend", v = 1)
    public static final class a extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f64786a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ q f64787b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ E f64788c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(E e10, Continuation continuation, q qVar) {
            super(2, continuation);
            this.f64787b = qVar;
            this.f64788c = e10;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f64788c, continuation, this.f64787b);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f64786a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                this.f64786a = 1;
                if (this.f64787b.i(this.f64788c, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$cursorHandleGestures$2$2", f = "TextFieldSelectionState.kt", l = {494}, m = "invokeSuspend", v = 1)
    public static final class b extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f64789a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ q f64790b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ E f64791c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(E e10, Continuation continuation, q qVar) {
            super(2, continuation);
            this.f64790b = qVar;
            this.f64791c = e10;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f64791c, continuation, this.f64790b);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f64789a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                this.f64789a = 1;
                if (q.a(this.f64790b, this.f64791c, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$cursorHandleGestures$2$3", f = "TextFieldSelectionState.kt", l = {496}, m = "invokeSuspend", v = 1)
    public static final class c extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f64792a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ E f64793b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ q f64794c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(E e10, Continuation continuation, q qVar) {
            super(2, continuation);
            this.f64793b = e10;
            this.f64794c = qVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f64793b, continuation, this.f64794c);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f64792a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                F7.r rVar = new F7.r(this.f64794c, 13);
                this.f64792a = 1;
                if (n1.e(this.f64793b, null, null, rVar, this, 7) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(E e10, Continuation continuation, q qVar) {
        super(2, continuation);
        this.f64784b = qVar;
        this.f64785c = e10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        r rVar = new r(this.f64785c, continuation, this.f64784b);
        rVar.f64783a = obj;
        return rVar;
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super InterfaceC1721r0> continuation) {
        return ((r) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        p020ai.r.b(obj);
        G g10 = (G) this.f64783a;
        I i10 = I.UNDISPATCHED;
        q qVar = this.f64784b;
        E e10 = this.f64785c;
        C1699g.c(g10, null, i10, new a(e10, null, qVar), 1);
        C1699g.c(g10, null, i10, new b(e10, null, qVar), 1);
        return C1699g.c(g10, null, i10, new c(e10, null, qVar), 1);
    }
}
