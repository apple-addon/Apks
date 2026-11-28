package Zf;

import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class s implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Executor f28432a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i.a f28433b;

    public s(Executor executor, i.a aVar) {
        this.f28432a = executor;
        this.f28433b = aVar;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        try {
            this.f28432a.execute(runnable);
        } catch (RejectedExecutionException e10) {
            this.f28433b.m(e10);
        }
    }
}
