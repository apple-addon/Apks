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
@p150gi.e(c = "com.apple.android.music.notifications.NotificationCenter$startListeningLegacyAppEvents$1", f = "NotificationCenter.kt", l = {86}, m = "invokeSuspend")
public final class h extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f15351a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f15352b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l<d, Unit> f15353c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ G f15354a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ l<d, Unit> f15355b;

        /* JADX WARN: Multi-variable type inference failed */
        public a(G g10, l<? super d, Unit> lVar) {
            this.f15354a = g10;
            this.f15355b = lVar;
        }

        @Override // Qj.InterfaceC1833h
        public final Object emit(Object obj, Continuation continuation) {
            d dVar = (d) obj;
            f fVar = f.f15333a;
            int i10 = dVar.f15330a;
            Objects.toString(dVar.f15331b);
            if (H.g(this.f15354a)) {
                this.f15355b.invoke(dVar);
            }
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public h(l<? super d, Unit> lVar, Continuation<? super h> continuation) {
        super(2, continuation);
        this.f15353c = lVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        h hVar = new h(this.f15353c, continuation);
        hVar.f15352b = obj;
        return hVar;
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((h) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f15351a;
        if (i10 == 0) {
            r.b(obj);
            G g10 = (G) this.f15352b;
            f.f15333a.getClass();
            k0 k0Var = f.f15343k;
            a aVar2 = new a(g10, this.f15353c);
            this.f15351a = 1;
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
