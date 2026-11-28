package O;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.gestures.PressGestureScopeImpl", f = "TapGestureDetector.kt", l = {540}, m = "tryAwaitRelease", v = 1)
public final class G0 extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f13749a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ H0 f13750b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f13751c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G0(H0 h3, p150gi.c cVar) {
        super(cVar);
        this.f13750b = h3;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f13749a = obj;
        this.f13751c |= Integer.MIN_VALUE;
        return this.f13750b.m0(this);
    }
}
