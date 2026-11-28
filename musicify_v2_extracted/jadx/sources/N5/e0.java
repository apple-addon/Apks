package N5;

import J3.C1344j;
import Nj.C1699g;
import androidx.work.impl.WorkDatabase;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import p446w0.C6461n4;
import p446w0.EnumC6468o4;
import p446w0.H2;
import p446w0.I2;
import p446w0.L2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e0 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13028a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f13029b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f13030c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f13031d;

    public /* synthetic */ e0(Object obj, Object obj2, Object obj3, int i10) {
        this.f13028a = i10;
        this.f13029b = obj;
        this.f13030c = obj2;
        this.f13031d = obj3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.a
    public final Object invoke() {
        final boolean z10;
        switch (this.f13028a) {
            case 0:
                M5.B b10 = (M5.B) this.f13031d;
                Z z11 = (Z) this.f13029b;
                String str = (String) this.f13030c;
                U5.A aG = z11.f13011c.g();
                List<U5.z.b> listQ = aG.q(str);
                if (listQ.size() > 1) {
                    throw new UnsupportedOperationException("Can't apply UPDATE policy to the chains of work.");
                }
                U5.z.b bVar = (U5.z.b) p042bi.v.d0(listQ);
                if (bVar == null) {
                    androidx.work.impl.utils.d.a(new C(z11, str, M5.j.KEEP, Bd.c.l(b10)));
                    Unit unit = Unit.f62964a;
                    return Unit.f62964a;
                }
                String str2 = bVar.f22192a;
                U5.z zVarI = aG.i(str2);
                if (zVarI == null) {
                    throw new IllegalStateException(C1344j.e("WorkSpec with ", str2, ", that matches a name \"", str, "\", wasn't found"));
                }
                if (!zVarI.c()) {
                    throw new UnsupportedOperationException("Can't update OneTimeWorker to Periodic Worker. Update operation must preserve worker's type.");
                }
                if (bVar.f22193b == M5.C.b.CANCELLED) {
                    aG.a(str2);
                    androidx.work.impl.utils.d.a(new C(z11, str, M5.j.KEEP, Bd.c.l(b10)));
                    Unit unit2 = Unit.f62964a;
                    return Unit.f62964a;
                }
                final U5.z zVarB = U5.z.b(b10.f12241b, bVar.f22192a, null, null, null, 0, 0L, 0, 0, 0L, 0, 33554430);
                C1665p c1665p = z11.f13014f;
                kotlin.jvm.internal.l.f(c1665p, "getProcessor(...)");
                final WorkDatabase workDatabase = z11.f13011c;
                kotlin.jvm.internal.l.f(workDatabase, "getWorkDatabase(...)");
                androidx.work.a aVar = z11.f13010b;
                kotlin.jvm.internal.l.f(aVar, "<get-configuration>(...)");
                final List<r> list = z11.f13013e;
                kotlin.jvm.internal.l.f(list, "getSchedulers(...)");
                U5.A aG2 = workDatabase.g();
                final String str3 = zVarB.f22169a;
                final U5.z zVarI2 = aG2.i(str3);
                if (zVarI2 == null) {
                    throw new IllegalArgumentException(F9.j.c("Worker with ", str3, " doesn't exist"));
                }
                if (zVarI2.f22170b.a()) {
                    M5.D.a aVar2 = M5.D.a.NOT_APPLIED;
                } else {
                    if (zVarI2.c() ^ zVarB.c()) {
                        StringBuilder sb2 = new StringBuilder("Can't update ");
                        sb2.append(zVarI2.c() ? "Periodic" : "OneTime");
                        sb2.append(" Worker to ");
                        throw new UnsupportedOperationException(J3.B.a(sb2, zVarB.c() ? "Periodic" : "OneTime", " Worker. Update operation must preserve worker's type."));
                    }
                    synchronized (c1665p.f13109k) {
                        z10 = c1665p.c(str3) != null;
                        break;
                    }
                    if (!z10) {
                        Iterator<T> it = list.iterator();
                        while (it.hasNext()) {
                            ((r) it.next()).a(str3);
                        }
                    }
                    final Set<String> set = b10.f12242c;
                    workDatabase.runInTransaction(new Runnable() { // from class: N5.f0
                        @Override // java.lang.Runnable
                        public final void run() {
                            WorkDatabase workDatabase2 = workDatabase;
                            U5.A aG3 = workDatabase2.g();
                            U5.U uH = workDatabase2.h();
                            U5.z zVar = zVarI2;
                            M5.C.b bVar2 = zVar.f22170b;
                            long j10 = zVar.f22181n;
                            int i10 = zVar.f22187t + 1;
                            long j11 = zVar.f22188u;
                            int i11 = zVar.f22189v;
                            U5.z zVar2 = zVarB;
                            U5.z zVarB2 = U5.z.b(zVar2, null, bVar2, null, null, zVar.f22179k, j10, zVar.f22186s, i10, j11, i11, 29613053);
                            if (zVar2.f22189v == 1) {
                                zVarB2.f22188u = zVar2.f22188u;
                                zVarB2.f22189v++;
                            }
                            aG3.v(androidx.work.impl.utils.e.b(list, zVarB2));
                            String str4 = str3;
                            uH.c(str4);
                            uH.d(str4, set);
                            if (z10) {
                                return;
                            }
                            aG3.c(-1L, str4);
                            workDatabase2.f().a(str4);
                        }
                    });
                    if (!z10) {
                        C1669u.b(aVar, workDatabase, list);
                    }
                    M5.D.a aVar3 = M5.D.a.NOT_APPLIED;
                }
                return Unit.f62964a;
            default:
                C6461n4 c6461n4 = (C6461n4) this.f13029b;
                int i10 = L2.a.f78356a[((EnumC6468o4) c6461n4.f79432d.f82715g.getValue()).ordinal()];
                if (i10 != 1) {
                    Nj.G g10 = (Nj.G) this.f13031d;
                    if (i10 != 2) {
                        C1699g.c(g10, null, null, new I2(c6461n4, null), 3);
                    } else {
                        C1699g.c(g10, null, null, new H2(c6461n4, null), 3);
                    }
                } else {
                    ((p308oi.a) this.f13030c).invoke();
                    Unit unit3 = Unit.f62964a;
                }
                return Unit.f62964a;
        }
    }
}
