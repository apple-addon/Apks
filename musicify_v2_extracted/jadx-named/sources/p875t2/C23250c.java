package p875t2;

import p771n2.C20731e;

/* JADX INFO: renamed from: t2.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23250c {

    /* JADX INFO: renamed from: a */
    public final C20731e.a f77565a;

    /* JADX INFO: renamed from: b */
    public final ExecutorC23262o f77566b;

    public C23250c(C20731e.a aVar, ExecutorC23262o executorC23262o) {
        this.f77565a = aVar;
        this.f77566b = executorC23262o;
    }

    /* JADX INFO: renamed from: a */
    public final void m29549a(C23258k.a aVar) {
        int i10 = aVar.f77592b;
        ExecutorC23262o executorC23262o = this.f77566b;
        C20731e.a aVar2 = this.f77565a;
        if (i10 == 0) {
            executorC23262o.execute(new RunnableC23248a(aVar2, aVar.f77591a));
        } else {
            executorC23262o.execute(new RunnableC23249b(aVar2, i10));
        }
    }
}
