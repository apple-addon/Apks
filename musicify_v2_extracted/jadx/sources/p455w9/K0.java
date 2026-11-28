package p455w9;

import com.apple.android.music.mediaapi.repository.ErrorResponseFactory;
import p150gi.c;
import p150gi.e;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.mediaapi.network.MediaApiImpl", f = "MediaApiImpl.kt", l = {1592, 1593, 1609, 1618, 1644, 1652}, m = "getRecentlyPlayedTracks")
public final class K0 extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public l f80815a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ErrorResponseFactory f80816b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a2 f80817c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f80818d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Exception f80819e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f80820f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f80821g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Q f80822h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f80823j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public K0(Q q2, c cVar) {
        super(cVar);
        this.f80822h = q2;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f80821g = obj;
        this.f80823j |= Integer.MIN_VALUE;
        return this.f80822h.k(null, this);
    }
}
