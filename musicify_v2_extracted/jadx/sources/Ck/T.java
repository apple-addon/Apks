package Ck;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@p150gi.e(c = "sh.calvin.reorderable.ReorderableLazyCollectionState", f = "ReorderableLazyCollection.kt", l = {382}, m = "onDragStart-d-4ec7I$reordable_debug")
public final class T extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public K f2268a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f2269b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public InterfaceC1027l f2270c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public InterfaceC1027l f2271d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f2272e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f2273f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ K<Object> f2274g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2275h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public T(K k10, p150gi.c cVar) {
        super(cVar);
        this.f2274g = k10;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f2273f = obj;
        this.f2275h |= Integer.MIN_VALUE;
        return this.f2274g.g(null, 0L, this);
    }
}
