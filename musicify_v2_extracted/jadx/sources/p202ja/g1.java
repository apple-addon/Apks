package p202ja;

import Nj.G;
import Qj.C1824b0;
import com.apple.android.music.library3.Q0;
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
@e(c = "com.apple.android.music.preferences.WidgetPreferencesManager$cachedAppWidgetVibrantBackgroundAllowed$initial$1", f = "WidgetPreferencesManager.kt", l = {BR.hideDivider}, m = "invokeSuspend")
public final class g1 extends i implements p<G, Continuation<? super Boolean>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f60822a;

    public g1() {
        throw null;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new g1(2, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Boolean> continuation) {
        return ((g1) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.COROUTINE_SUSPENDED;
        int i10 = this.f60822a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
            return obj;
        }
        r.b(obj);
        C1824b0 c1824b0A = h1.a();
        this.f60822a = 1;
        Object objV = Q0.v(c1824b0A, this);
        return objV == aVar ? aVar : objV;
    }
}
