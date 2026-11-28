package androidx.paging;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j0 extends kotlin.jvm.internal.n implements p308oi.l<n0<Object>, Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p425ui.f f32777a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(p425ui.f fVar) {
        super(1);
        this.f32777a = fVar;
    }

    @Override // p308oi.l
    public final Boolean invoke(n0<Object> n0Var) {
        n0<Object> stash = n0Var;
        kotlin.jvm.internal.l.g(stash, "stash");
        boolean z10 = false;
        for (int i10 : stash.f32826a) {
            if (this.f32777a.g(i10)) {
                z10 = true;
                break;
            }
        }
        return Boolean.valueOf(z10);
    }
}
