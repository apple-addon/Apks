package p424U5;

import com.apple.android.music.concerts.ConcertHubRoomFragment;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p089E1.C0951K;
import p151H0.C1852h;
import p258M5.C3615C;
import p437V.InterfaceC6912M;
import p790o5.InterfaceC21050a;
import p790o5.InterfaceC21052c;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: U5.Q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C6633Q implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f22396a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f22397b;

    public /* synthetic */ C6633Q(String str, int i10) {
        this.f22396a = i10;
        this.f22397b = str;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) throws Exception {
        String str = this.f22397b;
        switch (this.f22396a) {
            case 0:
                InterfaceC21050a _connection = (InterfaceC21050a) obj;
                C19981l.m26525g(_connection, "_connection");
                InterfaceC21052c interfaceC21052cMo24558J0 = _connection.mo24558J0("SELECT id, state FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)");
                try {
                    interfaceC21052cMo24558J0.mo13840J(1, str);
                    ArrayList arrayList = new ArrayList();
                    while (interfaceC21052cMo24558J0.mo13839H0()) {
                        String id2 = interfaceC21052cMo24558J0.mo13849y0(0);
                        C3615C.b state = C6639X.m9001f((int) interfaceC21052cMo24558J0.mo13845n0(1));
                        C19981l.m26525g(id2, "id");
                        C19981l.m26525g(state, "state");
                        C6665z.b bVar = new C6665z.b();
                        bVar.f22477a = id2;
                        bVar.f22478b = state;
                        arrayList.add(bVar);
                    }
                    interfaceC21052cMo24558J0.close();
                    return arrayList;
                } catch (Throwable th2) {
                    interfaceC21052cMo24558J0.close();
                    throw th2;
                }
            default:
                InterfaceC6912M StackedGridScreen = (InterfaceC6912M) obj;
                int i10 = ConcertHubRoomFragment.f44008e;
                C19981l.m26525g(StackedGridScreen, "$this$StackedGridScreen");
                InterfaceC6912M.m9301c(StackedGridScreen, null, new C0951K(8), new C1852h(462871593, new ConcertHubRoomFragment.C12229c(str), true), 5);
                return Unit.f64582a;
        }
    }
}
