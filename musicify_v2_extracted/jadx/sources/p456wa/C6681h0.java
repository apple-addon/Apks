package p456wa;

import N8.d;
import Nj.G;
import Rb.I;
import com.google.android.exoplayer2.util.MimeTypes;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: renamed from: wa.h0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.replayinapp.ReplayInAppScreenKt$tabBarContent$3$1$1", f = "ReplayInAppScreen.kt", l = {}, m = "invokeSuspend")
public final class C6681h0 extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ B0 f82079a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d f82080b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6681h0(B0 b10, d dVar, Continuation<? super C6681h0> continuation) {
        super(2, continuation);
        this.f82079a = b10;
        this.f82080b = dVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C6681h0(this.f82079a, this.f82080b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((C6681h0) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.COROUTINE_SUSPENDED;
        r.b(obj);
        I.c(this.f82079a.getId(), 0, MimeTypes.BASE_TYPE_TEXT, 0, null, null, null, null, false, null, this.f82080b, null, null, 7160);
        return Unit.f62964a;
    }
}
