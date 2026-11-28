package p979yh;

import android.os.Handler;
import android.os.Looper;
import p1000zh.AbstractC25926l;
import p374Rh.C5434f;

/* JADX INFO: renamed from: yh.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25431a {

    /* JADX INFO: renamed from: a */
    public static final AbstractC25926l f87536a;

    /* JADX INFO: renamed from: yh.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public static final C25432b f87537a;

        static {
            Looper mainLooper = Looper.getMainLooper();
            AbstractC25926l abstractC25926l = C25431a.f87536a;
            f87537a = new C25432b(new Handler(mainLooper));
        }
    }

    static {
        try {
            C25432b c25432b = a.f87537a;
            if (c25432b == null) {
                throw new NullPointerException("Scheduler Callable returned null");
            }
            f87536a = c25432b;
        } catch (Throwable th2) {
            throw C5434f.m8062c(th2);
        }
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC25926l m31570a() {
        AbstractC25926l abstractC25926l = f87536a;
        if (abstractC25926l != null) {
            return abstractC25926l;
        }
        throw new NullPointerException("scheduler == null");
    }
}
