package p984z0;

import gi.AbstractC18781i;
import p625ei.InterfaceC18310e;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: z0.m0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25602m0 {
    /* JADX INFO: renamed from: a */
    public static final InterfaceC25596k0 m31793a(InterfaceC18310e interfaceC18310e) {
        InterfaceC25596k0 interfaceC25596k0 = (InterfaceC25596k0) interfaceC18310e.get(InterfaceC25596k0.a.f87957a);
        if (interfaceC25596k0 != null) {
            return interfaceC25596k0;
        }
        throw new IllegalStateException("A MonotonicFrameClock is not available in this CoroutineContext. Callers should supply an appropriate MonotonicFrameClock using withContext.");
    }

    /* JADX INFO: renamed from: b */
    public static final Object m31794b(InterfaceC21233l interfaceC21233l, AbstractC18781i abstractC18781i) {
        return m31793a(abstractC18781i.getContext()).mo25628o(new C25599l0(interfaceC21233l), abstractC18781i);
    }
}
