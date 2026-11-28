package p456wa;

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

/* JADX INFO: renamed from: wa.f0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.replayinapp.ReplayInAppScreenKt$mainContent$3$11$1", f = "ReplayInAppScreen.kt", l = {}, m = "invokeSuspend")
public final class C6677f0 extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f82068a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f82069b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Relationship f82070c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f82071d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6677f0(String str, int i10, Relationship relationship, d dVar, Continuation<? super C6677f0> continuation) {
        super(2, continuation);
        this.f82068a = str;
        this.f82069b = i10;
        this.f82070c = relationship;
        this.f82071d = dVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C6677f0(this.f82068a, this.f82069b, this.f82070c, this.f82071d, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((C6677f0) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.COROUTINE_SUSPENDED;
        r.b(obj);
        I.c(this.f82068a, this.f82069b, "shelf", 0, null, this.f82070c.getTitle(), null, null, false, null, this.f82071d, null, null, 7128);
        return Unit.f62964a;
    }
}
