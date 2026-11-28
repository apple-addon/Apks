package androidx.work.impl.workers;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/work/impl/workers/DiagnosticsWorker;", "Landroidx/work/Worker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "parameters", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "work-runtime_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DiagnosticsWorker extends androidx.work.Worker {
    public DiagnosticsWorker(android.content.Context r2, androidx.work.WorkerParameters r3) {
            r1 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "parameters"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>(r2, r3)
            return
    }

    @Override // androidx.work.Worker
    public final androidx.work.c.a doWork() {
            r8 = this;
            android.content.Context r8 = r8.getApplicationContext()
            N5.Z r8 = N5.Z.f(r8)
            java.lang.String r0 = "getInstance(...)"
            kotlin.jvm.internal.l.f(r8, r0)
            androidx.work.impl.WorkDatabase r0 = r8.f13011c
            java.lang.String r1 = "getWorkDatabase(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            U5.A r1 = r0.g()
            U5.t r2 = r0.e()
            U5.U r3 = r0.h()
            U5.n r0 = r0.d()
            androidx.work.a r8 = r8.f13010b
            C4.f r8 = r8.f34053d
            r8.getClass()
            long r4 = java.lang.System.currentTimeMillis()
            java.util.concurrent.TimeUnit r8 = java.util.concurrent.TimeUnit.DAYS
            r6 = 1
            long r6 = r8.toMillis(r6)
            long r4 = r4 - r6
            java.util.List r8 = r1.d(r4)
            java.util.List r4 = r1.w()
            java.util.List r1 = r1.p()
            r5 = r8
            java.util.Collection r5 = (java.util.Collection) r5
            boolean r5 = r5.isEmpty()
            if (r5 != 0) goto L60
            M5.r r5 = M5.r.a()
            int r6 = W5.a.f24790a
            r5.getClass()
            M5.r r5 = M5.r.a()
            W5.a.a(r2, r3, r0, r8)
            r5.getClass()
        L60:
            r8 = r4
            java.util.Collection r8 = (java.util.Collection) r8
            boolean r8 = r8.isEmpty()
            if (r8 != 0) goto L7c
            M5.r r8 = M5.r.a()
            int r5 = W5.a.f24790a
            r8.getClass()
            M5.r r8 = M5.r.a()
            W5.a.a(r2, r3, r0, r4)
            r8.getClass()
        L7c:
            r8 = r1
            java.util.Collection r8 = (java.util.Collection) r8
            boolean r8 = r8.isEmpty()
            if (r8 != 0) goto L98
            M5.r r8 = M5.r.a()
            int r4 = W5.a.f24790a
            r8.getClass()
            M5.r r8 = M5.r.a()
            W5.a.a(r2, r3, r0, r1)
            r8.getClass()
        L98:
            androidx.work.c$a$c r8 = new androidx.work.c$a$c
            r8.<init>()
            return r8
    }
}
