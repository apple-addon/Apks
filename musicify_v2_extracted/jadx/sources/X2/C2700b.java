package X2;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: X2.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2700b extends p310p.b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f25506d;

    public C2700b(p pVar) {
        super(pVar);
        this.f25506d = pVar.f25529a;
    }

    @Override // p506z0.InterfaceC6959c
    public final void c(int i10, int i11, int i12) {
        ArrayList arrayListP = p();
        int i13 = i10 > i11 ? i11 : i11 - i12;
        if (i12 != 1) {
            List listSubList = arrayListP.subList(i10, i12 + i10);
            ArrayList arrayListO0 = p042bi.v.O0(listSubList);
            listSubList.clear();
            arrayListP.addAll(i13, arrayListO0);
            return;
        }
        if (i10 == i11 + 1 || i10 == i11 - 1) {
            arrayListP.set(i10, arrayListP.set(i11, arrayListP.get(i10)));
        } else {
            arrayListP.add(i13, arrayListP.remove(i10));
        }
    }

    @Override // p506z0.InterfaceC6959c
    public final void d(int i10, int i11) {
        ArrayList arrayListP = p();
        if (i11 == 1) {
            arrayListP.remove(i10);
        } else {
            arrayListP.subList(i10, i11 + i10).clear();
        }
    }

    @Override // p506z0.InterfaceC6959c
    public final void e(int i10, Object obj) {
        k kVar = (k) obj;
        Object obj2 = this.f67475c;
        kotlin.jvm.internal.l.e(obj2, "null cannot be cast to non-null type androidx.glance.EmittableWithChildren");
        int i11 = ((p) obj2).f25529a;
        if (i11 > 0) {
            if (kVar instanceof p) {
                p pVar = (p) kVar;
                pVar.f25529a = pVar.f25530b ? this.f25506d : i11 - 1;
            }
            p().add(i10, kVar);
            return;
        }
        StringBuilder sb2 = new StringBuilder("Too many embedded views for the current surface. The maximum depth is: ");
        Object obj3 = this.f67473a;
        kotlin.jvm.internal.l.e(obj3, "null cannot be cast to non-null type androidx.glance.EmittableWithChildren");
        sb2.append(((p) obj3).f25529a);
        throw new IllegalArgumentException(sb2.toString().toString());
    }

    @Override // p506z0.InterfaceC6959c
    public final /* bridge */ /* synthetic */ void i(int i10, Object obj) {
    }

    @Override // p310p.b
    public final void o() {
        Object obj = this.f67473a;
        kotlin.jvm.internal.l.e(obj, "null cannot be cast to non-null type androidx.glance.EmittableWithChildren");
        ((p) obj).f25531c.clear();
    }

    public final ArrayList p() {
        k kVar = (k) this.f67475c;
        if (kVar instanceof p) {
            return ((p) kVar).f25531c;
        }
        throw new IllegalStateException("Current node cannot accept children");
    }
}
