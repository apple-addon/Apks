package p170I;

import java.util.concurrent.atomic.AtomicReference;
import kotlin.coroutines.Continuation;
import p292Nj.C4054H;
import p292Nj.InterfaceC4124r0;
import p537Zj.C8348c;
import p537Zj.C8349d;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: I.e0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2105e0 {

    /* JADX INFO: renamed from: a */
    public final AtomicReference<a> f6804a = new AtomicReference<>(null);

    /* JADX INFO: renamed from: b */
    public final C8348c f6805b = C8349d.m10877a();

    /* JADX INFO: renamed from: I.e0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final EnumC2099c0 f6806a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC4124r0 f6807b;

        public a(EnumC2099c0 enumC2099c0, InterfaceC4124r0 interfaceC4124r0) {
            this.f6806a = enumC2099c0;
            this.f6807b = interfaceC4124r0;
        }
    }

    /* JADX INFO: renamed from: a */
    public static Object m3485a(C2105e0 c2105e0, InterfaceC21233l interfaceC21233l, Continuation continuation) {
        EnumC2099c0 enumC2099c0 = EnumC2099c0.Default;
        c2105e0.getClass();
        return C4054H.m6146e(new C2108f0(enumC2099c0, c2105e0, interfaceC21233l, null), continuation);
    }
}
