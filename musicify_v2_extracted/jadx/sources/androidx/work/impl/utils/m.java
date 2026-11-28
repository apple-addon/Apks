package androidx.work.impl.utils;

import java.util.ArrayDeque;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class m implements V5.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ExecutorService f34104b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Runnable f34105c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayDeque<a> f34103a = new ArrayDeque<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f34106d = new Object();

    /* JADX INFO: compiled from: MusicApp */
    public static class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final m f34107a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Runnable f34108b;

        public a(m mVar, Runnable runnable) {
            this.f34107a = mVar;
            this.f34108b = runnable;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                this.f34108b.run();
                synchronized (this.f34107a.f34106d) {
                    this.f34107a.a();
                }
            } catch (Throwable th2) {
                synchronized (this.f34107a.f34106d) {
                    this.f34107a.a();
                    throw th2;
                }
            }
        }
    }

    public m(ExecutorService executorService) {
        this.f34104b = executorService;
    }

    public final void a() {
        a aVarPoll = this.f34103a.poll();
        this.f34105c = aVarPoll;
        if (aVarPoll != null) {
            this.f34104b.execute(aVarPoll);
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        synchronized (this.f34106d) {
            try {
                this.f34103a.add(new a(this, runnable));
                if (this.f34105c == null) {
                    a();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
