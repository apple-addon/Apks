package p206Je;

import java.util.Iterator;

/* JADX INFO: renamed from: Je.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2911v extends AbstractC2908s {

    /* JADX INFO: renamed from: j */
    public static final Object[] f9485j;

    /* JADX INFO: renamed from: k */
    public static final C2911v f9486k;

    /* JADX INFO: renamed from: d */
    public final transient Object[] f9487d;

    /* JADX INFO: renamed from: e */
    public final transient int f9488e;

    /* JADX INFO: renamed from: f */
    public final transient Object[] f9489f;

    /* JADX INFO: renamed from: g */
    public final transient int f9490g;

    /* JADX INFO: renamed from: h */
    public final transient int f9491h;

    static {
        Object[] objArr = new Object[0];
        f9485j = objArr;
        f9486k = new C2911v(0, 0, 0, objArr, objArr);
    }

    public C2911v(int i10, int i11, int i12, Object[] objArr, Object[] objArr2) {
        this.f9487d = objArr;
        this.f9488e = i10;
        this.f9489f = objArr2;
        this.f9490g = i11;
        this.f9491h = i12;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj == null) {
            return false;
        }
        Object[] objArr = this.f9489f;
        if (objArr.length == 0) {
            return false;
        }
        int iRotateLeft = (int) (((long) Integer.rotateLeft((int) (((long) obj.hashCode()) * (-862048943)), 15)) * 461845907);
        while (true) {
            int i10 = iRotateLeft & this.f9490g;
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

    @Override // p206Je.AbstractC2903n
    /* JADX INFO: renamed from: d */
    public final void mo4736d(Object[] objArr) {
        System.arraycopy(this.f9487d, 0, objArr, 0, this.f9491h);
    }

    @Override // p206Je.AbstractC2903n
    /* JADX INFO: renamed from: e */
    public final int mo4737e() {
        return this.f9491h;
    }

    @Override // p206Je.AbstractC2903n
    /* JADX INFO: renamed from: f */
    public final int mo4738f() {
        return 0;
    }

    @Override // p206Je.AbstractC2903n
    /* JADX INFO: renamed from: g */
    public final AbstractC2913x iterator() {
        AbstractC2907r c2910u = this.f9479b;
        if (c2910u == null) {
            C2904o c2904o = AbstractC2907r.f9477b;
            int i10 = this.f9491h;
            c2910u = i10 == 0 ? C2910u.f9482e : new C2910u(i10, this.f9487d);
            this.f9479b = c2910u;
        }
        return c2910u.listIterator(0);
    }

    @Override // p206Je.AbstractC2908s, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f9488e;
    }

    @Override // p206Je.AbstractC2903n, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        AbstractC2907r c2910u = this.f9479b;
        if (c2910u == null) {
            C2904o c2904o = AbstractC2907r.f9477b;
            int i10 = this.f9491h;
            c2910u = i10 == 0 ? C2910u.f9482e : new C2910u(i10, this.f9487d);
            this.f9479b = c2910u;
        }
        return c2910u.listIterator(0);
    }

    @Override // p206Je.AbstractC2903n
    /* JADX INFO: renamed from: n */
    public final Object[] mo4740n() {
        return this.f9487d;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f9491h;
    }
}
