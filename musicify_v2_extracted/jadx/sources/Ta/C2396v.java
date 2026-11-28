package Ta;

import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: Ta.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.shaders.MetalShaderAnimationManager", f = "MetalShaderAnimationManager.kt", l = {BR.isCollaborative, BR.isDigitalMaster}, m = "handleCancelTransition")
public final class C2396v extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C2393s f21410a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f21411b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C2393s f21412c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f21413d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2396v(C2393s c2393s, p150gi.c cVar) {
        super(cVar);
        this.f21412c = c2393s;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f21411b = obj;
        this.f21413d |= Integer.MIN_VALUE;
        return this.f21412c.d(null, this);
    }
}
