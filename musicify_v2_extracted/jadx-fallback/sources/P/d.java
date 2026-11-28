package P;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.gestures.snapping.SnapFlingBehavior", f = "SnapFlingBehavior.kt", l = {114}, m = "fling", v = 1)
public final class d extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p308oi.l f15201a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f15202b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ P.i f15203c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f15204d;

    public d(P.i r1, p150gi.c r2) {
            r0 = this;
            r0.f15203c = r1
            r0.<init>(r2)
            return
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r3) {
            r2 = this;
            r2.f15202b = r3
            int r3 = r2.f15204d
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r3 | r0
            r2.f15204d = r3
            r3 = 0
            r0 = 0
            P.i r1 = r2.f15203c
            java.lang.Object r2 = r1.d(r3, r0, r3, r2)
            return r2
    }
}
