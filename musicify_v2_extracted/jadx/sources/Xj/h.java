package Xj;

import H.C1151a;
import Nj.K;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class h extends g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Runnable f26487c;

    public h(Runnable runnable, long j10, boolean z10) {
        super(j10, z10);
        this.f26487c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f26487c.run();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Task[");
        Runnable runnable = this.f26487c;
        sb2.append(runnable.getClass().getSimpleName());
        sb2.append('@');
        sb2.append(K.e(runnable));
        sb2.append(", ");
        sb2.append(this.f26485a);
        sb2.append(", ");
        return C1151a.f(sb2, this.f26486b ? "Blocking" : "Non-blocking", ']');
    }
}
