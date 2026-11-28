package p371Re;

import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;

/* JADX INFO: renamed from: Re.P0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5189P0<V> extends FutureTask<V> implements Comparable<C5189P0<V>> {

    /* JADX INFO: renamed from: a */
    public final long f17779a;

    /* JADX INFO: renamed from: b */
    public final boolean f17780b;

    /* JADX INFO: renamed from: c */
    public final String f17781c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C5184O0 f17782d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5189P0(C5184O0 c5184o0, Runnable runnable, boolean z10, String str) {
        super(runnable, null);
        this.f17782d = c5184o0;
        long andIncrement = C5184O0.f17715l.getAndIncrement();
        this.f17779a = andIncrement;
        this.f17781c = str;
        this.f17780b = z10;
        if (andIncrement == Long.MAX_VALUE) {
            c5184o0.mo7589j().f18224f.m7868b("Tasks index overflow");
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        C5189P0 c5189p0 = (C5189P0) obj;
        boolean z10 = c5189p0.f17780b;
        boolean z11 = this.f17780b;
        if (z11 != z10) {
            return z11 ? -1 : 1;
        }
        long j10 = c5189p0.f17779a;
        long j11 = this.f17779a;
        if (j11 < j10) {
            return -1;
        }
        if (j11 > j10) {
            return 1;
        }
        this.f17782d.mo7589j().f18225g.m7867a(Long.valueOf(j11), "Two tasks share the same index. index");
        return 0;
    }

    @Override // java.util.concurrent.FutureTask
    public final void setException(Throwable th2) {
        C5315m0 c5315m0Mo7589j = this.f17782d.mo7589j();
        c5315m0Mo7589j.f18224f.m7867a(th2, this.f17781c);
        super.setException(th2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5189P0(C5184O0 c5184o0, Callable callable, boolean z10) {
        super(callable);
        this.f17782d = c5184o0;
        long andIncrement = C5184O0.f17715l.getAndIncrement();
        this.f17779a = andIncrement;
        this.f17781c = "Task exception on worker thread";
        this.f17780b = z10;
        if (andIncrement == Long.MAX_VALUE) {
            c5184o0.mo7589j().f18224f.m7868b("Tasks index overflow");
        }
    }
}
