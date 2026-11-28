package O;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.gestures.DragGestureNode", f = "Draggable.kt", l = {659}, m = "processDragStop", v = 1)
public final class W extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public O.F.d f13907a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f13908b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ O.T f13909c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f13910d;

    public W(O.T r1, p150gi.c r2) {
            r0 = this;
            r0.f13909c = r1
            r0.<init>(r2)
            return
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            r1.f13908b = r2
            int r2 = r1.f13910d
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r2 | r0
            r1.f13910d = r2
            O.T r2 = r1.f13909c
            r0 = 0
            java.lang.Object r1 = O.T.w2(r2, r0, r1)
            return r1
    }
}
