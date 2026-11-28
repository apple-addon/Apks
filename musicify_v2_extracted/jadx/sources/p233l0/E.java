package p233l0;

import B0.c;
import kotlin.Unit;
import p024b0.C2991b1;
import p213k0.a;
import p213k0.e;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m1 f63028a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f63029b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c<l<a, Unit>> f63030c = new c<>(0, new l[16]);

    public E(m1 m1Var) {
        this.f63028a = m1Var;
    }

    public final void a() {
        this.f63029b++;
    }

    public final boolean b() {
        int i10 = this.f63029b - 1;
        this.f63029b = i10;
        if (i10 == 0) {
            c<l<a, Unit>> cVar = this.f63030c;
            if (cVar.f757c != 0) {
                m1 m1Var = this.f63028a;
                e eVar = m1Var.f63325a;
                C2991b1 c2991b1 = m1Var.f63326b;
                p270n0.c cVar2 = p270n0.c.MergeIfPossible;
                eVar.f61749b.a().b();
                a aVar = eVar.f61749b;
                l<a, Unit>[] lVarArr = cVar.f755a;
                int i11 = cVar.f757c;
                for (int i12 = 0; i12 < i11; i12++) {
                    lVarArr[i12].invoke(aVar);
                }
                m1Var.l(aVar);
                e.a(eVar, c2991b1, false, cVar2);
                cVar.o();
            }
        }
        return this.f63029b > 0;
    }
}
