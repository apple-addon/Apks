package Je;

import java.util.Iterator;

/* JADX INFO: renamed from: Je.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1518v extends AbstractC1515s {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Object[] f9373j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final C1518v f9374k;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient Object[] f9375d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient int f9376e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final transient Object[] f9377f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final transient int f9378g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final transient int f9379h;

    static {
        Object[] objArr = new Object[0];
        f9373j = objArr;
        f9374k = new C1518v(0, 0, 0, objArr, objArr);
    }

    public C1518v(int i10, int i11, int i12, Object[] objArr, Object[] objArr2) {
        this.f9375d = objArr;
        this.f9376e = i10;
        this.f9377f = objArr2;
        this.f9378g = i11;
        this.f9379h = i12;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj == null) {
            return false;
        }
        Object[] objArr = this.f9377f;
        if (objArr.length == 0) {
            return false;
        }
        int iRotateLeft = (int) (((long) Integer.rotateLeft((int) (((long) obj.hashCode()) * (-862048943)), 15)) * 461845907);
        while (true) {
            int i10 = iRotateLeft & this.f9378g;
            Object obj2 = objArr[i10];
            if (obj2 == null) {
                return false;
            }
            if (obj2.equals(obj)) {
                return true;
            }
            iRotateLeft = i10 + 1;
        }
    }

    @Override // Je.AbstractC1511n
    public final void d(Object[] objArr) {
        System.arraycopy(this.f9375d, 0, objArr, 0, this.f9379h);
    }

    @Override // Je.AbstractC1511n
    public final int e() {
        return this.f9379h;
    }

    @Override // Je.AbstractC1511n
    public final int f() {
        return 0;
    }

    @Override // Je.AbstractC1511n
    /* JADX INFO: renamed from: g */
    public final AbstractC1520x iterator() {
        r c1517u = this.f9367b;
        if (c1517u == null) {
            C1512o c1512o = r.f9365b;
            int i10 = this.f9379h;
            c1517u = i10 == 0 ? C1517u.f9370e : new C1517u(i10, this.f9375d);
            this.f9367b = c1517u;
        }
        return c1517u.listIterator(0);
    }

    @Override // Je.AbstractC1515s, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f9376e;
    }

    @Override // Je.AbstractC1511n, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        r c1517u = this.f9367b;
        if (c1517u == null) {
            C1512o c1512o = r.f9365b;
            int i10 = this.f9379h;
            c1517u = i10 == 0 ? C1517u.f9370e : new C1517u(i10, this.f9375d);
            this.f9367b = c1517u;
        }
        return c1517u.listIterator(0);
    }

    @Override // Je.AbstractC1511n
    public final Object[] n() {
        return this.f9375d;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f9379h;
    }
}
