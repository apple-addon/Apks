package p503yi;

import com.apple.android.music.library3.C3677b0;
import java.util.ArrayList;
import java.util.List;
import p020ai.k;
import p020ai.l;
import p020ai.m;
import p020ai.n;
import p042bi.o;
import p042bi.p;
import p042bi.x;
import p308oi.a;
import p426uj.AbstractC6333z;
import p426uj.d0;
import p445vi.r;
import p445vi.s;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c0 implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e0 f85718a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f85719b;

    public c0(e0 e0Var, a aVar) {
        this.f85718a = e0Var;
        this.f85719b = aVar;
    }

    @Override // p308oi.a
    public final Object invoke() {
        r rVar;
        e0 e0Var = this.f85718a;
        List<d0> listY = e0Var.f85726a.y();
        if (listY.isEmpty()) {
            return x.f36258a;
        }
        k kVarA = l.a(m.PUBLICATION, new C3677b0(e0Var, 2));
        List<d0> list = listY;
        ArrayList arrayList = new ArrayList(p.A(list, 10));
        int i10 = 0;
        for (Object obj : list) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                o.z();
                throw null;
            }
            d0 d0Var = (d0) obj;
            if (d0Var.b()) {
                rVar = r.f77887c;
            } else {
                AbstractC6333z type = d0Var.getType();
                kotlin.jvm.internal.l.f(type, "getType(...)");
                e0 e0Var2 = new e0(type, this.f85719b != null ? new d0(e0Var, i10, kVarA) : null);
                int i12 = e0.a.f85730a[d0Var.c().ordinal()];
                if (i12 == 1) {
                    rVar = new r(s.INVARIANT, e0Var2);
                } else if (i12 == 2) {
                    rVar = new r(s.IN, e0Var2);
                } else {
                    if (i12 != 3) {
                        throw new n();
                    }
                    rVar = new r(s.OUT, e0Var2);
                }
            }
            arrayList.add(rVar);
            i10 = i11;
        }
        return arrayList;
    }
}
