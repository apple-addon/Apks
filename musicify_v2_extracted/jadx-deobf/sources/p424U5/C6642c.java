package p424U5;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p685i3.InterfaceC19089d;
import p790o5.InterfaceC21050a;
import p790o5.InterfaceC21052c;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: U5.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C6642c implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f22413a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f22414b;

    public /* synthetic */ C6642c(String str, int i10) {
        this.f22413a = i10;
        this.f22414b = str;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) throws Exception {
        switch (this.f22413a) {
            case 0:
                String str = this.f22414b;
                InterfaceC21050a _connection = (InterfaceC21050a) obj;
                C19981l.m26525g(_connection, "_connection");
                InterfaceC21052c interfaceC21052cMo24558J0 = _connection.mo24558J0("SELECT COUNT(*)>0 FROM dependency WHERE prerequisite_id=?");
                try {
                    interfaceC21052cMo24558J0.mo13840J(1, str);
                    boolean z10 = false;
                    if (interfaceC21052cMo24558J0.mo13839H0()) {
                        z10 = ((int) interfaceC21052cMo24558J0.mo13845n0(0)) != 0;
                    }
                    return Boolean.valueOf(z10);
                } finally {
                    interfaceC21052cMo24558J0.close();
                }
            default:
                ((InterfaceC19089d) obj).mo25303a(C0354c.m568l(this.f22414b));
                return Unit.f64582a;
        }
    }
}
