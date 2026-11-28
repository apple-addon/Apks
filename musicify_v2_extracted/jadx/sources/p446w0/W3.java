package p446w0;

import M0.q;
import Nj.G;
import Q.b;
import Q.c;
import Q.d;
import Q.g;
import Q.h;
import Q.j;
import Q.k;
import Q.m;
import Qj.InterfaceC1833h;
import Qj.o0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.material3.SelectableChipElevation$animateElevation$1$1", f = "Chip.kt", l = {2505}, m = "invokeSuspend")
public final class W3 extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f78727a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k f78728b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ q<j> f78729c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ q<j> f78730a;

        public a(q<j> qVar) {
            this.f78730a = qVar;
        }

        @Override // Qj.InterfaceC1833h
        public final Object emit(Object obj, Continuation continuation) {
            j jVar = (j) obj;
            boolean z10 = jVar instanceof g;
            q<j> qVar = this.f78730a;
            if (z10) {
                qVar.add(jVar);
            } else if (jVar instanceof h) {
                qVar.remove(((h) jVar).f15569a);
            } else if (jVar instanceof d) {
                qVar.add(jVar);
            } else if (jVar instanceof Q.e) {
                qVar.remove(((Q.e) jVar).f15563a);
            } else if (jVar instanceof m.b) {
                qVar.add(jVar);
            } else if (jVar instanceof m.c) {
                qVar.remove(((m.c) jVar).f15578a);
            } else if (jVar instanceof m.a) {
                qVar.remove(((m.a) jVar).f15576a);
            } else if (jVar instanceof b) {
                qVar.add(jVar);
            } else if (jVar instanceof c) {
                qVar.remove(((c) jVar).f15562a);
            } else if (jVar instanceof Q.a) {
                qVar.remove(((Q.a) jVar).f15561a);
            }
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public W3(k kVar, q qVar, Continuation continuation) {
        super(2, continuation);
        this.f78728b = kVar;
        this.f78729c = qVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new W3(this.f78728b, this.f78729c, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((W3) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f78727a;
        if (i10 == 0) {
            r.b(obj);
            o0 o0VarC = this.f78728b.c();
            a aVar2 = new a(this.f78729c);
            this.f78727a = 1;
            o0VarC.getClass();
            if (o0.l(o0VarC, aVar2, this) == aVar) {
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
