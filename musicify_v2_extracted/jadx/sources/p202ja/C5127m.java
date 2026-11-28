package p202ja;

import Nj.G;
import Qj.C1824b0;
import Qj.C1828d0;
import Qj.InterfaceC1832g;
import com.apple.android.music.library3.Q0;
import com.apple.android.music.playback.BR;
import com.apple.android.music.playback.model.MediaPlayerTrackInfo;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: renamed from: ja.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.preferences.ClosedCaptionPreferencesManager$cachedPreviousCcLanguage$initial$1", f = "ClosedCaptionPreferencesManager.kt", l = {BR.isExplanationVisible}, m = "invokeSuspend")
public final class C5127m extends i implements p<G, Continuation<? super MediaPlayerTrackInfo>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f60887a;

    public C5127m() {
        throw null;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C5127m(2, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super MediaPlayerTrackInfo> continuation) {
        return ((C5127m) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.COROUTINE_SUSPENDED;
        int i10 = this.f60887a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
            return obj;
        }
        r.b(obj);
        O2.e.a<String> aVar2 = C5125l.f60868a;
        this.f60887a = 1;
        Object objV = Q0.v(new C1824b0(Q0.o(new C1828d0(new InterfaceC1832g[]{C5125l.b().c(C5125l.f60870c, ""), C5125l.b().c(C5125l.f60873f, 4), C5125l.b().c(C5125l.f60874g, 0)}, new C5133p(4, null))), new C5135q(2, null)), this);
        return objV == aVar ? aVar : objV;
    }
}
