package p372Rf;

import java.util.Iterator;

/* JADX INFO: renamed from: Rf.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5416o extends AbstractC5414m {

    /* JADX INFO: renamed from: f */
    public static final Object[] f18522f;

    /* JADX INFO: renamed from: g */
    public static final C5416o f18523g;

    /* JADX INFO: renamed from: d */
    public final transient Object[] f18524d;

    /* JADX INFO: renamed from: e */
    public final transient Object[] f18525e;

    static {
        Object[] objArr = new Object[0];
        f18522f = objArr;
        f18523g = new C5416o(objArr, objArr);
    }

    public C5416o(Object[] objArr, Object[] objArr2) {
        this.f18524d = objArr;
        this.f18525e = objArr2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj == null) {
            return false;
        }
        int length = this.f18525e.length;
        return false;
    }

    @Override // p372Rf.AbstractC5410i
    /* JADX INFO: renamed from: d */
    public final void mo8036d(Object[] objArr) {
        System.arraycopy(this.f18524d, 0, objArr, 0, 0);
    }

    @Override // p372Rf.AbstractC5410i
    /* JADX INFO: renamed from: e */
    public final int mo8037e() {
        return 0;
    }

    @Override // p372Rf.AbstractC5410i
    /* JADX INFO: renamed from: f */
    public final int mo8038f() {
        return 0;
    }

    @Override // p372Rf.AbstractC5410i
    /* JADX INFO: renamed from: g */
    public final Object[] mo8039g() {
        return this.f18524d;
    }

    @Override // p372Rf.AbstractC5414m, java.util.Collection, java.util.Set
    public final int hashCode() {
        return 0;
    }

    @Override // p372Rf.AbstractC5414m, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        AbstractC5413l abstractC5413l = this.f18519b;
        if (abstractC5413l == null) {
            C5411j c5411j = AbstractC5413l.f18517b;
            abstractC5413l = C5415n.f18520d;
            this.f18519b = abstractC5413l;
        }
        return abstractC5413l.listIterator(0);
    }

    @Override // p372Rf.AbstractC5414m
    /* JADX INFO: renamed from: n */
    public final C5411j iterator() {
        AbstractC5413l abstractC5413l = this.f18519b;
        if (abstractC5413l == null) {
            C5411j c5411j = AbstractC5413l.f18517b;
            abstractC5413l = C5415n.f18520d;
            this.f18519b = abstractC5413l;
        }
        return abstractC5413l.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 0;
    }

    @Override // p372Rf.AbstractC5414m
    /* JADX INFO: renamed from: q */
    public final void mo8044q() {
    }
}
