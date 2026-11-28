package p984z0;

import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: z0.K */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25534K<T> implements InterfaceC25531I1<T> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC21233l<InterfaceC25514D, T> f87801a;

    /* JADX WARN: Multi-variable type inference failed */
    public C25534K(InterfaceC21233l<? super InterfaceC25514D, ? extends T> interfaceC21233l) {
        this.f87801a = interfaceC21233l;
    }

    @Override // p984z0.InterfaceC25531I1
    /* JADX INFO: renamed from: a */
    public final T mo31685a(InterfaceC25533J0 interfaceC25533J0) {
        return this.f87801a.invoke(interfaceC25533J0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C25534K) && C19981l.m26521c(this.f87801a, ((C25534K) obj).f87801a);
    }

    public final int hashCode() {
        return this.f87801a.hashCode();
    }

    public final String toString() {
        return "ComputedValueHolder(compute=" + this.f87801a + ')';
    }
}
