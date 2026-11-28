package androidx.lifecycle;

import Nj.C1709l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j0 implements A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AbstractC2922u.b f31571a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AbstractC2922u f31572b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1709l f31573c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<Object> f31574d;

    public j0(AbstractC2922u.b bVar, AbstractC2922u abstractC2922u, C1709l c1709l, p308oi.a aVar) {
        this.f31571a = bVar;
        this.f31572b = abstractC2922u;
        this.f31573c = c1709l;
        this.f31574d = aVar;
    }

    @Override // androidx.lifecycle.A
    public final void i(C c10, AbstractC2922u.a aVar) {
        Object objA;
        AbstractC2922u.a.Companion.getClass();
        AbstractC2922u.a aVarC = AbstractC2922u.a.C0367a.c(this.f31571a);
        C1709l c1709l = this.f31573c;
        AbstractC2922u abstractC2922u = this.f31572b;
        if (aVar != aVarC) {
            if (aVar == AbstractC2922u.a.ON_DESTROY) {
                abstractC2922u.d(this);
                c1709l.resumeWith(p020ai.r.a(new C2926y(null)));
                return;
            }
            return;
        }
        abstractC2922u.d(this);
        try {
            objA = this.f31574d.invoke();
        } catch (Throwable th2) {
            objA = p020ai.r.a(th2);
        }
        c1709l.resumeWith(objA);
    }
}
