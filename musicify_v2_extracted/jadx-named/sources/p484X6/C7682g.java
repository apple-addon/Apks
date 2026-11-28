package p484X6;

import ac.C8480g;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p151H0.C1852h;
import p803oi.InterfaceC21237p;
import p920w0.C24201u0;
import p920w0.InterfaceC23960N4;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: X6.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C7682g implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f26228a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f26229b;

    public C7682g(String str) {
        this.f26229b = str;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f26228a) {
            case 0:
                InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && interfaceC25604n.mo31820j()) {
                    interfaceC25604n.mo31803I();
                } else {
                    C8480g.m10975a(null, (String) this.f26229b, null, 0L, interfaceC25604n, 0);
                }
                break;
            default:
                InterfaceC25604n interfaceC25604n2 = (InterfaceC25604n) obj;
                int iIntValue = ((Number) obj2).intValue();
                if (interfaceC25604n2.mo31829s(iIntValue & 1, (iIntValue & 3) != 2)) {
                    InterfaceC23960N4 interfaceC23960N4 = (InterfaceC23960N4) this.f26229b;
                    C19981l.m26522d(interfaceC23960N4);
                    C24201u0.f81607a.invoke(interfaceC23960N4, interfaceC25604n2, 0);
                } else {
                    interfaceC25604n2.mo31803I();
                }
                break;
        }
        return Unit.f64582a;
    }

    public C7682g(InterfaceC23960N4 interfaceC23960N4) {
        C1852h c1852h = C24201u0.f81607a;
        this.f26229b = interfaceC23960N4;
    }
}
