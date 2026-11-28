package Uf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class A<K, V> extends Uf.AbstractC2486l<java.lang.Object, java.lang.Object> {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public transient int f22663g;

    public A() {
            r1 = this;
            r0 = 12
            Uf.s r0 = Uf.C2492s.b(r0)
            r1.<init>(r0)
            r0 = 2
            r1.f22663g = r0
            r1.f22663g = r0
            return
    }

    private void readObject(java.io.ObjectInputStream r8) throws java.io.IOException, java.lang.ClassNotFoundException {
            r7 = this;
            r8.defaultReadObject()
            r0 = 2
            r7.f22663g = r0
            int r0 = r8.readInt()
            r1 = 12
            Uf.s r1 = Uf.C2492s.b(r1)
            r7.k(r1)
            r1 = 0
            r2 = r1
        L15:
            if (r2 >= r0) goto L33
            java.lang.Object r3 = r8.readObject()
            java.util.Collection r3 = r7.get(r3)
            int r4 = r8.readInt()
            r5 = r1
        L24:
            if (r5 >= r4) goto L30
            java.lang.Object r6 = r8.readObject()
            r3.add(r6)
            int r5 = r5 + 1
            goto L24
        L30:
            int r2 = r2 + 1
            goto L15
        L33:
            return
    }

    private void writeObject(java.io.ObjectOutputStream r1) throws java.io.IOException {
            r0 = this;
            r1.defaultWriteObject()
            Uf.r0.b(r0, r1)
            return
    }

    @Override // Uf.AbstractC2479e
    public final java.util.Collection i() {
            r0 = this;
            int r0 = r0.f22663g
            Uf.t r0 = Uf.C2493t.d(r0)
            return r0
    }
}
