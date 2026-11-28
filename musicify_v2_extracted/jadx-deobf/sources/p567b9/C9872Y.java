package p567b9;

import kotlin.Unit;
import p170I.C2141q0;
import p803oi.InterfaceC21222a;
import p984z0.C25632w0;

/* JADX INFO: renamed from: b9.Y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C9872Y implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f36005a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f36006b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC21222a f36007c;

    public /* synthetic */ C9872Y(Object obj, InterfaceC21222a interfaceC21222a, int i10) {
        this.f36005a = i10;
        this.f36006b = obj;
        this.f36007c = interfaceC21222a;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        InterfaceC21222a interfaceC21222a = this.f36007c;
        Object obj = this.f36006b;
        switch (this.f36005a) {
            case 0:
                int i10 = AbstractC9873Z.f36008c;
                ((AbstractC9873Z) obj).dismissAlertDialog();
                interfaceC21222a.invoke();
                break;
            default:
                if (((C25632w0) obj).f88116a.get() == 0) {
                    ((C2141q0) interfaceC21222a).invoke();
                }
                break;
        }
        return Unit.f64582a;
    }
}
