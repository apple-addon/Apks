package O;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.gestures.PressGestureScopeImpl", f = "TapGestureDetector.kt", l = {527}, m = "reset", v = 1)
public final class F0 extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f13745a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ O.H0 f13746b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f13747c;

    public F0(O.H0 r1, p150gi.c r2) {
            r0 = this;
            r0.f13746b = r1
            r0.<init>(r2)
            return
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            r1.f13745a = r2
            int r2 = r1.f13747c
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r2 | r0
            r1.f13747c = r2
            O.H0 r2 = r1.f13746b
            java.lang.Object r1 = r2.f(r1)
            return r1
    }
}
