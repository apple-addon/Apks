package p389Sb;

import android.app.RemoteAction;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p151H0.C1852h;
import p418U.InterfaceC6518d;
import p438V0.C7017y;
import p648g0.C18592B;
import p803oi.InterfaceC21238q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Sb.f2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6046f2 implements InterfaceC21238q {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f20412a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f20413b;

    public /* synthetic */ C6046f2(Object obj, int i10) {
        this.f20412a = i10;
        this.f20413b = obj;
    }

    @Override // p803oi.InterfaceC21238q
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.f20412a) {
            case 0:
                InterfaceC6518d item = (InterfaceC6518d) obj;
                InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj2;
                int iIntValue = ((Number) obj3).intValue();
                C19981l.m26525g(item, "$this$item");
                if ((iIntValue & 17) == 16 && interfaceC25604n.mo31820j()) {
                    interfaceC25604n.mo31803I();
                } else {
                    ((C1852h) this.f20413b).invoke(interfaceC25604n, 0);
                }
                break;
            default:
                long j10 = ((C7017y) obj).f23614a;
                InterfaceC25604n interfaceC25604n2 = (InterfaceC25604n) obj2;
                int iIntValue2 = ((Number) obj3).intValue();
                if (interfaceC25604n2.mo31829s(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    C18592B.f59937a.m24727b(((RemoteAction) this.f20413b).getIcon(), interfaceC25604n2, 48);
                } else {
                    interfaceC25604n2.mo31803I();
                }
                break;
        }
        return Unit.f64582a;
    }
}
