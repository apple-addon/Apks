package p424U5;

import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p040Bi.C0414e;
import p790o5.InterfaceC21050a;
import p790o5.InterfaceC21052c;
import p803oi.InterfaceC21233l;
import p815p9.C21535b;
import p921w1.C24249H;
import p921w1.InterfaceC24253L;

/* JADX INFO: renamed from: U5.M */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C6629M implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f22387a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f22388b;

    public /* synthetic */ C6629M(String str, int i10) {
        this.f22387a = i10;
        this.f22388b = str;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) throws Exception {
        switch (this.f22387a) {
            case 0:
                String str = this.f22388b;
                InterfaceC21050a _connection = (InterfaceC21050a) obj;
                C19981l.m26525g(_connection, "_connection");
                InterfaceC21052c interfaceC21052cMo24558J0 = _connection.mo24558J0("UPDATE workspec SET period_count=period_count+1 WHERE id=?");
                try {
                    interfaceC21052cMo24558J0.mo13840J(1, str);
                    interfaceC21052cMo24558J0.mo13839H0();
                    return Unit.f64582a;
                } finally {
                    interfaceC21052cMo24558J0.close();
                }
            case 1:
                InterfaceC24253L semantics = (InterfaceC24253L) obj;
                C19981l.m26525g(semantics, "$this$semantics");
                C24249H.m30468h(this.f22388b, semantics);
                return Unit.f64582a;
            default:
                String str2 = this.f22388b;
                InterfaceC21050a _connection2 = (InterfaceC21050a) obj;
                C19981l.m26525g(_connection2, "_connection");
                InterfaceC21052c interfaceC21052cMo24558J1 = _connection2.mo24558J0("SELECT * FROM cached_recommendation WHERE parentId = ?  ORDER BY `index` ASC");
                try {
                    interfaceC21052cMo24558J1.mo13840J(1, str2);
                    int iM737f = C0414e.m737f(interfaceC21052cMo24558J1, "id");
                    int iM737f2 = C0414e.m737f(interfaceC21052cMo24558J1, "type");
                    int iM737f3 = C0414e.m737f(interfaceC21052cMo24558J1, "parentId");
                    int iM737f4 = C0414e.m737f(interfaceC21052cMo24558J1, "index");
                    int iM737f5 = C0414e.m737f(interfaceC21052cMo24558J1, "urlParamsHash");
                    int iM737f6 = C0414e.m737f(interfaceC21052cMo24558J1, "expiration");
                    int iM737f7 = C0414e.m737f(interfaceC21052cMo24558J1, "parentExpiration");
                    int iM737f8 = C0414e.m737f(interfaceC21052cMo24558J1, "parentMeta");
                    int iM737f9 = C0414e.m737f(interfaceC21052cMo24558J1, "data");
                    int iM737f10 = C0414e.m737f(interfaceC21052cMo24558J1, "dataSize");
                    ArrayList arrayList = new ArrayList();
                    while (interfaceC21052cMo24558J1.mo13839H0()) {
                        C21535b c21535b = new C21535b();
                        String strMo13849y0 = interfaceC21052cMo24558J1.mo13849y0(iM737f);
                        C19981l.m26525g(strMo13849y0, "<set-?>");
                        c21535b.f69853a = strMo13849y0;
                        String strMo13849y1 = interfaceC21052cMo24558J1.mo13849y0(iM737f2);
                        C19981l.m26525g(strMo13849y1, "<set-?>");
                        c21535b.f69854b = strMo13849y1;
                        String strMo13849y2 = interfaceC21052cMo24558J1.mo13849y0(iM737f3);
                        C19981l.m26525g(strMo13849y2, "<set-?>");
                        c21535b.f69855c = strMo13849y2;
                        c21535b.f69856d = (int) interfaceC21052cMo24558J1.mo13845n0(iM737f4);
                        c21535b.f69857e = (int) interfaceC21052cMo24558J1.mo13845n0(iM737f5);
                        if (interfaceC21052cMo24558J1.mo13841N(iM737f6)) {
                            c21535b.f69858f = null;
                        } else {
                            c21535b.f69858f = Long.valueOf(interfaceC21052cMo24558J1.mo13845n0(iM737f6));
                        }
                        if (interfaceC21052cMo24558J1.mo13841N(iM737f7)) {
                            c21535b.f69859g = null;
                        } else {
                            c21535b.f69859g = Long.valueOf(interfaceC21052cMo24558J1.mo13845n0(iM737f7));
                        }
                        if (interfaceC21052cMo24558J1.mo13841N(iM737f8)) {
                            c21535b.f69860h = null;
                        } else {
                            c21535b.f69860h = interfaceC21052cMo24558J1.mo13849y0(iM737f8);
                        }
                        if (interfaceC21052cMo24558J1.mo13841N(iM737f9)) {
                            c21535b.f69861i = null;
                        } else {
                            c21535b.f69861i = interfaceC21052cMo24558J1.mo13849y0(iM737f9);
                        }
                        if (interfaceC21052cMo24558J1.mo13841N(iM737f10)) {
                            c21535b.f69862j = null;
                        } else {
                            c21535b.f69862j = Integer.valueOf((int) interfaceC21052cMo24558J1.mo13845n0(iM737f10));
                        }
                        arrayList.add(c21535b);
                        break;
                    }
                    return arrayList;
                } finally {
                    interfaceC21052cMo24558J1.close();
                }
        }
    }
}
