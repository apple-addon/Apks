package I9;

import Nj.G;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.medialibrary.playlistedit.impl.MediaApiPlaylistSessionImpl$getPlaylistIdeas$2", f = "MediaApiPlaylistSessionImpl.kt", l = {1308}, m = "invokeSuspend")
public final class j extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f7483a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d f7484b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(d dVar, Continuation<? super j> continuation) {
        super(2, continuation);
        this.f7484b = dVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new j(this.f7484b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((j) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f7483a;
        d dVar = this.f7484b;
        if (i10 == 0) {
            p020ai.r.b(obj);
            G9.g gVar = dVar.f7417x;
            this.f7483a = 1;
            obj = gVar.d(this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
        }
        d.X(dVar, K9.b.IDEAS, (List) obj, null, 12);
        return Unit.f62964a;
    }
}
