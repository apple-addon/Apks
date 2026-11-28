package Ie;

import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class h extends f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final h f7625e = new h(0, new Object[0]);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient Object[] f7626c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient int f7627d;

    public h(int i10, Object[] objArr) {
        this.f7626c = objArr;
        this.f7627d = i10;
    }

    @Override // Ie.b
    public final Object[] d() {
        return this.f7626c;
    }

    @Override // Ie.b
    public final int e() {
        return 0;
    }

    @Override // Ie.b
    public final int f() {
        return this.f7627d;
    }

    @Override // Ie.f, Ie.b
    public final int g(Object[] objArr) {
        Object[] objArr2 = this.f7626c;
        int i10 = this.f7627d;
        System.arraycopy(objArr2, 0, objArr, 0, i10);
        return i10;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        l.a(i10, this.f7627d);
        Object obj = this.f7626c[i10];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f7627d;
    }
}
