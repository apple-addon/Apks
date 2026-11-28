package O;

import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: O.y0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.gestures.MouseWheelScrollingLogic", f = "MouseWheelScrollable.kt", l = {BR.friendsSetting}, m = "userScroll", v = 1)
public final class C1786y0 extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f14319a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1767o0 f14320b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f14321c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1786y0(C1767o0 c1767o0, p150gi.c cVar) {
        super(cVar);
        this.f14320b = c1767o0;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f14319a = obj;
        this.f14321c |= Integer.MIN_VALUE;
        return this.f14320b.g(null, null, this);
    }
}
