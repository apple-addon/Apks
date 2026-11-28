package Xa;

import C3.C0984b;
import Ck.V;
import Nj.C1699g;
import Nj.G;
import Nj.Y;
import com.apple.android.music.mediaapi.models.Error;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.playback.BR;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.social.SocialProfileCache$update$2", f = "SocialProfileCache.kt", l = {BR.imageUrl}, m = "invokeSuspend")
public final class w extends p150gi.i implements p308oi.p<G, Continuation<? super Boolean>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f26192a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Map<String, Object> f26193b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(Map<String, ? extends Object> map, Continuation<? super w> continuation) {
        super(2, continuation);
        this.f26193b = map;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new w(this.f26193b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Boolean> continuation) {
        return ((w) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        Error[] errors;
        int i10 = 1;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = this.f26192a;
        Map<String, Object> map = this.f26193b;
        if (i11 == 0) {
            p020ai.r.b(obj);
            if (map.isEmpty()) {
                return Boolean.TRUE;
            }
            q qVar = q.f26161a;
            this.f26192a = 1;
            qVar.getClass();
            Xj.c cVar = Y.f13596a;
            obj = C1699g.f(Xj.b.f26480b, new x(map, null), this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
        }
        MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
        boolean z10 = mediaApiResponse != null && ((errors = mediaApiResponse.getErrors()) == null || errors.length == 0);
        if (!z10) {
            C0984b.i(q.f26161a, new V(map, i10));
        }
        return Boolean.valueOf(z10);
    }
}
