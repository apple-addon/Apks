package K2;

/* JADX INFO: renamed from: K2.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.datastore.core.DataStoreImpl", f = "DataStoreImpl.kt", l = {544}, m = "decrementCollector")
public final class C1588p extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C1585m f10081a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Zj.c f10082b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f10083c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C1585m<Object> f10084d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f10085e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1588p(C1585m c1585m, p150gi.c cVar) {
        super(cVar);
        this.f10084d = c1585m;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f10083c = obj;
        this.f10085e |= Integer.MIN_VALUE;
        return C1585m.b(this.f10084d, this);
    }
}
