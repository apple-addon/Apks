package Uj;

/* JADX INFO: renamed from: Uj.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2507f extends java.lang.RuntimeException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final transient p108ei.e f22925a;

    public C2507f(p108ei.e r1) {
            r0 = this;
            r0.<init>()
            r0.f22925a = r1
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

    @Override // java.lang.Throwable
    public final java.lang.String getLocalizedMessage() {
            r0 = this;
            ei.e r0 = r0.f22925a
            java.lang.String r0 = java.lang.String.valueOf(r0)
            return r0
    }
}
