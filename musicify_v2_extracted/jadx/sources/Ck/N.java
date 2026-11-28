package Ck;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@p150gi.e(c = "sh.calvin.reorderable.ReorderableLazyCollectionState", f = "ReorderableLazyCollection.kt", l = {846, 635, 643, 651}, m = "moveItems")
public final class N extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public K f2251a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f2252b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public InterfaceC1027l f2253c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Zj.a f2254d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f2255e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ K<Object> f2256f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f2257g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public N(K k10, p150gi.c cVar) {
        super(cVar);
        this.f2256f = k10;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f2255e = obj;
        this.f2257g |= Integer.MIN_VALUE;
        return K.b(this.f2256f, null, null, this);
    }
}
