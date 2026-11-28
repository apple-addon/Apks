package P;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.gestures.snapping.SnapFlingBehavior", f = "SnapFlingBehavior.kt", l = {114}, m = "fling", v = 1)
public final class d extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p308oi.l f15201a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f15202b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i f15203c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f15204d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(i iVar, p150gi.c cVar) {
        super(cVar);
        this.f15203c = iVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f15202b = obj;
        this.f15204d |= Integer.MIN_VALUE;
        return this.f15203c.d(null, 0.0f, null, this);
    }
}
