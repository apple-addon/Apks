package p984z0;

import p252M.C3564b;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: z0.J */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25532J<T> extends AbstractC25543O0<T> {

    /* JADX INFO: renamed from: b */
    public final C25534K<T> f87800b;

    public C25532J(InterfaceC21233l<? super InterfaceC25514D, ? extends T> interfaceC21233l) {
        super(new C3564b(7));
        this.f87800b = new C25534K<>(interfaceC21233l);
    }

    @Override // p984z0.AbstractC25511C
    /* JADX INFO: renamed from: a */
    public final InterfaceC25531I1 mo31677a() {
        return this.f87800b;
    }

    @Override // p984z0.AbstractC25543O0
    /* JADX INFO: renamed from: b */
    public final C25545P0<T> mo31680b(T t9) {
        return new C25545P0<>(this, t9, t9 == null, null, true);
    }
}
