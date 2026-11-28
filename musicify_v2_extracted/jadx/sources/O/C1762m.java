package O;

/* JADX INFO: renamed from: O.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.gestures.AnchoredDraggableState", f = "AnchoredDraggable.kt", l = {1173}, m = "anchoredDrag", v = 1)
public final class C1762m extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f14085a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1768p<Object> f14086b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f14087c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1762m(C1768p c1768p, p150gi.c cVar) {
        super(cVar);
        this.f14086b = c1768p;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f14085a = obj;
        this.f14087c |= Integer.MIN_VALUE;
        return this.f14086b.a(null, null, null, this);
    }
}
