package p710j8;

import ai.C8541r;
import bi.C10056H;
import bi.C10076o;
import bi.C10083v;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.repository.MediaApiConcertHubResultsResponse;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.profiles.BaseProfileEpoxyController;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.HashMap;
import java.util.Objects;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;
import p929w9.InterfaceC24474a;

/* JADX INFO: renamed from: j8.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.concerts.ConcertRemoteDataSource$fetchConcertHubResponse$2", m24904f = "ConcertRemoteDataSource.kt", m24905l = {40}, m24906m = "invokeSuspend")
public final class C19354q extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super MediaApiConcertHubResultsResponse>, Object> {

    /* JADX INFO: renamed from: a */
    public int f61901a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f61902b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Pair<String, String> f61903c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Set<String> f61904d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Set<String> f61905e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f61906f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19354q(String str, Pair<String, String> pair, Set<String> set, Set<String> set2, int i10, Continuation<? super C19354q> continuation) {
        super(2, continuation);
        this.f61902b = str;
        this.f61903c = pair;
        this.f61904d = set;
        this.f61905e = set2;
        this.f61906f = i10;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C19354q(this.f61902b, this.f61903c, this.f61904d, this.f61905e, this.f61906f, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super MediaApiConcertHubResultsResponse> continuation) {
        return ((C19354q) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f61901a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            return obj;
        }
        C8541r.m11034b(obj);
        Pair<String, String> pair = this.f61903c;
        if (pair != null) {
            pair.getFirst();
        }
        if (pair != null) {
            pair.getSecond();
        }
        Set<String> set = this.f61904d;
        Objects.toString(set);
        Set setM14431Q0 = C10083v.m14431Q0(this.f61905e);
        Pair pair2 = new Pair("platform", "android");
        Pair pair3 = new Pair("art[url]", "c,f");
        Pair pair4 = new Pair("include[concerts]", C10083v.m14454j0(C10076o.m14390t(Relationship.ARTISTS_RELATIONSHIP_KEY, Relationship.VENUES_RELATIONSHIP_KEY), ",", null, null, null, 62));
        Pair pair5 = new Pair("extend[concerts]", "tickets,eventDataProviders,editorialArtwork,editorialVideo");
        Pair pair6 = new Pair("extend[artists]", "hero");
        int i11 = this.f61906f;
        HashMap mapM14323r = C10056H.m14323r(pair2, pair3, pair4, pair5, pair6, new Pair("limit[concerts-this-week]", String.valueOf(i11)), new Pair("limit[concerts-next-week]", String.valueOf(i11)));
        mapM14323r.put("geoHashLocation", this.f61902b);
        if (pair != null) {
            mapM14323r.put("filter[date]", ((Object) pair.getFirst()) + ".." + ((Object) pair.getSecond()));
            setM14431Q0.remove("concerts-this-week");
            setM14431Q0.remove("concerts-next-week");
            setM14431Q0.remove("more-upcoming-concerts");
        } else {
            setM14431Q0.remove(BaseProfileEpoxyController.ALL_UPCOMING_CONCERTS);
        }
        if (!set.isEmpty()) {
            mapM14323r.put("filter[genre]", C10083v.m14454j0(set, ",", null, null, null, 62));
        }
        mapM14323r.put("containers", C10083v.m14454j0(setM14431Q0, ",", null, null, null, 62));
        InterfaceC24474a mediaApiWithHTTPCache = MediaApiRepositoryHolder.INSTANCE.getMediaApiWithHTTPCache();
        this.f61901a = 1;
        Object objMo30621l0 = mediaApiWithHTTPCache.mo30621l0(mapM14323r, this);
        return objMo30621l0 == enumC18475a ? enumC18475a : objMo30621l0;
    }
}
