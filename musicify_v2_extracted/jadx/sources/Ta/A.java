package Ta;

import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.shaders.MetalShaderAnimationManager", f = "MetalShaderAnimationManager.kt", l = {99, 104, 109, 114, BR.duration, BR.elapsedTimeFormatted, 127, 132}, m = "transitionToEditState")
public final class A extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C2393s f21169a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.apple.android.music.collection.mediaapi.viewmodel.j f21170b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p308oi.a f21171c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f21172d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C2393s f21173e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f21174f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A(C2393s c2393s, p150gi.c cVar) {
        super(cVar);
        this.f21173e = c2393s;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f21172d = obj;
        this.f21174f |= Integer.MIN_VALUE;
        return this.f21173e.m(null, null, this);
    }
}
