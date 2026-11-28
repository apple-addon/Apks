package Je;

import java.util.Objects;

/* JADX INFO: renamed from: Je.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1517u extends r {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C1517u f9370e = new C1517u(0, new Object[0]);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient Object[] f9371c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient int f9372d;

    public C1517u(int i10, Object[] objArr) {
        this.f9371c = objArr;
        this.f9372d = i10;
    }

    @Override // Je.r, Je.AbstractC1511n
    public final void d(Object[] objArr) {
        System.arraycopy(this.f9371c, 0, objArr, 0, this.f9372d);
    }

    @Override // Je.AbstractC1511n
    public final int e() {
        return this.f9372d;
    }

    @Override // Je.AbstractC1511n
    public final int f() {
        return 0;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        C1507j.a(i10, this.f9372d);
        Object obj = this.f9371c[i10];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // Je.AbstractC1511n
    public final Object[] n() {
        return this.f9371c;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f9372d;
    }
}
