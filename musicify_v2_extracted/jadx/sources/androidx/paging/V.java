package androidx.paging;

import J3.C1334e;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class V<T> extends AbstractList<T> implements r.a<Object>, T4.g0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f32631a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f32632b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f32633c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f32634d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f32635e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f32636f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f32637g;

    public V() {
        this.f32631a = new ArrayList();
        this.f32635e = true;
    }

    @Override // T4.g0
    public final int d() {
        return this.f32636f;
    }

    @Override // androidx.paging.r.a
    public final Object e() {
        if (!this.f32635e || this.f32633c > 0) {
            return ((b0.b.C0388b) p042bi.v.l0(this.f32631a)).f32699c;
        }
        return null;
    }

    @Override // T4.g0
    public final int f() {
        return this.f32632b;
    }

    @Override // androidx.paging.r.a
    public final Object g() {
        if (!this.f32635e || this.f32632b + this.f32634d > 0) {
            return ((b0.b.C0388b) p042bi.v.b0(this.f32631a)).f32698b;
        }
        return null;
    }

    @Override // java.util.AbstractList, java.util.List
    public final T get(int i10) {
        int i11 = i10 - this.f32632b;
        if (i10 < 0 || i10 >= getSize()) {
            StringBuilder sbC = C1334e.c(i10, "Index: ", ", Size: ");
            sbC.append(getSize());
            throw new IndexOutOfBoundsException(sbC.toString());
        }
        if (i11 < 0 || i11 >= this.f32636f) {
            return null;
        }
        return getItem(i11);
    }

    @Override // T4.g0
    public final T getItem(int i10) {
        ArrayList arrayList = this.f32631a;
        int size = arrayList.size();
        int i11 = 0;
        while (i11 < size) {
            int size2 = ((b0.b.C0388b) arrayList.get(i11)).f32697a.size();
            if (size2 > i10) {
                break;
            }
            i10 -= size2;
            i11++;
        }
        return (T) ((b0.b.C0388b) arrayList.get(i11)).f32697a.get(i10);
    }

    @Override // T4.g0
    public final int getSize() {
        return this.f32632b + this.f32636f + this.f32633c;
    }

    @Override // T4.g0
    public final int n() {
        return this.f32633c;
    }

    public final void q(int i10, b0.b.C0388b page, int i11, int i12, C2934g c2934g, boolean z10) {
        kotlin.jvm.internal.l.g(page, "page");
        this.f32632b = i10;
        ArrayList arrayList = this.f32631a;
        arrayList.clear();
        arrayList.add(page);
        this.f32633c = i11;
        this.f32634d = i12;
        List<Value> list = page.f32697a;
        this.f32636f = list.size();
        this.f32635e = z10;
        this.f32637g = list.size() / 2;
        c2934g.A(0, getSize());
        V<T> v9 = c2934g.f32608d;
        c2934g.f32735V = v9.f32632b > 0 || v9.f32633c > 0;
    }

    public final boolean r(int i10, int i11) {
        ArrayList arrayList = this.f32631a;
        return this.f32636f > Integer.MAX_VALUE && arrayList.size() > 2 && this.f32636f - ((b0.b.C0388b) arrayList.get(i11)).f32697a.size() >= i10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return "leading " + this.f32632b + ", dataCount " + this.f32636f + ", trailing " + this.f32633c + ' ' + p042bi.v.j0(this.f32631a, " ", null, null, null, 62);
    }

    public V(V<T> v9) {
        ArrayList arrayList = new ArrayList();
        this.f32631a = arrayList;
        this.f32635e = true;
        arrayList.addAll(v9.f32631a);
        this.f32632b = v9.f32632b;
        this.f32633c = v9.f32633c;
        this.f32634d = v9.f32634d;
        this.f32635e = v9.f32635e;
        this.f32636f = v9.f32636f;
        this.f32637g = v9.f32637g;
    }
}
