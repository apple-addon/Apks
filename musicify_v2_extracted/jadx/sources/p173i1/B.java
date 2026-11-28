package p173i1;

import F.C1112u;
import Oc.c;
import androidx.compose.ui.platform.a;
import p291o1.C5585u;
import p291o1.E;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final E f59419a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C5049f f59420b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final y f59421c = new y();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C5585u f59422d = new C5585u();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f59423e;

    public B(E e10) {
        this.f59419a = e10;
        this.f59420b = new C5049f(e10.f66494i0.f66677c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int a(z zVar, a aVar, boolean z10) {
        int i10;
        Object[] objArr;
        C5049f c5049f;
        int i11;
        int i12;
        C5585u c5585u = this.f59422d;
        if (this.f59423e) {
            return 0;
        }
        try {
            this.f59423e = true;
            C5053j c5053jA = this.f59421c.a(zVar, aVar);
            C1112u<x> c1112u = c5053jA.f59497a;
            int iK = c1112u.k();
            while (true) {
                if (i10 >= iK) {
                    objArr = true;
                    break;
                }
                x xVarL = c1112u.l(i10);
                i10 = (xVarL.f59534d || xVarL.f59538h) ? 0 : i10 + 1;
                objArr = false;
                break;
            }
            int iK2 = c1112u.k();
            int i13 = 0;
            while (true) {
                c5049f = this.f59420b;
                if (i13 >= iK2) {
                    break;
                }
                x xVarL2 = c1112u.l(i13);
                if (objArr != false || c.e(xVarL2)) {
                    E e10 = this.f59419a;
                    long j10 = xVarL2.f59533c;
                    C5585u c5585u2 = this.f59422d;
                    int i14 = xVarL2.f59539i;
                    E.c cVar = E.f66463u0;
                    e10.L(j10, c5585u2, i14, true);
                    if (!c5585u.f66798a.d()) {
                        c5049f.a(xVarL2.f59531a, c5585u, c.e(xVarL2));
                        c5585u.clear();
                    }
                }
                i13++;
            }
            boolean zB = c5049f.b(c5053jA, z10);
            if (c5053jA.f59499c) {
                i11 = 0;
                break;
            }
            int iK3 = c1112u.k();
            int i15 = 0;
            while (true) {
                if (i15 >= iK3) {
                    i11 = 0;
                    break;
                }
                x xVarL3 = c1112u.l(i15);
                if (!U0.c.b(c.m(xVarL3, true), 0L) && xVarL3.b()) {
                    i11 = 1;
                    break;
                }
                i15++;
            }
            int iK4 = c1112u.k();
            for (int i16 = 0; i16 < iK4; i16++) {
                if (c1112u.l(i16).b()) {
                    i12 = 1;
                    return (((i11 << 1) | (zB ? 1 : 0)) == true ? 1 : 0) | (i12 << 2);
                }
            }
            i12 = 0;
            return (((i11 << 1) | (zB ? 1 : 0)) == true ? 1 : 0) | (i12 << 2);
        } finally {
            this.f59423e = false;
        }
    }
}
