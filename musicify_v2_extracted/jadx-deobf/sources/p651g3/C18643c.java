package p651g3;

import kotlin.Unit;
import p214K1.C3069a;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: g3.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C18643c implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f60112a;

    public /* synthetic */ C18643c(int i10) {
        this.f60112a = i10;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f60112a) {
            case 0:
                ((C18654n) obj).f60128e = (C18641a) obj2;
                return Unit.f64582a;
            case 1:
                InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!interfaceC25604n.mo31829s(iIntValue & 1, (iIntValue & 3) != 2)) {
                    interfaceC25604n.mo31803I();
                }
                return Unit.f64582a;
            default:
                return Float.valueOf(((C3069a) obj2).f9968a);
        }
    }
}
