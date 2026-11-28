package p103ed;

import F.C1093a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b<K, V> extends C1093a<K, V> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f57222g;

    @Override // F.b0, java.util.Map
    public final void clear() {
        this.f57222g = 0;
        super.clear();
    }

    @Override // F.b0, java.util.Map
    public final int hashCode() {
        if (this.f57222g == 0) {
            this.f57222g = super.hashCode();
        }
        return this.f57222g;
    }

    @Override // F.b0
    public final void i(C1093a c1093a) {
        this.f57222g = 0;
        super.i(c1093a);
    }

    @Override // F.b0
    public final V j(int i10) {
        this.f57222g = 0;
        return (V) super.j(i10);
    }

    @Override // F.b0
    public final V k(int i10, V v9) {
        this.f57222g = 0;
        return (V) super.k(i10, v9);
    }

    @Override // F.b0, java.util.Map
    public final V put(K k10, V v9) {
        this.f57222g = 0;
        return (V) super.put(k10, v9);
    }
}
