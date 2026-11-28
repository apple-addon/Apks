package p424U5;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p790o5.InterfaceC21050a;
import p790o5.InterfaceC21052c;
import p803oi.InterfaceC21233l;
import p921w1.C24249H;
import p921w1.InterfaceC24253L;

/* JADX INFO: renamed from: U5.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C6655p implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f22434a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f22435b;

    public /* synthetic */ C6655p(String str, int i10) {
        this.f22434a = i10;
        this.f22435b = str;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) throws Exception {
        switch (this.f22434a) {
            case 0:
                String str = this.f22435b;
                InterfaceC21050a _connection = (InterfaceC21050a) obj;
                C19981l.m26525g(_connection, "_connection");
                InterfaceC21052c interfaceC21052cMo24558J0 = _connection.mo24558J0("DELETE FROM SystemIdInfo where work_spec_id=?");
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
                C24249H.m30468h(this.f22435b, semantics);
                return Unit.f64582a;
            case 2:
                C24249H.m30468h(this.f22435b, (InterfaceC24253L) obj);
                return Unit.f64582a;
            default:
                InterfaceC24253L semantics2 = (InterfaceC24253L) obj;
                C19981l.m26525g(semantics2, "$this$semantics");
                C24249H.m30474n(semantics2, 0);
                C24249H.m30468h(this.f22435b, semantics2);
                return Unit.f64582a;
        }
    }
}
