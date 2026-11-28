package p984z0;

import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: z0.F1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25522F1<T> implements InterfaceC25531I1<T> {

    /* JADX INFO: renamed from: a */
    public final T f87775a;

    public C25522F1(T t9) {
        this.f87775a = t9;
    }

    @Override // p984z0.InterfaceC25531I1
    /* JADX INFO: renamed from: a */
    public final T mo31685a(InterfaceC25533J0 interfaceC25533J0) {
        return this.f87775a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C25522F1) && C19981l.m26521c(this.f87775a, ((C25522F1) obj).f87775a);
    }

    public final int hashCode() {
        T t9 = this.f87775a;
        if (t9 == null) {
            return 0;
        }
        return t9.hashCode();
    }

    public final String toString() {
        return "StaticValueHolder(value=" + this.f87775a + ')';
    }
}
