package Ie;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient f f7620c;

    public d(f fVar) {
        this.f7620c = fVar;
    }

    @Override // Ie.f, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.f7620c.contains(obj);
    }

    @Override // java.util.List
    public final Object get(int i10) {
        f fVar = this.f7620c;
        l.a(i10, fVar.size());
        return fVar.get((fVar.size() - 1) - i10);
    }

    @Override // Ie.f, java.util.List
    public final int indexOf(Object obj) {
        f fVar = this.f7620c;
        int iLastIndexOf = fVar.lastIndexOf(obj);
        if (iLastIndexOf >= 0) {
            return (fVar.size() - 1) - iLastIndexOf;
        }
        return -1;
    }

    @Override // Ie.f, java.util.List
    public final int lastIndexOf(Object obj) {
        f fVar = this.f7620c;
        int iIndexOf = fVar.indexOf(obj);
        if (iIndexOf >= 0) {
            return (fVar.size() - 1) - iIndexOf;
        }
        return -1;
    }

    @Override // Ie.f
    public final f n() {
        return this.f7620c;
    }

    @Override // Ie.f, java.util.List
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public final f subList(int i10, int i11) {
        f fVar = this.f7620c;
        l.b(i10, i11, fVar.size());
        return fVar.subList(fVar.size() - i11, fVar.size() - i10).n();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f7620c.size();
    }
}
