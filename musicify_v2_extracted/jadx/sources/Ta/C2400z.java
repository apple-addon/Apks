package Ta;

import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: Ta.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.shaders.MetalShaderAnimationManager", f = "MetalShaderAnimationManager.kt", l = {BR.text, BR.isPlaylist, BR.topBody}, m = "transitionBubbleState")
public final class C2400z extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C2393s f21426a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public EnumC2382g f21427b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public EnumC2379d f21428c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public EnumC2382g f21429d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Zj.a f21430e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f21431f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ C2393s f21432g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f21433h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2400z(C2393s c2393s, p150gi.c cVar) {
        super(cVar);
        this.f21432g = c2393s;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f21431f = obj;
        this.f21433h |= Integer.MIN_VALUE;
        C2393s c2393s = C2393s.f21386a;
        return this.f21432g.l(null, null, this);
    }
}
