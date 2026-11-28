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

/* JADX INFO: renamed from: ja.j0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.preferences.LyricsPreferencesManager$cachedPlayerLyricsPronunciationSelected$initial$1", f = "LyricsPreferencesManager.kt", l = {BR.topTitle}, m = "invokeSuspend")
public final class C5122j0 extends i implements p<G, Continuation<? super Boolean>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f60865a;

    public C5122j0() {
        throw null;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C5122j0(2, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Boolean> continuation) {
        return ((C5122j0) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.COROUTINE_SUSPENDED;
        int i10 = this.f60865a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
            return obj;
        }
        r.b(obj);
        C5120i0 c5120i0 = C5120i0.f60834a;
        C1824b0 c1824b0 = new C1824b0(C5120i0.h().c(C5120i0.f60844k, Boolean.FALSE), new C5134p0(2, null));
        this.f60865a = 1;
        Object objV = Q0.v(c1824b0, this);
        return objV == aVar ? aVar : objV;
    }
}
