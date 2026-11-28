package p496Xj;

import p150H.C1787a;
import p292Nj.C4060K;

/* JADX INFO: renamed from: Xj.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7863h extends AbstractRunnableC7862g {

    /* JADX INFO: renamed from: c */
    public final Runnable f26841c;

    public C7863h(Runnable runnable, long j10, boolean z10) {
        super(j10, z10);
        this.f26841c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f26841c.run();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Task[");
        Runnable runnable = this.f26841c;
        sb2.append(runnable.getClass().getSimpleName());
        sb2.append('@');
        sb2.append(C4060K.m6153e(runnable));
        sb2.append(", ");
        sb2.append(this.f26839a);
        sb2.append(", ");
        return C1787a.m3020f(sb2, this.f26840b ? "Blocking" : "Non-blocking", ']');
    }
}
