package O;

/* JADX INFO: renamed from: O.y0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.gestures.MouseWheelScrollingLogic", f = "MouseWheelScrollable.kt", l = {150}, m = "userScroll", v = 1)
public final class C1786y0 extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f14319a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ O.C1767o0 f14320b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f14321c;

    public C1786y0(O.C1767o0 r1, p150gi.c r2) {
            r0 = this;
            r0.f14320b = r1
            r0.<init>(r2)
            return
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            r1.f14319a = r2
            int r2 = r1.f14321c
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r2 | r0
            r1.f14321c = r2
            O.o0 r2 = r1.f14320b
            r0 = 0
            java.lang.Object r1 = r2.g(r0, r0, r1)
            return r1
    }
}
