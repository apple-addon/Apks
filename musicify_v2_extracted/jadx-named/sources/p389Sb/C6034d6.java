package p389Sb;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p066D0.C0744n;
import p790o5.InterfaceC21050a;
import p790o5.InterfaceC21052c;
import p803oi.InterfaceC21233l;
import p921w1.C24249H;
import p921w1.InterfaceC24253L;

/* JADX INFO: renamed from: Sb.d6 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C6034d6 implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f20387a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f20388b;

    public /* synthetic */ C6034d6(String str, int i10) {
        this.f20387a = i10;
        this.f20388b = str;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) throws Exception {
        switch (this.f20387a) {
            case 0:
                InterfaceC24253L semantics = (InterfaceC24253L) obj;
                C19981l.m26525g(semantics, "$this$semantics");
                C24249H.m30474n(semantics, 0);
                C24249H.m30468h(this.f20388b, semantics);
                return Unit.f64582a;
            case 1:
                String str = this.f20388b;
                InterfaceC21050a _connection = (InterfaceC21050a) obj;
                C19981l.m26525g(_connection, "_connection");
                InterfaceC21052c interfaceC21052cMo24558J0 = _connection.mo24558J0("UPDATE workspec SET run_attempt_count=0 WHERE id=?");
                try {
                    interfaceC21052cMo24558J0.mo13840J(1, str);
                    interfaceC21052cMo24558J0.mo13839H0();
                    return Integer.valueOf(C0744n.m1356g(_connection));
                } finally {
                    interfaceC21052cMo24558J0.close();
                }
            default:
                InterfaceC24253L semantics2 = (InterfaceC24253L) obj;
                C19981l.m26525g(semantics2, "$this$semantics");
                C24249H.m30474n(semantics2, 0);
                C24249H.m30468h(this.f20388b, semantics2);
                return Unit.f64582a;
        }
    }
}
