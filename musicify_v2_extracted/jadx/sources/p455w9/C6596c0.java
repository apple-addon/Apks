package p455w9;

import com.apple.android.music.mediaapi.repository.ErrorResponseFactory;
import p150gi.c;
import p150gi.e;
import p308oi.l;

/* JADX INFO: renamed from: w9.c0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.mediaapi.network.MediaApiImpl", f = "MediaApiImpl.kt", l = {1592, 1593, 1609, 1618, 1644, 1652}, m = "getEntity")
public final class C6596c0 extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public l f81284a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ErrorResponseFactory f81285b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a2 f81286c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f81287d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Exception f81288e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f81289f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f81290g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Q f81291h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f81292j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6596c0(Q q2, c cVar) {
        super(cVar);
        this.f81291h = q2;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f81290g = obj;
        this.f81292j |= Integer.MIN_VALUE;
        return this.f81291h.b0(this, null, null, null);
    }
}
