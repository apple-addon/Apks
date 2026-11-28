package androidx.paging;

import bi.C10083v;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p195J3.C2495e;
import p402T4.InterfaceC6320g0;

/* JADX INFO: renamed from: androidx.paging.V */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9301V<T> extends AbstractList<T> implements C9339r.a<Object>, InterfaceC6320g0<T> {

    /* JADX INFO: renamed from: a */
    public final ArrayList f33127a;

    /* JADX INFO: renamed from: b */
    public int f33128b;

    /* JADX INFO: renamed from: c */
    public int f33129c;

    /* JADX INFO: renamed from: d */
    public int f33130d;

    /* JADX INFO: renamed from: e */
    public boolean f33131e;

    /* JADX INFO: renamed from: f */
    public int f33132f;

    /* JADX INFO: renamed from: g */
    public int f33133g;

    public C9301V() {
        this.f33127a = new ArrayList();
        this.f33131e = true;
    }

    @Override // p402T4.InterfaceC6320g0
    /* JADX INFO: renamed from: d */
    public final int mo8631d() {
        return this.f33132f;
    }

    @Override // androidx.paging.C9339r.a
    /* JADX INFO: renamed from: e */
    public final Object mo13182e() {
        if (!this.f33131e || this.f33129c > 0) {
            return ((AbstractC9309b0.b.C26106b) C10083v.m14456l0(this.f33127a)).f33196c;
        }
        return null;
    }

    @Override // p402T4.InterfaceC6320g0
    /* JADX INFO: renamed from: f */
    public final int mo8632f() {
        return this.f33128b;
    }

    @Override // androidx.paging.C9339r.a
    /* JADX INFO: renamed from: g */
    public final Object mo13183g() {
        if (!this.f33131e || this.f33128b + this.f33130d > 0) {
            return ((AbstractC9309b0.b.C26106b) C10083v.m14446b0(this.f33127a)).f33195b;
        }
        return null;
    }

    @Override // java.util.AbstractList, java.util.List
    public final T get(int i10) {
        int i11 = i10 - this.f33128b;
        if (i10 < 0 || i10 >= getSize()) {
            StringBuilder sbM3981c = C2495e.m3981c(i10, "Index: ", ", Size: ");
            sbM3981c.append(getSize());
            throw new IndexOutOfBoundsException(sbM3981c.toString());
        }
        if (i11 < 0 || i11 >= this.f33132f) {
            return null;
        }
        return getItem(i11);
    }

    @Override // p402T4.InterfaceC6320g0
    public final T getItem(int i10) {
        ArrayList arrayList = this.f33127a;
        int size = arrayList.size();
        int i11 = 0;
        while (i11 < size) {
            int size2 = ((AbstractC9309b0.b.C26106b) arrayList.get(i11)).f33194a.size();
            if (size2 > i10) {
                break;
            }
            i10 -= size2;
            i11++;
        }
        return (T) ((AbstractC9309b0.b.C26106b) arrayList.get(i11)).f33194a.get(i10);
    }

    @Override // p402T4.InterfaceC6320g0
    public final int getSize() {
        return this.f33128b + this.f33132f + this.f33129c;
    }

    @Override // p402T4.InterfaceC6320g0
    /* JADX INFO: renamed from: n */
    public final int mo8633n() {
        return this.f33129c;
    }

    /* JADX INFO: renamed from: q */
    public final void m13184q(int i10, AbstractC9309b0.b.C26106b page, int i11, int i12, C9318g c9318g, boolean z10) {
        C19981l.m26525g(page, "page");
        this.f33128b = i10;
        ArrayList arrayList = this.f33127a;
        arrayList.clear();
        arrayList.add(page);
        this.f33129c = i11;
        this.f33130d = i12;
        List<Value> list = page.f33194a;
        this.f33132f = list.size();
        this.f33131e = z10;
        this.f33133g = list.size() / 2;
        c9318g.m13158A(0, getSize());
        C9301V<T> c9301v = c9318g.f33104d;
        c9318g.f33232V = c9301v.f33128b > 0 || c9301v.f33129c > 0;
    }

    /* JADX INFO: renamed from: r */
    public final boolean m13185r(int i10, int i11) {
        ArrayList arrayList = this.f33127a;
        return this.f33132f > Integer.MAX_VALUE && arrayList.size() > 2 && this.f33132f - ((AbstractC9309b0.b.C26106b) arrayList.get(i11)).f33194a.size() >= i10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return "leading " + this.f33128b + ", dataCount " + this.f33132f + ", trailing " + this.f33129c + ' ' + C10083v.m14454j0(this.f33127a, " ", null, null, null, 62);
    }

    public C9301V(C9301V<T> c9301v) {
        ArrayList arrayList = new ArrayList();
        this.f33127a = arrayList;
        this.f33131e = true;
        arrayList.addAll(c9301v.f33127a);
        this.f33128b = c9301v.f33128b;
        this.f33129c = c9301v.f33129c;
        this.f33130d = c9301v.f33130d;
        this.f33131e = c9301v.f33131e;
        this.f33132f = c9301v.f33132f;
        this.f33133g = c9301v.f33133g;
    }
}
