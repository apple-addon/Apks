package p173i1;

/* JADX INFO: renamed from: i1.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5060q extends java.util.concurrent.CancellationException {
    public C5060q(long r3) {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Timed out waiting for "
            r0.<init>(r1)
            r0.append(r3)
            java.lang.String r3 = " ms"
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            r2.<init>(r3)
            return
    }

    @Override // java.lang.Throwable
    public final java.lang.Throwable fillInStackTrace() {
            r1 = this;
            java.lang.StackTraceElement[] r0 = p173i1.N.f59445a
            r1.setStackTrace(r0)
            return r1
    }
}
