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

/* JADX INFO: renamed from: wa.e0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.replayinapp.ReplayInAppScreenKt$mainContent$3$1$1", f = "ReplayInAppScreen.kt", l = {}, m = "invokeSuspend")
public final class C6675e0 extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f82062a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f82063b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d f82064c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6675e0(String str, String str2, d dVar, Continuation<? super C6675e0> continuation) {
        super(2, continuation);
        this.f82062a = str;
        this.f82063b = str2;
        this.f82064c = dVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C6675e0(this.f82062a, this.f82063b, this.f82064c, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((C6675e0) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.COROUTINE_SUSPENDED;
        r.b(obj);
        I.c(this.f82062a, 0, "PosterItem", 0, null, this.f82063b, null, null, false, null, this.f82064c, null, null, 7128);
        return Unit.f62964a;
    }
}
