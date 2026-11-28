package Re;

import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class P0<V> extends FutureTask<V> implements Comparable<P0<V>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f17551a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f17552b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f17553c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ O0 f17554d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public P0(O0 o10, Runnable runnable, boolean z10, String str) {
        super(runnable, null);
        this.f17554d = o10;
        long andIncrement = O0.l.getAndIncrement();
        this.f17551a = andIncrement;
        this.f17553c = str;
        this.f17552b = z10;
        if (andIncrement == Long.MAX_VALUE) {
            o10.j().f17991f.b("Tasks index overflow");
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        P0 p8 = (P0) obj;
        boolean z10 = p8.f17552b;
        boolean z11 = this.f17552b;
        if (z11 != z10) {
            return z11 ? -1 : 1;
        }
        long j10 = p8.f17551a;
        long j11 = this.f17551a;
        if (j11 < j10) {
            return -1;
        }
        if (j11 > j10) {
            return 1;
        }
        this.f17554d.j().f17992g.a(Long.valueOf(j11), "Two tasks share the same index. index");
        return 0;
    }

    @Override // java.util.concurrent.FutureTask
    public final void setException(Throwable th2) {
        C1947m0 c1947m0J = this.f17554d.j();
        c1947m0J.f17991f.a(th2, this.f17553c);
        super.setException(th2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public P0(O0 o10, Callable callable, boolean z10) {
        super(callable);
        this.f17554d = o10;
        long andIncrement = O0.l.getAndIncrement();
        this.f17551a = andIncrement;
        this.f17553c = "Task exception on worker thread";
        this.f17552b = z10;
        if (andIncrement == Long.MAX_VALUE) {
            o10.j().f17991f.b("Tasks index overflow");
        }
    }
}
