package p984z0;

import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: z0.U */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25553U<T> implements InterfaceC25531I1<T> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC25623t0<T> f87832a;

    public C25553U(InterfaceC25623t0<T> interfaceC25623t0) {
        this.f87832a = interfaceC25623t0;
    }

    @Override // p984z0.InterfaceC25531I1
    /* JADX INFO: renamed from: a */
    public final T mo31685a(InterfaceC25533J0 interfaceC25533J0) {
        return this.f87832a.getValue();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C25553U) && C19981l.m26521c(this.f87832a, ((C25553U) obj).f87832a);
    }

    public final int hashCode() {
        return this.f87832a.hashCode();
    }

    public final String toString() {
        return "DynamicValueHolder(state=" + this.f87832a + ')';
    }
}
