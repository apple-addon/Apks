package Nj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class X implements java.util.concurrent.Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Nj.C f13593a;

    public X(Nj.C r1) {
            r0 = this;
            r0.<init>()
            r0.f13593a = r1
            return
    }

    @Override // java.util.concurrent.Executor
    public final void execute(java.lang.Runnable r3) {
            r2 = this;
            ei.f r0 = p108ei.f.f57341a
            Nj.C r2 = r2.f13593a
            boolean r1 = Uj.C2509h.c(r2, r0)
            if (r1 == 0) goto Le
            Uj.C2509h.b(r2, r0, r3)
            return
        Le:
            r3.run()
            return
    }

    public final java.lang.String toString() {
            r0 = this;
            Nj.C r0 = r0.f13593a
            java.lang.String r0 = r0.toString()
            return r0
    }
}
