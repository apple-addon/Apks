package O;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.gestures.DragGestureNode", f = "Draggable.kt", l = {649, 652}, m = "processDragStart", v = 1)
public final class V extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public F.c f13896a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Q.b f13897b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f13898c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ T f13899d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f13900e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public V(T t9, p150gi.c cVar) {
        super(cVar);
        this.f13899d = t9;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f13898c = obj;
        this.f13900e |= Integer.MIN_VALUE;
        return T.v2(this.f13899d, null, this);
    }
}
