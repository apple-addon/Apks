package p436Uj;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Uj.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6875b {

    /* JADX INFO: renamed from: a */
    public static final C6898y f23212a = new C6898y("CLOSED");

    /* JADX INFO: renamed from: a */
    public static final <S extends AbstractC6895v<S>> Object m9244a(S s10, long j10, InterfaceC21237p<? super Long, ? super S, ? extends S> interfaceC21237p) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        while (true) {
            if (s10.f23254c >= j10 && !s10.mo9247d()) {
                return s10;
            }
            Object obj = AbstractC6876c.f23213a.get(s10);
            C6898y c6898y = f23212a;
            if (obj == c6898y) {
                return c6898y;
            }
            S sInvoke = (S) ((AbstractC6876c) obj);
            if (sInvoke == null) {
                sInvoke = interfaceC21237p.invoke(Long.valueOf(s10.f23254c + 1), s10);
                do {
                    atomicReferenceFieldUpdater = AbstractC6876c.f23213a;
                    if (atomicReferenceFieldUpdater.compareAndSet(s10, null, sInvoke)) {
                        if (s10.mo9247d()) {
                            s10.m9248e();
                        }
                    }
                } while (atomicReferenceFieldUpdater.get(s10) == null);
            }
            s10 = (Object) sInvoke;
        }
    }
}
