package p456wa;

import Nj.G;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.r;
import p042bi.H;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;
import p455w9.InterfaceC6589a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.replayinapp.ReplayInAppRemoteDataSource$fetchTabResponse$2", f = "ReplayInAppViewModel.kt", l = {317}, m = "invokeSuspend")
public final class S extends i implements p<G, Continuation<? super MediaApiResponse>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f81980a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f81981b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public S(String str, Continuation<? super S> continuation) {
        super(2, continuation);
        this.f81981b = str;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new S(this.f81981b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super MediaApiResponse> continuation) {
        return ((S) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.COROUTINE_SUSPENDED;
        int i10 = this.f81980a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
            return obj;
        }
        r.b(obj);
        InterfaceC6589a mediaApiWithHTTPCache = MediaApiRepositoryHolder.INSTANCE.getMediaApiWithHTTPCache();
        Object obj2 = t0.f82179a;
        String year = this.f81981b;
        l.g(year, "year");
        Map mapS = H.s(new Pair("fields[music-summaries]", "month,year,period,description,listenTimeInMinutes,name"), new Pair("year", year), new Pair("period", "month"), new Pair("omit[resource]", "autos"), new Pair("with", "emptyMonths"), new Pair("timezone", t0.a()));
        this.f81980a = 1;
        Object objJ = mediaApiWithHTTPCache.j(mapS, this);
        return objJ == aVar ? aVar : objJ;
    }
}
