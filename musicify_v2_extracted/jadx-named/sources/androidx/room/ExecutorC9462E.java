package androidx.room;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p047C3.RunnableC0509X;

/* JADX INFO: renamed from: androidx.room.E */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class ExecutorC9462E implements Executor {

    /* JADX INFO: renamed from: a */
    public final Executor f34131a;

    /* JADX INFO: renamed from: b */
    public final ArrayDeque<Runnable> f34132b;

    /* JADX INFO: renamed from: c */
    public Runnable f34133c;

    /* JADX INFO: renamed from: d */
    public final Object f34134d;

    public ExecutorC9462E(Executor executor) {
        C19981l.m26525g(executor, "executor");
        this.f34131a = executor;
        this.f34132b = new ArrayDeque<>();
        this.f34134d = new Object();
    }

    /* JADX INFO: renamed from: a */
    public final void m13812a() {
        synchronized (this.f34134d) {
            try {
                Runnable runnablePoll = this.f34132b.poll();
                Runnable runnable = runnablePoll;
                this.f34133c = runnable;
                if (runnablePoll != null) {
                    this.f34131a.execute(runnable);
                }
                Unit unit = Unit.f64582a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable command) {
        C19981l.m26525g(command, "command");
        synchronized (this.f34134d) {
            try {
                this.f34132b.offer(new RunnableC0509X(command, 3, this));
                if (this.f34133c == null) {
                    m13812a();
                }
                Unit unit = Unit.f64582a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
