package p603dc;

import ai.C8541r;
import bi.C10055G;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.playback.model.PlayerMediaItem;
import com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;
import p929w9.InterfaceC24474a;

/* JADX INFO: renamed from: dc.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.util.RequestHelper$requestExtendedAssetUrlsForSong$1", m24904f = "RequestHelper.kt", m24905l = {16}, m24906m = "invokeSuspend")
public final class C18092g extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super MediaApiResponse>, Object> {

    /* JADX INFO: renamed from: a */
    public int f58243a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC24474a f58244b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ PlayerMediaItem f58245c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18092g(InterfaceC24474a interfaceC24474a, PlayerMediaItem playerMediaItem, Continuation<? super C18092g> continuation) {
        super(2, continuation);
        this.f58244b = interfaceC24474a;
        this.f58245c = playerMediaItem;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C18092g(this.f58244b, this.f58245c, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super MediaApiResponse> continuation) {
        return ((C18092g) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f58243a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            return obj;
        }
        C8541r.m11034b(obj);
        Map mapM14318o = C10055G.m14318o(new Pair(SocialProfileRoomViewModel.QUERY_PARAM_EXTEND, "extendedAssetUrls"));
        String playbackStoreId = this.f58245c.getPlaybackStoreId();
        C19981l.m26524f(playbackStoreId, "getPlaybackStoreId(...)");
        this.f58243a = 1;
        Object objMo30601b0 = this.f58244b.mo30601b0(this, "songs", playbackStoreId, mapM14318o);
        return objMo30601b0 == enumC18475a ? enumC18475a : objMo30601b0;
    }
}
