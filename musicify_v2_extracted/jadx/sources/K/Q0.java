package K;

import Nj.InterfaceC1721r0;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReference<a> f9520a = new AtomicReference<>(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Zj.c f9521b = Zj.d.a();

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final O0 f9522a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final InterfaceC1721r0 f9523b;

        public a(O0 o10, InterfaceC1721r0 interfaceC1721r0) {
            this.f9522a = o10;
            this.f9523b = interfaceC1721r0;
        }
    }

    public static final void a(Q0 q2, a aVar) {
        while (true) {
            AtomicReference<a> atomicReference = q2.f9520a;
            a aVar2 = atomicReference.get();
            if (aVar2 != null && aVar.f9522a.compareTo(aVar2.f9522a) < 0) {
                throw new CancellationException("Current mutation had a higher priority");
            }
            do {
                if (atomicReference.compareAndSet(aVar2, aVar)) {
                    if (aVar2 != null) {
                        aVar2.f9523b.a(new P0("Mutation interrupted", 1));
                        return;
                    }
                    return;
                }
            } while (atomicReference.get() == aVar2);
        }
    }
}
