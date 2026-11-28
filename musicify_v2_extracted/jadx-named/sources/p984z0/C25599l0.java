package p984z0;

import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: z0.l0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25599l0 implements InterfaceC21233l<Long, Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC21233l<Long, Object> f87976a;

    /* JADX WARN: Multi-variable type inference failed */
    public C25599l0(InterfaceC21233l<? super Long, Object> interfaceC21233l) {
        this.f87976a = interfaceC21233l;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Long l) {
        return this.f87976a.invoke(Long.valueOf(l.longValue() / 1000000));
    }
}
