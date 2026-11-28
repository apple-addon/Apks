package p080dc;

import Nj.G;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.playback.model.PlayerMediaItem;
import com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;
import p455w9.InterfaceC6589a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.util.RequestHelper$requestExtendedAssetUrlsForSong$1", f = "RequestHelper.kt", l = {16}, m = "invokeSuspend")
public final class g extends i implements p<G, Continuation<? super MediaApiResponse>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f56737a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC6589a f56738b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ PlayerMediaItem f56739c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(InterfaceC6589a interfaceC6589a, PlayerMediaItem playerMediaItem, Continuation<? super g> continuation) {
        super(2, continuation);
        this.f56738b = interfaceC6589a;
        this.f56739c = playerMediaItem;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new g(this.f56738b, this.f56739c, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super MediaApiResponse> continuation) {
        return ((g) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.COROUTINE_SUSPENDED;
        int i10 = this.f56737a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
            return obj;
        }
        r.b(obj);
        Map mapO = p042bi.G.o(new Pair(SocialProfileRoomViewModel.QUERY_PARAM_EXTEND, "extendedAssetUrls"));
        String playbackStoreId = this.f56739c.getPlaybackStoreId();
        l.f(playbackStoreId, "getPlaybackStoreId(...)");
        this.f56737a = 1;
        Object objB0 = this.f56738b.b0(this, "songs", playbackStoreId, mapO);
        return objB0 == aVar ? aVar : objB0;
    }
}
