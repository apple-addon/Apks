package K2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.datastore.core.RunOnce", f = "DataStoreImpl.kt", l = {544, 497}, m = "runIfNeeded")
public final class c0 extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Aj.C f9975a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Zj.a f9976b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f9977c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Aj.C f9978d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9979e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(Aj.C c10, p150gi.c cVar) {
        super(cVar);
        this.f9978d = c10;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f9977c = obj;
        this.f9979e |= Integer.MIN_VALUE;
        return this.f9978d.i(this);
    }
}
