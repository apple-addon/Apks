package p456wa;

import Nj.G;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.util.Log;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p042bi.y;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;
import p455w9.InterfaceC6589a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.replayinapp.ReplayShareRemoteDataSource$fetchShareAssets$2", f = "ReplayShareViewModel.kt", l = {BR.explicit}, m = "invokeSuspend")
public final class z0 extends i implements p<G, Continuation<? super MediaApiResponse>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f82203a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f82204b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f82205c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f82206d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f82207e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f82208f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f82209g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(String str, String str2, String str3, String str4, String str5, String str6, Continuation<? super z0> continuation) {
        super(2, continuation);
        this.f82204b = str;
        this.f82205c = str2;
        this.f82206d = str3;
        this.f82207e = str4;
        this.f82208f = str5;
        this.f82209g = str6;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new z0(this.f82204b, this.f82205c, this.f82206d, this.f82207e, this.f82208f, this.f82209g, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super MediaApiResponse> continuation) {
        return ((z0) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.COROUTINE_SUSPENDED;
        int i10 = this.f82203a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
            return obj;
        }
        r.b(obj);
        StringBuilder sb2 = new StringBuilder("fetch share asset response: id: ");
        String str = this.f82204b;
        sb2.append(str);
        sb2.append(", assetKind: ");
        sb2.append(this.f82205c);
        sb2.append(", backgroundColorScheme: ");
        sb2.append(this.f82206d);
        sb2.append(", colorTheme: ");
        sb2.append(this.f82207e);
        Log.d("A0", sb2.toString());
        InterfaceC6589a mediaApiWithHTTPCache = MediaApiRepositoryHolder.INSTANCE.getMediaApiWithHTTPCache();
        this.f82203a = 1;
        Object objN = mediaApiWithHTTPCache.n(str, this.f82205c, this.f82208f, this.f82206d, this.f82209g, this.f82207e, y.f36259a, this);
        return objN == aVar ? aVar : objN;
    }
}
