package Ck;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@p150gi.e(c = "sh.calvin.reorderable.ReorderableLazyCollectionState", f = "ReorderableLazyCollection.kt", l = {508, 576}, m = "moveDraggingItemToEnd")
public final class L extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public K f2242a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public u0.a f2243b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f2244c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ K<Object> f2245d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2246e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L(K k10, p150gi.c cVar) {
        super(cVar);
        this.f2245d = k10;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f2244c = obj;
        this.f2246e |= Integer.MIN_VALUE;
        return K.a(this.f2245d, null, this);
    }
}
