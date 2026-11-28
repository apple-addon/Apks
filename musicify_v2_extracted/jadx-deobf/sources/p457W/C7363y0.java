package p457W;

import p022B0.C0212c;
import p127Fi.C1443i;
import p195J3.C2495e;
import p356R.C4907d;

/* JADX INFO: renamed from: W.y0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7363y0<T> {

    /* JADX INFO: renamed from: a */
    public final C0212c<C7326g<T>> f24967a = new C0212c<>(0, new C7326g[16]);

    /* JADX INFO: renamed from: b */
    public int f24968b;

    /* JADX INFO: renamed from: c */
    public C7326g<? extends T> f24969c;

    /* JADX INFO: renamed from: a */
    public final void m9805a(int i10, AbstractC7348r.a aVar) {
        if (i10 < 0) {
            C4907d.m7139a("size should be >=0");
        }
        if (i10 == 0) {
            return;
        }
        C7326g c7326g = new C7326g(this.f24968b, i10, aVar);
        this.f24968b += i10;
        this.f24967a.m403e(c7326g);
    }

    /* JADX INFO: renamed from: b */
    public final C7326g<T> m9806b(int i10) {
        if (i10 < 0 || i10 >= this.f24968b) {
            StringBuilder sbM3981c = C2495e.m3981c(i10, "Index ", ", size ");
            sbM3981c.append(this.f24968b);
            C4907d.m7143e(sbM3981c.toString());
        }
        C7326g<? extends T> c7326g = this.f24969c;
        if (c7326g != null) {
            int i11 = c7326g.f24823a;
            if (i10 < c7326g.f24824b + i11 && i11 <= i10) {
                return c7326g;
            }
        }
        C0212c<C7326g<T>> c0212c = this.f24967a;
        C7326g c7326g2 = (C7326g<? extends T>) c0212c.f732a[C1443i.m2482b(i10, c0212c)];
        this.f24969c = c7326g2;
        return c7326g2;
    }
}
