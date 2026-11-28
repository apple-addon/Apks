package Ta;

import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.shaders.MetalShaderAnimationManager", f = "MetalShaderAnimationManager.kt", l = {BR.text, BR.reaction}, m = "waitForBubbleAnimations")
public final class D extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f21181a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Zj.c f21182b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f21183c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C2393s f21184d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f21185e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D(C2393s c2393s, p150gi.c cVar) {
        super(cVar);
        this.f21184d = c2393s;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f21183c = obj;
        this.f21185e |= Integer.MIN_VALUE;
        C2393s c2393s = C2393s.f21386a;
        return this.f21184d.o(null, this);
    }
}
