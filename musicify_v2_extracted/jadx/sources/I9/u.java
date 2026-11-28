package I9;

import Nj.G;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.playback.BR;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.medialibrary.playlistedit.impl.MediaApiPlaylistSessionImpl$selectEntity$2", f = "MediaApiPlaylistSessionImpl.kt", l = {BR.likeState}, m = "invokeSuspend")
public final class u extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f7530a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d f7531b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ MediaEntity f7532c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(d dVar, MediaEntity mediaEntity, Continuation continuation) {
        super(2, continuation);
        this.f7531b = dVar;
        this.f7532c = mediaEntity;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new u(this.f7531b, this.f7532c, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((u) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f7530a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            ArrayList arrayListP = p042bi.o.p(this.f7532c);
            this.f7530a = 1;
            if (this.f7531b.m(arrayListP, null, false, -1, -1, true, this) == aVar) {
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
