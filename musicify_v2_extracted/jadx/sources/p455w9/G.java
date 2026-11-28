package p455w9;

import com.apple.android.music.mediaapi.repository.ErrorResponseFactory;
import kotlin.coroutines.Continuation;
import p150gi.c;
import p150gi.e;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.mediaapi.network.MediaApiImpl", f = "MediaApiImpl.kt", l = {1592, 1593, 1609, 1618, 1644, 1652}, m = "getArtistDefaultPlayableContent")
public final class G extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public l f80711a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ErrorResponseFactory f80712b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a2 f80713c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f80714d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Exception f80715e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f80716f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f80717g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Q f80718h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f80719j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G(Q q2, Continuation<? super G> continuation) {
        super(continuation);
        this.f80718h = q2;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f80717g = obj;
        this.f80719j |= Integer.MIN_VALUE;
        return this.f80718h.g(null, this);
    }
}
