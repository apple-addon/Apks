package Je;

/* JADX INFO: renamed from: Je.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1519w extends Je.AbstractC1515s {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient java.lang.Object f9380d;

    public C1519w(java.lang.Object r1) {
            r0 = this;
            r0.<init>()
            r0.f9380d = r1
            return
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(java.lang.Object r1) {
            r0 = this;
            java.lang.Object r0 = r0.f9380d
            boolean r0 = r0.equals(r1)
            return r0
    }

    @Override // Je.AbstractC1511n
    public final void d(java.lang.Object[] r2) {
            r1 = this;
            r0 = 0
            java.lang.Object r1 = r1.f9380d
            r2[r0] = r1
            return
    }

    @Override // Je.AbstractC1511n
    public final Je.AbstractC1520x g() {
            r1 = this;
            Je.t r0 = new Je.t
            java.lang.Object r1 = r1.f9380d
            r0.<init>(r1)
            return r0
    }

    @Override // Je.AbstractC1515s, java.util.Collection, java.util.Set
    public final int hashCode() {
            r0 = this;
            java.lang.Object r0 = r0.f9380d
            int r0 = r0.hashCode()
            return r0
    }

    @Override // Je.AbstractC1511n, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final /* synthetic */ java.util.Iterator iterator() {
            r1 = this;
            Je.t r0 = new Je.t
            java.lang.Object r1 = r1.f9380d
            r0.<init>(r1)
            return r0
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // java.util.AbstractCollection
    public final java.lang.String toString() {
            r2 = this;
            java.lang.Object r2 = r2.f9380d
            java.lang.String r2 = r2.toString()
            java.lang.String r0 = "["
            java.lang.String r1 = "]"
            java.lang.String r2 = F9.j.c(r0, r2, r1)
            return r2
    }
}
