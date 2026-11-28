package p455w9;

import com.apple.android.music.mediaapi.repository.ErrorResponseFactory;
import kotlin.coroutines.Continuation;
import p150gi.c;
import p150gi.e;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.mediaapi.network.MediaApiImpl", f = "MediaApiImpl.kt", l = {1592, 1593, 1609, 1618, 1644, 1652}, m = "getRecommendationsByModules")
public final class O0 extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public l f80906a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ErrorResponseFactory f80907b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a2 f80908c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f80909d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Exception f80910e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f80911f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f80912g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Q f80913h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f80914j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O0(Q q2, Continuation<? super O0> continuation) {
        super(continuation);
        this.f80913h = q2;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f80912g = obj;
        this.f80914j |= Integer.MIN_VALUE;
        return this.f80913h.S(null, this);
    }
}
