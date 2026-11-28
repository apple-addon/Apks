package p221k8;

import N8.d;
import Nj.G;
import Rb.I;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.concerts.composables.ConcertDetailsScreenKt$ConcertDetailsScreen$2$1$1$1$5$4$1$1", f = "ConcertDetailsScreen.kt", l = {}, m = "invokeSuspend")
public final class Q extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f62130a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f62131b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Relationship f62132c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f62133d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q(String str, int i10, Relationship relationship, d dVar, Continuation<? super Q> continuation) {
        super(2, continuation);
        this.f62130a = str;
        this.f62131b = i10;
        this.f62132c = relationship;
        this.f62133d = dVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new Q(this.f62130a, this.f62131b, this.f62132c, this.f62133d, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((Q) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.COROUTINE_SUSPENDED;
        r.b(obj);
        I.c(this.f62130a, this.f62131b, "shelf", 0, null, this.f62132c.getTitle(), null, null, false, null, this.f62133d, null, null, 7128);
        return Unit.f62964a;
    }
}
