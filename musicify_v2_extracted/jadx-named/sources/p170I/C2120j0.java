package p170I;

/* JADX INFO: renamed from: I.j0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2120j0<T> implements InterfaceC2041A<T> {

    /* JADX INFO: renamed from: a */
    public final int f6844a;

    public C2120j0(int i10) {
        this.f6844a = i10;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C2120j0) && ((C2120j0) obj).f6844a == this.f6844a;
    }

    public final int hashCode() {
        return this.f6844a;
    }

    @Override // p170I.InterfaceC2125l
    /* JADX INFO: renamed from: a */
    public final <V extends AbstractC2146s> InterfaceC2133n1<V> mo3389a(InterfaceC2077S0<T, V> interfaceC2077S0) {
        return new C2157v1(this.f6844a);
    }

    public C2120j0() {
        this(0);
    }
}
