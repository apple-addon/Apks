package V5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c implements V5.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.work.impl.utils.m f23499a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Nj.C f23500b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final android.os.Handler f23501c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final V5.c.a f23502d;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements java.util.concurrent.Executor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ V5.c f23503a;

        public a(V5.c r1) {
                r0 = this;
                r0.<init>()
                r0.f23503a = r1
                return
        }

        @Override // java.util.concurrent.Executor
        public final void execute(java.lang.Runnable r1) {
                r0 = this;
                V5.c r0 = r0.f23503a
                android.os.Handler r0 = r0.f23501c
                r0.post(r1)
                return
        }
    }

    public c(java.util.concurrent.ExecutorService r3) {
            r2 = this;
            r2.<init>()
            android.os.Handler r0 = new android.os.Handler
            android.os.Looper r1 = android.os.Looper.getMainLooper()
            r0.<init>(r1)
            r2.f23501c = r0
            V5.c$a r0 = new V5.c$a
            r0.<init>(r2)
            r2.f23502d = r0
            androidx.work.impl.utils.m r0 = new androidx.work.impl.utils.m
            r0.<init>(r3)
            r2.f23499a = r0
            Nj.C r3 = Ei.N.d(r0)
            r2.f23500b = r3
            return
    }

    @Override // V5.b
    public final Nj.C a() {
            r0 = this;
            Nj.C r0 = r0.f23500b
            return r0
    }

    @Override // V5.b
    public final androidx.work.impl.utils.m b() {
            r0 = this;
            androidx.work.impl.utils.m r0 = r0.f23499a
            return r0
    }
}
