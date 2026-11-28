package p710j8;

import ai.C8541r;
import bi.C10056H;
import bi.C10076o;
import bi.C10083v;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.repository.MediaApiConcertHubResultsResponse;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;
import p929w9.InterfaceC24474a;

/* JADX INFO: renamed from: j8.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.concerts.ConcertRemoteDataSource$fetchConcertHubRoomResponse$2", m24904f = "ConcertRemoteDataSource.kt", m24905l = {60}, m24906m = "invokeSuspend")
public final class C19355r extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super MediaApiConcertHubResultsResponse>, Object> {

    /* JADX INFO: renamed from: a */
    public int f61907a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f61908b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f61909c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Map<String, String> f61910d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19355r(Map map, String str, String str2, Continuation continuation) {
        super(2, continuation);
        this.f61908b = str;
        this.f61909c = str2;
        this.f61910d = map;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C19355r(this.f61910d, this.f61908b, this.f61909c, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super MediaApiConcertHubResultsResponse> continuation) {
        return ((C19355r) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f61907a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            return obj;
        }
        C8541r.m11034b(obj);
        LinkedHashMap linkedHashMapM14321B = C10056H.m14321B(this.f61910d);
        String containerId = this.f61909c;
        C19981l.m26525g(containerId, "containerId");
        HashMap mapM14323r = C10056H.m14323r(new Pair("platform", "android"), new Pair("art[url]", "c,f"), new Pair("include[concerts]", C10083v.m14454j0(C10076o.m14390t(Relationship.ARTISTS_RELATIONSHIP_KEY, Relationship.VENUES_RELATIONSHIP_KEY), ",", null, null, null, 62)), new Pair("extend[concerts]", "tickets,eventDataProviders,editorialArtwork,editorialVideo"), new Pair("extend[artists]", "hero"), new Pair("containers", containerId));
        String str = this.f61908b;
        if (str != null) {
            mapM14323r.put("geoHashLocation", str);
        }
        linkedHashMapM14321B.putAll(mapM14323r);
        InterfaceC24474a mediaApiWithHTTPCache = MediaApiRepositoryHolder.INSTANCE.getMediaApiWithHTTPCache();
        this.f61907a = 1;
        Object objMo30621l0 = mediaApiWithHTTPCache.mo30621l0(linkedHashMapM14321B, this);
        return objMo30621l0 == enumC18475a ? enumC18475a : objMo30621l0;
    }
}
