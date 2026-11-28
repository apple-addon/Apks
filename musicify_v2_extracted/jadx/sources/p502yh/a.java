package p502yh;

import Rh.f;
import android.os.Handler;
import android.os.Looper;
import p522zh.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l f85635a;

    /* JADX INFO: renamed from: yh.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0909a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f85636a;

        static {
            Looper mainLooper = Looper.getMainLooper();
            l lVar = a.f85635a;
            f85636a = new b(new Handler(mainLooper));
        }
    }

    static {
        try {
            b bVar = C0909a.f85636a;
            if (bVar == null) {
                throw new NullPointerException("Scheduler Callable returned null");
            }
            f85635a = bVar;
        } catch (Throwable th2) {
            throw f.c(th2);
        }
    }

    public static l a() {
        l lVar = f85635a;
        if (lVar != null) {
            return lVar;
        }
        throw new NullPointerException("scheduler == null");
    }
}
