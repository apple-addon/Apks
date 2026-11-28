package p456wa;

import N8.d;
import Nj.G;
import Rb.I;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: renamed from: wa.g0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.replayinapp.ReplayInAppScreenKt$mainContent$3$4$1", f = "ReplayInAppScreen.kt", l = {}, m = "invokeSuspend")
public final class C6679g0 extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f82076a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f82077b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d f82078c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6679g0(int i10, String str, d dVar, Continuation<? super C6679g0> continuation) {
        super(2, continuation);
        this.f82076a = i10;
        this.f82077b = str;
        this.f82078c = dVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C6679g0(this.f82076a, this.f82077b, this.f82078c, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((C6679g0) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.COROUTINE_SUSPENDED;
        r.b(obj);
        I.c("seeAll", this.f82076a, "shelf", 0, null, this.f82077b, null, null, false, null, this.f82078c, null, null, 7128);
        return Unit.f62964a;
    }
}
