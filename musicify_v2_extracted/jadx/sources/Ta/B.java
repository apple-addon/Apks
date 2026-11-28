package Ta;

import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.shaders.MetalShaderAnimationManager", f = "MetalShaderAnimationManager.kt", l = {BR.seekBarHorizontalPadding}, m = "waitForAnimationToLaunch")
public final class B extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f21175a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f21176b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C2393s f21177c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f21178d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B(C2393s c2393s, p150gi.c cVar) {
        super(cVar);
        this.f21177c = c2393s;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f21176b = obj;
        this.f21178d |= Integer.MIN_VALUE;
        C2393s c2393s = C2393s.f21386a;
        return this.f21177c.n(0L, null, this);
    }
}
