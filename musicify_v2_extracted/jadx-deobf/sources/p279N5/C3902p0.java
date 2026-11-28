package p279N5;

import androidx.work.AbstractC9554c;
import com.apple.android.music.library3.C12957W;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import kotlin.jvm.internal.C19981l;
import p258M5.AbstractC3639r;
import p258M5.EnumC3629h;
import p292Nj.C4111l;
import p533Zf.InterfaceFutureC8297q;

/* JADX INFO: renamed from: N5.p0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3902p0 {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f13275a = 0;

    static {
        C19981l.m26524f(AbstractC3639r.m5644b("WorkerWrapper"), "tagWithPrefix(...)");
    }

    /* JADX INFO: renamed from: a */
    public static final Object m5978a(InterfaceFutureC8297q interfaceFutureC8297q, AbstractC9554c abstractC9554c, AbstractC18781i abstractC18781i) {
        try {
            if (interfaceFutureC8297q.isDone()) {
                return m5979b(interfaceFutureC8297q);
            }
            C4111l c4111l = new C4111l(1, C12957W.m16698c(abstractC18781i));
            c4111l.m6245s();
            interfaceFutureC8297q.mo8594o(new RunnableC3910x(interfaceFutureC8297q, c4111l, 0), EnumC3629h.INSTANCE);
            c4111l.m6247u(new C3900o0(abstractC9554c, interfaceFutureC8297q));
            Object objM6244r = c4111l.m6244r();
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            return objM6244r;
        } catch (ExecutionException e10) {
            Throwable cause = e10.getCause();
            C19981l.m26522d(cause);
            throw cause;
        }
    }

    /* JADX INFO: renamed from: b */
    public static final <V> V m5979b(Future<V> future) {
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
