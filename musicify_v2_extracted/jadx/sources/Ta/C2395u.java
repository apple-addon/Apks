package Ta;

import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: Ta.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.shaders.MetalShaderAnimationManager", f = "MetalShaderAnimationManager.kt", l = {BR.text}, m = "cleanupCompletedAnimations")
public final class C2395u extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Zj.c f21406a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f21407b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C2393s f21408c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f21409d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2395u(C2393s c2393s, p150gi.c cVar) {
        super(cVar);
        this.f21408c = c2393s;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f21407b = obj;
        this.f21409d |= Integer.MIN_VALUE;
        return this.f21408c.c(this);
    }
}
