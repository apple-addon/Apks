package p185Ie;

/* JADX INFO: renamed from: Ie.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2385d extends AbstractC2387f {

    /* JADX INFO: renamed from: c */
    public final transient AbstractC2387f f7701c;

    public C2385d(AbstractC2387f abstractC2387f) {
        this.f7701c = abstractC2387f;
    }

    @Override // p185Ie.AbstractC2387f, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.f7701c.contains(obj);
    }

    @Override // java.util.List
    public final Object get(int i10) {
        AbstractC2387f abstractC2387f = this.f7701c;
        C2393l.m3765a(i10, abstractC2387f.size());
        return abstractC2387f.get((abstractC2387f.size() - 1) - i10);
    }

    @Override // p185Ie.AbstractC2387f, java.util.List
    public final int indexOf(Object obj) {
        AbstractC2387f abstractC2387f = this.f7701c;
        int iLastIndexOf = abstractC2387f.lastIndexOf(obj);
        if (iLastIndexOf >= 0) {
            return (abstractC2387f.size() - 1) - iLastIndexOf;
        }
        return -1;
    }

    @Override // p185Ie.AbstractC2387f, java.util.List
    public final int lastIndexOf(Object obj) {
        AbstractC2387f abstractC2387f = this.f7701c;
        int iIndexOf = abstractC2387f.indexOf(obj);
        if (iIndexOf >= 0) {
            return (abstractC2387f.size() - 1) - iIndexOf;
        }
        return -1;
    }

    @Override // p185Ie.AbstractC2387f
    /* JADX INFO: renamed from: n */
    public final AbstractC2387f mo3757n() {
        return this.f7701c;
    }

    @Override // p185Ie.AbstractC2387f, java.util.List
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public final AbstractC2387f subList(int i10, int i11) {
        AbstractC2387f abstractC2387f = this.f7701c;
        C2393l.m3766b(i10, i11, abstractC2387f.size());
        return abstractC2387f.subList(abstractC2387f.size() - i11, abstractC2387f.size() - i10).mo3757n();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f7701c.size();
    }
}
