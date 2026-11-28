package p374Rh;

import java.util.concurrent.atomic.AtomicReference;
import p039Bh.C0403a;
import p1000zh.InterfaceC25925k;
import p1003zk.InterfaceC25950b;
import p455Vh.C7220a;

/* JADX INFO: renamed from: Rh.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5431c extends AtomicReference<Throwable> {
    private static final long serialVersionUID = 3949248817947090603L;

    /* JADX INFO: renamed from: a */
    public final Throwable m8054a() {
        C5434f.a aVar = C5434f.f18538a;
        Throwable th2 = get();
        C5434f.a aVar2 = C5434f.f18538a;
        return th2 != aVar2 ? getAndSet(aVar2) : th2;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m8055b(Throwable th2) {
        C5434f.a aVar = C5434f.f18538a;
        while (true) {
            Throwable th3 = get();
            if (th3 == C5434f.f18538a) {
                return false;
            }
            Throwable c0403a = th3 == null ? th2 : new C0403a(th3, th2);
            while (!compareAndSet(th3, c0403a)) {
                if (get() != th3) {
                }
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: c */
    public final boolean m8056c(Throwable th2) {
        if (m8055b(th2)) {
            return true;
        }
        C7220a.m9702a(th2);
        return false;
    }

    /* JADX INFO: renamed from: d */
    public final void m8057d() {
        Throwable thM8054a = m8054a();
        if (thM8054a == null || thM8054a == C5434f.f18538a) {
            return;
        }
        C7220a.m9702a(thM8054a);
    }

    /* JADX INFO: renamed from: e */
    public final void m8058e(InterfaceC25925k<?> interfaceC25925k) {
        Throwable thM8054a = m8054a();
        if (thM8054a == null) {
            interfaceC25925k.mo1743b();
        } else if (thM8054a != C5434f.f18538a) {
            interfaceC25925k.onError(thM8054a);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m8059f(InterfaceC25950b<?> interfaceC25950b) {
        Throwable thM8054a = m8054a();
        if (thM8054a == null) {
            interfaceC25950b.mo3780b();
        } else if (thM8054a != C5434f.f18538a) {
            interfaceC25950b.onError(thM8054a);
        }
    }
}
