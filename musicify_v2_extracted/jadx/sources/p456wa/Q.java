package p456wa;

import C9.E;
import F9.d;
import Nj.G;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.n;
import p020ai.r;
import p042bi.H;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;
import p455w9.InterfaceC6589a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.replayinapp.ReplayInAppRemoteDataSource$fetchTabContentResponse$2", f = "ReplayInAppViewModel.kt", l = {338, 339}, m = "invokeSuspend")
public final class Q extends i implements p<G, Continuation<? super MediaApiResponse>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f81972a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f81973b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ B0 f81974c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q(B0 b10, Continuation<? super Q> continuation) {
        super(2, continuation);
        this.f81974c = b10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new Q(this.f81974c, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super MediaApiResponse> continuation) {
        return ((Q) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        Object objC;
        a aVar = a.COROUTINE_SUSPENDED;
        int i10 = this.f81973b;
        if (i10 == 0) {
            r.b(obj);
            B0 b10 = this.f81974c;
            b10.getClass();
            String id2 = b10.getId();
            HashMap map = new HashMap();
            if (b10 instanceof Q0) {
                Object obj2 = t0.f82179a;
                boolean z10 = ((Q0) b10).f81977c;
                map.putAll(H.v(H.s(new Pair("views", z10 ? "top-albums,top-album-by-month,top-artists,top-artist-by-month,top-playlists,top-songs,top-song-by-month,top-stations,top-genres,achieved-and-in-progress-milestones,year-summary-comparison" : "top-albums,top-album-by-month,top-artists,top-artist-by-month,top-playlists,top-songs,top-song-by-month,top-stations,top-genres,achieved-milestones,year-summary-comparison"), new Pair("limit[top-albums]", "10"), new Pair("limit[top-artists]", "10"), new Pair("limit[top-playlists]", "10"), new Pair("limit[top-stations]", "10"), new Pair("limit[top-songs]", "12"), new Pair("limit[top-album-by-month]", "10"), new Pair("limit[top-artist-by-month]", "10"), new Pair("limit[top-song-by-month]", "12"), new Pair("meta", "highlightReel,replayPlaylist")), z10 ? d.a("limit[achieved-and-in-progress-milestones]", "10") : d.a("limit[achieved-milestones]", "10")));
            } else if (b10 instanceof C6690m) {
                Object obj3 = t0.f82179a;
                boolean z11 = ((C6690m) b10).f82106c;
                map.putAll(H.v(H.s(new Pair("views", z11 ? "top-artists,top-songs-for-months,top-albums,achieved-and-in-progress-milestones" : "top-artists,top-songs-for-months,top-albums,achieved-milestones"), new Pair("limit[top-albums]", "10"), new Pair("limit[top-artists]", "10"), new Pair("limit[top-songs-for-months]", "12"), new Pair("meta", "replayPlaylist")), z11 ? d.a("limit[achieved-and-in-progress-milestones]", "10") : d.a("limit[achieved-milestones]", "10")));
            } else {
                if (!(b10 instanceof C6666a)) {
                    throw new n();
                }
                map.putAll(t0.f82180b);
            }
            map.putAll(t0.f82181c);
            InterfaceC6589a mediaApiWithHTTPCache = MediaApiRepositoryHolder.INSTANCE.getMediaApiWithHTTPCache();
            this.f81973b = 1;
            objC = mediaApiWithHTTPCache.c(id2, map, this);
            if (objC != aVar) {
            }
        }
        if (i10 != 1) {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj4 = this.f81972a;
            r.b(obj);
            return obj4;
        }
        r.b(obj);
        objC = obj;
        this.f81972a = objC;
        this.f81973b = 2;
        return E.e((MediaApiResponse) objC, this) == aVar ? aVar : objC;
    }
}
