package p103ed;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b<K, V> extends F.C1093a<K, V> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f57222g;

    @Override // F.b0, java.util.Map
    public final void clear() {
            r1 = this;
            r0 = 0
            r1.f57222g = r0
            super.clear()
            return
    }

    @Override // F.b0, java.util.Map
    public final int hashCode() {
            r1 = this;
            int r0 = r1.f57222g
            if (r0 != 0) goto La
            int r0 = super.hashCode()
            r1.f57222g = r0
        La:
            int r1 = r1.f57222g
            return r1
    }

    @Override // F.b0
    public final void i(F.C1093a r2) {
            r1 = this;
            r0 = 0
            r1.f57222g = r0
            super.i(r2)
            return
    }

    @Override // F.b0
    public final V j(int r2) {
            r1 = this;
            r0 = 0
            r1.f57222g = r0
            java.lang.Object r1 = super.j(r2)
            return r1
    }

    @Override // F.b0
    public final V k(int r2, V r3) {
            r1 = this;
            r0 = 0
            r1.f57222g = r0
            java.lang.Object r1 = super.k(r2, r3)
            return r1
    }

    @Override // F.b0, java.util.Map
    public final V put(K r2, V r3) {
            r1 = this;
            r0 = 0
            r1.f57222g = r0
            java.lang.Object r1 = super.put(r2, r3)
            return r1
    }
}
