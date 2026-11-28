package O;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.gestures.DragGestureNode", f = "Draggable.kt", l = {667}, m = "processDragCancel", v = 1)
public final class U extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f13888a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ T f13889b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f13890c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U(T t9, p150gi.c cVar) {
        super(cVar);
        this.f13889b = t9;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f13888a = obj;
        this.f13890c |= Integer.MIN_VALUE;
        return T.u2(this.f13889b, this);
    }
}
