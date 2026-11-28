package N5;

import M5.EnumC1648h;
import Nj.C1709l;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f13110a = 0;

    static {
        kotlin.jvm.internal.l.f(M5.r.b("WorkerWrapper"), "tagWithPrefix(...)");
    }

    public static final Object a(Zf.q qVar, androidx.work.c cVar, p150gi.i iVar) {
        try {
            if (qVar.isDone()) {
                return b(qVar);
            }
            C1709l c1709l = new C1709l(1, com.apple.android.music.library3.W.c(iVar));
            c1709l.s();
            qVar.o(new RunnableC1672x(qVar, c1709l, 0), EnumC1648h.INSTANCE);
            c1709l.u(new o0(cVar, qVar));
            Object objR = c1709l.r();
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            return objR;
        } catch (ExecutionException e10) {
            Throwable cause = e10.getCause();
            kotlin.jvm.internal.l.d(cause);
            throw cause;
        }
    }

    public static final <V> V b(Future<V> future) {
        V v9;
        boolean z10 = false;
        while (true) {
            try {
                v9 = future.get();
                break;
            } catch (InterruptedException unused) {
                z10 = true;
            } catch (Throwable th2) {
                if (z10) {
                    Thread.currentThread().interrupt();
                }
                throw th2;
            }
        }
        if (z10) {
            Thread.currentThread().interrupt();
        }
        return v9;
    }
}
