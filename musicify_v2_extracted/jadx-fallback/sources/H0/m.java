package H0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class m extends java.util.concurrent.CancellationException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5951a;

    public /* synthetic */ m(java.lang.String r1, int r2) {
            r0 = this;
            r0.f5951a = r2
            r0.<init>(r1)
            return
    }

    @Override // java.lang.Throwable
    public final java.lang.Throwable fillInStackTrace() {
            r1 = this;
            int r0 = r1.f5951a
            switch(r0) {
                case 0: goto L11;
                case 1: goto Lb;
                default: goto L5;
            }
        L5:
            java.lang.StackTraceElement[] r0 = p234l1.b.f63405a
            r1.setStackTrace(r0)
            return r1
        Lb:
            java.lang.StackTraceElement[] r0 = R.e.f16283a
            r1.setStackTrace(r0)
            return r1
        L11:
            java.lang.StackTraceElement[] r0 = H0.n.f5952a
            r1.setStackTrace(r0)
            return r1
    }
}
