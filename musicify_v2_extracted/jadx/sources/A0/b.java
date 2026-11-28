package A0;

import java.util.ArrayList;
import p506z0.AbstractC7007x;
import p506z0.C6953a;
import p506z0.C6991o0;
import p506z0.C6993p0;
import p506z0.C6994q;
import p506z0.C7003v;
import p506z0.k1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C6994q f50a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a f51b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f52c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f55f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f56g;
    public int l;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Ag.b f53d = new Ag.b();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f54e = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList<Object> f57h = new ArrayList<>();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f58i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f59j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f60k = -1;

    public b(C6994q c6994q, a aVar) {
        this.f50a = c6994q;
        this.f51b = aVar;
    }

    public final void a(C6991o0 c6991o0, AbstractC7007x abstractC7007x, C6993p0 c6993p0, C6993p0 c6993p1) {
        a aVar = this.f51b;
        aVar.getClass();
        d.C0931e c0931e = d.C0931e.f79c;
        h hVar = aVar.f49b;
        hVar.l1(c0931e);
        int i10 = hVar.f111g - hVar.f106b[hVar.f107c - 1].f64b;
        Object[] objArr = hVar.f110f;
        objArr[i10] = c6991o0;
        objArr[i10 + 1] = abstractC7007x;
        objArr[i10 + 3] = c6993p1;
        objArr[i10 + 2] = c6993p0;
    }

    public final void b() {
        d();
        ArrayList<Object> arrayList = this.f57h;
        if (arrayList.isEmpty()) {
            this.f56g++;
        } else {
            arrayList.remove(arrayList.size() - 1);
        }
    }

    public final void c() {
        int i10 = this.f56g;
        if (i10 > 0) {
            a aVar = this.f51b;
            aVar.getClass();
            d.I i11 = d.I.f73c;
            h hVar = aVar.f49b;
            hVar.l1(i11);
            hVar.f108d[hVar.f109e - hVar.f106b[hVar.f107c - 1].f63a] = i10;
            this.f56g = 0;
        }
        ArrayList<Object> arrayList = this.f57h;
        if (arrayList.isEmpty()) {
            return;
        }
        a aVar2 = this.f51b;
        int size = arrayList.size();
        Object[] objArr = new Object[size];
        for (int i12 = 0; i12 < size; i12++) {
            objArr[i12] = arrayList.get(i12);
        }
        aVar2.getClass();
        if (size != 0) {
            d.C0934h c0934h = d.C0934h.f82c;
            h hVar2 = aVar2.f49b;
            hVar2.l1(c0934h);
            h.b.a(hVar2, 0, objArr);
        }
        arrayList.clear();
    }

    public final void d() {
        int i10 = this.l;
        if (i10 > 0) {
            int i11 = this.f58i;
            if (i11 >= 0) {
                c();
                a aVar = this.f51b;
                aVar.getClass();
                d.y yVar = d.y.f99c;
                h hVar = aVar.f49b;
                hVar.l1(yVar);
                int i12 = hVar.f109e - hVar.f106b[hVar.f107c - 1].f63a;
                int[] iArr = hVar.f108d;
                iArr[i12] = i11;
                iArr[i12 + 1] = i10;
                this.f58i = -1;
            } else {
                int i13 = this.f60k;
                int i14 = this.f59j;
                c();
                a aVar2 = this.f51b;
                aVar2.getClass();
                d.s sVar = d.s.f93c;
                h hVar2 = aVar2.f49b;
                hVar2.l1(sVar);
                int i15 = hVar2.f109e - hVar2.f106b[hVar2.f107c - 1].f63a;
                int[] iArr2 = hVar2.f108d;
                iArr2[i15 + 1] = i13;
                iArr2[i15] = i14;
                iArr2[i15 + 2] = i10;
                this.f59j = -1;
                this.f60k = -1;
            }
            this.l = 0;
        }
    }

    public final void e(boolean z10) {
        C6994q c6994q = this.f50a;
        int i10 = z10 ? c6994q.f86127G.f86057i : c6994q.f86127G.f86055g;
        int i11 = i10 - this.f55f;
        if (i11 < 0) {
            C7003v.a("Tried to seek backward");
        }
        if (i11 > 0) {
            a aVar = this.f51b;
            aVar.getClass();
            d.C0928a c0928a = d.C0928a.f75c;
            h hVar = aVar.f49b;
            hVar.l1(c0928a);
            hVar.f108d[hVar.f109e - hVar.f106b[hVar.f107c - 1].f63a] = i11;
            this.f55f = i10;
        }
    }

    public final void f() {
        k1 k1Var = this.f50a.f86127G;
        if (k1Var.f86051c > 0) {
            int i10 = k1Var.f86057i;
            Ag.b bVar = this.f53d;
            if (bVar.a(-2) != i10) {
                if (!this.f52c && this.f54e) {
                    e(false);
                    a aVar = this.f51b;
                    aVar.getClass();
                    aVar.f49b.l1(d.n.f88c);
                    this.f52c = true;
                }
                if (i10 > 0) {
                    C6953a c6953aA = k1Var.a(i10);
                    bVar.c(i10);
                    e(false);
                    a aVar2 = this.f51b;
                    aVar2.getClass();
                    d.m mVar = d.m.f87c;
                    h hVar = aVar2.f49b;
                    hVar.l1(mVar);
                    h.b.a(hVar, 0, c6953aA);
                    this.f52c = true;
                }
            }
        }
    }

    public final void g(int i10, int i11) {
        if (i11 > 0) {
            if (!(i10 >= 0)) {
                C7003v.a("Invalid remove index " + i10);
            }
            if (this.f58i == i10) {
                this.l += i11;
                return;
            }
            d();
            this.f58i = i10;
            this.l = i11;
        }
    }
}
