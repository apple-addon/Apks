package p279N5;

import androidx.work.C9552a;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.utils.C9560d;
import androidx.work.impl.utils.C9561e;
import bi.C10083v;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p118F9.C1364j;
import p195J3.C2446B;
import p195J3.C2505j;
import p258M5.AbstractC3616D;
import p258M5.C3614B;
import p258M5.C3615C;
import p258M5.EnumC3631j;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p424U5.C6665z;
import p424U5.InterfaceC6617A;
import p424U5.InterfaceC6636U;
import p803oi.InterfaceC21222a;
import p920w0.C23916H2;
import p920w0.C23923I2;
import p920w0.C23944L2;
import p920w0.C24154n4;
import p920w0.EnumC24162o4;

/* JADX INFO: renamed from: N5.e0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C3880e0 implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f13192a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f13193b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f13194c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f13195d;

    public /* synthetic */ C3880e0(Object obj, Object obj2, Object obj3, int i10) {
        this.f13192a = i10;
        this.f13193b = obj;
        this.f13194c = obj2;
        this.f13195d = obj3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        final boolean z10;
        switch (this.f13192a) {
            case 0:
                C3614B c3614b = (C3614B) this.f13195d;
                C3870Z c3870z = (C3870Z) this.f13193b;
                String str = (String) this.f13194c;
                InterfaceC6617A interfaceC6617AMo13940g = c3870z.f13175c.mo13940g();
                List<C6665z.b> listMo8980q = interfaceC6617AMo13940g.mo8980q(str);
                if (listMo8980q.size() > 1) {
                    throw new UnsupportedOperationException("Can't apply UPDATE policy to the chains of work.");
                }
                C6665z.b bVar = (C6665z.b) C10083v.m14448d0(listMo8980q);
                if (bVar == null) {
                    C9560d.m13949a(new C3848C(c3870z, str, EnumC3631j.KEEP, C0354c.m568l(c3614b)));
                    Unit unit = Unit.f64582a;
                    return Unit.f64582a;
                }
                String str2 = bVar.f22477a;
                C6665z c6665zMo8972i = interfaceC6617AMo13940g.mo8972i(str2);
                if (c6665zMo8972i == null) {
                    throw new IllegalStateException(C2505j.m3999e("WorkSpec with ", str2, ", that matches a name \"", str, "\", wasn't found"));
                }
                if (!c6665zMo8972i.m9024c()) {
                    throw new UnsupportedOperationException("Can't update OneTimeWorker to Periodic Worker. Update operation must preserve worker's type.");
                }
                if (bVar.f22478b == C3615C.b.CANCELLED) {
                    interfaceC6617AMo13940g.mo8964a(str2);
                    C9560d.m13949a(new C3848C(c3870z, str, EnumC3631j.KEEP, C0354c.m568l(c3614b)));
                    Unit unit2 = Unit.f64582a;
                    return Unit.f64582a;
                }
                final C6665z c6665zM9022b = C6665z.m9022b(c3614b.f12393b, bVar.f22477a, null, null, null, 0, 0L, 0, 0, 0L, 0, 33554430);
                C3901p c3901p = c3870z.f13178f;
                C19981l.m26524f(c3901p, "getProcessor(...)");
                final WorkDatabase workDatabase = c3870z.f13175c;
                C19981l.m26524f(workDatabase, "getWorkDatabase(...)");
                C9552a c9552a = c3870z.f13174b;
                C19981l.m26524f(c9552a, "<get-configuration>(...)");
                final List<InterfaceC3904r> list = c3870z.f13177e;
                C19981l.m26524f(list, "getSchedulers(...)");
                InterfaceC6617A interfaceC6617AMo13940g2 = workDatabase.mo13940g();
                final String str3 = c6665zM9022b.f22452a;
                final C6665z c6665zMo8972i2 = interfaceC6617AMo13940g2.mo8972i(str3);
                if (c6665zMo8972i2 == null) {
                    throw new IllegalArgumentException(C1364j.m2297c("Worker with ", str3, " doesn't exist"));
                }
                if (c6665zMo8972i2.f22453b.m5627a()) {
                    AbstractC3616D.a aVar = AbstractC3616D.a.NOT_APPLIED;
                } else {
                    if (c6665zMo8972i2.m9024c() ^ c6665zM9022b.m9024c()) {
                        StringBuilder sb2 = new StringBuilder("Can't update ");
                        sb2.append(c6665zMo8972i2.m9024c() ? "Periodic" : "OneTime");
                        sb2.append(" Worker to ");
                        throw new UnsupportedOperationException(C2446B.m3847a(sb2, c6665zM9022b.m9024c() ? "Periodic" : "OneTime", " Worker. Update operation must preserve worker's type."));
                    }
                    synchronized (c3901p.f13274k) {
                        z10 = c3901p.m5977c(str3) != null;
                        break;
                    }
                    if (!z10) {
                        Iterator<T> it = list.iterator();
                        while (it.hasNext()) {
                            ((InterfaceC3904r) it.next()).mo5980a(str3);
                        }
                    }
                    final Set<String> set = c3614b.f12394c;
                    workDatabase.runInTransaction(new Runnable() { // from class: N5.f0
                        @Override // java.lang.Runnable
                        public final void run() {
                            WorkDatabase workDatabase2 = workDatabase;
                            InterfaceC6617A interfaceC6617AMo13940g3 = workDatabase2.mo13940g();
                            InterfaceC6636U interfaceC6636UMo13941h = workDatabase2.mo13941h();
                            C6665z c6665z = c6665zMo8972i2;
                            C3615C.b bVar2 = c6665z.f22453b;
                            long j10 = c6665z.f22465n;
                            int i10 = c6665z.f22471t + 1;
                            long j11 = c6665z.f22472u;
                            int i11 = c6665z.f22473v;
                            C6665z c6665z2 = c6665zM9022b;
                            C6665z c6665zM9022b2 = C6665z.m9022b(c6665z2, null, bVar2, null, null, c6665z.f22462k, j10, c6665z.f22470s, i10, j11, i11, 29613053);
                            if (c6665z2.f22473v == 1) {
                                c6665zM9022b2.f22472u = c6665z2.f22472u;
                                c6665zM9022b2.f22473v++;
                            }
                            interfaceC6617AMo13940g3.mo8985v(C9561e.m13952b(list, c6665zM9022b2));
                            String str4 = str3;
                            interfaceC6636UMo13941h.mo8994c(str4);
                            interfaceC6636UMo13941h.m8995d(str4, set);
                            if (z10) {
                                return;
                            }
                            interfaceC6617AMo13940g3.mo8966c(-1L, str4);
                            workDatabase2.mo13939f().mo9019a(str4);
                        }
                    });
                    if (!z10) {
                        C3907u.m5984b(c9552a, workDatabase, list);
                    }
                    AbstractC3616D.a aVar2 = AbstractC3616D.a.NOT_APPLIED;
                }
                return Unit.f64582a;
            default:
                C24154n4 c24154n4 = (C24154n4) this.f13193b;
                int i10 = C23944L2.a.f80133a[((EnumC24162o4) c24154n4.f81236d.f84562g.getValue()).ordinal()];
                if (i10 != 1) {
                    InterfaceC4052G interfaceC4052G = (InterfaceC4052G) this.f13195d;
                    if (i10 != 2) {
                        C4101g.m6221c(interfaceC4052G, null, null, new C23923I2(c24154n4, null), 3);
                    } else {
                        C4101g.m6221c(interfaceC4052G, null, null, new C23916H2(c24154n4, null), 3);
                    }
                } else {
                    ((InterfaceC21222a) this.f13194c).invoke();
                    Unit unit3 = Unit.f64582a;
                }
                return Unit.f64582a;
        }
    }
}
