package p455w9;

import com.apple.android.music.mediaapi.repository.ErrorResponseFactory;
import p150gi.c;
import p150gi.e;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.mediaapi.network.MediaApiImpl", f = "MediaApiImpl.kt", l = {1592, 1593, 1609, 1618, 1644, 1652}, m = "getConcert")
public final class M extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public l f80852a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ErrorResponseFactory f80853b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a2 f80854c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f80855d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Exception f80856e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f80857f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f80858g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Q f80859h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f80860j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M(Q q2, c cVar) {
        super(cVar);
        this.f80859h = q2;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f80858g = obj;
        this.f80860j |= Integer.MIN_VALUE;
        return this.f80859h.I(this, null, null);
    }
}
