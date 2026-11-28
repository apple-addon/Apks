package p203jb;

import com.apple.android.music.playback.BR;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.storeapi.AuthenticationCoordinator", f = "AuthenticationCoordinator.kt", l = {BR.heroArtwork}, m = "showCreateLoginChoiceDialog")
public final class g extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f61045a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a f61046b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f61047c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(a aVar, c cVar) {
        super(cVar);
        this.f61046b = aVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f61045a = obj;
        this.f61047c |= Integer.MIN_VALUE;
        return this.f61046b.f(this);
    }
}
