package p212K;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import p292Nj.InterfaceC4124r0;
import p537Zj.C8348c;
import p537Zj.C8349d;

/* JADX INFO: renamed from: K.Q0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2974Q0 {

    /* JADX INFO: renamed from: a */
    public final AtomicReference<a> f9632a = new AtomicReference<>(null);

    /* JADX INFO: renamed from: b */
    public final C8348c f9633b = C8349d.m10877a();

    /* JADX INFO: renamed from: K.Q0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final EnumC2970O0 f9634a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC4124r0 f9635b;

        public a(EnumC2970O0 enumC2970O0, InterfaceC4124r0 interfaceC4124r0) {
            this.f9634a = enumC2970O0;
            this.f9635b = interfaceC4124r0;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m4798a(C2974Q0 c2974q0, a aVar) {
        while (true) {
            AtomicReference<a> atomicReference = c2974q0.f9632a;
            a aVar2 = atomicReference.get();
            if (aVar2 != null && aVar.f9634a.compareTo(aVar2.f9634a) < 0) {
                throw new CancellationException("Current mutation had a higher priority");
            }
            do {
                if (atomicReference.compareAndSet(aVar2, aVar)) {
                    if (aVar2 != null) {
                        aVar2.f9635b.mo6132a(new C2972P0("Mutation interrupted", 1));
                        return;
                    }
                    return;
                }
            } while (atomicReference.get() == aVar2);
        }
    }
}
