package p221k8;

import N8.d;
import Nj.G;
import Rb.I;
import com.apple.android.music.mediaapi.models.MediaEntity;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.concerts.composables.ConcertDetailsScreenKt$ConcertDetailsScreen$2$1$1$1$4$3$1", f = "ConcertDetailsScreen.kt", l = {}, m = "invokeSuspend")
public final class O extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MediaEntity f62114a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d f62115b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O(MediaEntity mediaEntity, d dVar, Continuation<? super O> continuation) {
        super(2, continuation);
        this.f62114a = mediaEntity;
        this.f62115b = dVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new O(this.f62114a, this.f62115b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((O) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.COROUTINE_SUSPENDED;
        r.b(obj);
        I.c(this.f62114a.getId(), 0, "PosterItem", 0, null, null, null, null, false, null, this.f62115b, null, null, 7160);
        return Unit.f62964a;
    }
}
