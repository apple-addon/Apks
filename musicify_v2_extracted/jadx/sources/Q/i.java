package Q;

import Nj.G;
import Qj.InterfaceC1833h;
import Qj.o0;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p308oi.p;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.interaction.HoverInteractionKt$collectIsHoveredAsState$1$1", f = "HoverInteraction.kt", l = {68}, m = "invokeSuspend", v = 1)
public final class i extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f15570a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k f15571b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<Boolean> f15572c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ArrayList f15573a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0<Boolean> f15574b;

        public a(ArrayList arrayList, InterfaceC7000t0 interfaceC7000t0) {
            this.f15573a = arrayList;
            this.f15574b = interfaceC7000t0;
        }

        @Override // Qj.InterfaceC1833h
        public final Object emit(Object obj, Continuation continuation) {
            j jVar = (j) obj;
            boolean z10 = jVar instanceof g;
            ArrayList arrayList = this.f15573a;
            if (z10) {
                arrayList.add(jVar);
            } else if (jVar instanceof h) {
                arrayList.remove(((h) jVar).f15569a);
            }
            this.f15574b.setValue(Boolean.valueOf(!arrayList.isEmpty()));
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(k kVar, InterfaceC7000t0 interfaceC7000t0, Continuation continuation) {
        super(2, continuation);
        this.f15571b = kVar;
        this.f15572c = interfaceC7000t0;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new i(this.f15571b, this.f15572c, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((i) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f15570a;
        if (i10 == 0) {
            r.b(obj);
            ArrayList arrayList = new ArrayList();
            o0 o0VarC = this.f15571b.c();
            a aVar2 = new a(arrayList, this.f15572c);
            this.f15570a = 1;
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
