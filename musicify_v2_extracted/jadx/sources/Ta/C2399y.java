package Ta;

/* JADX INFO: renamed from: Ta.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.shaders.MetalShaderAnimationManager", f = "MetalShaderAnimationManager.kt", l = {407}, m = "pauseBgForSpecifiedDuration")
public final class C2399y extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C2393s f21422a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f21423b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C2393s f21424c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f21425d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2399y(C2393s c2393s, p150gi.c cVar) {
        super(cVar);
        this.f21424c = c2393s;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f21423b = obj;
        this.f21425d |= Integer.MIN_VALUE;
        return C2393s.a(this.f21424c, 0L, this);
    }
}
