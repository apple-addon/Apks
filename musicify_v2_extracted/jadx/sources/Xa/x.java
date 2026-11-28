package Xa;

import Nj.G;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.playback.BR;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p455w9.InterfaceC6589a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.social.SocialProfileCache$updateForResponse$2", f = "SocialProfileCache.kt", l = {207, BR.isDigitalMaster}, m = "invokeSuspend")
public final class x extends p150gi.i implements p308oi.p<G, Continuation<? super MediaApiResponse>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public MediaApiResponse f26194a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f26195b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Map<String, Object> f26196c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(Map<String, ? extends Object> map, Continuation<? super x> continuation) {
        super(2, continuation);
        this.f26196c = map;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new x(this.f26196c, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super MediaApiResponse> continuation) {
        return ((x) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f26195b;
        if (i10 == 0) {
            p020ai.r.b(obj);
            InterfaceC6589a mediaApi = MediaApiRepositoryHolder.INSTANCE.getMediaApi();
            Map<String, Object> map = this.f26196c;
            this.f26195b = 1;
            obj = mediaApi.x(map, this);
            if (obj != aVar) {
            }
        }
        if (i10 != 1) {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            MediaApiResponse mediaApiResponse = this.f26194a;
            p020ai.r.b(obj);
            return mediaApiResponse;
        }
        p020ai.r.b(obj);
        MediaApiResponse mediaApiResponse2 = (MediaApiResponse) obj;
        q qVar = q.f26161a;
        qVar.getClass();
        q.f26167g = true;
        this.f26194a = mediaApiResponse2;
        this.f26195b = 2;
        return qVar.c(this) == aVar ? aVar : mediaApiResponse2;
    }
}
