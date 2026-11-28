package p840r;

import android.os.Handler;
import android.os.Looper;
import de.AbstractC18125f;

/* JADX INFO: renamed from: r.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C22896c extends AbstractC18125f {

    /* JADX INFO: renamed from: c */
    public static volatile C22896c f76367c;

    /* JADX INFO: renamed from: d */
    public static final ExecutorC22894a f76368d = new ExecutorC22894a();

    /* JADX INFO: renamed from: e */
    public static final ExecutorC22895b f76369e = new ExecutorC22895b();

    /* JADX INFO: renamed from: b */
    public final C22897d f76370b;

    public C22896c() {
        super(24);
        this.f76370b = new C22897d();
    }

    /* JADX INFO: renamed from: h1 */
    public static C22896c m29223h1() {
        if (f76367c != null) {
            return f76367c;
        }
        synchronized (C22896c.class) {
            try {
                if (f76367c == null) {
                    f76367c = new C22896c();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return f76367c;
    }

    /* JADX INFO: renamed from: i1 */
    public final void m29224i1(Runnable runnable) {
        C22897d c22897d = this.f76370b;
        if (c22897d.f76373d == null) {
            synchronized (c22897d.f76371b) {
                try {
                    if (c22897d.f76373d == null) {
                        c22897d.f76373d = Handler.createAsync(Looper.getMainLooper());
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        c22897d.f76373d.post(runnable);
    }
}
