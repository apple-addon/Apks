package P;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.gestures.snapping.SnapFlingBehavior", f = "SnapFlingBehavior.kt", l = {174}, m = "tryApproach", v = 1)
public final class h extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f15217a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ P.i f15218b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f15219c;

    public h(P.i r1, p150gi.c r2) {
            r0 = this;
            r0.f15218b = r1
            r0.<init>(r2)
            return
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            r6 = this;
            r6.f15217a = r7
            int r7 = r6.f15219c
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r7 | r0
            r6.f15219c = r7
            r1 = 0
            r2 = 0
            P.i r0 = r6.f15218b
            r3 = 0
            r4 = 0
            r5 = r6
            java.lang.Object r6 = P.i.c(r0, r1, r2, r3, r4, r5)
            return r6
    }
}
