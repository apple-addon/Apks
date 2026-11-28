package p212K;

import androidx.work.impl.WorkDatabase;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p424U5.C6665z;
import p790o5.InterfaceC21050a;
import p790o5.InterfaceC21052c;
import p803oi.InterfaceC21233l;
import p921w1.C24249H;
import p921w1.InterfaceC24253L;

/* JADX INFO: renamed from: K.w0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C3059w0 implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f9934a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f9935b;

    public /* synthetic */ C3059w0(String str, int i10) {
        this.f9934a = i10;
        this.f9935b = str;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) throws Exception {
        switch (this.f9934a) {
            case 0:
                InterfaceC24253L interfaceC24253L = (InterfaceC24253L) obj;
                C24249H.m30468h(this.f9935b, interfaceC24253L);
                C24249H.m30474n(interfaceC24253L, 5);
                return Unit.f64582a;
            case 1:
                String str = this.f9935b;
                InterfaceC21050a _connection = (InterfaceC21050a) obj;
                C19981l.m26525g(_connection, "_connection");
                InterfaceC21052c interfaceC21052cMo24558J0 = _connection.mo24558J0("DELETE from WorkProgress where work_spec_id=?");
                try {
                    interfaceC21052cMo24558J0.mo13840J(1, str);
                    interfaceC21052cMo24558J0.mo13839H0();
                    return Unit.f64582a;
                } finally {
                    interfaceC21052cMo24558J0.close();
                }
            default:
                WorkDatabase db2 = (WorkDatabase) obj;
                C19981l.m26525g(db2, "db");
                Object objApply = C6665z.f22451z.apply(db2.mo13940g().mo8976m(this.f9935b));
                C19981l.m26524f(objApply, "apply(...)");
                return (List) objApply;
        }
    }
}
