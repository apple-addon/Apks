package p202ja;

import Nj.G;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.playback.BR;
import java.io.Serializable;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.preferences.SearchPreferencesManager$getRecentSearchesMediaEntityBlocking$1", f = "SearchPreferencesManager.kt", l = {BR.isFirst}, m = "invokeSuspend")
public final class P0 extends i implements p<G, Continuation<? super List<? extends MediaEntity>>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f60546a;

    public P0() {
        throw null;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new P0(2, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super List<? extends MediaEntity>> continuation) {
        return ((P0) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.COROUTINE_SUSPENDED;
        int i10 = this.f60546a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
            return obj;
        }
        r.b(obj);
        M0 m10 = M0.f60526a;
        this.f60546a = 1;
        Serializable serializableA = M0.a(m10, this);
        return serializableA == aVar ? aVar : serializableA;
    }
}
