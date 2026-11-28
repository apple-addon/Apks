package O;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.gestures.DragGestureNode", f = "Draggable.kt", l = {659}, m = "processDragStop", v = 1)
public final class W extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public F.d f13907a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f13908b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ T f13909c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f13910d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public W(T t9, p150gi.c cVar) {
        super(cVar);
        this.f13909c = t9;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f13908b = obj;
        this.f13910d |= Integer.MIN_VALUE;
        return T.w2(this.f13909c, null, this);
    }
}
