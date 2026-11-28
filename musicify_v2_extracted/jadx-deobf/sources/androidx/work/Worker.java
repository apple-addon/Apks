package androidx.work;

import android.content.Context;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p116F7.C1323f;
import p116F7.C1324g;
import p258M5.C3620H;
import p258M5.C3632k;
import p399T1.C6265c;
import p533Zf.InterfaceFutureC8297q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH'¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\u000b¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\rJ\u000f\u0010\u0010\u001a\u00020\u000eH\u0017¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m26487d2 = {"Landroidx/work/Worker;", "Landroidx/work/c;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "workerParams", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Landroidx/work/c$a;", "doWork", "()Landroidx/work/c$a;", "LZf/q;", "startWork", "()LZf/q;", "LM5/k;", "getForegroundInfoAsync", "getForegroundInfo", "()LM5/k;", "work-runtime_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public abstract class Worker extends AbstractC9554c {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Worker(Context context, WorkerParameters workerParams) {
        super(context, workerParams);
        C19981l.m26525g(context, "context");
        C19981l.m26525g(workerParams, "workerParams");
    }

    public abstract AbstractC9554c.a doWork();

    public C3632k getForegroundInfo() {
        throw new IllegalStateException("Expedited WorkRequests require a Worker to provide an implementation for `getForegroundInfo()`");
    }

    @Override // androidx.work.AbstractC9554c
    public InterfaceFutureC8297q<C3632k> getForegroundInfoAsync() {
        Executor backgroundExecutor = getBackgroundExecutor();
        C19981l.m26524f(backgroundExecutor, "getBackgroundExecutor(...)");
        return C6265c.m8604a(new C3620H(backgroundExecutor, new C1324g(this, 1)));
    }

    @Override // androidx.work.AbstractC9554c
    public final InterfaceFutureC8297q<AbstractC9554c.a> startWork() {
        Executor backgroundExecutor = getBackgroundExecutor();
        C19981l.m26524f(backgroundExecutor, "getBackgroundExecutor(...)");
        return C6265c.m8604a(new C3620H(backgroundExecutor, new C1323f(this, 1)));
    }
}
