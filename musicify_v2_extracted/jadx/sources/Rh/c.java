package Rh;

import java.util.concurrent.atomic.AtomicReference;
import p522zh.k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends AtomicReference<Throwable> {
    private static final long serialVersionUID = 3949248817947090603L;

    public final Throwable a() {
        f.a aVar = f.f18301a;
        Throwable th2 = get();
        f.a aVar2 = f.f18301a;
        return th2 != aVar2 ? getAndSet(aVar2) : th2;
    }

    public final boolean b(Throwable th2) {
        f.a aVar = f.f18301a;
        while (true) {
            Throwable th3 = get();
            if (th3 == f.f18301a) {
                return false;
            }
            Throwable aVar2 = th3 == null ? th2 : new Bh.a(th3, th2);
            while (!compareAndSet(th3, aVar2)) {
                if (get() != th3) {
                }
            }
            return true;
        }
    }

    public final boolean c(Throwable th2) {
        if (b(th2)) {
            return true;
        }
        Vh.a.a(th2);
        return false;
    }

    public final void d() {
        Throwable thA = a();
        if (thA == null || thA == f.f18301a) {
            return;
        }
        Vh.a.a(thA);
    }

    public final void e(k<?> kVar) {
        Throwable thA = a();
        if (thA == null) {
            kVar.b();
        } else if (thA != f.f18301a) {
            kVar.onError(thA);
        }
    }

    public final void f(zk.b<?> bVar) {
        Throwable thA = a();
        if (thA == null) {
            bVar.b();
        } else if (thA != f.f18301a) {
            bVar.onError(thA);
        }
    }
}
