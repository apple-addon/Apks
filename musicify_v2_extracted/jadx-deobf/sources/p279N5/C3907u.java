package p279N5;

import androidx.work.C9552a;
import androidx.work.impl.WorkDatabase;
import java.util.Iterator;
import java.util.List;
import p048C4.C0558f;
import p258M5.AbstractC3639r;
import p424U5.C6665z;
import p424U5.InterfaceC6617A;

/* JADX INFO: renamed from: N5.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3907u {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f13285a = 0;

    static {
        AbstractC3639r.m5644b("Schedulers");
    }

    /* JADX INFO: renamed from: a */
    public static void m5983a(InterfaceC6617A interfaceC6617A, C0558f c0558f, List list) {
        if (list.size() > 0) {
            c0558f.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                interfaceC6617A.mo8966c(jCurrentTimeMillis, ((C6665z) it.next()).f22452a);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m5984b(C9552a c9552a, WorkDatabase workDatabase, List<InterfaceC3904r> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        InterfaceC6617A interfaceC6617AMo13940g = workDatabase.mo13940g();
        workDatabase.beginTransaction();
        try {
            List<C6665z> listMo8988y = interfaceC6617AMo13940g.mo8988y();
            m5983a(interfaceC6617AMo13940g, c9552a.f34573d, listMo8988y);
            List<C6665z> listMo8982s = interfaceC6617AMo13940g.mo8982s(c9552a.f34580k);
            m5983a(interfaceC6617AMo13940g, c9552a.f34573d, listMo8982s);
            listMo8982s.addAll(listMo8988y);
            List listMo8979p = interfaceC6617AMo13940g.mo8979p();
            workDatabase.setTransactionSuccessful();
            workDatabase.endTransaction();
            if (listMo8982s.size() > 0) {
                C6665z[] c6665zArr = (C6665z[]) listMo8982s.toArray(new C6665z[listMo8982s.size()]);
                for (InterfaceC3904r interfaceC3904r : list) {
                    if (interfaceC3904r.mo5982e()) {
                        interfaceC3904r.mo5981b(c6665zArr);
                    }
                }
            }
            if (listMo8979p.size() > 0) {
                C6665z[] c6665zArr2 = (C6665z[]) listMo8979p.toArray(new C6665z[listMo8979p.size()]);
                for (InterfaceC3904r interfaceC3904r2 : list) {
                    if (!interfaceC3904r2.mo5982e()) {
                        interfaceC3904r2.mo5981b(c6665zArr2);
                    }
                }
            }
        } catch (Throwable th2) {
            workDatabase.endTransaction();
            throw th2;
        }
    }
}
