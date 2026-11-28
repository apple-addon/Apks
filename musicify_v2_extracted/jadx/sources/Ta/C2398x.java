package Ta;

import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: Ta.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.shaders.MetalShaderAnimationManager", f = "MetalShaderAnimationManager.kt", l = {BR.impressionIds}, m = "handleLoadedTransition")
public final class C2398x extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C2393s f21418a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f21419b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C2393s f21420c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f21421d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2398x(C2393s c2393s, p150gi.c cVar) {
        super(cVar);
        this.f21420c = c2393s;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f21419b = obj;
        this.f21421d |= Integer.MIN_VALUE;
        C2393s c2393s = C2393s.f21386a;
        return this.f21420c.f(this);
    }
}
