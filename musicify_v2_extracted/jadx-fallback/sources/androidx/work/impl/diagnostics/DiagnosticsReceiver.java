package androidx.work.impl.diagnostics;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class DiagnosticsReceiver extends android.content.BroadcastReceiver {
    static {
            java.lang.String r0 = "DiagnosticsRcvr"
            M5.r.b(r0)
            return
    }

    public DiagnosticsReceiver() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(android.content.Context r3, android.content.Intent r4) {
            r2 = this;
            if (r4 != 0) goto L3
            goto L4a
        L3:
            M5.r r2 = M5.r.a()
            r2.getClass()
            java.lang.String r2 = "context"
            kotlin.jvm.internal.l.g(r3, r2)     // Catch: java.lang.IllegalStateException -> L43
            N5.Z r2 = N5.Z.f(r3)     // Catch: java.lang.IllegalStateException -> L43
            java.lang.String r3 = "getInstance(...)"
            kotlin.jvm.internal.l.f(r2, r3)     // Catch: java.lang.IllegalStateException -> L43
            java.lang.Class<androidx.work.impl.workers.DiagnosticsWorker> r3 = androidx.work.impl.workers.DiagnosticsWorker.class
            M5.u$a r4 = new M5.u$a     // Catch: java.lang.IllegalStateException -> L43
            r4.<init>(r3)     // Catch: java.lang.IllegalStateException -> L43
            M5.E r3 = r4.a()     // Catch: java.lang.IllegalStateException -> L43
            M5.u r3 = (M5.u) r3     // Catch: java.lang.IllegalStateException -> L43
            java.util.List r3 = Bd.c.l(r3)     // Catch: java.lang.IllegalStateException -> L43
            boolean r4 = r3.isEmpty()     // Catch: java.lang.IllegalStateException -> L43
            if (r4 != 0) goto L3b
            N5.C r4 = new N5.C     // Catch: java.lang.IllegalStateException -> L43
            M5.j r0 = M5.j.KEEP     // Catch: java.lang.IllegalStateException -> L43
            r1 = 0
            r4.<init>(r2, r1, r0, r3)     // Catch: java.lang.IllegalStateException -> L43
            r4.h1()     // Catch: java.lang.IllegalStateException -> L43
            return
        L3b:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException     // Catch: java.lang.IllegalStateException -> L43
            java.lang.String r3 = "enqueue needs at least one WorkRequest."
            r2.<init>(r3)     // Catch: java.lang.IllegalStateException -> L43
            throw r2     // Catch: java.lang.IllegalStateException -> L43
        L43:
            M5.r r2 = M5.r.a()
            r2.getClass()
        L4a:
            return
    }
}
