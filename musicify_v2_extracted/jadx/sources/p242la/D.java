package p242la;

import Nj.G;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.profiles2.ArtistContentKt$ArtistContent$1$5$1$3$1", f = "ArtistContent.kt", l = {}, m = "invokeSuspend")
public final class D extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C5328d f63499a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D(C5328d c5328d, Continuation<? super D> continuation) {
        super(2, continuation);
        this.f63499a = c5328d;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new D(this.f63499a, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((D) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.COROUTINE_SUSPENDED;
        r.b(obj);
        this.f63499a.f63908r.invoke();
        return Unit.f62964a;
    }
}
