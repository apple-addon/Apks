package U5;

import java.util.ArrayList;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22108a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f22109b;

    public /* synthetic */ O(String str, int i10) {
        this.f22108a = i10;
        this.f22109b = str;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) throws Exception {
        String str = this.f22109b;
        switch (this.f22108a) {
            case 0:
                p295o5.a _connection = (p295o5.a) obj;
                kotlin.jvm.internal.l.g(_connection, "_connection");
                p295o5.c cVarJ0 = _connection.J0("SELECT output FROM workspec WHERE id IN\n             (SELECT prerequisite_id FROM dependency WHERE work_spec_id=?)");
                try {
                    cVarJ0.J(1, str);
                    ArrayList arrayList = new ArrayList();
                    while (cVarJ0.H0()) {
                        byte[] bArrI0 = cVarJ0.i0(0);
                        androidx.work.b bVar = androidx.work.b.f34062b;
                        arrayList.add(androidx.work.b.C0407b.a(bArrI0));
                    }
                    cVarJ0.close();
                    return arrayList;
                } catch (Throwable th2) {
                    cVarJ0.close();
                    throw th2;
                }
            default:
                p447w1.L semantics = (p447w1.L) obj;
                kotlin.jvm.internal.l.g(semantics, "$this$semantics");
                p447w1.H.n(semantics, 0);
                p447w1.H.h(str, semantics);
                return Unit.f62964a;
        }
    }
}
