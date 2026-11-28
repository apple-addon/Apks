package p389Sb;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p790o5.InterfaceC21050a;
import p790o5.InterfaceC21052c;
import p803oi.InterfaceC21233l;
import p921w1.C24249H;
import p921w1.InterfaceC24253L;

/* JADX INFO: renamed from: Sb.e5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C6041e5 implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f20397a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f20398b;

    public /* synthetic */ C6041e5(String str, int i10) {
        this.f20397a = i10;
        this.f20398b = str;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) throws Exception {
        switch (this.f20397a) {
            case 0:
                InterfaceC24253L semantics = (InterfaceC24253L) obj;
                C19981l.m26525g(semantics, "$this$semantics");
                C24249H.m30468h(this.f20398b, semantics);
                return Unit.f64582a;
            default:
                String str = this.f20398b;
                InterfaceC21050a _connection = (InterfaceC21050a) obj;
                C19981l.m26525g(_connection, "_connection");
                InterfaceC21052c interfaceC21052cMo24558J0 = _connection.mo24558J0("SELECT long_value FROM Preference where `key`=?");
                try {
                    interfaceC21052cMo24558J0.mo13840J(1, str);
                    Long lValueOf = null;
                    if (interfaceC21052cMo24558J0.mo13839H0() && !interfaceC21052cMo24558J0.mo13841N(0)) {
                        lValueOf = Long.valueOf(interfaceC21052cMo24558J0.mo13845n0(0));
                        break;
                    }
                    return lValueOf;
                } finally {
                    interfaceC21052cMo24558J0.close();
                }
        }
    }
}
