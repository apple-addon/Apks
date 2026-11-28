package p173i1;

import B0.c;
import F.C1112u;
import F.H;
import p252m1.A;

/* JADX INFO: renamed from: i1.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C5057n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c<C5056m> f59516a = new c<>(0, new C5056m[16]);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final H<C5057n> f59517b = new H<>(10);

    public boolean a(C1112u<x> c1112u, A a10, C5053j c5053j, boolean z10) {
        c<C5056m> cVar = this.f59516a;
        C5056m[] c5056mArr = cVar.f755a;
        int i10 = cVar.f757c;
        boolean z11 = false;
        for (int i11 = 0; i11 < i10; i11++) {
            z11 = c5056mArr[i11].a(c1112u, a10, c5053j, z10) || z11;
        }
        return z11;
    }

    public void b(C5053j c5053j) {
        c<C5056m> cVar = this.f59516a;
        int i10 = cVar.f757c;
        while (true) {
            i10--;
            if (-1 >= i10) {
                return;
            }
            if (cVar.f755a[i10].f59509d.f59985a == 0) {
                cVar.t(i10);
            }
        }
    }
}
