package p403te;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements java.util.concurrent.Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ie.k f76247a;

    public a(android.os.Looper r2) {
            r1 = this;
            r1.<init>()
            Ie.k r0 = new Ie.k
            r0.<init>(r2)
            r1.f76247a = r0
            return
    }

    @Override // java.util.concurrent.Executor
    public final void execute(java.lang.Runnable r1) {
            r0 = this;
            Ie.k r0 = r0.f76247a
            r0.post(r1)
            return
    }
}
