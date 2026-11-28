package p203jb;

import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.storeapi.TokenProvider", f = "TokenProvider.kt", l = {43, 44}, m = "fetchTvMut")
public final class p extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public s f61078a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f61079b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ s f61080c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f61081d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(s sVar, c cVar) {
        super(cVar);
        this.f61080c = sVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f61079b = obj;
        this.f61081d |= Integer.MIN_VALUE;
        return this.f61080c.b(this);
    }
}
