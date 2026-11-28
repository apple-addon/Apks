package p424U5;

import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p066D0.C0744n;
import p790o5.InterfaceC21050a;
import p790o5.InterfaceC21052c;
import p803oi.InterfaceC21233l;
import p921w1.C24249H;
import p921w1.InterfaceC24253L;

/* JADX INFO: renamed from: U5.I */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C6625I implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f22377a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f22378b;

    public /* synthetic */ C6625I(String str, int i10) {
        this.f22377a = i10;
        this.f22378b = str;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) throws Exception {
        String str = this.f22378b;
        switch (this.f22377a) {
            case 0:
                InterfaceC21050a _connection = (InterfaceC21050a) obj;
                C19981l.m26525g(_connection, "_connection");
                InterfaceC21052c interfaceC21052cMo24558J0 = _connection.mo24558J0("UPDATE workspec SET stop_reason = CASE WHEN state=1 THEN 1 ELSE -256 END, state=5 WHERE id=?");
                try {
                    interfaceC21052cMo24558J0.mo13840J(1, str);
                    interfaceC21052cMo24558J0.mo13839H0();
                    return Integer.valueOf(C0744n.m1356g(_connection));
                } finally {
                    interfaceC21052cMo24558J0.close();
                }
            case 1:
                InterfaceC24253L semantics = (InterfaceC24253L) obj;
                HashMap<String, String> map = PlaylistEditCoverFragment.f40012g;
                C19981l.m26525g(semantics, "$this$semantics");
                C24249H.m30468h(str, semantics);
                return Unit.f64582a;
            default:
                InterfaceC24253L semantics2 = (InterfaceC24253L) obj;
                C19981l.m26525g(semantics2, "$this$semantics");
                C24249H.m30468h(str, semantics2);
                return Unit.f64582a;
        }
    }
}
