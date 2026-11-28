package p930wa;

import ai.C8537n;
import ai.C8541r;
import bi.C10056H;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p053C9.C0582E;
import p118F9.C1358d;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;
import p929w9.InterfaceC24474a;

/* JADX INFO: renamed from: wa.Q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.replayinapp.ReplayInAppRemoteDataSource$fetchTabContentResponse$2", m24904f = "ReplayInAppViewModel.kt", m24905l = {338, 339}, m24906m = "invokeSuspend")
public final class C24585Q extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super MediaApiResponse>, Object> {

    /* JADX INFO: renamed from: a */
    public Object f83813a;

    /* JADX INFO: renamed from: b */
    public int f83814b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC24556B0 f83815c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24585Q(InterfaceC24556B0 interfaceC24556B0, Continuation<? super C24585Q> continuation) {
        super(2, continuation);
        this.f83815c = interfaceC24556B0;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C24585Q(this.f83815c, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super MediaApiResponse> continuation) {
        return ((C24585Q) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        Object objMo30602c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f83814b;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            InterfaceC24556B0 interfaceC24556B0 = this.f83815c;
            interfaceC24556B0.getClass();
            String id2 = interfaceC24556B0.getId();
            HashMap map = new HashMap();
            if (interfaceC24556B0 instanceof C24586Q0) {
                Object obj2 = C24634t0.f84023a;
                boolean z10 = ((C24586Q0) interfaceC24556B0).f83818c;
                map.putAll(C10056H.m14327v(C10056H.m14324s(new Pair("views", z10 ? "top-albums,top-album-by-month,top-artists,top-artist-by-month,top-playlists,top-songs,top-song-by-month,top-stations,top-genres,achieved-and-in-progress-milestones,year-summary-comparison" : "top-albums,top-album-by-month,top-artists,top-artist-by-month,top-playlists,top-songs,top-song-by-month,top-stations,top-genres,achieved-milestones,year-summary-comparison"), new Pair("limit[top-albums]", "10"), new Pair("limit[top-artists]", "10"), new Pair("limit[top-playlists]", "10"), new Pair("limit[top-stations]", "10"), new Pair("limit[top-songs]", "12"), new Pair("limit[top-album-by-month]", "10"), new Pair("limit[top-artist-by-month]", "10"), new Pair("limit[top-song-by-month]", "12"), new Pair("meta", "highlightReel,replayPlaylist")), z10 ? C1358d.m2285a("limit[achieved-and-in-progress-milestones]", "10") : C1358d.m2285a("limit[achieved-milestones]", "10")));
            } else if (interfaceC24556B0 instanceof C24619m) {
                Object obj3 = C24634t0.f84023a;
                boolean z11 = ((C24619m) interfaceC24556B0).f83950c;
                map.putAll(C10056H.m14327v(C10056H.m14324s(new Pair("views", z11 ? "top-artists,top-songs-for-months,top-albums,achieved-and-in-progress-milestones" : "top-artists,top-songs-for-months,top-albums,achieved-milestones"), new Pair("limit[top-albums]", "10"), new Pair("limit[top-artists]", "10"), new Pair("limit[top-songs-for-months]", "12"), new Pair("meta", "replayPlaylist")), z11 ? C1358d.m2285a("limit[achieved-and-in-progress-milestones]", "10") : C1358d.m2285a("limit[achieved-milestones]", "10")));
            } else {
                if (!(interfaceC24556B0 instanceof C24595a)) {
                    throw new C8537n();
                }
                map.putAll(C24634t0.f84024b);
            }
            map.putAll(C24634t0.f84025c);
            InterfaceC24474a mediaApiWithHTTPCache = MediaApiRepositoryHolder.INSTANCE.getMediaApiWithHTTPCache();
            this.f83814b = 1;
            objMo30602c = mediaApiWithHTTPCache.mo30602c(id2, map, this);
            if (objMo30602c != enumC18475a) {
            }
        }
        if (i10 != 1) {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj4 = this.f83813a;
            C8541r.m11034b(obj);
            return obj4;
        }
        C8541r.m11034b(obj);
        objMo30602c = obj;
        this.f83813a = objMo30602c;
        this.f83814b = 2;
        return C0582E.m1124e((MediaApiResponse) objMo30602c, this) == enumC18475a ? enumC18475a : objMo30602c;
    }
}
