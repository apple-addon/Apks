package p162hb;

import N8.d;
import Nj.G;
import Rb.I;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p183ib.c;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.songcredits2.composables.SongCreditsScreenKt$SongCreditsScreen$2$1$1$3$1$1$1", f = "SongCreditsScreen.kt", l = {}, m = "invokeSuspend")
public final class r extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f59185a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f59186b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d f59187c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(c cVar, int i10, d dVar, Continuation<? super r> continuation) {
        super(2, continuation);
        this.f59185a = cVar;
        this.f59186b = i10;
        this.f59187c = dVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new r(this.f59185a, this.f59186b, this.f59187c, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((r) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.COROUTINE_SUSPENDED;
        p020ai.r.b(obj);
        String str = this.f59185a.f59761a;
        I.c(str, this.f59186b, "shelf", 0, null, str, null, null, false, null, this.f59187c, null, null, 7128);
        return Unit.f62964a;
    }
}
