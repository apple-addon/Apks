package Ta;

import com.apple.android.music.playback.BR;
import java.util.List;

/* JADX INFO: renamed from: Ta.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.shaders.MetalShaderAnimationManager", f = "MetalShaderAnimationManager.kt", l = {BR.text}, m = "addBubbleAnimations")
public final class C2394t extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public EnumC2382g f21400a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List f21401b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Zj.c f21402c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f21403d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C2393s f21404e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f21405f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2394t(C2393s c2393s, p150gi.c cVar) {
        super(cVar);
        this.f21404e = c2393s;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f21403d = obj;
        this.f21405f |= Integer.MIN_VALUE;
        return this.f21404e.b(null, null, this);
    }
}
