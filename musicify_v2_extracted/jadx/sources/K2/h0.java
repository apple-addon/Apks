package K2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.datastore.core.SingleProcessCoordinator", f = "SingleProcessCoordinator.kt", l = {66, 41}, m = "lock")
public final class h0<T> extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f10008a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Zj.c f10009b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f10010c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j0 f10011d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f10012e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(j0 j0Var, p150gi.c cVar) {
        super(cVar);
        this.f10011d = j0Var;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f10010c = obj;
        this.f10012e |= Integer.MIN_VALUE;
        return this.f10011d.c(null, this);
    }
}
