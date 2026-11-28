package Rj;

/* JADX INFO: renamed from: Rj.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2043a extends java.util.concurrent.CancellationException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final transient java.lang.Object f18461a;

    public C2043a(java.lang.Object r2) {
            r1 = this;
            java.lang.String r0 = "Flow was aborted, no more elements needed"
            r1.<init>(r0)
            r1.f18461a = r2
            return
    }

    @Override // java.lang.Throwable
    public final java.lang.Throwable fillInStackTrace() {
            r1 = this;
            r0 = 0
            java.lang.StackTraceElement[] r0 = new java.lang.StackTraceElement[r0]
            r1.setStackTrace(r0)
            return r1
    }
}
