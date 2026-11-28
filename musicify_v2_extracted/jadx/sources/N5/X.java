package N5;

import androidx.work.WorkerParameters;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class X {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C1665p f13003a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final V5.b f13004b;

    public X(C1665p processor, V5.b workTaskExecutor) {
        kotlin.jvm.internal.l.g(processor, "processor");
        kotlin.jvm.internal.l.g(workTaskExecutor, "workTaskExecutor");
        this.f13003a = processor;
        this.f13004b = workTaskExecutor;
    }

    public final void a(C1670v workSpecId, WorkerParameters.a aVar) {
        kotlin.jvm.internal.l.g(workSpecId, "workSpecId");
        this.f13004b.c(new W(this, workSpecId, aVar, 0));
    }

    public final void b(C1670v workSpecId, int i10) {
        kotlin.jvm.internal.l.g(workSpecId, "workSpecId");
        this.f13004b.c(new androidx.work.impl.utils.o(this.f13003a, workSpecId, false, i10));
    }
}
