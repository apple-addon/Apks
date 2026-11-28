package T4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.paging.SingleRunner", f = "SingleRunner.kt", l = {49}, m = "runInIsolation")
public final class u0 extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public r0 f21103a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f21104b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ r0 f21105c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f21106d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(r0 r0Var, p150gi.c cVar) {
        super(cVar);
        this.f21105c = r0Var;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f21104b = obj;
        this.f21106d |= Integer.MIN_VALUE;
        return this.f21105c.a(0, null, this);
    }
}
