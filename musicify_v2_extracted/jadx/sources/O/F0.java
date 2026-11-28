package O;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.gestures.PressGestureScopeImpl", f = "TapGestureDetector.kt", l = {527}, m = "reset", v = 1)
public final class F0 extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f13745a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ H0 f13746b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f13747c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F0(H0 h3, p150gi.c cVar) {
        super(cVar);
        this.f13746b = h3;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f13745a = obj;
        this.f13747c |= Integer.MIN_VALUE;
        return this.f13746b.f(this);
    }
}
