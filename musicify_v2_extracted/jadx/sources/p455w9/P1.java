package p455w9;

import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.mediaapi.network.MediaApiImpl", f = "MediaApiImpl.kt", l = {1239, 1240, 1253, 1255, 1262}, m = "shouldRetryApiCall")
public final class P1 extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Q f80933a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f80934b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Q f80935c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f80936d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public P1(Q q2, c cVar) {
        super(cVar);
        this.f80935c = q2;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f80934b = obj;
        this.f80936d |= Integer.MIN_VALUE;
        return this.f80935c.M0(0, this);
    }
}
