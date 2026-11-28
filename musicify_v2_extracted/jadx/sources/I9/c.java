package I9;

import Nj.C1699g;
import Nj.G;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.medialibrary.playlistedit.impl.MediaApiPlaylistSessionImpl$2", f = "MediaApiPlaylistSessionImpl.kt", l = {}, m = "invokeSuspend")
public final class c extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ArrayList<MediaEntity> f7392a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d f7393b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(d dVar, ArrayList arrayList, Continuation continuation) {
        super(2, continuation);
        this.f7392a = arrayList;
        this.f7393b = dVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new c(this.f7393b, this.f7392a, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) throws Exception {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        p020ai.r.b(obj);
        for (MediaEntity mediaEntity : this.f7392a) {
            d dVar = this.f7393b;
            dVar.getClass();
            d.Q(dVar);
            C1699g.c(dVar.f7409o, dVar.f7405j, null, new v(dVar, mediaEntity, null, true, -1, null), 2);
        }
        return Unit.f62964a;
    }
}
