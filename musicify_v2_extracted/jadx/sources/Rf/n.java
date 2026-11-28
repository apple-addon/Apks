package Rf;

import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class n extends l {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final n f18283d = new n(new Object[0]);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient Object[] f18284c;

    public n(Object[] objArr) {
        this.f18284c = objArr;
    }

    @Override // Rf.l, Rf.i
    public final void d(Object[] objArr) {
        System.arraycopy(this.f18284c, 0, objArr, 0, 0);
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
        return this.f18284c;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        C2021g.a(i10, 0);
        Object obj = this.f18284c[i10];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return 0;
    }
}
