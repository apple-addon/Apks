package androidx.work.impl.utils;

import java.util.ArrayDeque;
import java.util.concurrent.ExecutorService;
import p443V5.InterfaceExecutorC7044a;

/* JADX INFO: renamed from: androidx.work.impl.utils.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9569m implements InterfaceExecutorC7044a {

    /* JADX INFO: renamed from: b */
    public final ExecutorService f34625b;

    /* JADX INFO: renamed from: c */
    public Runnable f34626c;

    /* JADX INFO: renamed from: a */
    public final ArrayDeque<a> f34624a = new ArrayDeque<>();

    /* JADX INFO: renamed from: d */
    public final Object f34627d = new Object();

    /* JADX INFO: renamed from: androidx.work.impl.utils.m$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a implements Runnable {

        /* JADX INFO: renamed from: a */
        public final C9569m f34628a;

        /* JADX INFO: renamed from: b */
        public final Runnable f34629b;

        public a(C9569m c9569m, Runnable runnable) {
            this.f34628a = c9569m;
            this.f34629b = runnable;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                this.f34629b.run();
                synchronized (this.f34628a.f34627d) {
                    this.f34628a.m13956a();
                }
            } catch (Throwable th2) {
                synchronized (this.f34628a.f34627d) {
                    this.f34628a.m13956a();
                    throw th2;
                }
            }
        }
    }

    public C9569m(ExecutorService executorService) {
        this.f34625b = executorService;
    }

    /* JADX INFO: renamed from: a */
    public final void m13956a() {
        a aVarPoll = this.f34624a.poll();
        this.f34626c = aVarPoll;
        if (aVarPoll != null) {
            this.f34625b.execute(aVarPoll);
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        synchronized (this.f34627d) {
            try {
                this.f34624a.add(new a(this, runnable));
                if (this.f34626c == null) {
                    m13956a();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
