package p103ed;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ed.e.a f57228a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ed.e.b f57229b = null;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements java.util.concurrent.Executor {
        @Override // java.util.concurrent.Executor
        public final void execute(java.lang.Runnable r1) {
                r0 = this;
                android.os.Handler r0 = p103ed.l.f()
                r0.post(r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements java.util.concurrent.Executor {
        @Override // java.util.concurrent.Executor
        public final void execute(java.lang.Runnable r1) {
                r0 = this;
                r1.run()
                return
        }
    }

    static {
            ed.e$a r0 = new ed.e$a
            r0.<init>()
            p103ed.e.f57228a = r0
            ed.e$b r0 = new ed.e$b
            r0.<init>()
            p103ed.e.f57229b = r0
            return
    }
}
