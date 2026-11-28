package p200j8;

import Nj.G;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.repository.MediaApiConcertHubResultsResponse;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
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
@e(c = "com.apple.android.music.concerts.ConcertRemoteDataSource$fetchConcertHubRoomResponse$2", f = "ConcertRemoteDataSource.kt", l = {60}, m = "invokeSuspend")
public final class r extends i implements p<G, Continuation<? super MediaApiConcertHubResultsResponse>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f60336a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f60337b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f60338c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Map<String, String> f60339d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(Map map, String str, String str2, Continuation continuation) {
        super(2, continuation);
        this.f60337b = str;
        this.f60338c = str2;
        this.f60339d = map;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new r(this.f60339d, this.f60337b, this.f60338c, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super MediaApiConcertHubResultsResponse> continuation) {
        return ((r) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.COROUTINE_SUSPENDED;
        int i10 = this.f60336a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
            return obj;
        }
        p020ai.r.b(obj);
        LinkedHashMap linkedHashMapB = H.B(this.f60339d);
        String containerId = this.f60338c;
        l.g(containerId, "containerId");
        HashMap mapR = H.r(new Pair("platform", "android"), new Pair("art[url]", "c,f"), new Pair("include[concerts]", v.j0(o.t(Relationship.ARTISTS_RELATIONSHIP_KEY, Relationship.VENUES_RELATIONSHIP_KEY), ",", null, null, null, 62)), new Pair("extend[concerts]", "tickets,eventDataProviders,editorialArtwork,editorialVideo"), new Pair("extend[artists]", "hero"), new Pair("containers", containerId));
        String str = this.f60337b;
        if (str != null) {
            mapR.put("geoHashLocation", str);
        }
        linkedHashMapB.putAll(mapR);
        InterfaceC6589a mediaApiWithHTTPCache = MediaApiRepositoryHolder.INSTANCE.getMediaApiWithHTTPCache();
        this.f60336a = 1;
        Object objL0 = mediaApiWithHTTPCache.l0(linkedHashMapB, this);
        return objL0 == aVar ? aVar : objL0;
    }
}
