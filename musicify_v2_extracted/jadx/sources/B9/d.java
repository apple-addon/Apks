package B9;

import Nj.G;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.mediaapi.token.MediaApiTokenProviderImpl$getDeveloperTokenAsync$1", f = "MediaApiTokenProviderImpl.kt", l = {BR.elapsedTimeFormatted}, m = "invokeSuspend")
public final class d extends i implements p<G, Continuation<? super String>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f971a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h f972b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(h hVar, Continuation<? super d> continuation) {
        super(2, continuation);
        this.f972b = hVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new d(this.f972b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super String> continuation) {
        return ((d) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f971a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
            return obj;
        }
        r.b(obj);
        this.f971a = 1;
        Object objB = this.f972b.b(this);
        return objB == aVar ? aVar : objB;
    }
}
