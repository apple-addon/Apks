package M0;

import F.L;
import java.util.Arrays;
import java.util.HashMap;
import kotlin.Unit;
import p242la.C5335f0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c extends C1640b {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final C1640b f11874o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f11875p;

    public c(long j10, l lVar, p308oi.l<Object, Unit> lVar2, p308oi.l<Object, Unit> lVar3, C1640b c1640b) {
        super(j10, lVar, lVar2, lVar3);
        this.f11874o = c1640b;
        c1640b.k();
    }

    @Override // M0.C1640b, M0.g
    public final void c() {
        if (this.f11882c) {
            return;
        }
        super.c();
        if (this.f11875p) {
            return;
        }
        this.f11875p = true;
        this.f11874o.l();
    }

    @Override // M0.C1640b
    public final i w() {
        c cVar;
        C1640b c1640b = this.f11874o;
        if (c1640b.f11873m || c1640b.f11882c) {
            return new i.a(this);
        }
        L<w> l = this.f11869h;
        long j10 = this.f11881b;
        HashMap mapB = l != null ? n.b(c1640b.g(), this, this.f11874o.d()) : null;
        Object obj = n.f11908c;
        synchronized (obj) {
            try {
                n.c(this);
                if (l == null || l.f3557d == 0) {
                    cVar = this;
                    cVar.a();
                    Unit unit = Unit.f62964a;
                } else {
                    cVar = this;
                    i iVarZ = cVar.z(this.f11874o.g(), l, mapB, this.f11874o.d());
                    if (!kotlin.jvm.internal.l.c(iVarZ, i.b.f11885a)) {
                        return iVarZ;
                    }
                    L<w> lX = cVar.f11874o.x();
                    if (lX != null) {
                        lX.j(l);
                    } else {
                        cVar.f11874o.B(l);
                        cVar.f11869h = null;
                    }
                }
                if (kotlin.jvm.internal.l.i(cVar.f11874o.g(), j10) < 0) {
                    cVar.f11874o.v();
                }
                C1640b c1640b2 = cVar.f11874o;
                c1640b2.r(c1640b2.d().e(j10).d(cVar.f11871j));
                cVar.f11874o.A(j10);
                C1640b c1640b3 = cVar.f11874o;
                int i10 = cVar.f11883d;
                cVar.f11883d = -1;
                if (i10 >= 0) {
                    int[] iArr = c1640b3.f11872k;
                    kotlin.jvm.internal.l.g(iArr, "<this>");
                    int length = iArr.length;
                    int[] iArrCopyOf = Arrays.copyOf(iArr, length + 1);
                    iArrCopyOf[length] = i10;
                    c1640b3.f11872k = iArrCopyOf;
                } else {
                    c1640b3.getClass();
                }
                C1640b c1640b4 = cVar.f11874o;
                l lVar = cVar.f11871j;
                c1640b4.getClass();
                synchronized (obj) {
                    c1640b4.f11871j = c1640b4.f11871j.g(lVar);
                    Unit unit2 = Unit.f62964a;
                    C1640b c1640b5 = cVar.f11874o;
                    int[] iArrE = cVar.f11872k;
                    c1640b5.getClass();
                    if (iArrE.length != 0) {
                        int[] iArr2 = c1640b5.f11872k;
                        if (iArr2.length != 0) {
                            iArrE = C5335f0.E(iArr2, iArrE);
                        }
                        c1640b5.f11872k = iArrE;
                    }
                }
                cVar.f11873m = true;
                if (!cVar.f11875p) {
                    cVar.f11875p = true;
                    cVar.f11874o.l();
                }
                return i.b.f11885a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
