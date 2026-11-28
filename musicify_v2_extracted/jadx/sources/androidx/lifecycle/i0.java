package androidx.lifecycle;

import Re.RunnableC1950m3;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i0 implements p308oi.l<Throwable, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Oj.e f31564a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AbstractC2922u f31565b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j0 f31566c;

    public i0(Oj.e eVar, AbstractC2922u abstractC2922u, j0 j0Var) {
        this.f31564a = eVar;
        this.f31565b = abstractC2922u;
        this.f31566c = j0Var;
    }

    @Override // p308oi.l
    public final Unit invoke(Throwable th2) {
        p108ei.f fVar = p108ei.f.f57341a;
        Oj.e eVar = this.f31564a;
        boolean zO0 = eVar.o0(fVar);
        j0 j0Var = this.f31566c;
        AbstractC2922u abstractC2922u = this.f31565b;
        if (zO0) {
            eVar.c0(fVar, new RunnableC1950m3(abstractC2922u, 1, j0Var));
        } else {
            abstractC2922u.d(j0Var);
        }
        return Unit.f62964a;
    }
}
