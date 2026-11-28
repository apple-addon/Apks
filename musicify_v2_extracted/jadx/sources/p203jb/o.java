package p203jb;

import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.storeapi.TokenProvider", f = "TokenProvider.kt", l = {37, 38}, m = "fetchMusicMut")
public final class o extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f61075a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s f61076b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f61077c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(s sVar, c cVar) {
        super(cVar);
        this.f61076b = sVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f61075a = obj;
        this.f61077c |= Integer.MIN_VALUE;
        return this.f61076b.a(this);
    }
}
