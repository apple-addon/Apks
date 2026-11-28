package J4;

import android.os.RemoteException;
import java.util.List;
import p509z3.BinderC7046i;
import p509z3.C7059w;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class I implements C1391e1.c, BinderC1495z1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8129a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8130b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f8131c;

    public /* synthetic */ I(Object obj, int i10, Object obj2) {
        this.f8130b = obj;
        this.f8129a = i10;
        this.f8131c = obj2;
    }

    @Override // J4.C1391e1.c
    public void e(r rVar, int i10) throws RemoteException {
        C1391e1 c1391e1 = (C1391e1) this.f8130b;
        c1391e1.getClass();
        Uf.E.b bVar = Uf.E.f22670b;
        Uf.E.a aVar = new Uf.E.a();
        int i11 = 0;
        while (true) {
            List list = (List) this.f8131c;
            if (i11 >= list.size()) {
                rVar.q1(c1391e1.f8499c, i10, this.f8129a, new BinderC7046i(aVar.g()));
                return;
            } else {
                aVar.c(((C7059w) list.get(i11)).d(c1391e1.x0(), true));
                i11++;
            }
        }
    }

    @Override // J4.BinderC1495z1.a
    public void f(C1391e1 c1391e1) {
        C1488y c1488y = (C1488y) c1391e1;
        if (c1488y.k()) {
            F9.g gVar = new F9.g(c1488y, (String) this.f8130b, this.f8129a, (A1.a) this.f8131c);
            C1483x c1483x = c1488y.f9125J;
            C1483x.a aVar = (C1483x.a) c1483x.f7997d;
            if (aVar != null) {
                C3.d0.S(c1483x.f7998e, new RunnableC1473v(gVar, 0, aVar));
            }
        }
    }
}
