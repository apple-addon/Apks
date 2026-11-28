package p146ge;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class F implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p146ge.J f58731a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f58732b;

    public F(p146ge.I r1, p146ge.J r2, int r3) {
            r0 = this;
            r0.<init>()
            r0.f58731a = r2
            r0.f58732b = r3
            java.util.Objects.requireNonNull(r1)
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r1 = this;
            ge.J r0 = r1.f58731a
            int r1 = r1.f58732b
            ce.W r0 = r0.f58746h0
            r0.onApplicationDisconnected(r1)
            return
    }
}
