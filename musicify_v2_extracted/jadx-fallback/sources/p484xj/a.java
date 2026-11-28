package p484xj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends java.util.ArrayList<p484xj.j> implements p484xj.i {
    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof p484xj.j
            if (r0 != 0) goto L6
            r1 = 0
            return r1
        L6:
            xj.j r2 = (p484xj.j) r2
            boolean r1 = super.contains(r2)
            return r1
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int indexOf(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof p484xj.j
            if (r0 != 0) goto L6
            r1 = -1
            return r1
        L6:
            xj.j r2 = (p484xj.j) r2
            int r1 = super.indexOf(r2)
            return r1
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof p484xj.j
            if (r0 != 0) goto L6
            r1 = -1
            return r1
        L6:
            xj.j r2 = (p484xj.j) r2
            int r1 = super.lastIndexOf(r2)
            return r1
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean remove(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof p484xj.j
            if (r0 != 0) goto L6
            r1 = 0
            return r1
        L6:
            xj.j r2 = (p484xj.j) r2
            boolean r1 = super.remove(r2)
            return r1
    }
}
