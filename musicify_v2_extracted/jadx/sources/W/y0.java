package W;

import J3.C1334e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class y0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final B0.c<C2641g<T>> f24645a = new B0.c<>(0, new C2641g[16]);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f24646b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C2641g<? extends T> f24647c;

    public final void a(int i10, r.a aVar) {
        if (i10 < 0) {
            R.d.a("size should be >=0");
        }
        if (i10 == 0) {
            return;
        }
        C2641g c2641g = new C2641g(this.f24646b, i10, aVar);
        this.f24646b += i10;
        this.f24645a.e(c2641g);
    }

    public final C2641g<T> b(int i10) {
        if (i10 < 0 || i10 >= this.f24646b) {
            StringBuilder sbC = C1334e.c(i10, "Index ", ", size ");
            sbC.append(this.f24646b);
            R.d.e(sbC.toString());
        }
        C2641g<? extends T> c2641g = this.f24647c;
        if (c2641g != null) {
            int i11 = c2641g.f24503a;
            if (i10 < c2641g.f24504b + i11 && i11 <= i10) {
                return c2641g;
            }
        }
        B0.c<C2641g<T>> cVar = this.f24645a;
        C2641g c2641g2 = (C2641g<? extends T>) cVar.f755a[Fi.i.b(i10, cVar)];
        this.f24647c = c2641g2;
        return c2641g2;
    }
}
