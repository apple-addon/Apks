package p424U5;

import androidx.work.C9553b;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p790o5.InterfaceC21050a;
import p790o5.InterfaceC21052c;
import p803oi.InterfaceC21233l;
import p921w1.C24249H;
import p921w1.InterfaceC24253L;

/* JADX INFO: renamed from: U5.O */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C6631O implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f22391a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f22392b;

    public /* synthetic */ C6631O(String str, int i10) {
        this.f22391a = i10;
        this.f22392b = str;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) throws Exception {
        String str = this.f22392b;
        switch (this.f22391a) {
            case 0:
                InterfaceC21050a _connection = (InterfaceC21050a) obj;
                C19981l.m26525g(_connection, "_connection");
                InterfaceC21052c interfaceC21052cMo24558J0 = _connection.mo24558J0("SELECT output FROM workspec WHERE id IN\n             (SELECT prerequisite_id FROM dependency WHERE work_spec_id=?)");
                try {
                    interfaceC21052cMo24558J0.mo13840J(1, str);
                    ArrayList arrayList = new ArrayList();
                    while (interfaceC21052cMo24558J0.mo13839H0()) {
                        byte[] bArrMo13844i0 = interfaceC21052cMo24558J0.mo13844i0(0);
                        C9553b c9553b = C9553b.f34583b;
                        arrayList.add(C9553b.b.m13930a(bArrMo13844i0));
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
                C24249H.m30474n(semantics, 0);
                C24249H.m30468h(str, semantics);
                return Unit.f64582a;
        }
    }
}
