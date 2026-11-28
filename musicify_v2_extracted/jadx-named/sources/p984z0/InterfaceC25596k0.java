package p984z0;

import kotlin.coroutines.Continuation;
import p625ei.InterfaceC18310e;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: z0.k0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC25596k0 extends InterfaceC18310e.a {

    /* JADX INFO: renamed from: z0.k0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC18310e.b<InterfaceC25596k0> {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ a f87957a = new a();
    }

    @Override // p625ei.InterfaceC18310e.a
    default InterfaceC18310e.b<?> getKey() {
        return a.f87957a;
    }

    /* JADX INFO: renamed from: o */
    <R> Object mo25628o(InterfaceC21233l<? super Long, ? extends R> interfaceC21233l, Continuation<? super R> continuation);
}
