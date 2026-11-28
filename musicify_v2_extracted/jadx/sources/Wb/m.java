package Wb;

import Ba.O;
import Nj.G;
import Qj.InterfaceC1833h;
import Qj.m0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.ui.component.swipeactions.SwipeActionsContainerKt$SwipeActionsContainer$1$1", f = "SwipeActionsContainer.kt", l = {61}, m = "invokeSuspend")
public final class m extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f24921a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s f24922b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f24923c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ A f24924d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f24925a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ A f24926b;

        public a(int i10, A a10) {
            this.f24925a = i10;
            this.f24926b = a10;
        }

        @Override // Qj.InterfaceC1833h
        public final Object emit(Object obj, Continuation continuation) {
            Integer num = (Integer) obj;
            if (num == null || num.intValue() != this.f24925a) {
                A a10 = this.f24926b;
                if (a10.f24848e.a() != 0.0f) {
                    Object objH = a10.h(continuation);
                    return objH == p129fi.a.COROUTINE_SUSPENDED ? objH : Unit.f62964a;
                }
            }
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(int i10, s sVar, A a10, Continuation continuation) {
        super(2, continuation);
        this.f24922b = sVar;
        this.f24923c = i10;
        this.f24924d = a10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new m(this.f24923c, this.f24922b, this.f24924d, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((m) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f24921a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            m0 m0VarL = C4.f.l(new O(this.f24922b, 1));
            a aVar2 = new a(this.f24923c, this.f24924d);
            this.f24921a = 1;
            if (m0VarL.collect(aVar2, this) == aVar) {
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
