package E7;

import Nj.G;
import Qj.o0;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.collection2.helper.ContainerLibraryAttributesRefresher$reload$1", f = "ContainerLibraryAttributesRefresher.kt", l = {41}, m = "invokeSuspend")
public final class q extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3242a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r f3243b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ LibraryAttributes f3244c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(r rVar, LibraryAttributes libraryAttributes, Continuation<? super q> continuation) {
        super(2, continuation);
        this.f3243b = rVar;
        this.f3244c = libraryAttributes;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new q(this.f3243b, this.f3244c, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((q) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f3242a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            o0 o0Var = this.f3243b.f3248d;
            this.f3242a = 1;
            if (o0Var.emit(this.f3244c, this) == aVar) {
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
