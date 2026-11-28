package com.apple.android.music.player;

import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: com.apple.android.music.player.x0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.player.MetadataEnrichmentApplicator$debounceWithEnrichmentRequest$1", f = "MetadataEnrichmentApplicator.kt", l = {BR.heroBGColor}, m = "invokeSuspend")
public final class C3975x0 extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f47160a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f47161b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C3886c f47162c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3975x0(C3886c c3886c, Continuation continuation) {
        super(2, continuation);
        this.f47162c = c3886c;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C3975x0 c3975x0 = new C3975x0(this.f47162c, continuation);
        c3975x0.f47161b = obj;
        return c3975x0;
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((C3975x0) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        Nj.G g10;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f47160a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            Nj.G g11 = (Nj.G) this.f47161b;
            long j10 = C3973w0.f47154b;
            this.f47161b = g11;
            this.f47160a = 1;
            if (Nj.S.c(j10, this) == aVar) {
                return aVar;
            }
            g10 = g11;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            g10 = (Nj.G) this.f47161b;
            p020ai.r.b(obj);
        }
        if (Nj.H.g(g10)) {
            this.f47162c.invoke();
        }
        return Unit.f62964a;
    }
}
