package Xa;

import C3.C0984b;
import Nj.G;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.playback.BR;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p455w9.InterfaceC6589a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.social.SocialProfileCache$updateSharedPlaylists$2", f = "SocialProfileCache.kt", l = {BR.isFollowButtonInactive, BR.isInitialized}, m = "invokeSuspend")
public final class y extends p150gi.i implements p308oi.p<G, Continuation<? super Boolean>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f26197a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f26198b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List<String> f26199c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(List<String> list, Continuation<? super y> continuation) {
        super(2, continuation);
        this.f26199c = list;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new y(this.f26199c, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Boolean> continuation) {
        return ((y) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x005a  */
    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        int i10;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = this.f26198b;
        if (i11 != 0) {
            if (i11 == 1) {
                p020ai.r.b(obj);
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i10 = this.f26197a;
                p020ai.r.b(obj);
            }
            return Boolean.valueOf(i10 != 0);
        }
        p020ai.r.b(obj);
        InterfaceC6589a mediaApi = MediaApiRepositoryHolder.INSTANCE.getMediaApi();
        List<String> list = this.f26199c;
        this.f26198b = 1;
        obj = mediaApi.h0(list, this);
        if (obj != aVar) {
        }
        return aVar;
        int i12 = obj != null ? 1 : 0;
        if (i12 == 0) {
            C0984b.i(q.f26161a, new Q7.f(2));
        }
        q qVar = q.f26161a;
        qVar.getClass();
        q.f26167g = true;
        this.f26197a = i12;
        this.f26198b = 2;
        if (qVar.c(this) != aVar) {
            i10 = i12;
            return Boolean.valueOf(i10 != 0);
        }
        return aVar;
    }
}
