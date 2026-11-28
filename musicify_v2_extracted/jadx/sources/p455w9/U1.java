package p455w9;

import com.apple.android.music.mediaapi.repository.ErrorResponseFactory;
import p150gi.c;
import p150gi.e;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.mediaapi.network.MediaApiImpl", f = "MediaApiImpl.kt", l = {1592, 1593, 1609, 1618, 1644, 1652}, m = "updateSharedPlaylists")
public final class U1 extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public l f81117a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ErrorResponseFactory f81118b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a2 f81119c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f81120d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Exception f81121e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f81122f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f81123g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Q f81124h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f81125j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U1(Q q2, c cVar) {
        super(cVar);
        this.f81124h = q2;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f81123g = obj;
        this.f81125j |= Integer.MIN_VALUE;
        return this.f81124h.h0(null, this);
    }
}
