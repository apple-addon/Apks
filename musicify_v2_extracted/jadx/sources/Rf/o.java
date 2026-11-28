package Rf;

import java.util.Iterator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class o extends m {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Object[] f18285f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final o f18286g;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient Object[] f18287d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient Object[] f18288e;

    static {
        Object[] objArr = new Object[0];
        f18285f = objArr;
        f18286g = new o(objArr, objArr);
    }

    public o(Object[] objArr, Object[] objArr2) {
        this.f18287d = objArr;
        this.f18288e = objArr2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj == null) {
            return false;
        }
        int length = this.f18288e.length;
        return false;
    }

    @Override // Rf.i
    public final void d(Object[] objArr) {
        System.arraycopy(this.f18287d, 0, objArr, 0, 0);
    }

    @Override // Rf.i
    public final int e() {
        return 0;
    }

    @Override // Rf.i
    public final int f() {
        return 0;
    }

    @Override // Rf.i
    public final Object[] g() {
        return this.f18287d;
    }

    @Override // Rf.m, java.util.Collection, java.util.Set
    public final int hashCode() {
        return 0;
    }

    @Override // Rf.m, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        l lVar = this.f18282b;
        if (lVar == null) {
            j jVar = l.f18280b;
            lVar = n.f18283d;
            this.f18282b = lVar;
        }
        return lVar.listIterator(0);
    }

    @Override // Rf.m
    /* JADX INFO: renamed from: n */
    public final j iterator() {
        l lVar = this.f18282b;
        if (lVar == null) {
            j jVar = l.f18280b;
            lVar = n.f18283d;
            this.f18282b = lVar;
        }
        return lVar.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 0;
    }

    @Override // Rf.m
    public final void q() {
    }
}
