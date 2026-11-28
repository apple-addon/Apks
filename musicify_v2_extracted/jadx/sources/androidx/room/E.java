package androidx.room;

import C3.X;
import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class E implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f33618a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayDeque<Runnable> f33619b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Runnable f33620c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f33621d;

    public E(Executor executor) {
        kotlin.jvm.internal.l.g(executor, "executor");
        this.f33618a = executor;
        this.f33619b = new ArrayDeque<>();
        this.f33621d = new Object();
    }

    public final void a() {
        synchronized (this.f33621d) {
            try {
                Runnable runnablePoll = this.f33619b.poll();
                Runnable runnable = runnablePoll;
                this.f33620c = runnable;
                if (runnablePoll != null) {
                    this.f33618a.execute(runnable);
                }
                Unit unit = Unit.f62964a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable command) {
        kotlin.jvm.internal.l.g(command, "command");
        synchronized (this.f33621d) {
            try {
                this.f33619b.offer(new X(command, 3, this));
                if (this.f33620c == null) {
                    a();
                }
                Unit unit = Unit.f62964a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
