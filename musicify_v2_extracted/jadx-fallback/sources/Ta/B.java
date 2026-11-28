package Ta;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.shaders.MetalShaderAnimationManager", f = "MetalShaderAnimationManager.kt", l = {374}, m = "waitForAnimationToLaunch")
public final class B extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f21175a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f21176b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Ta.C2393s f21177c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f21178d;

    public B(Ta.C2393s r1, p150gi.c r2) {
            r0 = this;
            r0.f21177c = r1
            r0.<init>(r2)
            return
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            r3 = this;
            r3.f21176b = r4
            int r4 = r3.f21178d
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r4 | r0
            r3.f21178d = r4
            Ta.s r4 = Ta.C2393s.f21386a
            r0 = 0
            r4 = 0
            Ta.s r2 = r3.f21177c
            java.lang.Object r3 = r2.n(r0, r4, r3)
            return r3
    }
}
