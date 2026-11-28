package N5;

import androidx.work.impl.WorkDatabase;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: N5.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1669u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f13120a = 0;

    static {
        M5.r.b("Schedulers");
    }

    public static void a(U5.A a10, C4.f fVar, List list) {
        if (list.size() > 0) {
            fVar.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                a10.c(jCurrentTimeMillis, ((U5.z) it.next()).f22169a);
            }
        }
    }

    public static void b(androidx.work.a aVar, WorkDatabase workDatabase, List<r> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        U5.A aG = workDatabase.g();
        workDatabase.beginTransaction();
        try {
            List<U5.z> listY = aG.y();
            a(aG, aVar.f34053d, listY);
            List<U5.z> listS = aG.s(aVar.f34060k);
            a(aG, aVar.f34053d, listS);
            listS.addAll(listY);
            List listP = aG.p();
            workDatabase.setTransactionSuccessful();
            workDatabase.endTransaction();
            if (listS.size() > 0) {
                U5.z[] zVarArr = (U5.z[]) listS.toArray(new U5.z[listS.size()]);
                for (r rVar : list) {
                    if (rVar.e()) {
                        rVar.b(zVarArr);
                    }
                }
            }
            if (listP.size() > 0) {
                U5.z[] zVarArr2 = (U5.z[]) listP.toArray(new U5.z[listP.size()]);
                for (r rVar2 : list) {
                    if (!rVar2.e()) {
                        rVar2.b(zVarArr2);
                    }
                }
            }
        } catch (Throwable th2) {
            workDatabase.endTransaction();
            throw th2;
        }
    }
}
