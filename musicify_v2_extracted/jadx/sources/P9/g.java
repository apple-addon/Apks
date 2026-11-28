package P9;

import Nj.G;
import Nj.H;
import Qj.InterfaceC1833h;
import Qj.k0;
import java.util.Objects;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p308oi.l;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.notifications.NotificationCenter$startListeningAppEvents$1", f = "NotificationCenter.kt", l = {109}, m = "invokeSuspend")
public final class g extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f15346a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f15347b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l<P9.a, Unit> f15348c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ G f15349a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ l<P9.a, Unit> f15350b;

        /* JADX WARN: Multi-variable type inference failed */
        public a(G g10, l<? super P9.a, Unit> lVar) {
            this.f15349a = g10;
            this.f15350b = lVar;
        }

        @Override // Qj.InterfaceC1833h
        public final Object emit(Object obj, Continuation continuation) {
            P9.a aVar = (P9.a) obj;
            f fVar = f.f15333a;
            Objects.toString(aVar.f15327a);
            Objects.toString(aVar.f15328b);
            if (H.g(this.f15349a)) {
                this.f15350b.invoke(aVar);
            }
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public g(l<? super P9.a, Unit> lVar, Continuation<? super g> continuation) {
        super(2, continuation);
        this.f15348c = lVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        g gVar = new g(this.f15348c, continuation);
        gVar.f15347b = obj;
        return gVar;
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((g) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f15346a;
        if (i10 == 0) {
            r.b(obj);
            G g10 = (G) this.f15347b;
            f.f15333a.getClass();
            k0 k0Var = f.f15342j;
            a aVar2 = new a(g10, this.f15348c);
            this.f15346a = 1;
            if (k0Var.f16132a.collect(aVar2, this) == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
        }
        throw new p020ai.h();
    }
}
