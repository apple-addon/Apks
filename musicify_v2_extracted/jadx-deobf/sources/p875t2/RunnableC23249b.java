package p875t2;

import p758m2.C20565g;
import p771n2.C20731e;

/* JADX INFO: renamed from: t2.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC23249b implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C20731e.a f77563a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f77564b;

    public RunnableC23249b(C20731e.a aVar, int i10) {
        this.f77563a = aVar;
        this.f77564b = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C20565g.c cVar = this.f77563a.f67335a;
        if (cVar != null) {
            cVar.mo27115b(this.f77564b);
        }
    }
}
