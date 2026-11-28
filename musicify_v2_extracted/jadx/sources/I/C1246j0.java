package I;

/* JADX INFO: renamed from: I.j0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1246j0<T> implements A<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6779a;

    public C1246j0(int i10) {
        this.f6779a = i10;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C1246j0) && ((C1246j0) obj).f6779a == this.f6779a;
    }

    public final int hashCode() {
        return this.f6779a;
    }

    @Override // I.InterfaceC1249l
    public final <V extends AbstractC1262s> n1<V> a(S0<T, V> s10) {
        return new v1(this.f6779a);
    }

    public C1246j0() {
        this(0);
    }
}
