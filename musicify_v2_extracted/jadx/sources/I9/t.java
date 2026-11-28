package I9;

import Nj.G;
import java.util.concurrent.Semaphore;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.medialibrary.playlistedit.impl.MediaApiPlaylistSessionImpl$selectEntitiesSync$hasItemsToAdd$1", f = "MediaApiPlaylistSessionImpl.kt", l = {}, m = "invokeSuspend")
public final class t extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Semaphore f7529a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(Semaphore semaphore, Continuation<? super t> continuation) {
        super(2, continuation);
        this.f7529a = semaphore;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new t(this.f7529a, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((t) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) throws InterruptedException {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        p020ai.r.b(obj);
        this.f7529a.acquire();
        return Unit.f62964a;
    }
}
