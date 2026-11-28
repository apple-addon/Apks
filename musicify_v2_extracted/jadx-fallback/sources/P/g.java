package P;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.gestures.snapping.SnapFlingBehavior", f = "SnapFlingBehavior.kt", l = {100}, m = "performFling", v = 1)
public final class g extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f15214a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ P.i f15215b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f15216c;

    public g(P.i r1, p150gi.c r2) {
            r0 = this;
            r0.f15215b = r1
            r0.<init>(r2)
            return
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r3) {
            r2 = this;
            r2.f15214a = r3
            int r3 = r2.f15216c
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r3 | r0
            r2.f15216c = r3
            r3 = 0
            P.i r0 = r2.f15215b
            r1 = 0
            java.lang.Object r2 = r0.b(r1, r3, r1, r2)
            return r2
    }
}
