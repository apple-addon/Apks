package F7;

import Nj.J0;
import com.apple.android.music.medialibrary.events.RemoveFromLibrarySuccessMLEvent;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.collection2.viewmodel.CollectionLibraryStateMachine$onRemoveFromLibrarySuccess$3", f = "CollectionLibraryStateMachine.kt", l = {763}, m = "invokeSuspend")
public final class C extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3963a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ J0 f3964b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ x f3965c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RemoveFromLibrarySuccessMLEvent f3966d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C(J0 j10, x xVar, RemoveFromLibrarySuccessMLEvent removeFromLibrarySuccessMLEvent, Continuation continuation) {
        super(2, continuation);
        this.f3964b = j10;
        this.f3965c = xVar;
        this.f3966d = removeFromLibrarySuccessMLEvent;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C(this.f3964b, this.f3965c, this.f3966d, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((C) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f3963a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            this.f3963a = 1;
            if (this.f3964b.L(this) == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
        }
        this.f3965c.f4027b.onTracksRemovedFromLibrary(this.f3966d);
        return Unit.f62964a;
    }
}
