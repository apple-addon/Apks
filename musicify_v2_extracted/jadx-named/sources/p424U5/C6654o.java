package p424U5;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import mc.AbstractC20633h;
import p040Bi.C0414e;
import p790o5.InterfaceC21050a;
import p790o5.InterfaceC21052c;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: U5.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C6654o implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f22431a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f22432b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f22433c;

    public /* synthetic */ C6654o(int i10, int i11, Object obj) {
        this.f22431a = i11;
        this.f22433c = obj;
        this.f22432b = i10;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) throws Exception {
        C6652m c6652m;
        switch (this.f22431a) {
            case 0:
                String str = (String) this.f22433c;
                int i10 = this.f22432b;
                InterfaceC21050a _connection = (InterfaceC21050a) obj;
                C19981l.m26525g(_connection, "_connection");
                InterfaceC21052c interfaceC21052cMo24558J0 = _connection.mo24558J0("SELECT * FROM SystemIdInfo WHERE work_spec_id=? AND generation=?");
                try {
                    interfaceC21052cMo24558J0.mo13840J(1, str);
                    interfaceC21052cMo24558J0.mo13848y(2, i10);
                    int iM737f = C0414e.m737f(interfaceC21052cMo24558J0, "work_spec_id");
                    int iM737f2 = C0414e.m737f(interfaceC21052cMo24558J0, "generation");
                    int iM737f3 = C0414e.m737f(interfaceC21052cMo24558J0, "system_id");
                    if (interfaceC21052cMo24558J0.mo13839H0()) {
                        c6652m = new C6652m(interfaceC21052cMo24558J0.mo13849y0(iM737f), (int) interfaceC21052cMo24558J0.mo13845n0(iM737f2), (int) interfaceC21052cMo24558J0.mo13845n0(iM737f3));
                        break;
                    } else {
                        c6652m = null;
                    }
                    return c6652m;
                } finally {
                    interfaceC21052cMo24558J0.close();
                }
            default:
                ((AbstractC20633h) this.f22433c).f67024b.remove(Integer.valueOf(this.f22432b));
                return Unit.f64582a;
        }
    }
}
