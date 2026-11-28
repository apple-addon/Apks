package p202ja;

import Nj.G;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.preferences.DownloadPreferencesManager$setShouldRestartDownloadServiceAutomaticallyBlocking$1", f = "DownloadPreferencesManager.kt", l = {BR.minHeightCollapsingToolbar}, m = "invokeSuspend")
public final class I extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f60479a;

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new I(2, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((I) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.COROUTINE_SUSPENDED;
        int i10 = this.f60479a;
        if (i10 == 0) {
            r.b(obj);
            J.f60481a.getClass();
            E0 e0G = J.g();
            O2.e.a<Boolean> aVar2 = J.f60490j;
            Boolean bool = Boolean.FALSE;
            this.f60479a = 1;
            if (e0G.g(aVar2, bool, this) == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
        }
        return Unit.f62964a;
    }
}
