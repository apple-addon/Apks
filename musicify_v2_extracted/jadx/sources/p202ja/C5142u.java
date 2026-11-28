package p202ja;

import Nj.G;
import Qj.InterfaceC1832g;
import com.apple.android.music.library3.Q0;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p200j8.B;
import p308oi.p;

/* JADX INFO: renamed from: ja.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.preferences.ConcertsPreferencesManager$concertSelectedLocationBlocking$1", f = "ConcertsPreferencesManager.kt", l = {BR.isTrackActionVisible}, m = "invokeSuspend")
public final class C5142u extends i implements p<G, Continuation<? super B>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f60955a;

    public C5142u() {
        throw null;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C5142u(2, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super B> continuation) {
        return ((C5142u) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.COROUTINE_SUSPENDED;
        int i10 = this.f60955a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
            return obj;
        }
        r.b(obj);
        r.f60901a.getClass();
        InterfaceC1832g interfaceC1832gB = r.b();
        this.f60955a = 1;
        Object objV = Q0.v(interfaceC1832gB, this);
        return objV == aVar ? aVar : objV;
    }
}
