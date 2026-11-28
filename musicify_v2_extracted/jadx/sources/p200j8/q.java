package p200j8;

import Nj.G;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.repository.MediaApiConcertHubResultsResponse;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.profiles.BaseProfileEpoxyController;
import java.util.HashMap;
import java.util.Objects;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p042bi.H;
import p042bi.o;
import p042bi.v;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;
import p455w9.InterfaceC6589a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.concerts.ConcertRemoteDataSource$fetchConcertHubResponse$2", f = "ConcertRemoteDataSource.kt", l = {40}, m = "invokeSuspend")
public final class q extends i implements p<G, Continuation<? super MediaApiConcertHubResultsResponse>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f60330a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f60331b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Pair<String, String> f60332c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Set<String> f60333d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Set<String> f60334e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f60335f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(String str, Pair<String, String> pair, Set<String> set, Set<String> set2, int i10, Continuation<? super q> continuation) {
        super(2, continuation);
        this.f60331b = str;
        this.f60332c = pair;
        this.f60333d = set;
        this.f60334e = set2;
        this.f60335f = i10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new q(this.f60331b, this.f60332c, this.f60333d, this.f60334e, this.f60335f, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super MediaApiConcertHubResultsResponse> continuation) {
        return ((q) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.COROUTINE_SUSPENDED;
        int i10 = this.f60330a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
            return obj;
        }
        r.b(obj);
        Pair<String, String> pair = this.f60332c;
        if (pair != null) {
            pair.getFirst();
        }
        if (pair != null) {
            pair.getSecond();
        }
        Set<String> set = this.f60333d;
        Objects.toString(set);
        Set setQ0 = v.Q0(this.f60334e);
        Pair pair2 = new Pair("platform", "android");
        Pair pair3 = new Pair("art[url]", "c,f");
        Pair pair4 = new Pair("include[concerts]", v.j0(o.t(Relationship.ARTISTS_RELATIONSHIP_KEY, Relationship.VENUES_RELATIONSHIP_KEY), ",", null, null, null, 62));
        Pair pair5 = new Pair("extend[concerts]", "tickets,eventDataProviders,editorialArtwork,editorialVideo");
        Pair pair6 = new Pair("extend[artists]", "hero");
        int i11 = this.f60335f;
        HashMap mapR = H.r(pair2, pair3, pair4, pair5, pair6, new Pair("limit[concerts-this-week]", String.valueOf(i11)), new Pair("limit[concerts-next-week]", String.valueOf(i11)));
        mapR.put("geoHashLocation", this.f60331b);
        if (pair != null) {
            mapR.put("filter[date]", ((Object) pair.getFirst()) + ".." + ((Object) pair.getSecond()));
            setQ0.remove("concerts-this-week");
            setQ0.remove("concerts-next-week");
            setQ0.remove("more-upcoming-concerts");
        } else {
            setQ0.remove(BaseProfileEpoxyController.ALL_UPCOMING_CONCERTS);
        }
        if (!set.isEmpty()) {
            mapR.put("filter[genre]", v.j0(set, ",", null, null, null, 62));
        }
        mapR.put("containers", v.j0(setQ0, ",", null, null, null, 62));
        InterfaceC6589a mediaApiWithHTTPCache = MediaApiRepositoryHolder.INSTANCE.getMediaApiWithHTTPCache();
        this.f60330a = 1;
        Object objL0 = mediaApiWithHTTPCache.l0(mapR, this);
        return objL0 == aVar ? aVar : objL0;
    }
}
