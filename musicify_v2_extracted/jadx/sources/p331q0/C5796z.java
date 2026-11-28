package p331q0;

import M0.q;
import Nj.G;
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

/* JADX INFO: renamed from: q0.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.material.DefaultButtonElevation$elevation$1$1", f = "Button.kt", l = {504}, m = "invokeSuspend", v = 1)
public final class C5796z extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f69344a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k f69345b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ q<j> f69346c;

    /* JADX INFO: renamed from: q0.z$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ q<j> f69347a;

        public a(q<j> qVar) {
            this.f69347a = qVar;
        }

        @Override // Qj.InterfaceC1833h
        public final Object emit(Object obj, Continuation continuation) {
            j jVar = (j) obj;
            boolean z10 = jVar instanceof g;
            q<j> qVar = this.f69347a;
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
            }
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5796z(k kVar, q qVar, Continuation continuation) {
        super(2, continuation);
        this.f69345b = kVar;
        this.f69346c = qVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C5796z(this.f69345b, this.f69346c, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((C5796z) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f69344a;
        if (i10 == 0) {
            r.b(obj);
            o0 o0VarC = this.f69345b.c();
            a aVar2 = new a(this.f69346c);
            this.f69344a = 1;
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
