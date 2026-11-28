package K2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.datastore.core.SingleProcessCoordinator", f = "SingleProcessCoordinator.kt", l = {50}, m = "tryLock")
public final class i0<T> extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Zj.c f10013a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f10014b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f10015c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j0 f10016d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f10017e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(j0 j0Var, p150gi.c cVar) {
        super(cVar);
        this.f10016d = j0Var;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f10015c = obj;
        this.f10017e |= Integer.MIN_VALUE;
        return this.f10016d.d(null, this);
    }
}
