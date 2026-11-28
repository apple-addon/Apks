package U5;

import java.util.ArrayList;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class M implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22104a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f22105b;

    public /* synthetic */ M(String str, int i10) {
        this.f22104a = i10;
        this.f22105b = str;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) throws Exception {
        switch (this.f22104a) {
            case 0:
                String str = this.f22105b;
                p295o5.a _connection = (p295o5.a) obj;
                kotlin.jvm.internal.l.g(_connection, "_connection");
                p295o5.c cVarJ0 = _connection.J0("UPDATE workspec SET period_count=period_count+1 WHERE id=?");
                try {
                    cVarJ0.J(1, str);
                    cVarJ0.H0();
                    return Unit.f62964a;
                } finally {
                    cVarJ0.close();
                }
            case 1:
                p447w1.L semantics = (p447w1.L) obj;
                kotlin.jvm.internal.l.g(semantics, "$this$semantics");
                p447w1.H.h(this.f22105b, semantics);
                return Unit.f62964a;
            default:
                String str2 = this.f22105b;
                p295o5.a _connection2 = (p295o5.a) obj;
                kotlin.jvm.internal.l.g(_connection2, "_connection");
                p295o5.c cVarJ1 = _connection2.J0("SELECT * FROM cached_recommendation WHERE parentId = ?  ORDER BY `index` ASC");
                try {
                    cVarJ1.J(1, str2);
                    int iF = Bi.e.f(cVarJ1, "id");
                    int iF2 = Bi.e.f(cVarJ1, "type");
                    int iF3 = Bi.e.f(cVarJ1, "parentId");
                    int iF4 = Bi.e.f(cVarJ1, "index");
                    int iF5 = Bi.e.f(cVarJ1, "urlParamsHash");
                    int iF6 = Bi.e.f(cVarJ1, "expiration");
                    int iF7 = Bi.e.f(cVarJ1, "parentExpiration");
                    int iF8 = Bi.e.f(cVarJ1, "parentMeta");
                    int iF9 = Bi.e.f(cVarJ1, "data");
                    int iF10 = Bi.e.f(cVarJ1, "dataSize");
                    ArrayList arrayList = new ArrayList();
                    while (cVarJ1.H0()) {
                        p319p9.b bVar = new p319p9.b();
                        String strY0 = cVarJ1.y0(iF);
                        kotlin.jvm.internal.l.g(strY0, "<set-?>");
                        bVar.f68166a = strY0;
                        String strY1 = cVarJ1.y0(iF2);
                        kotlin.jvm.internal.l.g(strY1, "<set-?>");
                        bVar.f68167b = strY1;
                        String strY2 = cVarJ1.y0(iF3);
                        kotlin.jvm.internal.l.g(strY2, "<set-?>");
                        bVar.f68168c = strY2;
                        bVar.f68169d = (int) cVarJ1.n0(iF4);
                        bVar.f68170e = (int) cVarJ1.n0(iF5);
                        if (cVarJ1.N(iF6)) {
                            bVar.f68171f = null;
                        } else {
                            bVar.f68171f = Long.valueOf(cVarJ1.n0(iF6));
                        }
                        if (cVarJ1.N(iF7)) {
                            bVar.f68172g = null;
                        } else {
                            bVar.f68172g = Long.valueOf(cVarJ1.n0(iF7));
                        }
                        if (cVarJ1.N(iF8)) {
                            bVar.f68173h = null;
                        } else {
                            bVar.f68173h = cVarJ1.y0(iF8);
                        }
                        if (cVarJ1.N(iF9)) {
                            bVar.f68174i = null;
                        } else {
                            bVar.f68174i = cVarJ1.y0(iF9);
                        }
                        if (cVarJ1.N(iF10)) {
                            bVar.f68175j = null;
                        } else {
                            bVar.f68175j = Integer.valueOf((int) cVarJ1.n0(iF10));
                        }
                        arrayList.add(bVar);
                        break;
                    }
                    return arrayList;
                } finally {
                    cVarJ1.close();
                }
        }
    }
}
