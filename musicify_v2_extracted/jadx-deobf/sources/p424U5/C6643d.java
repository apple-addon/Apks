package p424U5;

import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p790o5.InterfaceC21050a;
import p790o5.InterfaceC21052c;
import p803oi.InterfaceC21233l;
import p921w1.C24249H;
import p921w1.InterfaceC24253L;

/* JADX INFO: renamed from: U5.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C6643d implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f22415a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f22416b;

    public /* synthetic */ C6643d(String str, int i10) {
        this.f22415a = i10;
        this.f22416b = str;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) throws Exception {
        switch (this.f22415a) {
            case 0:
                String str = this.f22416b;
                InterfaceC21050a _connection = (InterfaceC21050a) obj;
                C19981l.m26525g(_connection, "_connection");
                InterfaceC21052c interfaceC21052cMo24558J0 = _connection.mo24558J0("SELECT work_spec_id FROM dependency WHERE prerequisite_id=?");
                try {
                    interfaceC21052cMo24558J0.mo13840J(1, str);
                    ArrayList arrayList = new ArrayList();
                    while (interfaceC21052cMo24558J0.mo13839H0()) {
                        arrayList.add(interfaceC21052cMo24558J0.mo13849y0(0));
                    }
                    interfaceC21052cMo24558J0.close();
                    return arrayList;
                } catch (Throwable th2) {
                    interfaceC21052cMo24558J0.close();
                    throw th2;
                }
            default:
                InterfaceC24253L semantics = (InterfaceC24253L) obj;
                C19981l.m26525g(semantics, "$this$semantics");
                C24249H.m30468h(this.f22416b, semantics);
                return Unit.f64582a;
        }
    }
}
