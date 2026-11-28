package p455w9;

import com.apple.android.music.mediaapi.repository.ErrorResponseFactory;
import p150gi.c;
import p150gi.e;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.mediaapi.network.MediaApiImpl", f = "MediaApiImpl.kt", l = {1592, 1593, 1609, 1618, 1644, 1652}, m = "searchAutocomplete")
public final class N1 extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public l f80888a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ErrorResponseFactory f80889b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a2 f80890c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f80891d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Exception f80892e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f80893f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f80894g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Q f80895h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f80896j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public N1(Q q2, c cVar) {
        super(cVar);
        this.f80895h = q2;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f80894g = obj;
        this.f80896j |= Integer.MIN_VALUE;
        return this.f80895h.q(this, null, null, null);
    }
}
