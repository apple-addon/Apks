package p455w9;

import gk.r;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.mediaapi.network.MediaApiImpl", f = "MediaApiImpl.kt", l = {1218, 1219}, m = "onAuthError")
public final class D1 extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Q f80657a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f80658b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Q f80659c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f80660d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D1(Q q2, c cVar) {
        super(cVar);
        this.f80659c = q2;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f80658b = obj;
        this.f80660d |= Integer.MIN_VALUE;
        r rVar = Q.f80937x;
        return this.f80659c.I0(this);
    }
}
